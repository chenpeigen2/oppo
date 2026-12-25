package com.android.wm.shell.compatui;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.util.function.TriConsumer;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.compatui.CompatUIController;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class UserAspectRatioSettingsWindowManager extends CompatUIWindowManagerAbstract {
    private static final long SHOW_USER_ASPECT_RATIO_BUTTON_DELAY_MS = 500;

    @NonNull
    @VisibleForTesting
    final CompatUIController.CompatUIHintsState mCompatUIHintsState;
    private final Function<Integer, Integer> mDisappearTimeSupplier;

    @VisibleForTesting
    boolean mHasUserAspectRatioSettingsButton;
    boolean mIsAnimatingToHide;

    @Nullable
    private UserAspectRatioSettingsLayout mLayout;

    @NonNull
    private final Rect mLayoutBounds;

    @Nullable
    private FrameLayout mLayoutParent;
    private long mNextButtonHideTimeMs;
    private final TriConsumer<TaskInfo, ShellTaskOrganizer.TaskListener, View> mOnButtonClicked;
    private final ShellExecutor mShellExecutor;

    @NonNull
    private final Supplier<Boolean> mUserAspectRatioButtonShownChecker;

    @NonNull
    private final Consumer<Boolean> mUserAspectRatioButtonStateConsumer;

    public UserAspectRatioSettingsWindowManager(@NonNull Context context, @NonNull TaskInfo taskInfo, @NonNull SyncTransactionQueue syncTransactionQueue, @Nullable ShellTaskOrganizer.TaskListener taskListener, @NonNull DisplayLayout displayLayout, @NonNull CompatUIController.CompatUIHintsState compatUIHintsState, @NonNull TriConsumer<TaskInfo, ShellTaskOrganizer.TaskListener, View> triConsumer, @NonNull ShellExecutor shellExecutor, @NonNull Function<Integer, Integer> function, @NonNull Supplier<Boolean> supplier, @NonNull Consumer<Boolean> consumer) {
        super(context, taskInfo, syncTransactionQueue, taskListener, displayLayout);
        this.mNextButtonHideTimeMs = -1L;
        this.mLayoutBounds = new Rect();
        this.mShellExecutor = shellExecutor;
        this.mUserAspectRatioButtonShownChecker = supplier;
        this.mUserAspectRatioButtonStateConsumer = consumer;
        this.mHasUserAspectRatioSettingsButton = shouldShowUserAspectRatioSettingsButton(taskInfo.appCompatTaskInfo, taskInfo.baseIntent);
        this.mCompatUIHintsState = compatUIHintsState;
        this.mOnButtonClicked = triConsumer;
        this.mDisappearTimeSupplier = function;
    }

    private long getDisappearTimeMs() {
        return this.mDisappearTimeSupplier.apply(4).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideUserAspectRatioButton() {
        if (this.mLayout == null || !isHideDelayReached(this.mNextButtonHideTimeMs)) {
            return;
        }
        this.mLayout.setUserAspectRatioButtonVisibility(false);
    }

    private boolean isHideDelayReached(long j) {
        return SystemClock.uptimeMillis() >= j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createLayout$0(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        UserAspectRatioSettingsLayout userAspectRatioSettingsLayout = this.mLayout;
        if (userAspectRatioSettingsLayout == null || userAspectRatioSettingsLayout.getVisibility() != 0) {
            internalInsetsInfo.touchableRegion.setEmpty();
        } else {
            Region region = new Region();
            region.op(new Rect(this.mLayout.getLeft(), this.mLayout.getTop(), this.mLayout.getRight(), this.mLayout.getBottom()), Region.Op.UNION);
            internalInsetsInfo.touchableRegion.set(region);
        }
        internalInsetsInfo.setTouchableInsets(3);
    }

    private boolean shouldShowUserAspectRatioSettingsButton(@NonNull AppCompatTaskInfo appCompatTaskInfo, @NonNull Intent intent) {
        Rect taskStableBounds = getTaskStableBounds();
        return (taskStableBounds.height() > appCompatTaskInfo.topActivityLetterboxHeight || taskStableBounds.width() > appCompatTaskInfo.topActivityLetterboxWidth || appCompatTaskInfo.isUserFullscreenOverrideEnabled()) && appCompatTaskInfo.eligibleForUserAspectRatioButton() && (appCompatTaskInfo.isTopActivityLetterboxed() || appCompatTaskInfo.isUserFullscreenOverrideEnabled()) && !appCompatTaskInfo.isSystemFullscreenOverrideEnabled() && "android.intent.action.MAIN".equals(intent.getAction()) && intent.hasCategory("android.intent.category.LAUNCHER") && (!this.mUserAspectRatioButtonShownChecker.get().booleanValue() || isShowingButton());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUserAspectRatioButton() {
        UserAspectRatioSettingsLayout userAspectRatioSettingsLayout = this.mLayout;
        if (userAspectRatioSettingsLayout == null) {
            return;
        }
        userAspectRatioSettingsLayout.setUserAspectRatioButtonVisibility(true);
        this.mUserAspectRatioButtonStateConsumer.accept(Boolean.TRUE);
        if (this.mCompatUIHintsState.mHasShownUserAspectRatioSettingsButtonHint) {
            return;
        }
        this.mLayout.setUserAspectRatioSettingsHintVisibility(true);
        this.mCompatUIHintsState.mHasShownUserAspectRatioSettingsButtonHint = true;
    }

    private long updateHideTime(long j) {
        return SystemClock.uptimeMillis() + j;
    }

    private void updateLayoutBounds() {
        if (this.mLayout == null) {
            this.mLayoutBounds.setEmpty();
            return;
        }
        Rect taskBounds = getTaskBounds();
        Rect taskStableBounds = getTaskStableBounds();
        this.mLayoutBounds.set(taskBounds);
        ViewGroup.LayoutParams layoutParams = this.mLayout.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(0, 0, 0, taskBounds.bottom - taskStableBounds.bottom);
            this.mLayout.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public View createLayout() {
        FrameLayout frameLayoutInflateLayout = inflateLayout();
        this.mLayoutParent = frameLayoutInflateLayout;
        UserAspectRatioSettingsLayout userAspectRatioSettingsLayout = (UserAspectRatioSettingsLayout) frameLayoutInflateLayout.findViewById(R.id.user_aspect_ratio_layout);
        this.mLayout = userAspectRatioSettingsLayout;
        userAspectRatioSettingsLayout.inject(this);
        updateVisibilityOfViews();
        ViewTreeObserver viewTreeObserver = this.mLayoutParent.getViewTreeObserver();
        UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda2 userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda2 = new UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda2();
        userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnComputeInternalInsetsListener(userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda2);
        return this.mLayoutParent;
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public boolean eligibleToShowLayout() {
        return this.mHasUserAspectRatioSettingsButton;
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
        return 10001;
    }

    @VisibleForTesting
    public FrameLayout inflateLayout() {
        return (FrameLayout) LayoutInflater.from(this.mContext).inflate(R.layout.user_aspect_ratio_settings_layout, (ViewGroup) null);
    }

    public boolean isAnimatingToHide() {
        return this.mIsAnimatingToHide;
    }

    @VisibleForTesting
    public boolean isShowingButton() {
        return this.mUserAspectRatioButtonShownChecker.get().booleanValue() && !isHideDelayReached(this.mNextButtonHideTimeMs);
    }

    public void onUserAspectRatioSettingsButtonClicked() {
        this.mOnButtonClicked.accept(getLastTaskInfo(), getTaskListener(), this.mLayout);
    }

    public void onUserAspectRatioSettingsButtonLongClicked() {
        UserAspectRatioSettingsLayout userAspectRatioSettingsLayout = this.mLayout;
        if (userAspectRatioSettingsLayout == null) {
            return;
        }
        userAspectRatioSettingsLayout.setUserAspectRatioSettingsHintVisibility(true);
        long disappearTimeMs = getDisappearTimeMs();
        this.mNextButtonHideTimeMs = updateHideTime(disappearTimeMs);
        ShellExecutor shellExecutor = this.mShellExecutor;
        UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 = new UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0(0);
        userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.executeDelayed(userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0, disappearTimeMs);
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    /* renamed from: release */
    public void lambda$onDialogEnterAnimationEnded$0() {
        if (this.mIsAnimatingToHide) {
            return;
        }
        super.lambda$onDialogEnterAnimationEnded$0();
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public void removeLayout() {
        this.mLayoutBounds.setEmpty();
        this.mLayout = null;
        this.mLayoutParent = null;
    }

    public void setIsAnimatingToHide(boolean z) {
        this.mIsAnimatingToHide = z;
        if (z) {
            this.mLayout.setUserAspectRatioSettingsHintVisibility(false);
        }
    }

    @Override // com.android.wm.shell.compatui.CompatUIWindowManagerAbstract
    public boolean updateCompatInfo(@NonNull TaskInfo taskInfo, @NonNull ShellTaskOrganizer.TaskListener taskListener, boolean z) {
        boolean z2 = this.mHasUserAspectRatioSettingsButton;
        this.mHasUserAspectRatioSettingsButton = shouldShowUserAspectRatioSettingsButton(taskInfo.appCompatTaskInfo, taskInfo.baseIntent);
        if (!super.updateCompatInfo(taskInfo, taskListener, z)) {
            return false;
        }
        if (z2 == this.mHasUserAspectRatioSettingsButton) {
            return true;
        }
        updateVisibilityOfViews();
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

    @VisibleForTesting
    public void updateVisibilityOfViews() {
        boolean z = this.mHasUserAspectRatioSettingsButton;
        ShellExecutor shellExecutor = this.mShellExecutor;
        int i = 0;
        int i2 = 1;
        if (!z) {
            UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 = new UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0(i2);
            userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.removeCallbacks(userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0);
            ShellExecutor shellExecutor2 = this.mShellExecutor;
            UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda02 = new UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0(i);
            userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor2.execute(userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda02);
            return;
        }
        UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda03 = new UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0(i2);
        userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor.executeDelayed(userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda03, 500L);
        long disappearTimeMs = getDisappearTimeMs();
        this.mNextButtonHideTimeMs = updateHideTime(disappearTimeMs);
        ShellExecutor shellExecutor3 = this.mShellExecutor;
        UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda04 = new UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0(i);
        userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor3.executeDelayed(userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda04, disappearTimeMs);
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
