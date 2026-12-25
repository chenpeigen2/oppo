package com.android.systemui.statusbar.notification.row;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.IndentingPrintWriter;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.statusbar.notification.LaunchAnimationParameters;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManager;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusExpandableNotificationRowEx extends OplusActivatableNotificationViewEx {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ExpandedAnimationStateListener {
    }

    void addGroupExpandAnimationListener(ExpandedAnimationStateListener expandedAnimationStateListener);

    void applyZoomLaunchAnimationParams(LaunchAnimationParameters launchAnimationParameters, ExpandableNotificationRow expandableNotificationRow);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    /* bridge */ /* synthetic */ default void bind(View view) {
        super.bind(view);
    }

    default void boostFrameRate(Animator animator) {
    }

    default Bundle calculateFlexibleWindowBounds(ExpandableNotificationRow expandableNotificationRow, boolean z, boolean z2) {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default boolean childNeedsClipping(View view) {
        return super.childNeedsClipping(view);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    /* bridge */ /* synthetic */ default void drawNotificationSpotLightIfInstalled(ActivatableNotificationView activatableNotificationView, Canvas canvas) {
        super.drawNotificationSpotLightIfInstalled(activatableNotificationView, canvas);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void dump(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        super.dump(indentingPrintWriter, strArr);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void executeRunnableAnimationFinish(Runnable runnable) {
        super.executeRunnableAnimationFinish(runnable);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getActualClipHeight();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ StateFlow getActualHeight();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getAnimationCornerRadius();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getBlurRadio();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default int getCachedIntrinsicHeight() {
        return super.getCachedIntrinsicHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getCapsuleProgress();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getClipWidth();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getColorTransitionProgress();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ Object getCurrentClipWidthSource();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default Drawable getCustomBackground(Context context) {
        return super.getCustomBackground(context);
    }

    default Animator getDismissAlphaViewAnimator(Animator animator) {
        return null;
    }

    ImageView getDragView();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* bridge */ /* synthetic */ default Path getExtButtonClipPath(View view) {
        return super.getExtButtonClipPath(view);
    }

    default int getExtButtonExtraHeight(ExpandableNotificationRow expandableNotificationRow) {
        return 0;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getGroupExpandContentAlpha();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getGroupExpandHeaderAlpha();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getGroupExpansionProgress();

    boolean getHasHandleDownEventAnim();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ float getImmersiveProgress();

    default boolean getIsNonblockableCustom() {
        EntryAdapter entryAdapter;
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) getView();
        return (expandableNotificationRow == null || (entryAdapter = expandableNotificationRow.getEntryAdapter()) == null || entryAdapter.isBlockable()) ? false : true;
    }

    default boolean getIsZoomAnimating() {
        return false;
    }

    default boolean getIsZoomBackUpHeadsUp() {
        return false;
    }

    default Drawable getKeyguardStackingBlurDrawableForOverlay() {
        return null;
    }

    default int getKeyguardStackingMaskCurrentAlpha() {
        return 0;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ MaterialColorMode getMaterialColorMode();

    int getMaxExpandedHeightCustom();

    int getMaxSmallHeightCustom();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    /* bridge */ /* synthetic */ default int getNormalColor(Context context) {
        return super.getNormalColor(context);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    /* synthetic */ NotificationBackgroundView getNotiBgView();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default NotificationBackgroundView getNotificationBackgroundView() {
        return super.getNotificationBackgroundView();
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ NotificationBlurMode getNotificationBlurMode();

    default View.OnClickListener getOnClickListener() {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ boolean getOplusStyle();

    String getPackageFromPendingIntent(ExpandableNotificationRow expandableNotificationRow);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ OplusExpandableViewProxy getProxy();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* bridge */ /* synthetic */ default void getRoundedRectPath(int i, int i2, int i3, int i4, float[] fArr, Path path, boolean z) {
        super.getRoundedRectPath(i, i2, i3, i4, fArr, path, z);
    }

    boolean getShouldEncrypted();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    /* synthetic */ boolean getSkipNotificationSpotLightForCapture();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getTargetClipHeight();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getTargetClipWidth();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ int getTargetShowHeight();

    boolean getUseZoomRadius();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    /* synthetic */ View getView();

    long getWillLaunchTimestamp();

    float getZoomBottomRadius();

    default Bundle getZoomBundle() {
        return null;
    }

    TransitionAnimator.Interpolators getZoomInterpolators(ExpandableNotificationRow expandableNotificationRow);

    float getZoomTopRadius();

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    /* bridge */ /* synthetic */ default void initRowBg(NotificationBackgroundView notificationBackgroundView) {
        super.initRowBg(notificationBackgroundView);
    }

    default boolean isAllowResetTranslation(NotificationMenuRowPlugin notificationMenuRowPlugin) {
        return true;
    }

    default boolean isExpandAnimatorRunning(ExpandableNotificationRow expandableNotificationRow) {
        return false;
    }

    void logLaunchAnimationState(LaunchAnimationParameters launchAnimationParameters, int i, ExpandableNotificationRow expandableNotificationRow);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* bridge */ /* synthetic */ default boolean noChangeClipPath(View view, ExpandableOutlineView expandableOutlineView) {
        return super.noChangeClipPath(view, expandableOutlineView);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void onDispatchTouchEvent(MotionEvent motionEvent) {
        super.onDispatchTouchEvent(motionEvent);
    }

    default void onExtButtonActualHeightChanged(ExpandableNotificationRow expandableNotificationRow) {
    }

    void onFinishInflate(ExpandableNotificationRow expandableNotificationRow);

    default void onKeyguardChanged(ExpandableNotificationRow expandableNotificationRow, boolean z) {
    }

    void onNotificationUnfold(NotificationEntry notificationEntry, boolean z);

    void onZoomTransitionAnimationStart(ExpandableNotificationRow expandableNotificationRow);

    void overlayChildContainerInflateFactory(ViewStub viewStub);

    boolean post(Runnable runnable);

    default void prepareExtButtonForGroupExpansion(ExpandableNotificationRow expandableNotificationRow, boolean z) {
    }

    void removeGroupExpandAnimationListener(ExpandedAnimationStateListener expandedAnimationStateListener);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* bridge */ /* synthetic */ default boolean requestBottomRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestBottomRoundness(f, sourceType, z);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* bridge */ /* synthetic */ default boolean requestTopRoundness(float f, SourceType sourceType, boolean z) {
        return super.requestTopRoundness(f, sourceType, z);
    }

    void resetNotificationForZoom(ExpandableNotificationRow expandableNotificationRow);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void resetTouchScaleImmediately(String str) {
        super.resetTouchScaleImmediately(str);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void resetViewState(ExpandableViewState expandableViewState) {
        super.resetViewState(expandableViewState);
    }

    void resetXTranslation(ExpandableNotificationRow expandableNotificationRow);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void setActualHeight(int i) {
        super.setActualHeight(i);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void setAlpha(float f) {
        super.setAlpha(f);
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setAnimationCornerRadius(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setBlurRadio(float f);

    void setBoostFrameRate(boolean z);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setCapsuleProgress(float f);

    void setChildrenExpandedAnimating(boolean z);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setClipWidth(int i);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setColorTransitionProgress(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setCurrentClipWidthSource(Object obj);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setGroupExpandContentAlpha(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setGroupExpandHeaderAlpha(float f);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setGroupExpansionProgress(float f);

    void setHasHandleDownEventAnim(boolean z);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setHasMetaBall(boolean z);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setImmersiveProgress(float f);

    default void setIsZoomAnimating(boolean z) {
    }

    default void setIsZoomBackUpHeadsUp(boolean z) {
    }

    default void setJustClicked(boolean z) {
    }

    void setKeepGone(boolean z);

    default void setLabelKey(String str, NotificationChildrenContainer notificationChildrenContainer, ViewStub viewStub) {
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setMaterialColorMode(MaterialColorMode materialColorMode);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    /* synthetic */ void setNotiBgView(NotificationBackgroundView notificationBackgroundView);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setNotificationBlurMode(NotificationBlurMode notificationBlurMode);

    void setNotificationTime(NotificationContentView notificationContentView, NotificationEntry notificationEntry);

    default void setOplusMcsBg(NotificationEntry notificationEntry, NotificationBackgroundView notificationBackgroundView) {
    }

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setProxy(OplusExpandableViewProxy oplusExpandableViewProxy);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* synthetic */ void setSkipClipForCapture(boolean z);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx
    /* synthetic */ void setSkipNotificationSpotLightForCapture(boolean z);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setTargetClipHeight(int i);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setTargetClipWidth(int i);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* synthetic */ void setTargetShowHeight(int i);

    default void setTransitionAlpha(float f) {
    }

    void setTranslationX(float f, ExpandableNotificationRow expandableNotificationRow);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx
    /* bridge */ /* synthetic */ default void setTranslationY(float f) {
        super.setTranslationY(f);
    }

    void setUseZoomRadius(ExpandableNotificationRow expandableNotificationRow, boolean z);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableViewEx, com.oplusos.systemui.common.BaseViewBinder
    /* synthetic */ void setView(View view);

    default void setWillLaunchActivity(boolean z) {
    }

    void setWillLaunchTimestamp(long j);

    default void setZoomBundle(Bundle bundle) {
    }

    boolean setZoomExtraWidthForClipping(ExpandableNotificationRow expandableNotificationRow, int i, int i2);

    boolean setZoomTranslationX(ExpandableNotificationRow expandableNotificationRow, float f, float f2);

    @Override // com.android.systemui.statusbar.notification.row.OplusActivatableNotificationViewEx, com.android.systemui.statusbar.notification.row.OplusExpandableOutlineViewEx
    /* bridge */ /* synthetic */ default boolean shouldClipBackgroundView(View view) {
        return super.shouldClipBackgroundView(view);
    }

    default boolean shouldUpdateBackgroundWhenRemove(NotificationChildrenContainer notificationChildrenContainer) {
        return false;
    }

    default boolean snapBackIfNeeded(ExpandableNotificationRow expandableNotificationRow) {
        return false;
    }

    default void updateContentHeight(NotificationContentView notificationContentView, int i, int i2) {
    }

    void updateDragViewLocation(ImageView imageView, int i, ExpandableNotificationRow expandableNotificationRow);

    void updateDragViewState(ExpandableNotificationRow expandableNotificationRow);

    default void updateExpandButtons(NotificationContentView notificationContentView, boolean z) {
    }

    default void updateExtButton(ExpandableNotificationRow expandableNotificationRow) {
    }

    void updateLayoutExpanded(boolean z, boolean z2, GroupExpansionManager groupExpansionManager, EntryAdapter entryAdapter);

    void updateLayoutExpanded(boolean z, boolean z2, GroupExpansionManager groupExpansionManager, NotificationEntry notificationEntry);

    default void updateSnoozeItem(NotificationMenuRowPlugin notificationMenuRowPlugin) {
    }

    default void setTranslationY(float f, ExpandableNotificationRow expandableNotificationRow) {
    }
}
