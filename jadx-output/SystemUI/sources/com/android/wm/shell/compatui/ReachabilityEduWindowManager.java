package com.android.wm.shell.compatui;

import android.annotation.Nullable;
import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import java.lang.invoke.VarHandle;
import java.util.function.BiConsumer;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class ReachabilityEduWindowManager extends CompatUIWindowManagerAbstract {
    private static final int REACHABILITY_LEFT_OR_UP_POSITION = 0;
    private static final int REACHABILITY_RIGHT_OR_BOTTOM_POSITION = 2;
    private final CompatUIConfiguration mCompatUIConfiguration;
    private final Function<Integer, Integer> mDisappearTimeSupplier;
    private boolean mForceUpdate;
    private boolean mHasLetterboxSizeChanged;
    private boolean mHasUserDoubleTapped;
    private boolean mIsLetterboxDoubleTapEnabled;

    @VisibleForTesting
    @Nullable
    ReachabilityEduLayout mLayout;
    private int mLetterboxHorizontalPosition;
    private int mLetterboxVerticalPosition;
    private final ShellExecutor mMainExecutor;
    private long mNextHideTime;
    private final BiConsumer<TaskInfo, ShellTaskOrganizer.TaskListener> mOnDismissCallback;
    private int mTopActivityLetterboxHeight;
    private int mTopActivityLetterboxWidth;

    public ReachabilityEduWindowManager(Context context, TaskInfo taskInfo, SyncTransactionQueue syncTransactionQueue, ShellTaskOrganizer.TaskListener taskListener, DisplayLayout displayLayout, CompatUIConfiguration compatUIConfiguration, ShellExecutor shellExecutor, BiConsumer<TaskInfo, ShellTaskOrganizer.TaskListener> biConsumer, Function<Integer, Integer> function) {
        super(context, taskInfo, syncTransactionQueue, taskListener, displayLayout);
        this.mNextHideTime = -1L;
        this.mForceUpdate = false;
        AppCompatTaskInfo appCompatTaskInfo = taskInfo.appCompatTaskInfo;
        this.mIsLetterboxDoubleTapEnabled = appCompatTaskInfo.isLetterboxDoubleTapEnabled();
        this.mLetterboxVerticalPosition = appCompatTaskInfo.topActivityLetterboxVerticalPosition;
        this.mLetterboxHorizontalPosition = appCompatTaskInfo.topActivityLetterboxHorizontalPosition;
        this.mTopActivityLetterboxWidth = appCompatTaskInfo.topActivityLetterboxWidth;
        this.mTopActivityLetterboxHeight = appCompatTaskInfo.topActivityLetterboxHeight;
        this.mCompatUIConfiguration = compatUIConfiguration;
        this.mMainExecutor = shellExecutor;
        this.mOnDismissCallback = biConsumer;
        this.mDisappearTimeSupplier = function;
    }

    private long getDisappearTimeMs() {
        return this.mDisappearTimeSupplier.apply(3).intValue();
    }

    private boolean hasShownHorizontalReachabilityEduFirstTime(boolean z) {
        return !z && this.mCompatUIConfiguration.hasSeenHorizontalReachabilityEducation(getLastTaskInfo());
    }

    private boolean hasShownVerticalReachabilityEduFirstTime(boolean z) {
        return !z && this.mCompatUIConfiguration.hasSeenVerticalReachabilityEducation(getLastTaskInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideReachability() {
        if (this.mLayout == null || !shouldHideEducation()) {
            return;
        }
        this.mLayout.hideAllImmediately();
    }

    private boolean shouldHideEducation() {
        return SystemClock.uptimeMillis() >= this.mNextHideTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void triggerOnDismissCallback() {
        this.mOnDismissCallback.accept(getLastTaskInfo(), getTaskListener());
    }

    private void updateVisibilityOfViews() {
        int i;
        boolean z;
        int i2;
        int i3;
        if (this.mLayout == null) {
            return;
        }
        TaskInfo lastTaskInfo = getLastTaskInfo();
        boolean zHasSeenHorizontalReachabilityEducation = this.mCompatUIConfiguration.hasSeenHorizontalReachabilityEducation(lastTaskInfo);
        boolean zHasSeenVerticalReachabilityEducation = this.mCompatUIConfiguration.hasSeenVerticalReachabilityEducation(lastTaskInfo);
        boolean z2 = this.mForceUpdate;
        int i4 = 1;
        int i5 = 0;
        if (z2 || !zHasSeenHorizontalReachabilityEducation || (this.mHasUserDoubleTapped && ((i3 = this.mLetterboxHorizontalPosition) == 0 || i3 == 2))) {
            i = 2;
            z = true;
        } else {
            i = 2;
            z = false;
        }
        boolean z3 = z2 || !zHasSeenVerticalReachabilityEducation || (this.mHasUserDoubleTapped && ((i2 = this.mLetterboxVerticalPosition) == 0 || i2 == i));
        if (!this.mIsLetterboxDoubleTapEnabled || (!z && !z3)) {
            this.mLayout.hideAllImmediately();
            return;
        }
        this.mLayout.handleVisibility(z, z3, this.mLetterboxVerticalPosition, this.mLetterboxHorizontalPosition, getTaskBounds().width() - this.mTopActivityLetterboxWidth, getTaskBounds().height() - this.mTopActivityLetterboxHeight, this.mCompatUIConfiguration, lastTaskInfo);
        if (!this.mHasLetterboxSizeChanged) {
            updateHideTime();
            long disappearTimeMs = getDisappearTimeMs();
            ShellExecutor shellExecutor = this.mMainExecutor;
            ReachabilityEduWindowManager$$ExternalSyntheticLambda0 reachabilityEduWindowManager$$ExternalSyntheticLambda0 = new ReachabilityEduWindowManager$$ExternalSyntheticLambda0(i5);
            reachabilityEduWindowManager$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.executeDelayed(reachabilityEduWindowManager$$ExternalSyntheticLambda0, disappearTimeMs);
            if (hasShownHorizontalReachabilityEduFirstTime(zHasSeenHorizontalReachabilityEducation) || hasShownVerticalReachabilityEduFirstTime(zHasSeenVerticalReachabilityEducation)) {
                ShellExecutor shellExecutor2 = this.mMainExecutor;
                ReachabilityEduWindowManager$$ExternalSyntheticLambda0 reachabilityEduWindowManager$$ExternalSyntheticLambda02 = new ReachabilityEduWindowManager$$ExternalSyntheticLambda0(i4);
                reachabilityEduWindowManager$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor2.executeDelayed(reachabilityEduWindowManager$$ExternalSyntheticLambda02, disappearTimeMs);
            }
        }
        this.mHasUserDoubleTapped = false;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public View createLayout() {
        ReachabilityEduLayout reachabilityEduLayoutInflateLayout = inflateLayout();
        this.mLayout = reachabilityEduLayoutInflateLayout;
        reachabilityEduLayoutInflateLayout.inject(this);
        updateVisibilityOfViews();
        return this.mLayout;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public boolean eligibleToShowLayout() {
        if (this.mIsLetterboxDoubleTapEnabled) {
            return (this.mLetterboxVerticalPosition == -1 && this.mLetterboxHorizontalPosition == -1) ? false : true;
        }
        return false;
    }

    public void forceUpdate(boolean z) {
        this.mForceUpdate = z;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    @Nullable
    public View getLayout() {
        return this.mLayout;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public WindowManager.LayoutParams getWindowLayoutParams() {
        View layout = getLayout();
        if (layout == null) {
            return new WindowManager.LayoutParams();
        }
        Rect taskBounds = getTaskBounds();
        layout.measure(View.MeasureSpec.makeMeasureSpec(taskBounds.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(taskBounds.height(), 1073741824));
        return getWindowLayoutParams(layout.getMeasuredWidth(), layout.getMeasuredHeight());
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public int getWindowManagerLayoutParamsFlags() {
        return 24;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public int getZOrder() {
        return 10001;
    }

    @VisibleForTesting
    public ReachabilityEduLayout inflateLayout() {
        return (ReachabilityEduLayout) LayoutInflater.from(this.mContext).inflate(R.layout.reachability_ui_layout, (ViewGroup) null);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void onParentBoundsChanged() {
        if (this.mLayout == null) {
            return;
        }
        WindowManager.LayoutParams windowLayoutParams = getWindowLayoutParams();
        this.mLayout.setLayoutParams(windowLayoutParams);
        relayout(windowLayoutParams);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void removeLayout() {
        this.mLayout = null;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public boolean updateCompatInfo(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener, boolean z) {
        boolean z2 = this.mIsLetterboxDoubleTapEnabled;
        int i = this.mLetterboxVerticalPosition;
        int i2 = this.mLetterboxHorizontalPosition;
        int i3 = this.mTopActivityLetterboxWidth;
        int i4 = this.mTopActivityLetterboxHeight;
        AppCompatTaskInfo appCompatTaskInfo = taskInfo.appCompatTaskInfo;
        this.mIsLetterboxDoubleTapEnabled = appCompatTaskInfo.isLetterboxDoubleTapEnabled();
        this.mLetterboxVerticalPosition = appCompatTaskInfo.topActivityLetterboxVerticalPosition;
        this.mLetterboxHorizontalPosition = appCompatTaskInfo.topActivityLetterboxHorizontalPosition;
        this.mTopActivityLetterboxWidth = appCompatTaskInfo.topActivityLetterboxWidth;
        this.mTopActivityLetterboxHeight = appCompatTaskInfo.topActivityLetterboxHeight;
        this.mHasUserDoubleTapped = appCompatTaskInfo.isFromLetterboxDoubleTap();
        if (!super.updateCompatInfo(taskInfo, taskListener, z)) {
            return false;
        }
        int i5 = this.mTopActivityLetterboxWidth;
        this.mHasLetterboxSizeChanged = (i3 == i5 && i4 == this.mTopActivityLetterboxHeight) ? false : true;
        if (this.mHasUserDoubleTapped || z2 != this.mIsLetterboxDoubleTapEnabled || i != this.mLetterboxVerticalPosition || i2 != this.mLetterboxHorizontalPosition || i3 != i5 || i4 != this.mTopActivityLetterboxHeight) {
            updateVisibilityOfViews();
        }
        return true;
    }

    public void updateHideTime() {
        this.mNextHideTime = SystemClock.uptimeMillis() + getDisappearTimeMs();
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    @VisibleForTesting
    public void updateSurfacePosition() {
        if (this.mLayout == null) {
            return;
        }
        updateSurfacePosition(0, 0);
    }
}
