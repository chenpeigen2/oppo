package com.android.wm.shell.compatui;

import android.annotation.Nullable;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
class RestartDialogWindowManager extends CompatUIWindowManagerAbstract {
    private final DialogAnimationController<RestartDialogLayout> mAnimationController;
    private final CompatUIConfiguration mCompatUIConfiguration;
    private final int mDialogVerticalMargin;

    @VisibleForTesting
    @Nullable
    RestartDialogLayout mLayout;
    private final Consumer<Pair<TaskInfo, ShellTaskOrganizer.TaskListener>> mOnDismissCallback;
    private final Consumer<Pair<TaskInfo, ShellTaskOrganizer.TaskListener>> mOnRestartCallback;
    private boolean mRequestRestartDialog;
    private final Transitions mTransitions;

    @VisibleForTesting
    public RestartDialogWindowManager(Context context, TaskInfo taskInfo, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer.TaskListener taskListener, DisplayLayout displayLayout, Transitions transitions, Consumer<Pair<TaskInfo, ShellTaskOrganizer.TaskListener>> consumer, Consumer<Pair<TaskInfo, ShellTaskOrganizer.TaskListener>> consumer2, DialogAnimationController<RestartDialogLayout> dialogAnimationController, CompatUIConfiguration compatUIConfiguration) {
        super(context, taskInfo, syncTransactionQueue, taskListener, displayLayout);
        this.mTransitions = transitions;
        this.mOnDismissCallback = consumer2;
        this.mOnRestartCallback = consumer;
        this.mAnimationController = dialogAnimationController;
        this.mDialogVerticalMargin = (int) this.mContext.getResources().getDimension(R.dimen.letterbox_restart_dialog_margin);
        this.mCompatUIConfiguration = compatUIConfiguration;
    }

