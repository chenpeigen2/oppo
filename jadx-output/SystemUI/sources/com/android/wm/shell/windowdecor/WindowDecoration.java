package com.android.wm.shell.windowdecor;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.gui.BorderSettings;
import android.gui.BoxShadowSettings;
import android.os.Binder;
import android.os.Handler;
import android.os.Trace;
import android.view.Display;
import android.view.InsetsState;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.DesktopModeFlags;
import android.window.InputTransferToken;
import android.window.SurfaceSyncGroup;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.BoxShadowHelper;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.TaskFocusStateConsumer;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewHostViewContainer;
import com.android.wm.shell.windowdecor.caption.OccludingElement;
import com.android.wm.shell.windowdecor.common.CaptionRegionHelper;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.extension.InsetsStateKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Deprecated
/* loaded from: classes7.dex */
public abstract class WindowDecoration<T extends View & TaskFocusStateConsumer> implements AutoCloseable {
    static final int CAPTION_LAYER_Z_ORDER = -1;
    static final int INPUT_SINK_Z_ORDER = -2;
    static final int INVALID_CORNER_RADIUS = -1;
    static final int INVALID_SHADOW_RADIUS = -1;

    @ShellBackgroundThread
    protected final ShellExecutor mBgExecutor;
    final Context mContext;

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public Context mDecorWindowContext;
    SurfaceControl mDecorationContainerSurface;

    @NonNull
    final DesktopModeEventLogger mDesktopModeEventLogger;
    Display mDisplay;

    @NonNull
    final DisplayController mDisplayController;
    final Region mExclusionRegion;

    @NonNull
    @ShellMainThread
    private final Handler mHandler;
    boolean mHasGlobalFocus;
    boolean mIsCaptionVisible;
    boolean mIsKeyguardVisibleAndOccluded;
    boolean mIsStatusBarVisible;
    int mLayoutResId;
    private final DisplayController.OnDisplaysChangedListener mOnDisplaysChangedListener;
    private final Binder mOwner;
    final Supplier<SurfaceControl.Builder> mSurfaceControlBuilderSupplier;
    final Supplier<SurfaceControl> mSurfaceControlSupplier;
    final Supplier<SurfaceControl.Transaction> mSurfaceControlTransactionSupplier;
    final SurfaceControlViewHostFactory mSurfaceControlViewHostFactory;
    TaskDragResizer mTaskDragResizer;

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public ActivityManager.RunningTaskInfo mTaskInfo;

    @NonNull
    final ShellTaskOrganizer mTaskOrganizer;

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    private SurfaceControl mTaskSurface;
    private final float[] mTmpColor;

    @NonNull
    private final Transitions mTransitions;

    @NonNull
    final Context mUserContext;
    private WindowDecorViewHost mViewHost;
    final Supplier<WindowContainerTransaction> mWindowContainerTransactionSupplier;
    protected Configuration mWindowDecorConfig;

