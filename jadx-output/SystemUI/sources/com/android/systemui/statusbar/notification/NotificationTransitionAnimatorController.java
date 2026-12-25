package com.android.systemui.statusbar.notification;

import android.content.ComponentName;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.Log;
import android.util.MathUtils;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.window.WindowAnimationState;
import com.android.app.animation.Interpolators;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.util.NotificationJankUtils;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.oplus.systemui.notification.NotificationExtFlag;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.PerformanceUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationTransitionAnimatorController implements ActivityTransitionAnimator.Controller {
    public static final Companion Companion = new Companion();
    private final HeadsUpManager headsUpManager;
    public boolean isCancelled;
    private final InteractionJankMonitor jankMonitor;
    private final ExpandableNotificationRow notification;
    public final String notificationKey;
    private final NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor;
    private final NotificationListContainer notificationListContainer;
    private final Runnable onFinishAnimationCallback;
    public final boolean isLaunching = true;
    private Boolean isFlingToZoomAnimator = Boolean.FALSE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public NotificationTransitionAnimatorController(NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor, NotificationListContainer notificationListContainer, HeadsUpManager headsUpManager, ExpandableNotificationRow expandableNotificationRow, InteractionJankMonitor interactionJankMonitor, Runnable runnable) {
        this.notificationLaunchAnimationInteractor = notificationLaunchAnimationInteractor;
        this.notificationListContainer = notificationListContainer;
        this.headsUpManager = headsUpManager;
        this.notification = expandableNotificationRow;
        this.jankMonitor = interactionJankMonitor;
        this.onFinishAnimationCallback = runnable;
        this.notificationKey = expandableNotificationRow.getKey();
    }

    private final ExpandableNotificationRow getHeadsUpNotificationRow() {
        EntryAdapter entryAdapter = this.notification.getEntryAdapter();
        PipelineEntry parent = entryAdapter != null ? entryAdapter.getParent() : null;
        GroupEntry groupEntry = parent instanceof GroupEntry ? (GroupEntry) parent : null;
        NotificationEntry summary = groupEntry != null ? groupEntry.getSummary() : null;
        if (this.headsUpManager.isHeadsUpEntry(this.notificationKey)) {
            return this.notification;
        }
        if (summary != null && this.headsUpManager.isHeadsUpEntry(summary.getKey())) {
            return summary.getRow();
        }
        return null;
    }

    public final void applyParams(LaunchAnimationParameters launchAnimationParameters) {
        int top;
        ExpandableNotificationRow expandableNotificationRow = this.notification;
        if (launchAnimationParameters == null) {
            ExpandableNotificationRow expandableNotificationRow2 = expandableNotificationRow.mNotificationParent;
            if (expandableNotificationRow2 != null) {
                expandableNotificationRow2.setClipTopAmount(0);
            }
            expandableNotificationRow.setTranslationX(0.0f);
            expandableNotificationRow.mRowEx.resetXTranslation(expandableNotificationRow);
        } else {
            expandableNotificationRow.getClass();
            if (launchAnimationParameters.getVisible() || expandableNotificationRow.mRowEx.getIsZoomAnimating()) {
                PathInterpolator pathInterpolator = (PathInterpolator) Interpolators.FAST_OUT_SLOW_IN;
                float fLerp = MathUtils.lerp(launchAnimationParameters.getStartTranslationZ(), expandableNotificationRow.mNotificationLaunchHeight, pathInterpolator.getInterpolation(launchAnimationParameters.getProgress(50L)));
                expandableNotificationRow.setTranslationZ(fLerp);
                float width = launchAnimationParameters.getWidth() - expandableNotificationRow.getWidth();
                expandableNotificationRow.mRowEx.applyZoomLaunchAnimationParams(launchAnimationParameters, expandableNotificationRow);
                if (!expandableNotificationRow.mRowEx.setZoomExtraWidthForClipping(expandableNotificationRow, launchAnimationParameters.getWidth(), expandableNotificationRow.getWidth())) {
                    expandableNotificationRow.setExtraWidthForClipping(width);
                }
                if (launchAnimationParameters.getStartRoundedTopClipping() <= 0 || expandableNotificationRow.mRowEx.getIsZoomAnimating()) {
                    top = launchAnimationParameters.getTop();
                } else {
                    float interpolation = pathInterpolator.getInterpolation(launchAnimationParameters.getProgress(100L));
                    int startNotificationTop = launchAnimationParameters.getStartNotificationTop();
                    top = (int) Math.min(MathUtils.lerp(startNotificationTop, launchAnimationParameters.getTop(), interpolation), startNotificationTop);
                }
                int bottom = launchAnimationParameters.getBottom() - top;
                expandableNotificationRow.setFinalActualHeight(bottom);
                int notificationParentTop = top - launchAnimationParameters.getNotificationParentTop();
                int startClipTopAmount = launchAnimationParameters.getStartClipTopAmount();
                int iLerp = (int) MathUtils.lerp(startClipTopAmount, 0, launchAnimationParameters.getProgress());
                ExpandableNotificationRow expandableNotificationRow3 = expandableNotificationRow.mNotificationParent;
                if (expandableNotificationRow3 != null) {
                    float translationY = expandableNotificationRow3.getTranslationY();
                    notificationParentTop -= (int) translationY;
                    expandableNotificationRow.mNotificationParent.setTranslationZ(fLerp);
                    expandableNotificationRow.mNotificationParent.setClipTopAmount(Math.min(launchAnimationParameters.getParentStartClipTopAmount(), iLerp + notificationParentTop));
                    expandableNotificationRow.mNotificationParent.setExtraWidthForClipping(width);
                    expandableNotificationRow.mNotificationParent.setMinimumHeightForClipping((int) (Math.max(launchAnimationParameters.getBottom() - r6, (expandableNotificationRow.mNotificationParent.getActualHeight() + translationY) - expandableNotificationRow.mNotificationParent.getClipBottomAmount()) - Math.min(launchAnimationParameters.getTop() - r6, translationY)));
                } else if (startClipTopAmount != 0) {
                    expandableNotificationRow.setClipTopAmount(iLerp);
                }
                expandableNotificationRow.mRowEx.logLaunchAnimationState(launchAnimationParameters, notificationParentTop, expandableNotificationRow.mNotificationParent);
                if (NotificationExtFlag.USE_OPLUS_PHYSICAL) {
                    OplusPhysicsPropertyAnimator.Y_TRANSLATION.setFinalValue(expandableNotificationRow, notificationParentTop);
                } else {
                    expandableNotificationRow.setTranslationY(notificationParentTop);
                }
                float width2 = ((expandableNotificationRow.getWidth() / 2.0f) + expandableNotificationRow.getLocationOnScreen()[0]) - expandableNotificationRow.getTranslationX();
                if (!expandableNotificationRow.mRowEx.setZoomTranslationX(expandableNotificationRow, width2, launchAnimationParameters.getCenterX())) {
                    expandableNotificationRow.setTranslationX(launchAnimationParameters.getCenterX() - width2);
                }
                ((OplusExpandableNotificationRowExImpl) expandableNotificationRow.mRowEx).setRoundness(launchAnimationParameters.getTopCornerRadius() / expandableNotificationRow.getMaxRadius(), launchAnimationParameters.getBottomCornerRadius() / expandableNotificationRow.getMaxRadius());
                expandableNotificationRow.invalidateOutline();
                if (!expandableNotificationRow.mBackgroundNormal.getExt().setExpandAnimationSize(expandableNotificationRow, expandableNotificationRow.mBackgroundNormal, launchAnimationParameters, bottom)) {
                    NotificationBackgroundView notificationBackgroundView = expandableNotificationRow.mBackgroundNormal;
                    int width3 = launchAnimationParameters.getWidth();
                    notificationBackgroundView.mExpandAnimationHeight = bottom;
                    notificationBackgroundView.mExpandAnimationWidth = width3;
                    notificationBackgroundView.invalidate();
                }
            } else if (expandableNotificationRow.getVisibility() == 0) {
                expandableNotificationRow.setVisibility(4);
            }
        }
        this.notificationListContainer.applyLaunchAnimationParams(launchAnimationParameters);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public TransitionAnimator.State createAnimatorState() {
        int clipBottomAmount = this.notification.getClipBottomAmount();
        int bottomOverlap = this.notification.getBottomOverlap();
        if (clipBottomAmount < bottomOverlap) {
            clipBottomAmount = bottomOverlap;
        }
        int iMax = Math.max(0, this.notification.getActualHeight() - clipBottomAmount);
        if (!this.notification.isHeadsUpState()) {
            this.notification.mExpandableViewEx.resetTouchScaleImmediately("remote anim");
        }
        int[] locationOnScreen = this.notification.getLocationOnScreen();
        int topClippingStartLocation = this.notificationListContainer.getTopClippingStartLocation();
        int i = locationOnScreen[1];
        int i2 = topClippingStartLocation - i;
        if (i2 < 0) {
            i2 = 0;
        }
        LaunchAnimationParameters launchAnimationParameters = new LaunchAnimationParameters(i2 > 0 ? 0.0f : this.notification.getTopCornerRadius(), i + i2, locationOnScreen[1] + iMax, this.notification.getBottomCornerRadius(), locationOnScreen[0], this.notification.mRowEx.getIsZoomAnimating() ? locationOnScreen[0] + ((int) (this.notification.getScaleX() * this.notification.getWidth())) : locationOnScreen[0] + this.notification.getWidth());
        Log.d("NotificationLaunchAnimatorController", "createAnimatorState params=" + launchAnimationParameters + ",notification width=" + this.notification.getWidth() + ",scale=" + this.notification.getScaleX() + ",location[0]=" + locationOnScreen[0]);
        launchAnimationParameters.setStartTranslationZ(this.notification.getTranslationZ());
        launchAnimationParameters.setStartNotificationTop(locationOnScreen[1]);
        launchAnimationParameters.setNotificationParentTop(this.notificationListContainer.getViewParentForNotification().getLocationOnScreen()[1]);
        launchAnimationParameters.setStartRoundedTopClipping(i2);
        launchAnimationParameters.setStartClipTopAmount(this.notification.getClipTopAmount());
        if (this.notification.isChildInGroup()) {
            int i3 = topClippingStartLocation - this.notification.getNotificationParent().getLocationOnScreen()[1];
            launchAnimationParameters.setParentStartRoundedTopClipping(i3 >= 0 ? i3 : 0);
            int clipTopAmount = this.notification.getNotificationParent().getClipTopAmount();
            launchAnimationParameters.setParentStartClipTopAmount(clipTopAmount);
            if (clipTopAmount != 0) {
                float translationY = clipTopAmount - this.notification.getTranslationY();
                if (translationY > 0.0f) {
                    launchAnimationParameters.setStartClipTopAmount((int) Math.ceil(translationY));
                }
            }
        }
        return launchAnimationParameters;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
        return super.customApplyStateToWindow(animatedSurface, state, f, syncRtSurfaceTransactionApplier, matrix, view);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ ComponentName getComponent() {
        return super.getComponent();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCouiInterpolators() {
        return super.getCouiInterpolators();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ float[] getCouiSpringConfig() {
        return super.getCouiSpringConfig();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCustomInterpolators() {
        return super.getCustomInterpolators();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.SpringParams getCustomSpringParams() {
        return super.getCustomSpringParams();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.SpringTimings getCustomSpringTimings() {
        return super.getCustomSpringTimings();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ TransitionAnimator.Timings getCustomTimings() {
        return super.getCustomTimings();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getForceDrawHole() {
        return super.getForceDrawHole();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getForceUseWindowCorner() {
        return super.getForceUseWindowCorner();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getManagesLaunchWindowLayerLocally() {
        return super.getManagesLaunchWindowLayerLocally();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ View getOpeningWindowSyncView() {
        return super.getOpeningWindowSyncView();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ SurfaceControl getShadeSurfaceControl() {
        return super.getShadeSurfaceControl();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getSkipAppWindowFadeIn() {
        return super.getSkipAppWindowFadeIn();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ PointF getStartVelocity() {
        return super.getStartVelocity();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public ViewGroup getTransitionContainer() {
        return (ViewGroup) this.notification.getRootView();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
        return super.getTransitionCookie();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ WindowAnimationState getWindowAnimatorState() {
        return super.getWindowAnimatorState();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean getWindowFadeInAfterDrawable() {
        return super.getWindowFadeInAfterDrawable();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ Bundle getZoomBundle() {
        return super.getZoomBundle();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public Boolean isFlingToZoomAnimator() {
        return this.isFlingToZoomAnimator;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return this.isLaunching;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
        return super.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
        return super.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onIntentStarted(boolean z) {
        String strM = PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("onIntentStarted(willAnimate=", ") isCancelled=", z, this.isCancelled);
        if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
            Log.d("NotificationLaunchAnimatorController", strM);
        }
        if (this.isCancelled) {
            return;
        }
        if (!Intrinsics.areEqual(isFlingToZoomAnimator(), Boolean.TRUE)) {
            this.notificationLaunchAnimationInteractor.setIsLaunchAnimationRunning(z);
        }
        this.notification.setLaunchAnimationRunning(z);
        this.notification.mRowEx.setWillLaunchActivity(false);
        if (z) {
            return;
        }
        removeHun(strM, true);
        Runnable runnable = this.onFinishAnimationCallback;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public void onTransitionAnimationCancelled(Boolean bool) {
        if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
            Log.d("NotificationLaunchAnimatorController", "onLaunchAnimationCancelled()");
        }
        this.isCancelled = true;
        NotificationJankUtils.gfxClickSceneJudgeEnd(this.notification.getContext());
        ExpandableNotificationRow expandableNotificationRow = this.notification;
        expandableNotificationRow.mRowEx.resetNotificationForZoom(expandableNotificationRow);
        this.notificationLaunchAnimationInteractor.setIsLaunchAnimationRunning(false);
        this.notification.setLaunchAnimationRunning(false);
        ((OplusExpandableNotificationRowExImpl) this.notification.mRowEx).restoreRoundness();
        if (this.notification.isHeadsUpState() && this.notification.mPinnedStatus.isPinned()) {
            this.notification.mRowEx.setBoostFrameRate(false);
        }
        removeHun("onLaunchAnimationCancelled()", true);
        Runnable runnable = this.onFinishAnimationCallback;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
            Log.d("NotificationLaunchAnimatorController", "onLaunchAnimationEnd()");
        }
        NotificationJankUtils.gfxClickSceneJudgeEnd(this.notification.getContext());
        ExpandableNotificationRow expandableNotificationRow = this.notification;
        expandableNotificationRow.mRowEx.resetNotificationForZoom(expandableNotificationRow);
        this.jankMonitor.end(16);
        this.notification.setExpandAnimationRunning(false);
        this.notificationLaunchAnimationInteractor.setIsLaunchAnimationRunning(false);
        this.notification.setLaunchAnimationRunning(false);
        this.notificationListContainer.setExpandingNotification(null);
        applyParams(null);
        ((OplusExpandableNotificationRowExImpl) this.notification.mRowEx).restoreRoundness();
        if (this.notification.isHeadsUpState() && this.notification.mPinnedStatus.isPinned()) {
            this.notification.mRowEx.setBoostFrameRate(false);
        }
        removeHun("onLaunchAnimationEnd()", false);
        Runnable runnable = this.onFinishAnimationCallback;
        if (runnable != null) {
            runnable.run();
        }
        OplusSysUiSchedMgr.Companion.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.NOTIFICATION_CLICK);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
        super.onTransitionAnimationEndStateCustom(state);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        LaunchAnimationParameters launchAnimationParameters = (LaunchAnimationParameters) state;
        launchAnimationParameters.setProgress(f);
        launchAnimationParameters.setLinearProgress(f2);
        applyParams(launchAnimationParameters);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
        super.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        OplusSysUiSchedMgr.Companion.getInstance().requestSysResource(OplusSysUiSchedMgr.UafSceneEvent.NOTIFICATION_CLICK);
        ExpandableNotificationRow expandableNotificationRow = this.notification;
        NotificationJankUtils.gfxClickSceneJudgeBegin(this.notification.getContext(), expandableNotificationRow.mPinnedStatus.isPinned() ? 1 : expandableNotificationRow.mOnKeyguard ? 0 : 2);
        PerformanceUtils.notifyAnimationNotification();
        this.notification.setExpandAnimationRunning(true);
        this.notificationListContainer.setExpandingNotification(this.notification);
        ExpandableNotificationRow expandableNotificationRow2 = this.notification;
        expandableNotificationRow2.mRowEx.onZoomTransitionAnimationStart(expandableNotificationRow2);
        ((OplusExpandableNotificationRowExImpl) this.notification.mRowEx).saveRoundness();
        if (this.notification.isHeadsUpState() && this.notification.mPinnedStatus.isPinned()) {
            this.notification.mRowEx.setBoostFrameRate(true);
        }
        this.jankMonitor.begin(this.notification, 16);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
        super.onTransitionAnimationStartQs(z, animatedSurface, function1);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public /* bridge */ /* synthetic */ void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
        super.onTransitionAnimationStartWithWindow(z, animatedSurface);
    }

    public final void removeHun(String str, boolean z) {
        ExpandableNotificationRow headsUpNotificationRow = getHeadsUpNotificationRow();
        if (headsUpNotificationRow == null) {
            return;
        }
        this.notification.setTag(R.id.is_clicked_heads_up_tag, z ? Boolean.TRUE : null);
        this.headsUpManager.removeNotification(headsUpNotificationRow.getKey(), true, z, str);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public void setFlingToZoomAnimator(Boolean bool) {
        this.isFlingToZoomAnimator = bool;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
    public void setTransitionContainer(ViewGroup viewGroup) {
    }
}