    private RestartDialogLayout inflateLayout() {
        RestartDialogLayout restartDialogLayout = (RestartDialogLayout) LayoutInflater.from(this.mContext).inflate(R.layout.letterbox_restart_dialog_layout, (ViewGroup) null);
        if (getLastTaskInfo().appCompatTaskInfo.isRestartMenuEnabledForDisplayMove()) {
            ((ImageView) restartDialogLayout.findViewById(R.id.letterbox_restart_dialog_title_icon)).setImageResource(R.drawable.desktop_mode_ic_handle_menu_restart);
        }
        return restartDialogLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDialogEnterAnimationEnded$1(TaskInfo taskInfo, Boolean bool) {
        RestartDialogLayout restartDialogLayout = this.mLayout;
        if (restartDialogLayout != null) {
            restartDialogLayout.setDismissOnClickListener(null);
            DialogAnimationController<RestartDialogLayout> dialogAnimationController = this.mAnimationController;
            RestartDialogLayout restartDialogLayout2 = this.mLayout;
            RestartDialogWindowManager$$ExternalSyntheticLambda0 restartDialogWindowManager$$ExternalSyntheticLambda0 = new RestartDialogWindowManager$$ExternalSyntheticLambda0(4);
            restartDialogWindowManager$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            dialogAnimationController.startExitAnimation(restartDialogLayout2, restartDialogWindowManager$$ExternalSyntheticLambda0);
        }
        if (bool.booleanValue()) {
            this.mCompatUIConfiguration.setDontShowRestartDialogAgain(taskInfo);
        }
        this.mOnRestartCallback.accept(Pair.create(taskInfo, getTaskListener()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDismiss$2() {
        lambda$onDialogEnterAnimationEnded$0();
        this.mOnDismissCallback.accept(Pair.create(getLastTaskInfo(), getTaskListener()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDialogEnterAnimationEnded() {
        if (this.mLayout == null) {
            return;
        }
        TaskInfo lastTaskInfo = getLastTaskInfo();
        RestartDialogLayout restartDialogLayout = this.mLayout;
        RestartDialogWindowManager$$ExternalSyntheticLambda0 restartDialogWindowManager$$ExternalSyntheticLambda0 = new RestartDialogWindowManager$$ExternalSyntheticLambda0(3);
        restartDialogWindowManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        restartDialogLayout.setDismissOnClickListener(restartDialogWindowManager$$ExternalSyntheticLambda0);
        RestartDialogLayout restartDialogLayout2 = this.mLayout;
        RestartDialogWindowManager$$ExternalSyntheticLambda4 restartDialogWindowManager$$ExternalSyntheticLambda4 = new RestartDialogWindowManager$$ExternalSyntheticLambda4();
        restartDialogWindowManager$$ExternalSyntheticLambda4.f$0 = this;
        restartDialogWindowManager$$ExternalSyntheticLambda4.f$1 = lastTaskInfo;
        VarHandle.storeStoreFence();
        restartDialogLayout2.setRestartOnClickListener(restartDialogWindowManager$$ExternalSyntheticLambda4);
        this.mLayout.getDialogTitle().sendAccessibilityEvent(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDismiss() {
        RestartDialogLayout restartDialogLayout = this.mLayout;
        if (restartDialogLayout == null) {
            return;
        }
        restartDialogLayout.setDismissOnClickListener(null);
        DialogAnimationController<RestartDialogLayout> dialogAnimationController = this.mAnimationController;
        RestartDialogLayout restartDialogLayout2 = this.mLayout;
        RestartDialogWindowManager$$ExternalSyntheticLambda0 restartDialogWindowManager$$ExternalSyntheticLambda0 = new RestartDialogWindowManager$$ExternalSyntheticLambda0(0);
        restartDialogWindowManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        dialogAnimationController.startExitAnimation(restartDialogLayout2, restartDialogWindowManager$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startEnterAnimation() {
        RestartDialogLayout restartDialogLayout = this.mLayout;
        if (restartDialogLayout == null) {
            return;
        }
        DialogAnimationController<RestartDialogLayout> dialogAnimationController = this.mAnimationController;
        RestartDialogWindowManager$$ExternalSyntheticLambda0 restartDialogWindowManager$$ExternalSyntheticLambda0 = new RestartDialogWindowManager$$ExternalSyntheticLambda0(1);
        restartDialogWindowManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        dialogAnimationController.startEnterAnimation(restartDialogLayout, restartDialogWindowManager$$ExternalSyntheticLambda0);
    }

    private void updateDialogMargins() {
        RestartDialogLayout restartDialogLayout = this.mLayout;
        if (restartDialogLayout == null) {
            return;
        }
        View dialogContainerView = restartDialogLayout.getDialogContainerView();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dialogContainerView.getLayoutParams();
        Rect taskBounds = getTaskBounds();
        Rect taskStableBounds = getTaskStableBounds();
        int i = this.mDialogVerticalMargin;
        marginLayoutParams.topMargin = i;
        marginLayoutParams.bottomMargin = (taskBounds.bottom - taskStableBounds.bottom) + i;
        dialogContainerView.setLayoutParams(marginLayoutParams);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public View createLayout() {
        this.mLayout = inflateLayout();
        updateDialogMargins();
        Transitions transitions = this.mTransitions;
        RestartDialogWindowManager$$ExternalSyntheticLambda0 restartDialogWindowManager$$ExternalSyntheticLambda0 = new RestartDialogWindowManager$$ExternalSyntheticLambda0(2);
        restartDialogWindowManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        transitions.runOnIdle(restartDialogWindowManager$$ExternalSyntheticLambda0);
        return this.mLayout;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public boolean eligibleToShowLayout() {
        if (this.mRequestRestartDialog) {
            return this.mLayout != null || this.mCompatUIConfiguration.shouldShowRestartDialogAgain(getLastTaskInfo());
        }
        return false;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    @Nullable
    public View getLayout() {
        return this.mLayout;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public WindowManager.LayoutParams getWindowLayoutParams() {
        Rect taskBounds = getTaskBounds();
        return getWindowLayoutParams(taskBounds.width(), taskBounds.height());
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public int getZOrder() {
        return 10002;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void onParentBoundsChanged() {
        if (this.mLayout == null) {
            return;
        }
        WindowManager.LayoutParams windowLayoutParams = getWindowLayoutParams();
        this.mLayout.setLayoutParams(windowLayoutParams);
        updateDialogMargins();
        relayout(windowLayoutParams);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    /* renamed from: release, reason: merged with bridge method [inline-methods] */
    public void lambda$onDialogEnterAnimationEnded$0() {
        this.mAnimationController.cancelAnimation();
        super.lambda$onDialogEnterAnimationEnded$0();
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void removeLayout() {
        this.mLayout = null;
    }

    public void setRequestRestartDialog(boolean z) {
        this.mRequestRestartDialog = z;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void updateSurfacePosition() {
    }

    public RestartDialogWindowManager(Context context, TaskInfo taskInfo, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer.TaskListener taskListener, DisplayLayout displayLayout, Transitions transitions, Consumer<Pair<TaskInfo, ShellTaskOrganizer.TaskListener>> consumer, Consumer<Pair<TaskInfo, ShellTaskOrganizer.TaskListener>> consumer2, CompatUIConfiguration compatUIConfiguration) {
        this(context, taskInfo, syncTransactionQueue, taskListener, displayLayout, transitions, consumer, consumer2, new DialogAnimationController(context, "RestartDialogWindowManager"), compatUIConfiguration);
    }
}
