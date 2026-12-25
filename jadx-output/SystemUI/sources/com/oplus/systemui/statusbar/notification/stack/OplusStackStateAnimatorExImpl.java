package com.oplus.systemui.statusbar.notification.stack;

import android.os.Bundle;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.SwipeHelper;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.notification.stackednotification.NotificationGroupSplitEx;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.notification.OplusPhysicsInterpolator;
import com.android.systemui.statusbar.notification.OplusPhysicsProperty;
import com.android.systemui.statusbar.notification.PhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.mergeanimator.OplusMergedAnimator;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.OplusExpandableViewEx;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.OplusStackStateAnimatorEx;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.base.LockScreenNotificationKotlinExKt;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleCardControl;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainer;
import com.oplus.systemui.notification.lockscreen.config.CapsuleConfig;
import com.oplus.systemui.notification.lockscreen.effect.ExtStateAnimParams;
import com.oplus.systemui.notification.lockscreen.effect.ExtStateAnimSinkingParams;
import com.oplus.systemui.notification.stackednotification.NotificationGroupSplitExImpl;
import com.oplus.systemui.statusbar.notification.stack.OplusExpandableViewStateExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusStackStateAnimatorExImpl extends OplusStackStateAnimatorEx {
    private static final String TAG = "OplusStackStateAnimatorExImpl";
    private final Lazy capsuleCardController;
    private final Lazy capsuleContainer;
    private final Lazy keyguardStateController;
    private final Lazy lockScreenExtStateController;
    private final Lazy notificationGroupSplit;
    private final Lazy nsslController;
    private final OplusLockscreenShadeTransitionControllerEx shadeTransitionControllerEx;
    public static final Companion Companion = new Companion();
    private static final COUISpringInterpolator CAPSULE_TO_STACK_INTERPOLATOR = new COUISpringInterpolator(0.8d, 0.15d);
    private static final COUISpringInterpolator EXT_BUTTON_ADD_REMOVE_HEIGHT_SPRING = new COUISpringInterpolator(0.45d, 0.0d);
    private static final kotlin.Lazy enableMergeAnimator$delegate = LazyKt__LazyJVMKt.lazy(new OplusStackStateAnimatorExImpl$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final boolean getEnableMergeAnimator() {
            return ((Boolean) OplusStackStateAnimatorExImpl.enableMergeAnimator$delegate.getValue()).booleanValue();
        }

        public static boolean hasType(int i, long j) {
            return (j & (1 << i)) != 0;
        }
    }

    public OplusStackStateAnimatorExImpl(OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6) {
        this.shadeTransitionControllerEx = oplusLockscreenShadeTransitionControllerEx;
        this.nsslController = lazy;
        this.lockScreenExtStateController = lazy2;
        this.notificationGroupSplit = lazy3;
        this.capsuleCardController = lazy4;
        this.capsuleContainer = lazy5;
        this.keyguardStateController = lazy6;
    }

    public static void clearCustomInterpolator(AnimationProperties animationProperties) {
        animationProperties.removeCustomInterpolator(View.ALPHA);
        animationProperties.removeCustomInterpolator(View.SCALE_X);
        animationProperties.removeCustomInterpolator(View.SCALE_Y);
        animationProperties.removeCustomInterpolator(View.TRANSLATION_Y);
        animationProperties.removeCustomInterpolator(ExpandableView.HEIGHT_PROPERTY.getProperty());
        OplusExpandableViewStateExImpl.Companion companion = OplusExpandableViewStateExImpl.Companion;
        animationProperties.removeCustomInterpolator(companion.getCLIP_WIDTH_PROPERTY().getProperty());
        animationProperties.removeCustomInterpolator(companion.getGROUP_EXPANSION_PROGRESS_PROPERTY().getProperty());
        animationProperties.removeCustomInterpolator(companion.getGROUP_EXPAND_HEADER_ALPHA_PROPERTY().getProperty());
        animationProperties.removeCustomInterpolator(companion.getGROUP_EXPAND_CONTENT_ALPHA_PROPERTY().getProperty());
    }

    public static void initMergedAnimator(AnimationProperties animationProperties, OplusPhysicsProperty oplusPhysicsProperty, int i) {
        Interpolator customInterpolator = animationProperties.getCustomInterpolator(oplusPhysicsProperty.getProperty());
        OplusPhysicsInterpolator oplusPhysicsInterpolator = customInterpolator instanceof OplusPhysicsInterpolator ? (OplusPhysicsInterpolator) customInterpolator : null;
        OplusMergedAnimator oplusMergedAnimatorEnsureMergedAnimator = OplusMergedAnimator.Companion.ensureMergedAnimator(oplusPhysicsInterpolator != null ? (float) oplusPhysicsInterpolator.getBounce() : 0.11f, oplusPhysicsInterpolator != null ? (float) oplusPhysicsInterpolator.getResponse() : 0.3f, animationProperties.delay);
        int animationType = oplusMergedAnimatorEnsureMergedAnimator.getAnimationType();
        if ((animationType == 100 && i == 99) || ((i == 100 && animationType == 99) || ((animationType == 19 && i == 18) || ((i == 19 && animationType == 18) || ((animationType == 20 && i == 21) || ((i == 20 && animationType == 21) || ((animationType == 22 && i == 23) || (i == 22 && animationType == 23)))))))) {
            oplusMergedAnimatorEnsureMergedAnimator.updateStartAndEndValue(oplusMergedAnimatorEnsureMergedAnimator.currProgress, oplusMergedAnimatorEnsureMergedAnimator.getEndValue() != 0.0f ? 0.0f : 1.0f);
        } else if (animationType != i || -1 == i) {
            oplusMergedAnimatorEnsureMergedAnimator.updateStartAndEndValue(0.0f, 1.0f);
        } else {
            oplusMergedAnimatorEnsureMergedAnimator.updateStartAndEndValue(oplusMergedAnimatorEnsureMergedAnimator.currProgress, oplusMergedAnimatorEnsureMergedAnimator.endValue);
        }
        oplusMergedAnimatorEnsureMergedAnimator.setAnimationType(i);
    }

    public static void kgNotifiCenterTransitionCustomInterpolator(AnimationProperties animationProperties, int i, int i2, boolean z) {
        ExtStateAnimParams.StackToNtfCenter stackToNtfCenter = ExtStateAnimParams.StackToNtfCenter.INSTANCE;
        animationProperties.duration = stackToNtfCenter.getTIME().get().longValue();
        OplusPhysicsInterpolator yInterpolator = ExtStateAnimSinkingParams.StackToNtfCenterTYLevelParams.INSTANCE.getYInterpolator(i2, i, z);
        animationProperties.setCustomInterpolator(View.TRANSLATION_Y, yInterpolator);
        animationProperties.setCustomInterpolator(ExpandableView.HEIGHT_PROPERTY.getProperty(), yInterpolator);
        Interpolator interpolator = ExtStateAnimParams.INSTANCE.toInterpolator(stackToNtfCenter.getSCALE());
        animationProperties.setCustomInterpolator(View.SCALE_X, interpolator);
        animationProperties.setCustomInterpolator(View.SCALE_Y, interpolator);
    }

    public static void loadDefaultTYLevelInterpolator$default(OplusStackStateAnimatorExImpl oplusStackStateAnimatorExImpl, int i, AnimationProperties animationProperties, ExpandableView expandableView, int i2) {
        OplusPhysicsInterpolator yInterpolator = ExtStateAnimSinkingParams.DefaultTYLevelParams.INSTANCE.getYInterpolator(i2, i, false);
        if (expandableView instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
            if (expandableNotificationRow.mIsSummaryWithChildren && expandableNotificationRow.isGroupExpanded()) {
                List<ExpandableNotificationRow> attachedChildren = expandableNotificationRow.getAttachedChildren();
                if (attachedChildren != null && attachedChildren.size() == 1) {
                    yInterpolator = new OplusPhysicsInterpolator(0.0d, yInterpolator.getResponse(), null);
                }
                animationProperties.setCustomInterpolator(ExpandableView.HEIGHT_PROPERTY.getProperty(), yInterpolator);
            }
        }
        animationProperties.setCustomInterpolator(View.TRANSLATION_Y, yInterpolator);
    }

    public static void notificationGroupExpansionInterpolator$default(OplusStackStateAnimatorExImpl oplusStackStateAnimatorExImpl, AnimationProperties animationProperties, ExpandableView expandableView, OplusPhysicsInterpolator oplusPhysicsInterpolator, int i) {
        boolean z = (i & 4) == 0;
        if ((i & 8) != 0) {
            oplusPhysicsInterpolator = null;
        }
        if (expandableView instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
            ((NotificationGroupSplitExImpl) oplusStackStateAnimatorExImpl.notificationGroupSplit.get()).notificationGroupExpansionInterpolator(animationProperties, expandableNotificationRow.mIsSummaryWithChildren ? expandableNotificationRow.mChildrenExpanded : false, z, oplusPhysicsInterpolator);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackStateAnimatorEx
    public void applyAnimFilterAdditional(long j, AnimationFilter animationFilter) {
        Companion.getClass();
        if (Companion.hasType(10, j)) {
            animationFilter.animateAlpha = false;
        }
    }

    public final void applyCapsuleHandoffStartVelocity(AnimationProperties animationProperties) {
        Interpolator customInterpolator = animationProperties.getCustomInterpolator(View.TRANSLATION_Y);
        OplusPhysicsInterpolator oplusPhysicsInterpolator = customInterpolator instanceof OplusPhysicsInterpolator ? (OplusPhysicsInterpolator) customInterpolator : null;
        if (oplusPhysicsInterpolator == null) {
            return;
        }
        Bundle extra = ((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) this.lockScreenExtStateController.get()).getExtStateEvent().getValue()).getExtra();
        oplusPhysicsInterpolator.setStartVelocity(extra != null ? ILockScreenExtStateController.ExtStateEvent.Companion.getStartVelocity(extra) : null);
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackStateAnimatorEx
    public boolean applyWithoutAnimation(ExpandableView expandableView, ExpandableViewState expandableViewState) {
        if (!(expandableView instanceof NotificationShelf) && expandableView != null && expandableView.getVisibility() == 4 && expandableViewState != null && expandableViewState.hidden) {
            OplusExpandableViewEx oplusExpandableViewEx = expandableView.mExpandableViewEx;
            if ((oplusExpandableViewEx != null ? oplusExpandableViewEx.getProxy() : null) == null) {
                expandableViewState.applyToView(expandableView);
                return true;
            }
        }
        if (expandableView != null && expandableView.getVisibility() == 0 && expandableViewState != null && expandableViewState.hidden) {
            OplusExpandableViewEx oplusExpandableViewEx2 = expandableView.mExpandableViewEx;
            if ((oplusExpandableViewEx2 != null ? oplusExpandableViewEx2.getProxy() : null) == null && !((ILockScreenExtStateController) this.lockScreenExtStateController.get()).isStackState()) {
                if (((CapsuleCardControl) this.capsuleCardController.get()).isStaticShowIng()) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("applyWithoutAnimation: ", LockScreenNotificationKotlinExKt.getLogKey(expandableView), ", isStaticShowIng", "OplusStackStateAnimatorExImpl-->", "SystemUi--Notification");
                    }
                    expandableView.setVisibility(4);
                    expandableViewState.cancelAnimations(expandableView);
                    expandableViewState.applyToView(expandableView);
                    return true;
                }
                if (((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mShowing && !((NotificationCapsuleContainer) this.capsuleContainer.get()).isBindToStackView()) {
                    boolean z = expandableView.getTag(OplusExpandableViewStateExImpl.Companion.getCLIP_WIDTH_PROPERTY().getAnimatorTag()) != null;
                    PhysicsPropertyAnimator.Companion companion = PhysicsPropertyAnimator.Companion;
                    boolean z2 = expandableView.getTag(R.id.translation_y_animator_tag) != null;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("clipWAnimating: ", ", transYAnimation:", "OplusStackStateAnimatorExImpl-->", z, z2));
                    }
                    if (z && !z2) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("applyWithoutAnimation: ", LockScreenNotificationKotlinExKt.getLogKey(expandableView), ", onlyClipWAnimating", "OplusStackStateAnimatorExImpl-->", "SystemUi--Notification");
                        }
                        expandableView.setVisibility(4);
                        expandableViewState.cancelAnimations(expandableView);
                        expandableViewState.applyToView(expandableView);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackStateAnimatorEx
    public long calculateChildAnimationDelayEx(long j, long j2, ExpandableView expandableView, ExpandableViewState expandableViewState, int i) {
        Companion.getClass();
        if (Companion.hasType(10, j2)) {
            NotificationGroupSplitEx notificationGroupSplitEx = (NotificationGroupSplitEx) DependencyEx.sDependency.getDependency(NotificationGroupSplitEx.class);
            int i2 = notificationGroupSplitEx.expandRowIndex;
            long expandGroupMaxDelay = notificationGroupSplitEx.getExpandGroupMaxDelay(expandableView);
            if (i >= i2) {
                if (i != i2) {
                    return Math.max(expandGroupMaxDelay, Math.max(j, notificationGroupSplitEx.maxDelay));
                }
                if (expandableView instanceof ExpandableNotificationRow) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
                    if (expandableNotificationRow.mIsSummaryWithChildren && !expandableNotificationRow.mChildrenExpanded) {
                        return Math.max(expandGroupMaxDelay, Math.max(j, notificationGroupSplitEx.maxDelay));
                    }
                }
            }
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    @Override // com.android.systemui.statusbar.notification.stack.OplusStackStateAnimatorEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long calculateChildAnimationDelayForStacked(int r4, com.android.systemui.statusbar.notification.stack.ExpandableViewState r5, com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r6) {
        /*
            r3 = this;
            r3 = 18
            r0 = 0
            if (r4 == r3) goto L59
            r3 = 19
            if (r4 == r3) goto Lf
            r3 = 23
            if (r4 == r3) goto L59
            goto L73
        Lf:
            kotlin.sequences.Sequence r3 = com.android.systemui.util.ConvenienceExtensionsKt.getChildren(r6)
            com.oplus.systemui.statusbar.notification.stack.OplusStackStateAnimatorExImpl$initAnimationCustomInterpolator$$inlined$filterIsInstance$1 r4 = com.oplus.systemui.statusbar.notification.stack.OplusStackStateAnimatorExImpl$initAnimationCustomInterpolator$$inlined$filterIsInstance$1.INSTANCE$1
            kotlin.sequences.Sequence r3 = kotlin.sequences.SequencesKt___SequencesKt.filter(r3, r4)
            java.util.Iterator r3 = r3.iterator()
            r4 = -1
            r6 = 0
        L1f:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r3.next()
            if (r6 < 0) goto L37
            com.android.systemui.statusbar.notification.row.ExpandableView r2 = (com.android.systemui.statusbar.notification.row.ExpandableView) r2
            boolean r2 = r2.isVisibleToUser()
            if (r2 == 0) goto L34
            r4 = r6
        L34:
            int r6 = r6 + 1
            goto L1f
        L37:
            kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow()
            r3 = 0
            throw r3
        L3c:
            com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx r3 = r5.mExpandableViewStateEx
            int r3 = r3.getNotGoneIndexWithOutChildren()
            int r4 = r4 - r3
            long r3 = (long) r4
            com.oplus.systemui.notification.lockscreen.effect.ExtStateAnimParams$StackToCapsule r5 = com.oplus.systemui.notification.lockscreen.effect.ExtStateAnimParams.StackToCapsule.INSTANCE
            com.oplusos.systemui.common.olivelink.Scalar r5 = r5.getDELAY_FOR_CAPSULE_STACK_SWIPE()
            java.lang.Number r5 = r5.get()
            long r5 = r5.longValue()
            long r5 = r5 * r3
            int r3 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r3 >= 0) goto L58
            goto L73
        L58:
            return r5
        L59:
            com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx r3 = r5.mExpandableViewStateEx
            int r3 = r3.getNotGoneIndexWithOutChildren()
            long r3 = (long) r3
            com.oplus.systemui.notification.lockscreen.effect.ExtStateAnimParams$StackToCapsule r5 = com.oplus.systemui.notification.lockscreen.effect.ExtStateAnimParams.StackToCapsule.INSTANCE
            com.oplusos.systemui.common.olivelink.Scalar r5 = r5.getDELAY_FOR_CAPSULE_STACK_SWIPE()
            java.lang.Number r5 = r5.get()
            long r5 = r5.longValue()
            long r5 = r5 * r3
            int r3 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r3 >= 0) goto L74
        L73:
            return r0
        L74:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.stack.OplusStackStateAnimatorExImpl.calculateChildAnimationDelayForStacked(int, com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout):long");
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackStateAnimatorEx
    public void handleRemoveTransientContainer(NotificationStackScrollLayout notificationStackScrollLayout, ExpandableView expandableView, ArrayList<ExpandableView> arrayList) {
        if (((SwipeHelper) ((NotificationStackScrollLayoutController) this.nsslController.get()).getNotificationListContainer().getSwipeActionHelper()).mDismissPendingMap.containsKey(expandableView)) {
            return;
        }
        arrayList.add(expandableView);
    }

    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0329  */
    @Override // com.android.systemui.statusbar.notification.stack.OplusStackStateAnimatorEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initAnimationCustomInterpolator(com.android.systemui.statusbar.notification.row.ExpandableView r11, com.android.systemui.statusbar.notification.stack.AnimationProperties r12, long r13, com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r15) {
        /*
            Method dump skipped, instructions count: 1068
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.stack.OplusStackStateAnimatorExImpl.initAnimationCustomInterpolator(com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.stack.AnimationProperties, long, com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout):void");
    }

    public final void loadSinkingCustomInterpolator(int i, AnimationProperties animationProperties, ExpandableView expandableView, ExtStateAnimSinkingParams.SinkingLevelParam sinkingLevelParam, int i2, boolean z) {
        updatHeightAndWidthInterpolator(i, animationProperties, expandableView, i2);
        Property property = View.SCALE_X;
        COUISpringInterpolator cOUISpringInterpolator = CAPSULE_TO_STACK_INTERPOLATOR;
        animationProperties.setCustomInterpolator(property, cOUISpringInterpolator);
        animationProperties.setCustomInterpolator(View.SCALE_Y, cOUISpringInterpolator);
        animationProperties.duration = sinkingLevelParam.getTIME().get().longValue();
        Property property2 = View.ALPHA;
        ExtStateAnimParams extStateAnimParams = ExtStateAnimParams.INSTANCE;
        animationProperties.setCustomInterpolator(property2, extStateAnimParams.toInterpolator(sinkingLevelParam.getALPHA()));
        if (z && expandableView.isSummaryWithChildren() && expandableView.areChildrenExpanded()) {
            animationProperties.setCustomInterpolator(ExpandableView.HEIGHT_PROPERTY.getProperty(), animationProperties.getCustomInterpolator(View.TRANSLATION_Y));
        } else {
            animationProperties.setCustomInterpolator(ExpandableView.HEIGHT_PROPERTY.getProperty(), extStateAnimParams.toInterpolator(sinkingLevelParam.getHEIGHT()));
        }
        OplusExpandableViewStateExImpl.Companion companion = OplusExpandableViewStateExImpl.Companion;
        animationProperties.setCustomInterpolator(companion.getBLUR_RADIO_PROPERTY().getProperty(), extStateAnimParams.toInterpolator(sinkingLevelParam.getBLUR()));
        animationProperties.setCustomInterpolator(companion.getANIMATION_CORNER_RADIUS_PROPERTY().getProperty(), extStateAnimParams.toInterpolator(sinkingLevelParam.getCORNER_RADIUS()));
        Property property3 = companion.getANIMATION_CAPSULE_PROGRESS_PROPERTY().getProperty();
        CapsuleConfig.INSTANCE.getClass();
        animationProperties.setCustomInterpolator(property3, CapsuleConfig.isLightOs ? extStateAnimParams.toInterpolator(ExtStateAnimParams.LightOSAnimParams.INSTANCE.getCAPSULE_TO_STACK_ALPHA()) : new LinearInterpolator());
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusStackStateAnimatorEx
    public void recordExpansionAnimState(ArrayList<NotificationStackScrollLayout.AnimationEvent> arrayList) {
        ((NotificationGroupSplitExImpl) this.notificationGroupSplit.get()).recordExpansionAnimState(arrayList);
    }

    public final void updatHeightAndWidthInterpolator(int i, AnimationProperties animationProperties, ExpandableView expandableView, int i2) {
        Interpolator interpolator;
        Interpolator interpolator2;
        Interpolator interpolator3;
        ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType extStateEventAnimType;
        ILockScreenExtStateController.ExtStateEvent extStateEvent = (ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) this.lockScreenExtStateController.get()).getExtStateEvent().getValue();
        ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType animateType = extStateEvent.getAnimateType();
        Interpolator oplusPhysicsInterpolator = new OplusPhysicsInterpolator(0.10999999940395355d, 0.30000001192092896d, null);
        animateType.getClass();
        if (animateType == ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.CAPSULE_TO_IMMERSIVE || (animateType == (extStateEventAnimType = ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.IMMERSIVE_TO_IMMERSIVE) && expandableView.getViewState().mExpandableViewStateEx.getImmersiveProgress() == 1.0f)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("updatHeightAndWidthInterpolator: ", LockScreenNotificationKotlinExKt.getLogKey(expandableView), ", capsule ->imm", "OplusStackStateAnimatorExImpl-->", "SystemUi--Notification");
            }
            ExtStateAnimParams extStateAnimParams = ExtStateAnimParams.INSTANCE;
            ExtStateAnimParams.CapsuleToImmer capsuleToImmer = ExtStateAnimParams.CapsuleToImmer.INSTANCE;
            interpolator = extStateAnimParams.toInterpolator(capsuleToImmer.getData().getTRANSLATION_Y());
            interpolator2 = extStateAnimParams.toInterpolator(capsuleToImmer.getData().getCLIP());
        } else if (animateType == ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.IMMERSIVE_TO_CAPSULE || (animateType == extStateEventAnimType && expandableView.getViewState().mExpandableViewStateEx.getImmersiveProgress() != 1.0f)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("updatHeightAndWidthInterpolator: ", LockScreenNotificationKotlinExKt.getLogKey(expandableView), ", imm -> capsule ", "OplusStackStateAnimatorExImpl-->", "SystemUi--Notification");
            }
            ExtStateAnimParams extStateAnimParams2 = ExtStateAnimParams.INSTANCE;
            ExtStateAnimParams.ImmerToCapsule immerToCapsule = ExtStateAnimParams.ImmerToCapsule.INSTANCE;
            interpolator = extStateAnimParams2.toInterpolator(immerToCapsule.getData().getTRANSLATION_Y());
            interpolator2 = extStateAnimParams2.toInterpolator(immerToCapsule.getData().getCLIP());
        } else if (animateType == ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.SINKING_TO_CAPSULE) {
            ExtStateAnimSinkingParams.SinkingToCapsuleParams sinkingToCapsuleParams = ExtStateAnimSinkingParams.SinkingToCapsuleParams.INSTANCE;
            interpolator = sinkingToCapsuleParams.getYInterpolator(i2, i, true);
            interpolator2 = sinkingToCapsuleParams.getWidthInterpolator(i2, i, true);
        } else if (animateType == ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.CAPSULE_TO_SINKING) {
            ExtStateAnimSinkingParams.CapsuleToSinkingParams capsuleToSinkingParams = ExtStateAnimSinkingParams.CapsuleToSinkingParams.INSTANCE;
            interpolator = capsuleToSinkingParams.getYInterpolator(i2, i, false);
            interpolator2 = capsuleToSinkingParams.getWidthInterpolator(i2, i, false);
        } else if (animateType == ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.STACK_TO_SINKING) {
            ExtStateAnimSinkingParams.StackToSinkingParams stackToSinkingParams = ExtStateAnimSinkingParams.StackToSinkingParams.INSTANCE;
            interpolator = stackToSinkingParams.getYInterpolator(i2, i, true);
            interpolator2 = stackToSinkingParams.getWidthInterpolator(i2, i, true);
        } else if (animateType == ILockScreenExtStateController.ExtStateEvent.ExtStateEventAnimType.SINKING_TO_STACK) {
            ExtStateAnimSinkingParams.SinkingToStackParams sinkingToStackParams = ExtStateAnimSinkingParams.SinkingToStackParams.INSTANCE;
            interpolator = sinkingToStackParams.getYInterpolator(i2, i, false);
            interpolator2 = sinkingToStackParams.getWidthInterpolator(i2, i, false);
        } else {
            ILockScreenExtStateController.Companion companion = ILockScreenExtStateController.Companion;
            int oldState = extStateEvent.getOldState();
            companion.getClass();
            if (oldState == 0) {
                ExtStateAnimSinkingParams.StackToCapsuleParams stackToCapsuleParams = ExtStateAnimSinkingParams.StackToCapsuleParams.INSTANCE;
                interpolator = stackToCapsuleParams.getYInterpolator(i2, i, true);
                interpolator2 = stackToCapsuleParams.getWidthInterpolator(i2, i, true);
            } else if (extStateEvent.getNewState() != 0) {
                interpolator3 = oplusPhysicsInterpolator;
                animationProperties.setCustomInterpolator(OplusExpandableViewStateExImpl.Companion.getCLIP_WIDTH_PROPERTY().getProperty(), oplusPhysicsInterpolator);
                animationProperties.setCustomInterpolator(View.TRANSLATION_Y, interpolator3);
            } else {
                ExtStateAnimSinkingParams.CapsuleToStackParams capsuleToStackParams = ExtStateAnimSinkingParams.CapsuleToStackParams.INSTANCE;
                interpolator = capsuleToStackParams.getYInterpolator(i2, i, false);
                interpolator2 = capsuleToStackParams.getWidthInterpolator(i2, i, false);
            }
        }
        Interpolator interpolator4 = interpolator;
        oplusPhysicsInterpolator = interpolator2;
        interpolator3 = interpolator4;
        animationProperties.setCustomInterpolator(OplusExpandableViewStateExImpl.Companion.getCLIP_WIDTH_PROPERTY().getProperty(), oplusPhysicsInterpolator);
        animationProperties.setCustomInterpolator(View.TRANSLATION_Y, interpolator3);
    }
}
