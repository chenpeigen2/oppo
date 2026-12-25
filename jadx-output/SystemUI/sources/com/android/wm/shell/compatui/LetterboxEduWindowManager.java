package com.android.wm.shell.compatui;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.provider.Settings;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.DockStateReader;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class LetterboxEduWindowManager extends CompatUIWindowManagerAbstract {
    private final DialogAnimationController<LetterboxEduDialogLayout> mAnimationController;
    private final CompatUIConfiguration mCompatUIConfiguration;

    @NonNull
    private final CompatUIStatusManager mCompatUIStatusManager;
    private final int mDialogVerticalMargin;
    private final DockStateReader mDockStateReader;
    private boolean mEligibleForLetterboxEducation;

    @VisibleForTesting
    @Nullable
    LetterboxEduDialogLayout mLayout;
    private final Consumer<Pair<TaskInfo, ShellTaskOrganizer.TaskListener>> mOnDismissCallback;
    private final Transitions mTransitions;
    private final int mUserId;

    @VisibleForTesting
    public LetterboxEduWindowManager(Context context, TaskInfo taskInfo, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer.TaskListener taskListener, DisplayLayout displayLayout, Transitions transitions, Consumer<Pair<TaskInfo, ShellTaskOrganizer.TaskListener>> consumer, DialogAnimationController<LetterboxEduDialogLayout> dialogAnimationController, DockStateReader dockStateReader, CompatUIConfiguration compatUIConfiguration, @NonNull CompatUIStatusManager compatUIStatusManager) {
        super(context, taskInfo, syncTransactionQueue, taskListener, displayLayout);
        this.mTransitions = transitions;
        this.mOnDismissCallback = consumer;
        this.mAnimationController = dialogAnimationController;
        this.mUserId = taskInfo.userId;
        this.mDialogVerticalMargin = (int) this.mContext.getResources().getDimension(R.dimen.letterbox_education_dialog_margin);
        this.mDockStateReader = dockStateReader;
        this.mCompatUIConfiguration = compatUIConfiguration;
        this.mCompatUIStatusManager = compatUIStatusManager;
        this.mEligibleForLetterboxEducation = taskInfo.appCompatTaskInfo.eligibleForLetterboxEducation();
    }

    private LetterboxEduDialogLayout inflateLayout() {
        return (LetterboxEduDialogLayout) LayoutInflater.from(this.mContext).inflate(R.layout.letterbox_education_dialog_layout, (ViewGroup) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDismiss$0() {
        lambda$onDialogEnterAnimationEnded$0();
        this.mOnDismissCallback.accept(Pair.create(getLastTaskInfo(), getTaskListener()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDialogEnterAnimationEnded() {
        LetterboxEduDialogLayout letterboxEduDialogLayout = this.mLayout;
        if (letterboxEduDialogLayout == null) {
            return;
        }
        LetterboxEduWindowManager$$ExternalSyntheticLambda0 letterboxEduWindowManager$$ExternalSyntheticLambda0 = new LetterboxEduWindowManager$$ExternalSyntheticLambda0(3);
        letterboxEduWindowManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        letterboxEduDialogLayout.setDismissOnClickListener(letterboxEduWindowManager$$ExternalSyntheticLambda0);
        this.mLayout.getDialogTitle().sendAccessibilityEvent(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDismiss() {
        if (this.mLayout == null) {
            return;
        }
        this.mCompatUIConfiguration.setSeenLetterboxEducation(this.mUserId);
        this.mLayout.setDismissOnClickListener(null);
        DialogAnimationController<LetterboxEduDialogLayout> dialogAnimationController = this.mAnimationController;
        LetterboxEduDialogLayout letterboxEduDialogLayout = this.mLayout;
        LetterboxEduWindowManager$$ExternalSyntheticLambda0 letterboxEduWindowManager$$ExternalSyntheticLambda0 = new LetterboxEduWindowManager$$ExternalSyntheticLambda0(1);
        letterboxEduWindowManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        dialogAnimationController.startExitAnimation(letterboxEduDialogLayout, letterboxEduWindowManager$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startEnterAnimation() {
        LetterboxEduDialogLayout letterboxEduDialogLayout = this.mLayout;
        if (letterboxEduDialogLayout == null) {
            return;
        }
        DialogAnimationController<LetterboxEduDialogLayout> dialogAnimationController = this.mAnimationController;
        LetterboxEduWindowManager$$ExternalSyntheticLambda0 letterboxEduWindowManager$$ExternalSyntheticLambda0 = new LetterboxEduWindowManager$$ExternalSyntheticLambda0(2);
        letterboxEduWindowManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        dialogAnimationController.startEnterAnimation(letterboxEduDialogLayout, letterboxEduWindowManager$$ExternalSyntheticLambda0);
    }

    private void updateDialogMargins() {
        LetterboxEduDialogLayout letterboxEduDialogLayout = this.mLayout;
        if (letterboxEduDialogLayout == null) {
            return;
        }
        View dialogContainerView = letterboxEduDialogLayout.getDialogContainerView();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dialogContainerView.getLayoutParams();
        Rect taskBounds = getTaskBounds();
        Rect taskStableBounds = getTaskStableBounds();
        int i = taskStableBounds.top - taskBounds.top;
        int i2 = this.mDialogVerticalMargin;
        marginLayoutParams.topMargin = i + i2;
        marginLayoutParams.bottomMargin = (taskBounds.bottom - taskStableBounds.bottom) + i2;
        dialogContainerView.setLayoutParams(marginLayoutParams);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public View createLayout() {
        this.mLayout = inflateLayout();
        updateDialogMargins();
        this.mCompatUIStatusManager.onEducationShown();
        Transitions transitions = this.mTransitions;
        LetterboxEduWindowManager$$ExternalSyntheticLambda0 letterboxEduWindowManager$$ExternalSyntheticLambda0 = new LetterboxEduWindowManager$$ExternalSyntheticLambda0(0);
        letterboxEduWindowManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        transitions.runOnIdle(letterboxEduWindowManager$$ExternalSyntheticLambda0);
        return this.mLayout;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public boolean eligibleToShowLayout() {
        if (!this.mEligibleForLetterboxEducation || isTaskbarEduShowing()) {
            return false;
        }
        return ((this.mLayout == null && this.mCompatUIConfiguration.getHasSeenLetterboxEducation(this.mUserId)) || this.mDockStateReader.isDocked()) ? false : true;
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

    @VisibleForTesting
    public boolean isTaskbarEduShowing() {
        return Settings.Secure.getInt(this.mContext.getContentResolver(), "launcher_taskbar_education_showing", 0) == 1;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public boolean needsToBeRecreated(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        return super.needsToBeRecreated(taskInfo, taskListener) && !this.mCompatUIConfiguration.getHasSeenLetterboxEducation(this.mUserId);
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
    /* renamed from: release */
    public void lambda$onDialogEnterAnimationEnded$0() {
        this.mAnimationController.cancelAnimation();
        this.mCompatUIStatusManager.onEducationHidden();
        super.lambda$onDialogEnterAnimationEnded$0();
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void removeLayout() {
        this.mLayout = null;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public boolean updateCompatInfo(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener, boolean z) {
        this.mEligibleForLetterboxEducation = taskInfo.appCompatTaskInfo.eligibleForLetterboxEducation();
        return super.updateCompatInfo(taskInfo, taskListener, z);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void updateSurfacePosition() {
    }

    public LetterboxEduWindowManager(Context context, TaskInfo taskInfo, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer.TaskListener taskListener, DisplayLayout displayLayout, Transitions transitions, Consumer<Pair<TaskInfo, ShellTaskOrganizer.TaskListener>> consumer, DockStateReader dockStateReader, CompatUIConfiguration compatUIConfiguration, @NonNull CompatUIStatusManager compatUIStatusManager) {
        this(context, taskInfo, syncTransactionQueue, taskListener, displayLayout, transitions, consumer, new DialogAnimationController(context, "LetterboxEduWindowManager"), dockStateReader, compatUIConfiguration, compatUIStatusManager);
    }
}
