package com.android.wm.shell.compatui;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.compatui.CompatUIController;
import com.android.wm.shell.compatui.api.CompatUIEvent;
import com.android.wm.shell.compatui.impl.CompatUIEvents;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
class CompatUIWindowManager extends CompatUIWindowManagerAbstract {

    @NonNull
    private final Consumer<CompatUIEvent> mCallback;

    @NonNull
    private final CompatUIConfiguration mCompatUIConfiguration;

    @NonNull
    @VisibleForTesting
    CompatUIController.CompatUIHintsState mCompatUIHintsState;

    @NonNull
    private final DesktopState mDesktopState;

    @VisibleForTesting
    boolean mHasSizeCompat;
    private final float mHideScmTolerance;

    @VisibleForTesting
    @Nullable
    CompatUILayout mLayout;

    @NonNull
    private final Rect mLayoutBounds;

    @NonNull
    private final Consumer<Pair<TaskInfo, ShellTaskOrganizer.TaskListener>> mOnRestartButtonClicked;

    public CompatUIWindowManager(@NonNull Context context, @NonNull TaskInfo taskInfo, @NonNull SyncTransactionQueue syncTransactionQueue, @NonNull Consumer<CompatUIEvent> consumer, @Nullable ShellTaskOrganizer.TaskListener taskListener, @Nullable DisplayLayout displayLayout, @NonNull CompatUIController.CompatUIHintsState compatUIHintsState, @NonNull CompatUIConfiguration compatUIConfiguration, @NonNull Consumer<Pair<TaskInfo, ShellTaskOrganizer.TaskListener>> consumer2, @NonNull DesktopState desktopState) {
        super(context, taskInfo, syncTransactionQueue, taskListener, displayLayout);
        this.mLayoutBounds = new Rect();
        this.mCallback = consumer;
        this.mHasSizeCompat = taskInfo.appCompatTaskInfo.isTopActivityInSizeCompat();
        if (desktopState.canEnterDesktopMode()) {
            this.mHasSizeCompat &= !taskInfo.isFreeform();
        }
        this.mCompatUIHintsState = compatUIHintsState;
        this.mCompatUIConfiguration = compatUIConfiguration;
        this.mOnRestartButtonClicked = consumer2;
        this.mHideScmTolerance = compatUIConfiguration.getHideSizeCompatRestartButtonTolerance();
        this.mDesktopState = desktopState;
    }

    private void updateLayoutBounds() {
        if (this.mLayout == null) {
            this.mLayoutBounds.setEmpty();
            return;
        }
        Rect taskBounds = getTaskBounds();
        Rect taskStableBounds = getTaskStableBounds();
        int measuredWidth = this.mLayout.getMeasuredWidth();
        int measuredHeight = this.mLayout.getMeasuredHeight();
        int i = getLayoutDirection() == 1 ? taskStableBounds.left - taskBounds.left : (taskStableBounds.right - taskBounds.left) - measuredWidth;
        int i2 = (taskStableBounds.bottom - taskBounds.top) - measuredHeight;
        this.mLayoutBounds.set(i, i2, measuredWidth + i, measuredHeight + i2);
    }

    private void updateVisibilityOfViews() {
        CompatUILayout compatUILayout = this.mLayout;
        if (compatUILayout == null) {
            return;
        }
        compatUILayout.setRestartButtonVisibility(this.mHasSizeCompat);
        if (!this.mHasSizeCompat || this.mCompatUIHintsState.mHasShownSizeCompatHint) {
            return;
        }
        this.mLayout.setSizeCompatHintVisibility(true);
        this.mCompatUIHintsState.mHasShownSizeCompatHint = true;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public View createLayout() {
        CompatUILayout compatUILayoutInflateLayout = inflateLayout();
        this.mLayout = compatUILayoutInflateLayout;
        compatUILayoutInflateLayout.inject(this);
        updateVisibilityOfViews();
        if (this.mHasSizeCompat) {
            this.mCallback.accept(new CompatUIEvents.SizeCompatRestartButtonAppeared(this.mTaskId));
        }
        return this.mLayout;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public boolean eligibleToShowLayout() {
        return this.mHasSizeCompat && shouldShowSizeCompatRestartButton(getLastTaskInfo());
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    @Nullable
    public View getLayout() {
        return this.mLayout;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public int getZOrder() {
        return 10001;
    }

    @VisibleForTesting
    public CompatUILayout inflateLayout() {
        return (CompatUILayout) LayoutInflater.from(this.mContext).inflate(R.layout.compat_ui_layout, (ViewGroup) null);
    }

    public void onRestartButtonClicked() {
        this.mOnRestartButtonClicked.accept(Pair.create(getLastTaskInfo(), getTaskListener()));
    }

    public void onRestartButtonLongClicked() {
        CompatUILayout compatUILayout = this.mLayout;
        if (compatUILayout == null) {
            return;
        }
        compatUILayout.setSizeCompatHintVisibility(true);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void removeLayout() {
        this.mLayoutBounds.setEmpty();
        this.mLayout = null;
    }

    @VisibleForTesting
    public boolean shouldShowSizeCompatRestartButton(@NonNull TaskInfo taskInfo) {
        if (!this.mCompatUIConfiguration.isRestartButtonConfigEnabled()) {
            return false;
        }
        if (CompatUIUtils.shouldShowSizeCompatRestartForPhoneScreen(taskInfo)) {
            return true;
        }
        AppCompatTaskInfo appCompatTaskInfo = taskInfo.appCompatTaskInfo;
        int i = appCompatTaskInfo.topActivityLetterboxWidth;
        int i2 = appCompatTaskInfo.topActivityLetterboxHeight;
        Rect taskStableBounds = getTaskStableBounds();
        int iWidth = taskStableBounds.width();
        int iHeight = taskStableBounds.height();
        if (iWidth > i && iHeight > i2) {
            return true;
        }
        if (this.mHideScmTolerance != this.mCompatUIConfiguration.getDefaultHideRestartButtonTolerance() && iWidth == i) {
            return false;
        }
        int i3 = i * i2;
        int i4 = iWidth * iHeight;
        return (i3 == 0 || i4 == 0 || (((float) i3) / ((float) i4)) * 100.0f >= this.mHideScmTolerance) ? false : true;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public boolean updateCompatInfo(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener, boolean z) {
        boolean z2 = this.mHasSizeCompat;
        this.mHasSizeCompat = taskInfo.appCompatTaskInfo.isTopActivityInSizeCompat();
        if (this.mDesktopState.canEnterDesktopMode()) {
            this.mHasSizeCompat &= !taskInfo.isFreeform();
        }
        if (!super.updateCompatInfo(taskInfo, taskListener, z)) {
            return false;
        }
        if (z2 != this.mHasSizeCompat) {
            updateVisibilityOfViews();
        }
        return true;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    @VisibleForTesting
    public void updateSurfacePosition() {
        updateLayoutBounds();
        if (this.mLayoutBounds.isEmpty()) {
            return;
        }
        Rect rect = this.mLayoutBounds;
        updateSurfacePosition(rect.left, rect.top);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    @VisibleForTesting
    public void updateSurfacePosition(@NonNull SurfaceControl.Transaction transaction) {
        updateLayoutBounds();
        if (this.mLayoutBounds.isEmpty()) {
            return;
        }
        updateSurfaceBounds(transaction, this.mLayoutBounds);
    }
}
