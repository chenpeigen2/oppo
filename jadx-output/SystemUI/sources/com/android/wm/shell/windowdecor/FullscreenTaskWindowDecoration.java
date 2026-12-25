package com.android.wm.shell.windowdecor;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Region;
import android.os.Handler;
import android.os.IBinder;
import android.os.SystemProperties;
import android.util.Slog;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.View;
import android.window.WindowContainerTransaction;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu;
import com.android.wm.shell.shared.annotations.ShellAnimationThread;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.WindowDecoration;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.function.BiFunction;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class FullscreenTaskWindowDecoration extends WindowDecoration<WindowDecorLinearLayout> {
    public static final boolean DEBUG_PANIC = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final int KEY_SET_EXCLUDING_LAYER_FOR_SF = 110;
    private static final String TAG = "FullscreenWindowDecoration";

    @ShellAnimationThread
    private final ShellExecutor mAnimExecutor;

    @ShellBackgroundThread
    private final ShellExecutor mBgExecutor;
    private boolean mForceHidden;
    private boolean mForceIndicatorHidden;
    private FullscreenCaptionHandleViewHolder mHandleBarViewHolder;
    private FullscreenCaptionHandleMenu mHandleMenu;
    private int mHandleViewBottomPadding;
    private boolean mIsDecorOnTopFocusedDisplay;
    private boolean mIsFullscreenTaskRotationChange;
    private boolean mIsIndicatorTransitionRunning;
    private boolean mIsOpenTransitionCanBeCancel;
    private View.OnClickListener mOnCaptionButtonClickListener;
    private View.OnTouchListener mOnCaptionTouchListener;
    private final WindowDecoration.RelayoutParams mRelayoutParams;
    private final WindowDecoration.RelayoutResult<WindowDecorLinearLayout> mResult;

    @ShellMainThread
    private final Handler mShellMainHandler;
    private FullscreenTaskIndicatorManager mTaskIndicatorManager;
    private boolean mTransitionDragActive;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.FullscreenTaskWindowDecoration$1, reason: invalid class name */
    class AnonymousClass1 implements FullscreenCaptionHandleMenu.OnMenuDismissListener {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onHandleMenuDismiss$0(FullscreenCaptionHandleMenu fullscreenCaptionHandleMenu) {
            if (FullscreenTaskWindowDecoration.this.mHandleMenu == fullscreenCaptionHandleMenu) {
                FullscreenTaskWindowDecoration.this.closeHandleMenu();
            }
        }

        @Override // com.android.wm.shell.fullscreen.FullscreenCaptionHandleMenu.OnMenuDismissListener
        public void onHandleMenuDismiss(FullscreenCaptionHandleMenu fullscreenCaptionHandleMenu) {
            if (FullscreenTaskWindowDecoration.this.mHandleMenu == fullscreenCaptionHandleMenu) {
                Handler handler = FullscreenTaskWindowDecoration.this.mShellMainHandler;
                FullscreenTaskWindowDecoration$$ExternalSyntheticLambda0 fullscreenTaskWindowDecoration$$ExternalSyntheticLambda0 = new FullscreenTaskWindowDecoration$$ExternalSyntheticLambda0(1);
                fullscreenTaskWindowDecoration$$ExternalSyntheticLambda0.f$0 = this;
                fullscreenTaskWindowDecoration$$ExternalSyntheticLambda0.f$1 = fullscreenCaptionHandleMenu;
                VarHandle.storeStoreFence();
                handler.post(fullscreenTaskWindowDecoration$$ExternalSyntheticLambda0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class Factory {
        public FullscreenTaskWindowDecoration create(Context context, Transitions transitions, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Handler handler, @ShellBackgroundThread ShellExecutor shellExecutor, @ShellAnimationThread ShellExecutor shellExecutor2, @NonNull WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier) {
            return new FullscreenTaskWindowDecoration(context, transitions, displayController, shellTaskOrganizer, runningTaskInfo, surfaceControl, handler, shellExecutor, shellExecutor2, new DesktopModeWindowDecoration$$ExternalSyntheticLambda3(0), new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0(), new DesktopModeWindowDecoration$$ExternalSyntheticLambda3(1), new DesktopModeWindowDecoration$$ExternalSyntheticLambda3(2), new WindowDecoration.SurfaceControlViewHostFactory(this) { // from class: com.android.wm.shell.windowdecor.FullscreenTaskWindowDecoration.Factory.1
            }, windowDecorViewHostSupplier);
        }
    }

    public FullscreenTaskWindowDecoration(Context context, Transitions transitions, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Handler handler, @ShellBackgroundThread ShellExecutor shellExecutor, @ShellAnimationThread ShellExecutor shellExecutor2, Supplier<SurfaceControl.Builder> supplier, Supplier<SurfaceControl.Transaction> supplier2, Supplier<WindowContainerTransaction> supplier3, Supplier<SurfaceControl> supplier4, WindowDecoration.SurfaceControlViewHostFactory surfaceControlViewHostFactory, @NonNull WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier) {
        super(context, handler, transitions, context, displayController, shellTaskOrganizer, runningTaskInfo, surfaceControl, supplier, supplier2, supplier3, supplier4, surfaceControlViewHostFactory, windowDecorViewHostSupplier, new DesktopModeEventLogger(), shellExecutor);
        this.mRelayoutParams = new WindowDecoration.RelayoutParams();
        this.mResult = new WindowDecoration.RelayoutResult<>();
        this.mIsDecorOnTopFocusedDisplay = true;
        this.mShellMainHandler = handler;
        this.mBgExecutor = shellExecutor;
        this.mAnimExecutor = shellExecutor2;
    }

    private static BiFunction<Context, Display, Integer> getCaptionHeightCalculator() {
        return new FullscreenTaskWindowDecoration$$ExternalSyntheticLambda1();
    }

    private static int getCaptionHeightIdStatic() {
        return R.dimen.fullscreen_caption_handle_bar_height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getCaptionHeightCalculator$0(Context context, Display display) {
        return Integer.valueOf(SystemBarUtils.getStatusBarHeight(context.getResources(), display.getCutout()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$relayout$1(WindowContainerTransaction windowContainerTransaction) {
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    private void updateRelayoutParams(WindowDecoration.RelayoutParams relayoutParams, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
        int i = R.layout.fullscreen_caption_app_handle;
        relayoutParams.reset();
        relayoutParams.mRunningTaskInfo = runningTaskInfo;
        relayoutParams.mLayoutResId = i;
        relayoutParams.mCaptionHeightCalculator = getCaptionHeightCalculator();
        relayoutParams.mCaptionWidthId = R.dimen.fullscreen_caption_handle_bar_width;
        Configuration configuration = new Configuration();
        configuration.setTo(runningTaskInfo.configuration);
        relayoutParams.mWindowDecorConfig = configuration;
        relayoutParams.mInputFeatures |= 4;
        relayoutParams.mAsyncViewHost = true;
        relayoutParams.mIsCaptionVisible = z2 && !z;
        relayoutParams.mHasGlobalFocus = runningTaskInfo.isFocused && isDecorOnTopFocusedDisplay();
        if (DEBUG_PANIC) {
            Slog.d(TAG, "updateRelayoutParams taskInfo = " + runningTaskInfo + " mIsCaptionVisible = " + relayoutParams.mIsCaptionVisible + " mHasGlobalFocus = " + relayoutParams.mHasGlobalFocus + " trace = " + Arrays.toString(new Throwable().getStackTrace()));
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration, java.lang.AutoCloseable
    public void close() {
        closeHandleMenu();
        disposeStatusBarInputLayer();
        FullscreenTaskIndicatorManager fullscreenTaskIndicatorManager = this.mTaskIndicatorManager;
        if (fullscreenTaskIndicatorManager != null) {
            fullscreenTaskIndicatorManager.setDragEndAnimationInProgress(false);
        }
        super.close();
    }

    public void closeHandleMenu() {
        if (isHandleMenuActive()) {
            this.mHandleBarViewHolder.onHandleMenuClosed();
            this.mHandleMenu.close();
            this.mHandleMenu = null;
        }
    }

    public void createHandleMenu(FullscreenCaptionHandleMenu.MenuPolicy menuPolicy, FullscreenCaptionHandleMenu.MenuHandler menuHandler) {
        Context displayContext = FlexibleUtils.getDisplayContext(this.mTaskInfo.displayId, this.mContext);
        int i = this.mTaskInfo.taskId;
        WindowDecoration.RelayoutResult<WindowDecorLinearLayout> relayoutResult = this.mResult;
        FullscreenCaptionHandleMenu fullscreenCaptionHandleMenu = new FullscreenCaptionHandleMenu(displayContext, i, relayoutResult.mCaptionWidth, relayoutResult.mCaptionHeight, menuPolicy, menuHandler);
        this.mHandleMenu = fullscreenCaptionHandleMenu;
        fullscreenCaptionHandleMenu.setIsolatedOnDismissListener(new AnonymousClass1());
        this.mHandleBarViewHolder.onHandleMenuOpened();
        this.mHandleMenu.show(this.mResult.mCaptionX);
    }

    public void disposeStatusBarInputLayer() {
        FullscreenCaptionHandleViewHolder fullscreenCaptionHandleViewHolder = this.mHandleBarViewHolder;
        if (fullscreenCaptionHandleViewHolder != null) {
            fullscreenCaptionHandleViewHolder.disposeStatusBarInputLayer();
        }
    }

    public int getCaptionHeightId(int i) {
        return getCaptionHeightIdStatic();
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public int getCaptionViewId() {
        return R.id.caption_handle_container;
    }

    public IBinder getHandleInputToken() {
        FullscreenCaptionHandleViewHolder fullscreenCaptionHandleViewHolder = this.mHandleBarViewHolder;
        if (fullscreenCaptionHandleViewHolder != null) {
            return fullscreenCaptionHandleViewHolder.getInputToken();
        }
        return null;
    }

    public SurfaceControl getTaskSurfaceByTaskOrganizer() {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        if (runningTaskInfo != null) {
            return this.mTaskOrganizer.getTaskSurface(runningTaskInfo.taskId);
        }
        return null;
    }

    public boolean isCaptionVisible() {
        T t = this.mResult.mRootView;
        return this.mTaskInfo.isVisible && (t != 0 && ((WindowDecorLinearLayout) t).findViewById(getCaptionViewId()).getVisibility() == 0);
    }

    public boolean isDecorOnTopFocusedDisplay() {
        return this.mIsDecorOnTopFocusedDisplay;
    }

    public boolean isFocused() {
        return this.mTaskInfo.isFocused;
    }

    public boolean isFullscreenTaskRotationChange() {
        return this.mIsFullscreenTaskRotationChange;
    }

    public boolean isHandleMenuActive() {
        return this.mHandleMenu != null;
    }

    public boolean isIndicatorTransitionRunning() {
        return this.mIsIndicatorTransitionRunning;
    }

    public boolean isOpenTransitionCanBeCancel() {
        return this.mIsOpenTransitionCanBeCancel;
    }

    public boolean isPanoramaWorkBranchEnabled() {
        return FullscreenTaskIndicatorManager.isPanoramaWorkBranchEnable();
    }

    public boolean isTaskIndicatorDragging() {
        FullscreenTaskIndicatorManager fullscreenTaskIndicatorManager = this.mTaskIndicatorManager;
        if (fullscreenTaskIndicatorManager != null) {
            return fullscreenTaskIndicatorManager.isDragging();
        }
        return false;
    }

    public boolean isTransitionDragActive() {
        return this.mTransitionDragActive;
    }

    public void markNeedSetExcludingLayer(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        Slog.d(TAG, "markNeedSetExcludingLayer " + surfaceControl.getLayerId() + " for snapshot");
        transaction.setMetadata(surfaceControl, 110, 1);
    }

    public void notifyLauncherShown() {
        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mTaskInfo.taskId, TAG, new StringBuilder("notifyLauncherShown: "));
        FullscreenTaskIndicatorManager fullscreenTaskIndicatorManager = this.mTaskIndicatorManager;
        if (fullscreenTaskIndicatorManager != null) {
            fullscreenTaskIndicatorManager.notifyLauncherShown();
        }
    }

    public void notifyOpenTransitionCanBeCancel() {
        if (DEBUG_PANIC) {
            LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(this.mTaskInfo.taskId, TAG, new StringBuilder("notifyOpenTransitionCanBeCancel: "));
        }
        this.mIsOpenTransitionCanBeCancel = true;
        FullscreenCaptionHandleViewHolder fullscreenCaptionHandleViewHolder = this.mHandleBarViewHolder;
        if (fullscreenCaptionHandleViewHolder != null) {
            fullscreenCaptionHandleViewHolder.updateFullscreenTaskIndicatorVisibility((this.mIsKeyguardVisibleAndOccluded || this.mForceIndicatorHidden) ? false : true, false);
        }
    }

    public void onIndicatorTransitionFinished() {
        if (this.mHandleBarViewHolder != null) {
            this.mHandleBarViewHolder.updateFullscreenTaskIndicatorVisibility((this.mIsKeyguardVisibleAndOccluded || this.mForceIndicatorHidden) ? false : true, isIndicatorTransitionRunning());
        }
    }

    public void onRecentAnimationStart() {
        FullscreenCaptionHandleViewHolder fullscreenCaptionHandleViewHolder = this.mHandleBarViewHolder;
        if (fullscreenCaptionHandleViewHolder != null) {
            fullscreenCaptionHandleViewHolder.onRecentAnimationStart();
        }
    }

    public void onTaskClosing() {
        FullscreenTaskIndicatorManager fullscreenTaskIndicatorManager = this.mTaskIndicatorManager;
        if (fullscreenTaskIndicatorManager != null) {
            fullscreenTaskIndicatorManager.cancelDrag("onTaskClosing");
        }
    }

    public void onTaskDescriptionChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        FlexibleUtils.setTaskTopOpaqueSystemBarsAppearance(this.mTaskInfo, FlexibleUtils.getTaskTopOpaqueSystemBarsAppearance(runningTaskInfo));
        FullscreenCaptionHandleViewHolder fullscreenCaptionHandleViewHolder = this.mHandleBarViewHolder;
        if (fullscreenCaptionHandleViewHolder != null) {
            fullscreenCaptionHandleViewHolder.onTaskDescriptionChanged(runningTaskInfo);
        }
    }

    public void onTaskVanished() {
        FullscreenTaskIndicatorManager fullscreenTaskIndicatorManager = this.mTaskIndicatorManager;
        if (fullscreenTaskIndicatorManager != null) {
            fullscreenTaskIndicatorManager.cancelDrag("onTaskVanished");
        }
    }

    public void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, boolean z) {
        FullscreenTaskWindowDecoration fullscreenTaskWindowDecoration = this;
        fullscreenTaskWindowDecoration.updateRelayoutParams(fullscreenTaskWindowDecoration.mRelayoutParams, runningTaskInfo, fullscreenTaskWindowDecoration.mIsKeyguardVisibleAndOccluded, fullscreenTaskWindowDecoration.mIsStatusBarVisible);
        WindowDecorLinearLayout windowDecorLinearLayout = (WindowDecorLinearLayout) fullscreenTaskWindowDecoration.mResult.mRootView;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        fullscreenTaskWindowDecoration.relayout(fullscreenTaskWindowDecoration.mRelayoutParams, transaction, transaction2, windowContainerTransaction, windowDecorLinearLayout, fullscreenTaskWindowDecoration.getLeash(), fullscreenTaskWindowDecoration.mResult);
        fullscreenTaskWindowDecoration.removeCaptionInset(windowContainerTransaction);
        ShellExecutor shellExecutor = fullscreenTaskWindowDecoration.mBgExecutor;
        FullscreenTaskWindowDecoration$$ExternalSyntheticLambda0 fullscreenTaskWindowDecoration$$ExternalSyntheticLambda0 = new FullscreenTaskWindowDecoration$$ExternalSyntheticLambda0(0);
        fullscreenTaskWindowDecoration$$ExternalSyntheticLambda0.f$0 = fullscreenTaskWindowDecoration;
        fullscreenTaskWindowDecoration$$ExternalSyntheticLambda0.f$1 = windowContainerTransaction;
        VarHandle.storeStoreFence();
        shellExecutor.execute(fullscreenTaskWindowDecoration$$ExternalSyntheticLambda0);
        T t = fullscreenTaskWindowDecoration.mResult.mRootView;
        if (t == 0) {
            if (fullscreenTaskWindowDecoration.mTransitionDragActive) {
                return;
            }
            fullscreenTaskWindowDecoration.disposeStatusBarInputLayer();
            return;
        }
        if (fullscreenTaskWindowDecoration.mForceHidden) {
            ((WindowDecorLinearLayout) t).findViewById(fullscreenTaskWindowDecoration.getCaptionViewId()).setVisibility(8);
        }
        if (windowDecorLinearLayout != fullscreenTaskWindowDecoration.mResult.mRootView) {
            fullscreenTaskWindowDecoration.mTaskIndicatorManager = new FullscreenTaskIndicatorManager(fullscreenTaskWindowDecoration.mResult.mRootView, fullscreenTaskWindowDecoration.mContext, runningTaskInfo, fullscreenTaskWindowDecoration, fullscreenTaskWindowDecoration.mTaskOrganizer, fullscreenTaskWindowDecoration.mShellMainHandler, fullscreenTaskWindowDecoration.mAnimExecutor);
            fullscreenTaskWindowDecoration.disposeStatusBarInputLayer();
            FullscreenCaptionHandleViewHolder fullscreenCaptionHandleViewHolder = new FullscreenCaptionHandleViewHolder(fullscreenTaskWindowDecoration.mResult.mRootView, fullscreenTaskWindowDecoration.mOnCaptionTouchListener, fullscreenTaskWindowDecoration.mOnCaptionButtonClickListener, fullscreenTaskWindowDecoration.mTaskIndicatorManager, fullscreenTaskWindowDecoration);
            fullscreenTaskWindowDecoration = fullscreenTaskWindowDecoration;
            fullscreenTaskWindowDecoration.mHandleBarViewHolder = fullscreenCaptionHandleViewHolder;
            fullscreenCaptionHandleViewHolder.setHandleViewBottomPadding(fullscreenTaskWindowDecoration.mHandleViewBottomPadding);
        }
        boolean z2 = (fullscreenTaskWindowDecoration.mIsKeyguardVisibleAndOccluded || fullscreenTaskWindowDecoration.mForceIndicatorHidden) ? false : true;
        boolean zIsIndicatorTransitionRunning = fullscreenTaskWindowDecoration.isIndicatorTransitionRunning();
        Point point = new Point();
        point.set(fullscreenTaskWindowDecoration.mResult.mCaptionX, 0);
        fullscreenTaskWindowDecoration.mTaskIndicatorManager.updateTaskInfo(fullscreenTaskWindowDecoration.mTaskInfo);
        FullscreenCaptionHandleViewHolder fullscreenCaptionHandleViewHolder2 = fullscreenTaskWindowDecoration.mHandleBarViewHolder;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = fullscreenTaskWindowDecoration.mTaskInfo;
        WindowDecoration.RelayoutResult<WindowDecorLinearLayout> relayoutResult = fullscreenTaskWindowDecoration.mResult;
        fullscreenCaptionHandleViewHolder2.bindData(runningTaskInfo2, point, relayoutResult.mCaptionWidth, relayoutResult.mCaptionHeight, fullscreenTaskWindowDecoration.isCaptionVisible() || fullscreenTaskWindowDecoration.mTransitionDragActive, z2, zIsIndicatorTransitionRunning);
        if (!z) {
            fullscreenTaskWindowDecoration.closeHandleMenu();
        }
        if (fullscreenTaskWindowDecoration.mTaskInfo.isVisible()) {
            return;
        }
        fullscreenTaskWindowDecoration.mIsOpenTransitionCanBeCancel = false;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public void releaseViews(WindowContainerTransaction windowContainerTransaction) {
        closeHandleMenu();
        super.releaseViews(windowContainerTransaction);
    }

    public void setCaptionListeners(View.OnClickListener onClickListener, View.OnTouchListener onTouchListener) {
        this.mOnCaptionButtonClickListener = onClickListener;
        this.mOnCaptionTouchListener = onTouchListener;
    }

    public void setDecorOnTopFocusedDisplay(boolean z) {
        this.mIsDecorOnTopFocusedDisplay = z;
    }

    public void setDragActive(boolean z) {
        this.mTransitionDragActive = z;
        if (z || isCaptionVisible()) {
            return;
        }
        disposeStatusBarInputLayer();
    }

    public void setForceHidden(boolean z, boolean z2) {
        if (this.mForceHidden == z && this.mForceIndicatorHidden == z2) {
            return;
        }
        this.mForceHidden = z;
        this.mForceIndicatorHidden = z2;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskInfo;
        if (runningTaskInfo == null || !runningTaskInfo.isVisible()) {
            return;
        }
        relayout(this.mTaskInfo);
    }

    public void setHandleViewBottomPadding(int i) {
        if (this.mHandleViewBottomPadding == i) {
            return;
        }
        this.mHandleViewBottomPadding = i;
        FullscreenCaptionHandleViewHolder fullscreenCaptionHandleViewHolder = this.mHandleBarViewHolder;
        if (fullscreenCaptionHandleViewHolder != null) {
            fullscreenCaptionHandleViewHolder.setHandleViewBottomPadding(i);
        }
    }

    public void setIndicatorTransitionRunning(boolean z) {
        if (DEBUG_PANIC) {
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("setIndicatorTransitionRunning: ", " trace = ", z);
            sbM.append(Arrays.toString(new Throwable().getStackTrace()));
            Slog.d(TAG, sbM.toString());
        }
        if (!z) {
            this.mIsOpenTransitionCanBeCancel = false;
        }
        this.mIsIndicatorTransitionRunning = z;
    }

    public void setIsFullscreenTaskRotationChange(boolean z) {
        this.mIsFullscreenTaskRotationChange = z;
    }

    public String toString() {
        return "{taskId=" + this.mTaskInfo.taskId + ", windowingMode=" + WindowConfiguration.windowingModeToString(this.mTaskInfo.getWindowingMode()) + ", isFocused=" + isFocused() + "}";
    }

    public void relayout(ActivityManager.RunningTaskInfo runningTaskInfo) {
        relayout(runningTaskInfo, runningTaskInfo.isFocused, this.mExclusionRegion);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, @NonNull Region region) {
        int i = runningTaskInfo.displayId;
        if (i == 0 || FlexibleUtils.isExternalDisplay(i, this.mContext)) {
            SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionSupplier.get();
            relayout(runningTaskInfo, transaction, transaction, z);
            transaction.apply();
        }
    }

    public void relayout() {
        relayout(this.mTaskInfo);
    }
}