    @NonNull
    private final WindowDecorViewHostSupplier<WindowDecorViewHost> mWindowDecorViewHostSupplier;
    private WindowDecorationInsets mWindowDecorationInsets;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class RelayoutParams {
        boolean mApplyStartTransactionOnDraw;
        boolean mAsyncViewHost;
        BiFunction<Context, Display, Integer> mCaptionHeightCalculator;
        int mCaptionTopPadding;
        int mCaptionWidthId;
        boolean mHasGlobalFocus;
        boolean mInSyncWithTransition;
        int mInputFeatures;
        int mInsetSourceFlags;
        boolean mIsCaptionVisible;
        int mLayoutResId;
        boolean mLimitTouchRegionToSystemAreas;
        Supplier<List<OccludingElement>> mOccludingElementsCalculator;
        ActivityManager.RunningTaskInfo mRunningTaskInfo;
        boolean mSetTaskVisibilityPositionAndCrop;
        boolean mShouldSetAppBounds;
        boolean mShouldSetBackground;
        Configuration mWindowDecorConfig;
        boolean mIsInsetSource = true;
        final Region mDisplayExclusionRegion = Region.obtain();

        @Deprecated
        int mShadowRadius = -1;

        @Deprecated
        int mCornerRadius = -1;
        int mShadowRadiusId = 0;
        int mCornerRadiusId = 0;
        int mBorderSettingsId = 0;
        int[] mBoxShadowSettingsIds = null;

        public RelayoutParams() {
            int i = 0;
            this.mCaptionHeightCalculator = new WindowDecoration$RelayoutParams$$ExternalSyntheticLambda0(i);
            this.mOccludingElementsCalculator = new WindowDecoration$RelayoutParams$$ExternalSyntheticLambda1(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Integer lambda$new$0(Context context, Display display) {
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ List lambda$new$1() {
            return new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Integer lambda$reset$2(Context context, Display display) {
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ List lambda$reset$3() {
            return new ArrayList();
        }

        public boolean hasInputFeatureSpy() {
            return (this.mInputFeatures & 4) != 0;
        }

        public void reset() {
            this.mLayoutResId = 0;
            int i = 1;
            this.mCaptionHeightCalculator = new WindowDecoration$RelayoutParams$$ExternalSyntheticLambda0(i);
            this.mOccludingElementsCalculator = new WindowDecoration$RelayoutParams$$ExternalSyntheticLambda1(i);
            this.mCaptionWidthId = 0;
            this.mLimitTouchRegionToSystemAreas = false;
            this.mInputFeatures = 0;
            this.mIsInsetSource = true;
            this.mInsetSourceFlags = 0;
            this.mDisplayExclusionRegion.setEmpty();
            this.mBorderSettingsId = 0;
            this.mBoxShadowSettingsIds = null;
            this.mShadowRadiusId = 0;
            this.mCornerRadiusId = 0;
            this.mCaptionTopPadding = 0;
            this.mIsCaptionVisible = false;
            this.mApplyStartTransactionOnDraw = false;
            this.mSetTaskVisibilityPositionAndCrop = false;
            this.mWindowDecorConfig = null;
            this.mAsyncViewHost = false;
            this.mHasGlobalFocus = false;
            this.mShouldSetAppBounds = false;
            this.mShouldSetBackground = false;
            this.mInSyncWithTransition = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class RelayoutResult<T extends View & TaskFocusStateConsumer> {
        BorderSettings mBorderSettings;
        BoxShadowSettings mBoxShadowSettings;
        int mCaptionHeight;
        int mCaptionTopPadding;
        int mCaptionWidth;
        int mCaptionX;
        int mCaptionY;
        int mCornerRadius;
        final Region mCustomizableCaptionRegion = Region.obtain();
        int mHeight;
        T mRootView;
        int mShadowRadius;
        int mWidth;

        public void reset() {
            this.mWidth = 0;
            this.mHeight = 0;
            this.mCaptionHeight = 0;
            this.mCaptionWidth = 0;
            this.mCaptionX = 0;
            this.mCaptionY = 0;
            this.mCaptionTopPadding = 0;
            this.mCustomizableCaptionRegion.setEmpty();
            this.mRootView = null;
            this.mBorderSettings = null;
            this.mBoxShadowSettings = null;
            this.mCornerRadius = -1;
            this.mShadowRadius = -1;
        }
    }

    public WindowDecoration(Context context, @NonNull @ShellMainThread Handler handler, @NonNull Transitions transitions, @NonNull Context context2, @NonNull DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ActivityManager.RunningTaskInfo runningTaskInfo, @NonNull SurfaceControl surfaceControl, Supplier<SurfaceControl.Builder> supplier, Supplier<SurfaceControl.Transaction> supplier2, Supplier<WindowContainerTransaction> supplier3, Supplier<SurfaceControl> supplier4, SurfaceControlViewHostFactory surfaceControlViewHostFactory, @NonNull WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, @NonNull DesktopModeEventLogger desktopModeEventLogger, @ShellBackgroundThread ShellExecutor shellExecutor) {
        this.mOnDisplaysChangedListener = new DisplayController.OnDisplaysChangedListener() { // from class: com.android.wm.shell.windowdecor.WindowDecoration.1
            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayAdded(int i) {
                WindowDecoration windowDecoration = WindowDecoration.this;
                if (windowDecoration.mTaskInfo.displayId != i) {
                    return;
                }
                windowDecoration.mDisplayController.removeDisplayWindowListener(this);
                WindowDecoration windowDecoration2 = WindowDecoration.this;
                windowDecoration2.relayout(windowDecoration2.mTaskInfo, windowDecoration2.mHasGlobalFocus, windowDecoration2.mExclusionRegion);
            }
        };
        this.mExclusionRegion = Region.obtain();
        this.mOwner = new Binder();
        this.mTmpColor = new float[3];
        this.mContext = context;
        this.mHandler = handler;
        this.mTransitions = transitions;
        this.mUserContext = context2;
        this.mDisplayController = displayController;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mTaskInfo = runningTaskInfo;
        this.mTaskSurface = cloneSurfaceControl(surfaceControl, supplier4);
        this.mDesktopModeEventLogger = desktopModeEventLogger;
        this.mSurfaceControlSupplier = supplier4;
        this.mSurfaceControlBuilderSupplier = supplier;
        this.mSurfaceControlTransactionSupplier = supplier2;
        this.mWindowContainerTransactionSupplier = supplier3;
        this.mSurfaceControlViewHostFactory = surfaceControlViewHostFactory;
        this.mWindowDecorViewHostSupplier = windowDecorViewHostSupplier;
        this.mDisplay = displayController.getDisplay(this.mTaskInfo.displayId);
        InsetsState insetsState = displayController.getInsetsState(this.mTaskInfo.displayId);
        this.mIsStatusBarVisible = insetsState != null && InsetsStateKt.isVisible(insetsState, WindowInsets.Type.statusBars());
        this.mBgExecutor = shellExecutor;
    }

    private static SurfaceControl cloneSurfaceControl(SurfaceControl surfaceControl, Supplier<SurfaceControl> supplier) {
        SurfaceControl surfaceControl2 = supplier.get();
        surfaceControl2.copyFrom(surfaceControl, "WindowDecoration");
        return surfaceControl2;
    }

    private void createViewHostIfNeeded(@NonNull Context context, @NonNull Display display) {
        if (this.mViewHost == null) {
            this.mViewHost = this.mWindowDecorViewHostSupplier.acquire(context, display);
        }
    }

    private void inflateIfNeeded(RelayoutParams relayoutParams, WindowContainerTransaction windowContainerTransaction, T t, int i, RelayoutResult<T> relayoutResult) {
        Display display;
        if (t == null && relayoutParams.mLayoutResId == 0) {
            Path$$ExternalSyntheticBUOutline0.m("layoutResId and rootView can't both be invalid.");
            return;
        }
        relayoutResult.mRootView = t;
        Configuration configuration = this.mWindowDecorConfig;
        if (configuration == null) {
            configuration = this.mTaskInfo.getConfiguration();
        }
        Configuration configuration2 = relayoutParams.mWindowDecorConfig;
        if (configuration2 == null) {
            configuration2 = this.mTaskInfo.getConfiguration();
        }
        boolean z = configuration.fontScale != this.mTaskInfo.configuration.fontScale;
        boolean zEquals = configuration.getLocales().equals(this.mTaskInfo.configuration.getLocales());
        boolean z2 = configuration.densityDpi != configuration2.densityDpi;
        int i2 = configuration.uiMode & 48;
        int i3 = configuration2.uiMode & 48;
        int iDiff = configuration2.diff(configuration);
        boolean z3 = ((Integer.MIN_VALUE & iDiff) == 0 && (iDiff & 512) == 0) ? false : true;
        this.mWindowDecorConfig = configuration2;
        if (z2 || (display = this.mDisplay) == null || display.getDisplayId() != this.mTaskInfo.displayId || i != this.mLayoutResId || i2 != i3 || this.mDecorWindowContext == null || z || !zEquals || z3) {
            releaseViews(windowContainerTransaction);
            if (!obtainDisplayOrRegisterListener()) {
                relayoutResult.mRootView = null;
                return;
            }
            Context contextCreateConfigurationContext = this.mContext.createConfigurationContext(this.mWindowDecorConfig);
            this.mDecorWindowContext = contextCreateConfigurationContext;
            contextCreateConfigurationContext.setTheme(this.mContext.getThemeResId());
            int i4 = relayoutParams.mLayoutResId;
            if (i4 != 0) {
                relayoutResult.mRootView = (T) inflateLayout(this.mDecorWindowContext, i4);
            }
        }
        if (relayoutResult.mRootView == null) {
            relayoutResult.mRootView = (T) inflateLayout(this.mDecorWindowContext, relayoutParams.mLayoutResId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$close$3(WindowContainerTransaction windowContainerTransaction) {
        this.mTransitions.startTransition(6, windowContainerTransaction, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$obtainDisplayOrRegisterListener$1() {
        this.mDisplayController.addDisplayWindowListener(this.mOnDisplaysChangedListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseViews$2() {
        this.mTaskOrganizer.clearExcludeLayersFromTaskSnapshot(this.mTaskInfo.token);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateCaptionContainerSurface$0(SurfaceControl[] surfaceControlArr) {
        synchronized (this.mTaskOrganizer) {
            try {
                if (surfaceControlArr[0].isValid()) {
                    this.mTaskOrganizer.setExcludeLayersFromTaskSnapshot(this.mTaskInfo.token, surfaceControlArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static int loadDimensionPixelSize(Resources resources, int i) {
        if (i == 0) {
            return 0;
        }
        return resources.getDimensionPixelSize(i);
    }

    private boolean obtainDisplayOrRegisterListener() {
        Display display = this.mDisplayController.getDisplay(this.mTaskInfo.displayId);
        this.mDisplay = display;
        int i = 1;
        if (display != null) {
            return true;
        }
        Handler handler = this.mHandler;
        WindowDecoration$$ExternalSyntheticLambda0 windowDecoration$$ExternalSyntheticLambda0 = new WindowDecoration$$ExternalSyntheticLambda0(i);
        windowDecoration$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(windowDecoration$$ExternalSyntheticLambda0);
        return false;
    }

    private void setCaptionVisibility(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.findViewById(getCaptionViewId()).setVisibility(z ? 0 : 8);
    }

    private void updateCaptionContainerSurface(@NonNull SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, RelayoutResult<T> relayoutResult) {
        if ((this instanceof FullscreenTaskWindowDecoration) && ((FullscreenTaskWindowDecoration) this).isPanoramaWorkBranchEnabled()) {
            transaction.reparent(surfaceControl, this.mDecorationContainerSurface).setWindowCrop(surfaceControl, relayoutResult.mWidth, relayoutResult.mHeight).setPosition(surfaceControl, 0.0f, 0.0f).setLayer(surfaceControl, -1).show(surfaceControl);
        } else {
            transaction.reparent(surfaceControl, this.mDecorationContainerSurface).setWindowCrop(surfaceControl, relayoutResult.mCaptionWidth, relayoutResult.mCaptionHeight).setPosition(surfaceControl, relayoutResult.mCaptionX, 0.0f).setLayer(surfaceControl, -1).show(surfaceControl);
        }
        SurfaceControl[] surfaceControlArr = {surfaceControl};
        ShellExecutor shellExecutor = this.mBgExecutor;
        WindowDecoration$$ExternalSyntheticLambda2 windowDecoration$$ExternalSyntheticLambda2 = new WindowDecoration$$ExternalSyntheticLambda2(0);
        windowDecoration$$ExternalSyntheticLambda2.f$0 = this;
        windowDecoration$$ExternalSyntheticLambda2.f$1 = surfaceControlArr;
        VarHandle.storeStoreFence();
        shellExecutor.execute(windowDecoration$$ExternalSyntheticLambda2);
    }

    private void updateCaptionInsets(RelayoutParams relayoutParams, WindowContainerTransaction windowContainerTransaction, RelayoutResult<T> relayoutResult, Rect rect, Rect rect2, Context context) {
        if (!this.mIsCaptionVisible || !relayoutParams.mIsInsetSource) {
            WindowDecorationInsets windowDecorationInsets = this.mWindowDecorationInsets;
            if (windowDecorationInsets != null) {
                windowDecorationInsets.remove(windowContainerTransaction);
                this.mWindowDecorationInsets = null;
                return;
            }
            return;
        }
        Rect rect3 = new Rect(rect);
        rect3.bottom = rect3.top + relayoutResult.mCaptionHeight;
        WindowDecorationInsets windowDecorationInsets2 = new WindowDecorationInsets(this.mTaskInfo.token, this.mOwner, rect3, rect, CaptionRegionHelper.calculateBoundingRectsInsets(context, rect2, relayoutParams.mOccludingElementsCalculator.get()), Collections.EMPTY_LIST, relayoutParams.mInsetSourceFlags, relayoutParams.mIsInsetSource, relayoutParams.mShouldSetAppBounds);
        if (windowDecorationInsets2.equals(this.mWindowDecorationInsets)) {
            return;
        }
        this.mWindowDecorationInsets = windowDecorationInsets2;
        windowDecorationInsets2.update(windowContainerTransaction);
    }

    private void updateCaptionVisibility(View view, @NonNull RelayoutParams relayoutParams) {
        this.mIsCaptionVisible = relayoutParams.mIsCaptionVisible;
        if (!DesktopModeFlags.ENABLE_DESKTOP_APP_HANDLE_ANIMATION.isTrue() || (this instanceof FullscreenTaskWindowDecoration)) {
            setCaptionVisibility(view, this.mIsCaptionVisible);
        }
    }

    private void updateDecorationContainerSurface(SurfaceControl.Transaction transaction, RelayoutResult<T> relayoutResult) {
        if (this.mDecorationContainerSurface == null) {
            SurfaceControl surfaceControlBuild = this.mSurfaceControlBuilderSupplier.get().setName("Decor container of Task=" + this.mTaskInfo.taskId).setContainerLayer().setParent(this.mTaskSurface).setCallsite("WindowDecoration.updateDecorationContainerSurface").build();
            this.mDecorationContainerSurface = surfaceControlBuild;
            if (this instanceof FullscreenTaskWindowDecoration) {
                ((FullscreenTaskWindowDecoration) this).markNeedSetExcludingLayer(surfaceControlBuild, transaction);
            }
            transaction.setTrustedOverlay(this.mDecorationContainerSurface, true).setLayer(this.mDecorationContainerSurface, 40000);
        }
        transaction.setWindowCrop(this.mDecorationContainerSurface, relayoutResult.mWidth, relayoutResult.mHeight).show(this.mDecorationContainerSurface);
    }

    private void updateTaskSurface(RelayoutParams relayoutParams, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, RelayoutResult<T> relayoutResult) {
        if (this instanceof FullscreenTaskWindowDecoration) {
            return;
        }
        if (relayoutParams.mSetTaskVisibilityPositionAndCrop) {
            Point point = this.mTaskInfo.positionInParent;
            transaction.setWindowCrop(this.mTaskSurface, relayoutResult.mWidth, relayoutResult.mHeight);
            transaction2.setWindowCrop(this.mTaskSurface, relayoutResult.mWidth, relayoutResult.mHeight).setPosition(this.mTaskSurface, point.x, point.y);
        }
        if (relayoutParams.mSetTaskVisibilityPositionAndCrop) {
            transaction.show(this.mTaskSurface);
        }
        if (relayoutParams.mShouldSetBackground) {
            this.mTmpColor[0] = Color.red(-16777216) / 255.0f;
            this.mTmpColor[1] = Color.green(-16777216) / 255.0f;
            this.mTmpColor[2] = Color.blue(-16777216) / 255.0f;
            transaction.setColor(this.mTaskSurface, this.mTmpColor);
        } else {
            transaction.unsetColor(this.mTaskSurface);
        }
        updateTaskSurfaceOutline(relayoutParams, transaction, transaction2, relayoutResult);
    }

    private void updateTaskSurfaceOutline(RelayoutParams relayoutParams, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, RelayoutResult<T> relayoutResult) {
        if (relayoutParams.mInSyncWithTransition) {
            BorderSettings borderSettings = relayoutResult.mBorderSettings;
            if (borderSettings != null && borderSettings.strokeWidth > 0.0f) {
                transaction.setBorderSettings(this.mTaskSurface, borderSettings);
                transaction2.setBorderSettings(this.mTaskSurface, relayoutResult.mBorderSettings);
            }
            BoxShadowSettings boxShadowSettings = relayoutResult.mBoxShadowSettings;
            if (boxShadowSettings != null && boxShadowSettings.boxShadows.length > 0) {
                transaction.setBoxShadowSettings(this.mTaskSurface, boxShadowSettings);
                transaction2.setBoxShadowSettings(this.mTaskSurface, relayoutResult.mBoxShadowSettings);
            }
            int i = relayoutResult.mShadowRadius;
            if (i != -1) {
                transaction.setShadowRadius(this.mTaskSurface, i);
                transaction2.setShadowRadius(this.mTaskSurface, relayoutResult.mShadowRadius);
            }
            int i2 = relayoutResult.mCornerRadius;
            if (i2 != -1) {
                transaction.setCornerRadius(this.mTaskSurface, i2);
                transaction2.setCornerRadius(this.mTaskSurface, relayoutResult.mCornerRadius);
            }
        }
    }

    private void updateViewHierarchy(@NonNull RelayoutParams relayoutParams, @NonNull RelayoutResult<T> relayoutResult, @NonNull SurfaceControl.Transaction transaction, @Nullable Region region) {
        Trace.beginSection("WindowDecoration#updateViewHierarchy");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(relayoutResult.mCaptionWidth, relayoutResult.mCaptionHeight, 1006, 8, -2);
        if ((this instanceof FullscreenTaskWindowDecoration) && ((FullscreenTaskWindowDecoration) this).isPanoramaWorkBranchEnabled()) {
            layoutParams.height = relayoutResult.mHeight;
            layoutParams.width = relayoutResult.mWidth;
        }
        layoutParams.setTitle("Caption of Task=" + this.mTaskInfo.taskId);
        layoutParams.setTrustedOverlay();
        layoutParams.inputFeatures = relayoutParams.mInputFeatures;
        if (!relayoutParams.mAsyncViewHost) {
            WindowDecorViewHost windowDecorViewHost = this.mViewHost;
            T t = relayoutResult.mRootView;
            Configuration configuration = this.mTaskInfo.configuration;
            if (!relayoutParams.mApplyStartTransactionOnDraw) {
                transaction = null;
            }
            windowDecorViewHost.updateView(t, layoutParams, configuration, region, transaction);
        } else {
            if (relayoutParams.mApplyStartTransactionOnDraw) {
                Path$$ExternalSyntheticBUOutline0.m("Cannot use sync draw tx with async relayout");
                return;
            }
            this.mViewHost.updateViewAsync(relayoutResult.mRootView, layoutParams, this.mTaskInfo.configuration, region);
        }
        Trace.endSection();
    }

    public void addCaptionInset(WindowContainerTransaction windowContainerTransaction) {
        int captionHeight = getCaptionHeight(this.mTaskInfo.getWindowingMode());
        if (captionHeight == 0 || !this.mIsCaptionVisible) {
            return;
        }
        Rect rect = new Rect(0, 0, 0, captionHeight);
        WindowContainerToken windowContainerToken = this.mTaskInfo.token;
        Binder binder = this.mOwner;
        List list = Collections.EMPTY_LIST;
        WindowDecorationInsets windowDecorationInsets = new WindowDecorationInsets(windowContainerToken, binder, rect, null, list, list, 0, true, false);
        if (windowDecorationInsets.equals(this.mWindowDecorationInsets)) {
            return;
        }
        this.mWindowDecorationInsets = windowDecorationInsets;
        windowDecorationInsets.update(windowContainerTransaction);
    }

    public AdditionalViewHostViewContainer addWindow(@NonNull View view, @NonNull String str, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceSyncGroup surfaceSyncGroup, int i, int i2, int i3, int i4) {
        SurfaceControl.Builder builder = this.mSurfaceControlBuilderSupplier.get();
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, " of Task=");
        sbM16m.append(this.mTaskInfo.taskId);
        SurfaceControl surfaceControlBuild = builder.setName(sbM16m.toString()).setContainerLayer().setParent(this.mDecorationContainerSurface).setCallsite("WindowDecoration.addWindow").build();
        transaction.setPosition(surfaceControlBuild, i, i2).setWindowCrop(surfaceControlBuild, i3, i4).show(surfaceControlBuild);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i3, i4, 2, 262152, -2);
        layoutParams.setTitle("Additional window of Task=" + this.mTaskInfo.taskId);
        layoutParams.setTrustedOverlay();
        SurfaceControlViewHost surfaceControlViewHostCreate = this.mSurfaceControlViewHostFactory.create(this.mDecorWindowContext, this.mDisplay, new WindowlessWindowManager(this.mTaskInfo.configuration, surfaceControlBuild, (InputTransferToken) null));
        SurfaceControlViewHost.SurfacePackage surfacePackage = surfaceControlViewHostCreate.getSurfacePackage();
        WindowDecoration$$ExternalSyntheticLambda1 windowDecoration$$ExternalSyntheticLambda1 = new WindowDecoration$$ExternalSyntheticLambda1();
        windowDecoration$$ExternalSyntheticLambda1.f$0 = surfaceControlViewHostCreate;
        windowDecoration$$ExternalSyntheticLambda1.f$1 = view;
        windowDecoration$$ExternalSyntheticLambda1.f$2 = layoutParams;
        VarHandle.storeStoreFence();
        surfaceSyncGroup.add(surfacePackage, windowDecoration$$ExternalSyntheticLambda1);
        return new AdditionalViewHostViewContainer(surfaceControlBuild, surfaceControlViewHostCreate, this.mSurfaceControlTransactionSupplier);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Trace.beginSection("WindowDecoration#close");
        this.mDisplayController.removeDisplayWindowListener(this.mOnDisplaysChangedListener);
        TaskDragResizer taskDragResizer = this.mTaskDragResizer;
        if (taskDragResizer != null) {
            taskDragResizer.close();
        }
        WindowContainerTransaction windowContainerTransaction = this.mWindowContainerTransactionSupplier.get();
        releaseViews(windowContainerTransaction);
        if (windowContainerTransaction.isEmpty()) {
            this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
        } else {
            Handler handler = this.mHandler;
            WindowDecoration$$ExternalSyntheticLambda2 windowDecoration$$ExternalSyntheticLambda2 = new WindowDecoration$$ExternalSyntheticLambda2(1);
            windowDecoration$$ExternalSyntheticLambda2.f$0 = this;
            windowDecoration$$ExternalSyntheticLambda2.f$1 = windowContainerTransaction;
            VarHandle.storeStoreFence();
            handler.post(windowDecoration$$ExternalSyntheticLambda2);
        }
        this.mTaskSurface.release();
        Trace.endSection();
    }

    public int getCaptionHeight(int i) {
        return 0;
    }

    public int getCaptionViewId() {
        return 0;
    }

    public SurfaceControl getLeash() {
        return this.mTaskSurface;
    }

    @VisibleForTesting
    public T inflateLayout(Context context, int i) {
        return (T) LayoutInflater.from(context).inflate(i, (ViewGroup) null);
    }

    public void onExclusionRegionChanged(@NonNull Region region) {
        relayout(this.mTaskInfo, this.mHasGlobalFocus, region);
    }

    public void onInsetsStateChanged(@NonNull InsetsState insetsState) {
        boolean z = this.mIsStatusBarVisible;
        boolean zIsVisible = InsetsStateKt.isVisible(insetsState, WindowInsets.Type.statusBars());
        this.mIsStatusBarVisible = zIsVisible;
        if (z != zIsVisible) {
            relayout(this.mTaskInfo, this.mHasGlobalFocus, this.mExclusionRegion);
        }
    }

    public void onKeyguardStateChanged(boolean z, boolean z2) {
        boolean z3 = this.mIsKeyguardVisibleAndOccluded;
        boolean z4 = z && z2;
        this.mIsKeyguardVisibleAndOccluded = z4;
        if (z3 != z4) {
            relayout(this.mTaskInfo, this.mHasGlobalFocus, this.mExclusionRegion);
        }
    }

    public abstract void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, @NonNull Region region);

    public void relayout(RelayoutParams relayoutParams, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, WindowContainerTransaction windowContainerTransaction, T t, SurfaceControl surfaceControl, RelayoutResult<T> relayoutResult) {
        Trace.beginSection("WindowDecoration#relayout");
        relayoutResult.reset();
        ActivityManager.RunningTaskInfo runningTaskInfo = relayoutParams.mRunningTaskInfo;
        if (runningTaskInfo != null) {
            this.mTaskInfo = runningTaskInfo;
        }
        this.mHasGlobalFocus = relayoutParams.mHasGlobalFocus;
        this.mExclusionRegion.set(relayoutParams.mDisplayExclusionRegion);
        int i = this.mLayoutResId;
        this.mLayoutResId = relayoutParams.mLayoutResId;
        if (this.mDecorationContainerSurface != null && surfaceControl != null && !surfaceControl.isSameSurface(this.mTaskSurface)) {
            this.mTaskSurface.release();
            SurfaceControl surfaceControlCloneSurfaceControl = cloneSurfaceControl(surfaceControl, this.mSurfaceControlSupplier);
            this.mTaskSurface = surfaceControlCloneSurfaceControl;
            transaction.reparent(this.mDecorationContainerSurface, surfaceControlCloneSurfaceControl);
        }
        if (!this.mTaskInfo.isVisible) {
            releaseViews(windowContainerTransaction);
            if (relayoutParams.mSetTaskVisibilityPositionAndCrop || !(this instanceof FullscreenTaskWindowDecoration)) {
                transaction2.hide(this.mTaskSurface);
            }
            Trace.endSection();
            return;
        }
        Trace.beginSection("WindowDecoration#relayout-inflateIfNeeded");
        inflateIfNeeded(relayoutParams, windowContainerTransaction, t, i, relayoutResult);
        Trace.endSection();
        if (relayoutResult.mRootView == null) {
            Trace.endSection();
            return;
        }
        Trace.beginSection("WindowDecoration#relayout-updateCaptionVisibility");
        updateCaptionVisibility(relayoutResult.mRootView, relayoutParams);
        Trace.endSection();
        Rect bounds = this.mTaskInfo.getConfiguration().windowConfiguration.getBounds();
        relayoutResult.mWidth = bounds.width();
        relayoutResult.mHeight = bounds.height();
        relayoutResult.mRootView.setTaskFocusState(this.mHasGlobalFocus);
        Resources resources = this.mDecorWindowContext.getResources();
        relayoutResult.mCaptionHeight = relayoutParams.mCaptionHeightCalculator.apply(this.mDecorWindowContext, this.mDisplay).intValue() + relayoutParams.mCaptionTopPadding;
        int i2 = relayoutParams.mCaptionWidthId;
        int iLoadDimensionPixelSize = i2 != 0 ? loadDimensionPixelSize(resources, i2) : bounds.width();
        relayoutResult.mCaptionWidth = iLoadDimensionPixelSize;
        relayoutResult.mCaptionX = (relayoutResult.mWidth - iLoadDimensionPixelSize) / 2;
        relayoutResult.mCaptionY = 0;
        relayoutResult.mCaptionTopPadding = relayoutParams.mCaptionTopPadding;
        int i3 = relayoutResult.mCaptionX;
        int i4 = relayoutResult.mCaptionY;
        Rect rect = new Rect(i3, i4, relayoutResult.mCaptionWidth + i3, relayoutResult.mCaptionHeight + i4);
        relayoutResult.mCustomizableCaptionRegion.set(CaptionRegionHelper.calculateCustomizableRegion(this.mDecorWindowContext, this.mTaskInfo, relayoutParams.mOccludingElementsCalculator.get(), rect));
        int i5 = relayoutParams.mBorderSettingsId;
        if (i5 != 0) {
            relayoutResult.mBorderSettings = BoxShadowHelper.getBorderSettings(this.mDecorWindowContext, i5);
        }
        int[] iArr = relayoutParams.mBoxShadowSettingsIds;
        if (iArr != null) {
            relayoutResult.mBoxShadowSettings = BoxShadowHelper.getBoxShadowSettings(this.mDecorWindowContext, iArr);
        }
        int i6 = relayoutParams.mCornerRadiusId;
        relayoutResult.mCornerRadius = i6 == 0 ? -1 : loadDimensionPixelSize(resources, i6);
        int i7 = relayoutParams.mShadowRadiusId;
        relayoutResult.mShadowRadius = i7 != 0 ? loadDimensionPixelSize(resources, i7) : -1;
        Trace.beginSection("relayout-createViewHostIfNeeded");
        createViewHostIfNeeded(this.mDecorWindowContext, this.mDisplay);
        Trace.endSection();
        Trace.beginSection("WindowDecoration#relayout-updateSurfacesAndInsets");
        SurfaceControl surfaceControl2 = this.mViewHost.getSurfaceControl();
        updateDecorationContainerSurface(transaction, relayoutResult);
        updateCaptionContainerSurface(surfaceControl2, transaction, relayoutResult);
        updateCaptionInsets(relayoutParams, windowContainerTransaction, relayoutResult, bounds, rect, this.mDecorWindowContext);
        updateTaskSurface(relayoutParams, transaction, transaction2, relayoutResult);
        Trace.endSection();
        Trace.beginSection("WindowDecoration#relayout-updateViewHost");
        T t2 = relayoutResult.mRootView;
        t2.setPadding(t2.getPaddingLeft(), relayoutParams.mCaptionTopPadding, relayoutResult.mRootView.getPaddingRight(), relayoutResult.mRootView.getPaddingBottom());
        updateViewHierarchy(relayoutParams, relayoutResult, transaction, CaptionRegionHelper.calculateLimitedTouchableRegion(this.mDecorWindowContext, this.mTaskInfo, relayoutParams.mDisplayExclusionRegion, relayoutParams.mOccludingElementsCalculator.get(), rect));
        Trace.endSection();
        Trace.endSection();
    }

    public void releaseViews(WindowContainerTransaction windowContainerTransaction) {
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionSupplier.get();
        int i = 1;
        int i2 = 0;
        if (this.mViewHost != null) {
            synchronized (this.mTaskOrganizer) {
                this.mWindowDecorViewHostSupplier.release(this.mViewHost, transaction);
            }
            this.mViewHost = null;
            ShellExecutor shellExecutor = this.mBgExecutor;
            WindowDecoration$$ExternalSyntheticLambda0 windowDecoration$$ExternalSyntheticLambda0 = new WindowDecoration$$ExternalSyntheticLambda0(i2);
            windowDecoration$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(windowDecoration$$ExternalSyntheticLambda0);
            i2 = 1;
        }
        SurfaceControl surfaceControl = this.mDecorationContainerSurface;
        if (surfaceControl != null) {
            transaction.remove(surfaceControl);
            this.mDecorationContainerSurface = null;
        } else {
            i = i2;
        }
        if (i != 0) {
            transaction.apply();
        }
        WindowDecorationInsets windowDecorationInsets = this.mWindowDecorationInsets;
        if (windowDecorationInsets != null) {
            windowDecorationInsets.remove(windowContainerTransaction);
            this.mWindowDecorationInsets = null;
        }
    }

    public void removeCaptionInset(WindowContainerTransaction windowContainerTransaction) {
        WindowDecorationInsets windowDecorationInsets = this.mWindowDecorationInsets;
        if (windowDecorationInsets != null) {
            windowDecorationInsets.remove(windowContainerTransaction);
        }
    }

    public void setTaskDragResizer(TaskDragResizer taskDragResizer) {
        this.mTaskDragResizer = taskDragResizer;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SurfaceControlViewHostFactory {
        default SurfaceControlViewHost create(Context context, Display display, WindowlessWindowManager windowlessWindowManager) {
            return new SurfaceControlViewHost(context, display, windowlessWindowManager, "WindowDecoration");
        }

        default SurfaceControlViewHost create(Context context, Display display, WindowlessWindowManager windowlessWindowManager, String str) {
            return new SurfaceControlViewHost(context, display, windowlessWindowManager, str);
        }
    }

    public WindowDecoration(Context context, @NonNull @ShellMainThread Handler handler, @NonNull Transitions transitions, @NonNull Context context2, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, @NonNull WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, @ShellBackgroundThread ShellExecutor shellExecutor) {
        this(context, handler, transitions, context2, displayController, shellTaskOrganizer, runningTaskInfo, surfaceControl, new DesktopModeWindowDecoration$$ExternalSyntheticLambda3(0), new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0(), new DesktopModeWindowDecoration$$ExternalSyntheticLambda3(1), new DesktopModeWindowDecoration$$ExternalSyntheticLambda3(2), new SurfaceControlViewHostFactory() { // from class: com.android.wm.shell.windowdecor.WindowDecoration.2
        }, windowDecorViewHostSupplier, new DesktopModeEventLogger(), shellExecutor);
    }

    public AdditionalViewHostViewContainer addWindow(int i, String str, SurfaceControl.Transaction transaction, SurfaceSyncGroup surfaceSyncGroup, int i2, int i3, int i4, int i5) {
        return addWindow(LayoutInflater.from(this.mDecorWindowContext).inflate(i, (ViewGroup) null), str, transaction, surfaceSyncGroup, i2, i3, i4, i5);
    }
}
