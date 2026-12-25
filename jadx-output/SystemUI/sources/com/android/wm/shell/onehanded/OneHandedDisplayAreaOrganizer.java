package com.android.wm.shell.onehanded;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.DisplayAreaAppearedInfo;
import android.window.DisplayAreaInfo;
import android.window.DisplayAreaOrganizer;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.onehanded.OneHandedAnimationController;
import com.android.wm.shell.onehanded.OneHandedSurfaceTransactionHelper;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.oplus.transition.OplusTransitionReflectionHelper;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OneHandedDisplayAreaOrganizer extends DisplayAreaOrganizer {
    private static final String ONE_HANDED_MODE_TRANSLATE_ANIMATION_DURATION = "persist.debug.one_handed_translate_animation_duration";
    private static final String TAG = "OneHandedDisplayAreaOrganizer";
    private OneHandedAnimationController mAnimationController;
    private final Context mContext;
    private final Rect mDefaultDisplayBounds;
    private ArrayMap<WindowContainerToken, SurfaceControl> mDisplayAreaTokenMap;
    private DisplayLayout mDisplayLayout;
    private int mEnterExitAnimationDurationMs;

    @ShellMainThread
    private final Handler mHandler;
    private boolean mIsReady;
    private final InteractionJankMonitor mJankMonitor;
    private final Rect mLastVisualDisplayBounds;
    private float mLastVisualOffset;
    OneHandedAnimationCallback mOneHandedAnimationCallback;
    private final OneHandedSettingsUtil mOneHandedSettingsUtil;
    private OneHandedSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    private List<OneHandedTransitionCallback> mTransitionCallbacks;
    private OneHandedTutorialHandler mTutorialHandler;
    private int mUserId;

    public OneHandedDisplayAreaOrganizer(Context context, DisplayLayout displayLayout, OneHandedSettingsUtil oneHandedSettingsUtil, OneHandedAnimationController oneHandedAnimationController, OneHandedTutorialHandler oneHandedTutorialHandler, InteractionJankMonitor interactionJankMonitor, ShellExecutor shellExecutor, @ShellMainThread Handler handler) {
        super(shellExecutor);
        this.mDisplayLayout = new DisplayLayout();
        this.mLastVisualDisplayBounds = new Rect();
        this.mDefaultDisplayBounds = new Rect();
        this.mLastVisualOffset = 0.0f;
        this.mDisplayAreaTokenMap = new ArrayMap<>();
        this.mTransitionCallbacks = new ArrayList();
        this.mUserId = 0;
        this.mOneHandedAnimationCallback = new OneHandedAnimationCallback() { // from class: com.android.wm.shell.onehanded.OneHandedDisplayAreaOrganizer.1
            @Override // com.android.wm.shell.onehanded.OneHandedAnimationCallback
            public void onOneHandedAnimationCancel(OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimator) {
                Slog.d(OneHandedDisplayAreaOrganizer.TAG, "onOneHandedAnimationCancel: mAnimationController.isAnimatorsConsumed = " + OneHandedDisplayAreaOrganizer.this.mAnimationController.isAnimatorsConsumed());
                OneHandedDisplayAreaOrganizer.this.mAnimationController.removeAnimator(oneHandedTransitionAnimator.getToken());
                boolean z = oneHandedTransitionAnimator.getTransitionDirection() == 1;
                if (OneHandedDisplayAreaOrganizer.this.mAnimationController.isAnimatorsConsumed()) {
                    OneHandedDisplayAreaOrganizer.this.cancelCUJTracing(z ? 42 : 43);
                    OneHandedDisplayAreaOrganizer.this.finishOffset((int) oneHandedTransitionAnimator.getDestinationOffset(), oneHandedTransitionAnimator.getTransitionDirection());
                    OneHandedAnimationUtil.setFrameRateEnd(OneHandedDisplayAreaOrganizer.this.mDisplayAreaTokenMap, OneHandedDisplayAreaOrganizer.this.mSurfaceControlTransactionFactory.getTransaction());
                }
            }

            @Override // com.android.wm.shell.onehanded.OneHandedAnimationCallback
            public void onOneHandedAnimationEnd(SurfaceControl.Transaction transaction, OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimator) {
                Slog.d(OneHandedDisplayAreaOrganizer.TAG, "onOneHandedAnimationEnd: mAnimationController.isAnimatorsConsumed = " + OneHandedDisplayAreaOrganizer.this.mAnimationController.isAnimatorsConsumed());
                OneHandedDisplayAreaOrganizer.this.mAnimationController.removeAnimator(oneHandedTransitionAnimator.getToken());
                boolean z = oneHandedTransitionAnimator.getTransitionDirection() == 1;
                if (OneHandedDisplayAreaOrganizer.this.mAnimationController.isAnimatorsConsumed()) {
                    OneHandedDisplayAreaOrganizer.this.endCUJTracing(z ? 42 : 43);
                    OneHandedDisplayAreaOrganizer.this.finishOffset((int) oneHandedTransitionAnimator.getDestinationOffset(), oneHandedTransitionAnimator.getTransitionDirection());
                    OneHandedAnimationUtil.setFrameRateEnd(OneHandedDisplayAreaOrganizer.this.mDisplayAreaTokenMap, OneHandedDisplayAreaOrganizer.this.mSurfaceControlTransactionFactory.getTransaction());
                }
            }

            @Override // com.android.wm.shell.onehanded.OneHandedAnimationCallback
            public void onOneHandedAnimationStart(OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimator) {
                boolean z = oneHandedTransitionAnimator.getTransitionDirection() == 1;
                if (OneHandedDisplayAreaOrganizer.this.mTransitionCallbacks.isEmpty()) {
                    return;
                }
                for (int size = OneHandedDisplayAreaOrganizer.this.mTransitionCallbacks.size() - 1; size >= 0; size--) {
                    ((OneHandedTransitionCallback) OneHandedDisplayAreaOrganizer.this.mTransitionCallbacks.get(size)).onStartTransition(z);
                }
            }
        };
        this.mContext = context;
        this.mHandler = handler;
        setDisplayLayout(displayLayout);
        this.mOneHandedSettingsUtil = oneHandedSettingsUtil;
        this.mAnimationController = oneHandedAnimationController;
        this.mJankMonitor = interactionJankMonitor;
        this.mEnterExitAnimationDurationMs = SystemProperties.getInt(ONE_HANDED_MODE_TRANSLATE_ANIMATION_DURATION, context.getResources().getInteger(R.integer.config_one_handed_translate_animation_duration));
        this.mSurfaceControlTransactionFactory = new BackgroundWindowManager$$ExternalSyntheticLambda0();
        this.mTutorialHandler = oneHandedTutorialHandler;
    }

    private void animateWindows(WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, float f, float f2, int i, int i2) {
        OneHandedAnimationController.OneHandedTransitionAnimator animator = this.mAnimationController.getAnimator(windowContainerToken, surfaceControl, f, f2, this.mLastVisualDisplayBounds);
        if (animator != null) {
            OneHandedAnimationUtil.setAnimationThreadUx(true);
            animator.setTransitionDirection(i).addOneHandedAnimationCallback(this.mOneHandedAnimationCallback).addOneHandedAnimationCallback(this.mTutorialHandler).setDuration(i2).start();
        }
    }

    private Rect getLastVisualDisplayBounds() {
        return this.mLastVisualDisplayBounds;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$abortEnteringAndResetOffset$2(SurfaceControl.Transaction transaction, WindowContainerToken windowContainerToken, SurfaceControl surfaceControl) {
        OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimator = this.mAnimationController.getAnimatorMap().get(windowContainerToken);
        if (oneHandedTransitionAnimator != null) {
            oneHandedTransitionAnimator.clearOneHandedAnimationCallbacks();
        }
        this.mAnimationController.removeAnimator(windowContainerToken);
        transaction.setPosition(surfaceControl, 0.0f, 0.0f).setWindowCrop(surfaceControl, -1, -1);
        OplusTransitionReflectionHelper.setCornerRadiusExt(transaction, surfaceControl, -1.0f, 2.5f, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetWindowsOffset$1(SurfaceControl.Transaction transaction, WindowContainerToken windowContainerToken, SurfaceControl surfaceControl) {
        OneHandedAnimationController.OneHandedTransitionAnimator oneHandedTransitionAnimatorRemove = this.mAnimationController.getAnimatorMap().remove(windowContainerToken);
        if (oneHandedTransitionAnimatorRemove != null && oneHandedTransitionAnimatorRemove.isRunning()) {
            oneHandedTransitionAnimatorRemove.cancel();
        }
        transaction.setPosition(surfaceControl, 0.0f, 0.0f).setWindowCrop(surfaceControl, -1, -1);
        OplusTransitionReflectionHelper.setCornerRadiusExt(transaction, surfaceControl, -1.0f, 2.5f, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleOffset$0(float f, int i, int i2, WindowContainerToken windowContainerToken, SurfaceControl surfaceControl) {
        animateWindows(windowContainerToken, surfaceControl, f, i, i2, this.mEnterExitAnimationDurationMs);
    }

    public void abortEnteringAndResetOffset() {
        Slog.d(TAG, "abortEnteringAndResetOffset");
        cancelCUJTracing(42);
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
        ArrayMap arrayMap = new ArrayMap(this.mDisplayAreaTokenMap);
        OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1 oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1 = new OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1(0);
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1.f$0 = this;
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1.f$1 = transaction;
        VarHandle.storeStoreFence();
        arrayMap.forEach(oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1);
        transaction.apply();
        this.mLastVisualOffset = 0.0f;
        this.mLastVisualDisplayBounds.offsetTo(0, 0);
        OneHandedAnimationUtil.setFrameRateEnd(this.mDisplayAreaTokenMap, this.mSurfaceControlTransactionFactory.getTransaction());
        OneHandedTutorialHandler oneHandedTutorialHandler = this.mTutorialHandler;
        if (oneHandedTutorialHandler != null) {
            oneHandedTutorialHandler.removeBackgroundSurface();
        }
        for (int size = this.mTransitionCallbacks.size() - 1; size >= 0; size--) {
            this.mTransitionCallbacks.get(size).onStopFinished(getLastVisualDisplayBounds());
        }
    }

    public void beginCUJTracing(int i, String str) {
        if (getDisplayAreaTokenMap().isEmpty()) {
            return;
        }
        InteractionJankMonitor.Configuration.Builder builderWithSurface = InteractionJankMonitor.Configuration.Builder.withSurface(i, this.mContext, getDisplayAreaTokenMap().entrySet().iterator().next().getValue(), this.mHandler);
        if (!TextUtils.isEmpty(str)) {
            builderWithSurface.setTag(str);
        }
        this.mJankMonitor.begin(builderWithSurface);
    }

    public void cancelCUJTracing(int i) {
        this.mJankMonitor.cancel(i);
    }

    public void dump(PrintWriter printWriter) {
        printWriter.println(TAG);
        printWriter.print("  mDisplayLayout.rotation()=");
        printWriter.println(this.mDisplayLayout.rotation());
        printWriter.print("  mDisplayAreaTokenMap=");
        printWriter.println(this.mDisplayAreaTokenMap);
        printWriter.print("  mDefaultDisplayBounds=");
        printWriter.println(this.mDefaultDisplayBounds);
        printWriter.print("  mIsReady=");
        printWriter.println(this.mIsReady);
        printWriter.print("  mLastVisualDisplayBounds=");
        printWriter.println(this.mLastVisualDisplayBounds);
        printWriter.print("  mLastVisualOffset=");
        printWriter.println(this.mLastVisualOffset);
        OneHandedAnimationController oneHandedAnimationController = this.mAnimationController;
        if (oneHandedAnimationController != null) {
            oneHandedAnimationController.dump(printWriter);
        }
    }

    public void endCUJTracing(int i) {
        this.mJankMonitor.end(i);
    }

    public void finishOffset(int i, int i2) {
        if (i2 == 2) {
            resetWindowsOffset();
        }
        float f = i2 == 1 ? i : 0.0f;
        this.mLastVisualOffset = f;
        this.mLastVisualDisplayBounds.offsetTo(0, Math.round(f));
        for (int size = this.mTransitionCallbacks.size() - 1; size >= 0; size--) {
            OneHandedTransitionCallback oneHandedTransitionCallback = this.mTransitionCallbacks.get(size);
            if (i2 == 1) {
                oneHandedTransitionCallback.onStartFinished(getLastVisualDisplayBounds());
            } else {
                oneHandedTransitionCallback.onStopFinished(getLastVisualDisplayBounds());
            }
        }
    }

    public ArrayMap<WindowContainerToken, SurfaceControl> getDisplayAreaTokenMap() {
        return this.mDisplayAreaTokenMap;
    }

    public DisplayLayout getDisplayLayout() {
        return this.mDisplayLayout;
    }

    public Rect getLastDisplayBounds() {
        return this.mLastVisualDisplayBounds;
    }

    public boolean isReady() {
        return this.mIsReady;
    }

    public void onConfigurationChanged() {
        this.mAnimationController.onConfigurationChanged();
    }

    public void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo, SurfaceControl surfaceControl) {
        Slog.d(TAG, "onDisplayAreaAppeared");
        surfaceControl.setUnreleasedWarningCallSite("OneHandedSiaplyAreaOrganizer.onDisplayAreaAppeared");
        this.mDisplayAreaTokenMap.put(displayAreaInfo.token, surfaceControl);
    }

    public void onDisplayAreaVanished(DisplayAreaInfo displayAreaInfo) {
        Slog.d(TAG, "onDisplayAreaVanished");
        SurfaceControl surfaceControl = this.mDisplayAreaTokenMap.get(displayAreaInfo.token);
        if (surfaceControl != null) {
            surfaceControl.release();
        }
        this.mDisplayAreaTokenMap.remove(displayAreaInfo.token);
    }

    public void onRotateDisplay(Context context, int i, WindowContainerTransaction windowContainerTransaction) {
        KeyguardService$$ExternalSyntheticOutline0.m(i, "onRotateDisplay: called!!! toRotation = ", TAG);
        if (this.mDisplayLayout.rotation() == i || i < 0 || !this.mOneHandedSettingsUtil.getSettingsOneHandedModeEnabled(context.getContentResolver(), this.mUserId)) {
            return;
        }
        this.mDisplayLayout.rotateTo(context.getResources(), i);
        updateDisplayBounds();
        if (this.mOneHandedSettingsUtil.getSettingsSwipeToNotificationEnabled(context.getContentResolver(), this.mUserId)) {
            return;
        }
        finishOffset(0, 2);
    }

    public List<DisplayAreaAppearedInfo> registerOrganizer(int i) {
        List<DisplayAreaAppearedInfo> listRegisterOrganizer = super.registerOrganizer(i);
        for (int i2 = 0; i2 < listRegisterOrganizer.size(); i2++) {
            DisplayAreaAppearedInfo displayAreaAppearedInfo = listRegisterOrganizer.get(i2);
            onDisplayAreaAppeared(displayAreaAppearedInfo.getDisplayAreaInfo(), displayAreaAppearedInfo.getLeash());
        }
        this.mIsReady = true;
        updateDisplayBounds();
        return listRegisterOrganizer;
    }

    public void registerTransitionCallback(OneHandedTransitionCallback oneHandedTransitionCallback) {
        this.mTransitionCallbacks.add(oneHandedTransitionCallback);
    }

    public void resetOffsetForResolutionChange(DisplayLayout displayLayout) {
        setDisplayLayout(displayLayout);
        OneHandedTutorialHandler oneHandedTutorialHandler = this.mTutorialHandler;
        if (oneHandedTutorialHandler != null) {
            oneHandedTutorialHandler.onDisplayChanged(displayLayout);
            this.mTutorialHandler.removeBackgroundSurface();
        }
        finishOffset(0, 2);
    }

    public void resetWindowsOffset() {
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
        ArrayMap<WindowContainerToken, SurfaceControl> arrayMap = this.mDisplayAreaTokenMap;
        OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1 oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1 = new OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1(1);
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1.f$0 = this;
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1.f$1 = transaction;
        VarHandle.storeStoreFence();
        arrayMap.forEach(oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda1);
        transaction.apply();
        this.mLastVisualOffset = 0.0f;
        this.mLastVisualDisplayBounds.offsetTo(0, 0);
    }

    public void scheduleOffset(int i, int i2) {
        float f = this.mLastVisualOffset;
        int i3 = i2 > 0 ? 1 : 2;
        Slog.d(TAG, "scheduleOffset mDisplayAreaTokenMap.size = " + this.mDisplayAreaTokenMap.size());
        if (i3 == 1) {
            beginCUJTracing(42, "enterOneHanded");
        } else {
            beginCUJTracing(43, "stopOneHanded");
            Slog.d(TAG, "remove layers when exit");
            this.mTutorialHandler.removeBackgroundSurface();
        }
        if (!this.mDisplayAreaTokenMap.isEmpty()) {
            OneHandedAnimationUtil.handleUAHEventAcquire();
            OneHandedAnimationUtil.setFrameRateStart(this.mDisplayAreaTokenMap, this.mSurfaceControlTransactionFactory.getTransaction());
        }
        ArrayMap<WindowContainerToken, SurfaceControl> arrayMap = this.mDisplayAreaTokenMap;
        OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0 oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0 = new OneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0();
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$0 = this;
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$1 = f;
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$2 = i2;
        oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$3 = i3;
        VarHandle.storeStoreFence();
        arrayMap.forEach(oneHandedDisplayAreaOrganizer$$ExternalSyntheticLambda0);
        this.mLastVisualOffset = i2;
    }

    public void setDisplayLayout(DisplayLayout displayLayout) {
        this.mDisplayLayout.set(displayLayout);
        updateDisplayBounds();
    }

    public void setUserId(int i) {
        this.mUserId = i;
    }

    public void unregisterOrganizer() {
        super.unregisterOrganizer();
        this.mIsReady = false;
        resetWindowsOffset();
        if (this.mTransitionCallbacks.isEmpty()) {
            return;
        }
        for (int size = this.mTransitionCallbacks.size() - 1; size >= 0; size--) {
            this.mTransitionCallbacks.get(size).onStopFinished(getLastVisualDisplayBounds());
        }
    }

    public void updateDisplayBounds() {
        this.mDefaultDisplayBounds.set(0, 0, this.mDisplayLayout.width(), this.mDisplayLayout.height());
        this.mLastVisualDisplayBounds.set(this.mDefaultDisplayBounds);
    }
}
