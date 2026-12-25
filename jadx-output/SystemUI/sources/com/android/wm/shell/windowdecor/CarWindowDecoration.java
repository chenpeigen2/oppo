package com.android.wm.shell.windowdecor;

import android.annotation.NonNull;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.view.Display;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowInsets;
import android.window.DesktopModeFlags;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.WindowDecoration;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class CarWindowDecoration extends WindowDecoration<WindowDecorLinearLayout> {
    private final View.OnClickListener mClickListener;
    private final WindowDecoration.RelayoutParams mRelayoutParams;
    private final WindowDecoration.RelayoutResult<WindowDecorLinearLayout> mResult;
    private WindowDecorLinearLayout mRootView;

    public CarWindowDecoration(Context context, @NonNull @ShellMainThread Handler handler, @NonNull Transitions transitions, @NonNull Context context2, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, @ShellBackgroundThread ShellExecutor shellExecutor, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, View.OnClickListener onClickListener) {
        super(context, handler, transitions, context2, displayController, shellTaskOrganizer, runningTaskInfo, surfaceControl, windowDecorViewHostSupplier, shellExecutor);
        this.mRelayoutParams = new WindowDecoration.RelayoutParams();
        this.mResult = new WindowDecoration.RelayoutResult<>();
        this.mClickListener = onClickListener;
    }

    private int getTopPadding(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecoration.RelayoutParams relayoutParams) {
        Rect bounds = runningTaskInfo.getConfiguration().windowConfiguration.getBounds();
        InsetsState insetsState = this.mDisplayController.getInsetsState(runningTaskInfo.displayId);
        return insetsState == null ? relayoutParams.mCaptionTopPadding : insetsState.calculateInsets(bounds, bounds, WindowInsets.Type.systemBars() & (~WindowInsets.Type.captionBar()), false).top;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$relayout$0(WindowContainerTransaction windowContainerTransaction) {
        this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$updateRelayoutParams$1(Context context, Display display) {
        return Integer.valueOf(WindowDecoration.loadDimensionPixelSize(context.getResources(), R.dimen.freeform_decor_caption_height));
    }

    private void setCaptionVisibility(View view, boolean z) {
        int i = z ? 0 : 8;
        View viewFindViewById = view.findViewById(getCaptionViewId());
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(i);
        }
    }

    private void setupRootView(View view, View.OnClickListener onClickListener) {
        View viewFindViewById = view.findViewById(R.id.caption);
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.close_window);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(onClickListener);
        }
        View viewFindViewById3 = viewFindViewById.findViewById(R.id.back_button);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(onClickListener);
        }
    }

    private void updateRelayoutParams(WindowDecoration.RelayoutParams relayoutParams, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        relayoutParams.reset();
        relayoutParams.mRunningTaskInfo = runningTaskInfo;
        relayoutParams.mLayoutResId = R.layout.caption_window_decor;
        relayoutParams.mCaptionHeightCalculator = new CarWindowDecoration$$ExternalSyntheticLambda0();
        relayoutParams.mIsCaptionVisible = z && this.mIsStatusBarVisible && !this.mIsKeyguardVisibleAndOccluded;
        relayoutParams.mCaptionTopPadding = getTopPadding(runningTaskInfo, relayoutParams);
        relayoutParams.mInsetSourceFlags |= 16;
        relayoutParams.mApplyStartTransactionOnDraw = true;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public int getCaptionViewId() {
        return R.id.caption;
    }

    @SuppressLint({"MissingPermission"})
    public void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, boolean z) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        updateRelayoutParams(this.mRelayoutParams, runningTaskInfo, z);
        relayout(this.mRelayoutParams, transaction, transaction2, windowContainerTransaction, this.mRootView, getLeash(), this.mResult);
        ShellExecutor shellExecutor = this.mBgExecutor;
        CarWindowDecoration$$ExternalSyntheticLambda1 carWindowDecoration$$ExternalSyntheticLambda1 = new CarWindowDecoration$$ExternalSyntheticLambda1();
        carWindowDecoration$$ExternalSyntheticLambda1.f$0 = this;
        carWindowDecoration$$ExternalSyntheticLambda1.f$1 = windowContainerTransaction;
        VarHandle.storeStoreFence();
        shellExecutor.execute(carWindowDecoration$$ExternalSyntheticLambda1);
        View view = this.mResult.mRootView;
        if (view == null) {
            return;
        }
        if (this.mRootView != view) {
            this.mRootView = (WindowDecorLinearLayout) view;
            setupRootView(view, this.mClickListener);
        }
        if (DesktopModeFlags.ENABLE_DESKTOP_APP_HANDLE_ANIMATION.isTrue()) {
            setCaptionVisibility(this.mRootView, this.mRelayoutParams.mIsCaptionVisible);
        }
    }

    @SuppressLint({"MissingPermission"})
    public void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        relayout(runningTaskInfo, transaction, transaction2, this.mRelayoutParams.mIsCaptionVisible);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Region region) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        relayout(runningTaskInfo, transaction, transaction);
    }
}
