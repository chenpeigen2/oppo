package com.oplus.systemui.statusbar.notification.stack;

import android.util.FloatProperty;
import android.view.View;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.AnimatableProperty;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.PropertyAnimator;
import com.android.systemui.statusbar.notification.animation.RowAnimationStateEx;
import com.android.systemui.statusbar.notification.animation.ScaleState;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.oplus.systemui.notification.NotificationExtFlag;
import com.oplus.systemui.notification.base.RowAnimatorExtImplKt;
import com.oplus.systemui.notification.extend.OplusNotificationEx;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleViewState;
import com.oplus.systemui.notification.lockscreen.effect.OplusPhysicsPropertyAnimatorExtKt;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplus.systemui.notification.stackednotification.transformer.NotificationStackedProgressTransformer;
import com.oplus.systemui.statusbar.notification.animation.RowAnimationStateExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusExpandableViewStateExImpl extends OplusViewStateExImpl implements OplusExpandableViewStateEx, OplusNotificationEx {
    private static final String TAG = "OplusExpandableViewStat";
    public float animationCornerRadius;
    public float blurRadio;
    public float capsuleProgress;
    public int clipWidth;
    public float colorTransitionProgress;
    public float groupExpandHeaderAlpha;
    public float groupExpansionProgress;
    public float immersiveProgress;
    public int notGoneIndexWithOutChildren;
    public float notificationStackedProgress;
    private final NotificationStackedProgressTransformer stackedCoverProgressTransformer;
    public static final Companion Companion = new Companion();
    public static final boolean CLIP_USE_SPRING = NotificationExtFlag.USE_OPLUS_PHYSICAL;
    private static final AnimatableProperty CLIP_WIDTH_PROPERTY = AnimatableProperty.from("clipWidth", OplusExpandableViewStateExImpl$Companion$CLIP_WIDTH_PROPERTY$1.INSTANCE, OplusExpandableViewStateExImpl$Companion$CLIP_WIDTH_PROPERTY$2.INSTANCE, R.id.clip_width_inset_animator_tag, R.id.clip_width_inset_animator_start_value_tag, R.id.clip_width_inset_animator_end_value_tag);
    private static final AnimatableProperty BLUR_RADIO_PROPERTY = AnimatableProperty.from("blurRadio", OplusExpandableViewStateExImpl$Companion$BLUR_RADIO_PROPERTY$1.INSTANCE, OplusExpandableViewStateExImpl$Companion$BLUR_RADIO_PROPERTY$2.INSTANCE, R.id.blur_ratio_animator_tag, R.id.blur_ratio_animator_start_value_tag, R.id.blur_ratio_animator_end_value_tag);
    private static final AnimatableProperty ANIMATION_CORNER_RADIUS_PROPERTY = AnimatableProperty.from("animationCornerRadius", OplusExpandableViewStateExImpl$Companion$ANIMATION_CORNER_RADIUS_PROPERTY$1.INSTANCE, OplusExpandableViewStateExImpl$Companion$ANIMATION_CORNER_RADIUS_PROPERTY$2.INSTANCE, R.id.animation_corner_radius_animator_tag, R.id.animation_corner_radius_animator_start_value_tag, R.id.animation_corner_radius_animator_end_value_tag);
    private static final AnimatableProperty ANIMATION_CAPSULE_PROGRESS_PROPERTY = AnimatableProperty.from("capsuleProgress", OplusExpandableViewStateExImpl$Companion$ANIMATION_CAPSULE_PROGRESS_PROPERTY$1.INSTANCE, OplusExpandableViewStateExImpl$Companion$ANIMATION_CAPSULE_PROGRESS_PROPERTY$2.INSTANCE, R.id.animation_capsule_progress_animator_tag, R.id.animation_capsule_progress_animator_start_value_tag, R.id.animation_capsule_progress_animator_end_value_tag);
    private static final AnimatableProperty ANIMATION_IMMERSIVE_PROGRESS_PROPERTY = AnimatableProperty.from("immersiveProgress", OplusExpandableViewStateExImpl$Companion$ANIMATION_IMMERSIVE_PROGRESS_PROPERTY$1.INSTANCE, OplusExpandableViewStateExImpl$Companion$ANIMATION_IMMERSIVE_PROGRESS_PROPERTY$2.INSTANCE, R.id.animation_immersive_progress_animator_tag, R.id.animation_immersive_progress_animator_start_value_tag, R.id.animation_immersive_progress_animator_end_value_tag);
    private static final AnimatableProperty GROUP_EXPANSION_PROGRESS_PROPERTY = AnimatableProperty.from("groupExpansionProgress", OplusExpandableViewStateExImpl$Companion$GROUP_EXPANSION_PROGRESS_PROPERTY$1.INSTANCE, OplusExpandableViewStateExImpl$Companion$GROUP_EXPANSION_PROGRESS_PROPERTY$2.INSTANCE, R.id.notification_group_expansion_progress_animator_tag, R.id.notification_group_expansion_progress_animator_start_tag, R.id.notification_group_expansion_progress_animator_end_tag);
    private static final AnimatableProperty GROUP_EXPAND_HEADER_ALPHA_PROPERTY = AnimatableProperty.from("groupOverlayAlpha", OplusExpandableViewStateExImpl$Companion$GROUP_EXPAND_HEADER_ALPHA_PROPERTY$1.INSTANCE, OplusExpandableViewStateExImpl$Companion$GROUP_EXPAND_HEADER_ALPHA_PROPERTY$2.INSTANCE, R.id.notification_group_expand_header_alpha_animator_tag, R.id.notification_group_expand_header_alpha_animator_start_tag, R.id.notification_group_expand_header_alpha_animator_end_tag);
    private static final AnimatableProperty GROUP_EXPAND_CONTENT_ALPHA_PROPERTY = AnimatableProperty.from("groupExpandContentAlpha", OplusExpandableViewStateExImpl$Companion$GROUP_EXPAND_CONTENT_ALPHA_PROPERTY$1.INSTANCE, OplusExpandableViewStateExImpl$Companion$GROUP_EXPAND_CONTENT_ALPHA_PROPERTY$2.INSTANCE, R.id.notification_group_expand_content_alpha_animator_tag, R.id.notification_group_expand_content_alpha_animator_start_tag, R.id.notification_group_expand_content_alpha_animator_end_tag);
    private static final AnimatableProperty ANIMATION_COLOR_TRANSITION_PROPERTY = AnimatableProperty.from("colorTransitionProgress", OplusExpandableViewStateExImpl$Companion$ANIMATION_COLOR_TRANSITION_PROPERTY$1.INSTANCE, OplusExpandableViewStateExImpl$Companion$ANIMATION_COLOR_TRANSITION_PROPERTY$2.INSTANCE, R.id.animation_color_transition_progress_animator_tag, R.id.animation_color_transition_progress_animator_start_value_tag, R.id.animation_color_transition_progress_animator_end_value_tag);
    private final Lazy statusBarStateController$delegate = LazyKt__LazyJVMKt.lazy(new OplusExpandableViewStateExImpl$$ExternalSyntheticLambda0());
    private final RowAnimationStateEx rowAnimationStateEx = new RowAnimationStateExImpl();
    private MaterialColorMode materialColorMode = MaterialColorMode.UNINITIATED;
    private NotificationBlurMode notificationBlurMode = NotificationBlurMode.UNINITIATED;
    public float groupExpandContentAlpha = 1.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AnimatableProperty getANIMATION_CAPSULE_PROGRESS_PROPERTY() {
            return OplusExpandableViewStateExImpl.ANIMATION_CAPSULE_PROGRESS_PROPERTY;
        }

        public final AnimatableProperty getANIMATION_COLOR_TRANSITION_PROPERTY() {
            return OplusExpandableViewStateExImpl.ANIMATION_COLOR_TRANSITION_PROPERTY;
        }

        public final AnimatableProperty getANIMATION_CORNER_RADIUS_PROPERTY() {
            return OplusExpandableViewStateExImpl.ANIMATION_CORNER_RADIUS_PROPERTY;
        }

        public final AnimatableProperty getANIMATION_IMMERSIVE_PROGRESS_PROPERTY() {
            return OplusExpandableViewStateExImpl.ANIMATION_IMMERSIVE_PROGRESS_PROPERTY;
        }

        public final AnimatableProperty getBLUR_RADIO_PROPERTY() {
            return OplusExpandableViewStateExImpl.BLUR_RADIO_PROPERTY;
        }

        public final boolean getCLIP_USE_SPRING() {
            return OplusExpandableViewStateExImpl.CLIP_USE_SPRING;
        }

        public final AnimatableProperty getCLIP_WIDTH_PROPERTY() {
            return OplusExpandableViewStateExImpl.CLIP_WIDTH_PROPERTY;
        }

        public final AnimatableProperty getGROUP_EXPAND_CONTENT_ALPHA_PROPERTY() {
            return OplusExpandableViewStateExImpl.GROUP_EXPAND_CONTENT_ALPHA_PROPERTY;
        }

        public final AnimatableProperty getGROUP_EXPAND_HEADER_ALPHA_PROPERTY() {
            return OplusExpandableViewStateExImpl.GROUP_EXPAND_HEADER_ALPHA_PROPERTY;
        }

        public final AnimatableProperty getGROUP_EXPANSION_PROGRESS_PROPERTY() {
            return OplusExpandableViewStateExImpl.GROUP_EXPANSION_PROGRESS_PROPERTY;
        }
    }

    public OplusExpandableViewStateExImpl(NotificationStackedProgressTransformer notificationStackedProgressTransformer) {
        this.stackedCoverProgressTransformer = notificationStackedProgressTransformer;
    }

    private final StatusBarStateController getStatusBarStateController() {
        return (StatusBarStateController) this.statusBarStateController$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void animatePropertyIfChanged(ExpandableView expandableView, AnimationProperties animationProperties, Float f, float f2, AnimatableProperty animatableProperty, boolean z, float f3) {
        if (f == null) {
            f = (Float) ((FloatProperty) animatableProperty.getProperty()).get(expandableView);
        }
        if (Intrinsics.areEqual(f, f2)) {
            if (((ExpandableViewState) getBase()) != null) {
                ViewState.abortAnimation(expandableView, animatableProperty.getAnimatorTag());
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("animatePropertyIfChanged: ", animatableProperty.getProperty().getName(), ", ", RowAnimatorExtImplKt.tagId(expandableView), ", currentValue=");
            sbM.append(f);
            sbM.append(", targetValue=");
            sbM.append(f2);
            sbM.append(", isSpring:");
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusExpandableViewStat-->", "SystemUi--Notification", sbM, z);
        }
        if (z) {
            OplusPhysicsPropertyAnimator.setProperty$default(expandableView, OplusExpandableViewStateExImplKt.toPhysicsProperty(animatableProperty, f3), f2, animationProperties, true, 32);
        } else {
            PropertyAnimator.startAnimation(expandableView, animatableProperty, f2, animationProperties);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca  */
    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void beforeAnimateTo(android.view.View r13, com.android.systemui.statusbar.notification.stack.AnimationProperties r14) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.stack.OplusExpandableViewStateExImpl.beforeAnimateTo(android.view.View, com.android.systemui.statusbar.notification.stack.AnimationProperties):void");
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void beforeApplyToView(View view) {
        ExpandableViewState expandableViewState;
        ExpandableViewState expandableViewState2;
        ExpandableViewState expandableViewState3;
        boolean z = view instanceof ExpandableView;
        ExpandableView expandableView = z ? (ExpandableView) view : null;
        if (expandableView != null) {
            int clipWidth = getClipWidth();
            expandableView.mExpandableViewEx.setCurrentClipWidthSource(((RowAnimationStateExImpl) getRowAnimationStateEx()).getEffectiveClipWidthSource());
            if (expandableView.mExpandableViewEx.getClipWidth() != clipWidth) {
                if (CLIP_USE_SPRING) {
                    OplusPhysicsPropertyAnimator.setProperty$default(expandableView, OplusExpandableViewStateExImplKt.toPhysicsProperty(CLIP_WIDTH_PROPERTY, 0.1f), clipWidth, null, false, 56);
                } else {
                    CLIP_WIDTH_PROPERTY.getProperty().set(expandableView, Float.valueOf(clipWidth));
                }
                expandableView.mExpandableViewEx.updateClipping();
                expandableView.invalidate();
            }
            if (expandableView.mExpandableViewEx.getBlurRadio() != getBlurRadio()) {
                expandableView.mExpandableViewEx.setBlurRadio(getBlurRadio());
            }
            if (expandableView.mExpandableViewEx.getAnimationCornerRadius() != getAnimationCornerRadius()) {
                expandableView.mExpandableViewEx.setAnimationCornerRadius(getAnimationCornerRadius());
            }
            if (expandableView.mExpandableViewEx.getCapsuleProgress() != getCapsuleProgress()) {
                expandableView.mExpandableViewEx.setCapsuleProgress(getCapsuleProgress());
            }
            if (expandableView.mExpandableViewEx.getImmersiveProgress() != getImmersiveProgress()) {
                expandableView.mExpandableViewEx.setImmersiveProgress(getImmersiveProgress());
            }
            if (expandableView.isSummaryWithChildren()) {
                if (expandableView.mExpandableViewEx.getGroupExpansionProgress() != getGroupExpansionProgress()) {
                    expandableView.mExpandableViewEx.setGroupExpansionProgress(getGroupExpansionProgress());
                }
                if (expandableView.mExpandableViewEx.getGroupExpandHeaderAlpha() != getGroupExpandHeaderAlpha()) {
                    expandableView.mExpandableViewEx.setGroupExpandHeaderAlpha(getGroupExpandHeaderAlpha());
                }
            }
            if ((expandableView instanceof ExpandableNotificationRow) && expandableView.mExpandableViewEx.getGroupExpandContentAlpha() != getGroupExpandContentAlpha()) {
                expandableView.mExpandableViewEx.setGroupExpandContentAlpha(getGroupExpandContentAlpha());
            }
            if (expandableView.mExpandableViewEx.getMaterialColorMode() != getMaterialColorMode()) {
                expandableView.mExpandableViewEx.setMaterialColorMode(getMaterialColorMode());
            }
            if (expandableView.mExpandableViewEx.getNotificationBlurMode() != getNotificationBlurMode()) {
                expandableView.mExpandableViewEx.setNotificationBlurMode(getNotificationBlurMode());
            }
            if (expandableView.mExpandableViewEx.getColorTransitionProgress() != getColorTransitionProgress() && !ViewState.isAnimating(expandableView, ANIMATION_COLOR_TRANSITION_PROPERTY)) {
                expandableView.mExpandableViewEx.setColorTransitionProgress(getColorTransitionProgress());
            }
        }
        if (view instanceof CapsuleItemView) {
            return;
        }
        float alpha = ((RowAnimationStateExImpl) getRowAnimationStateEx()).getRowAlpha(null).getAlpha();
        if (!Intrinsics.areEqual(view != null ? Float.valueOf(view.getTransitionAlpha()) : null, alpha) && view != null) {
            view.setTransitionAlpha(alpha);
        }
        ScaleState rowScale = ((RowAnimationStateExImpl) getRowAnimationStateEx()).getRowScale(null);
        ExpandableViewState expandableViewState4 = (ExpandableViewState) getBase();
        if (!Intrinsics.areEqual(expandableViewState4 != null ? Float.valueOf(expandableViewState4.getScaleX()) : null, rowScale.getScaleX()) && (expandableViewState3 = (ExpandableViewState) getBase()) != null) {
            expandableViewState3.setScaleX(rowScale.getScaleX());
        }
        ExpandableViewState expandableViewState5 = (ExpandableViewState) getBase();
        if (!Intrinsics.areEqual(expandableViewState5 != null ? Float.valueOf(expandableViewState5.getScaleY()) : null, rowScale.getScaleY()) && (expandableViewState2 = (ExpandableViewState) getBase()) != null) {
            expandableViewState2.setScaleY(rowScale.getScaleY());
        }
        if ((view instanceof ExpandableNotificationRow) && (expandableViewState = (ExpandableViewState) getBase()) != null) {
            expandableViewState.setZTranslation(0.0f);
        }
        ExpandableView expandableView2 = z ? (ExpandableView) view : null;
        if (expandableView2 != null) {
            this.stackedCoverProgressTransformer.apply(expandableView2, getNotificationStackedProgress());
        }
        ExpandableViewState expandableViewState6 = (ExpandableViewState) getBase();
        if (expandableViewState6 == null) {
            return;
        }
        int state = getStatusBarStateController().getState();
        if (expandableViewState6.gone) {
            if (state == 1 || state == 2) {
                if (view != null) {
                    OplusPhysicsPropertyAnimatorExtKt.setFinalValue(view, OplusPhysicsPropertyAnimator.Y_TRANSLATION, expandableViewState6.getYTranslation());
                }
                if (view != null) {
                    view.setAlpha(expandableViewState6.getAlpha());
                }
                if (view != null) {
                    view.setScaleX(expandableViewState6.getScaleX());
                }
                if (view != null) {
                    view.setScaleY(expandableViewState6.getScaleY());
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void cancelAnimations(View view) {
        if (((ExpandableViewState) getBase()) != null) {
            ViewState.abortAnimation(view, CLIP_WIDTH_PROPERTY.getAnimatorTag());
        }
        if (((ExpandableViewState) getBase()) != null) {
            ViewState.abortAnimation(view, BLUR_RADIO_PROPERTY.getAnimatorTag());
        }
        if (((ExpandableViewState) getBase()) != null) {
            ViewState.abortAnimation(view, ANIMATION_CORNER_RADIUS_PROPERTY.getAnimatorTag());
        }
        if (((ExpandableViewState) getBase()) != null) {
            ViewState.abortAnimation(view, CapsuleViewState.Companion.getWIDTH_PROPERTY().getAnimatorTag());
        }
        if (((ExpandableViewState) getBase()) != null) {
            ViewState.abortAnimation(view, ANIMATION_CAPSULE_PROGRESS_PROPERTY.getAnimatorTag());
        }
        if (((ExpandableViewState) getBase()) != null) {
            ViewState.abortAnimation(view, ANIMATION_IMMERSIVE_PROGRESS_PROPERTY.getAnimatorTag());
        }
        if (((ExpandableViewState) getBase()) != null) {
            ViewState.abortAnimation(view, GROUP_EXPANSION_PROGRESS_PROPERTY.getAnimatorTag());
        }
        if (((ExpandableViewState) getBase()) != null) {
            ViewState.abortAnimation(view, GROUP_EXPAND_HEADER_ALPHA_PROPERTY.getAnimatorTag());
        }
        if (((ExpandableViewState) getBase()) != null) {
            ViewState.abortAnimation(view, GROUP_EXPAND_CONTENT_ALPHA_PROPERTY.getAnimatorTag());
        }
        if (((ExpandableViewState) getBase()) != null) {
            ViewState.abortAnimation(view, ANIMATION_COLOR_TRANSITION_PROPERTY.getAnimatorTag());
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void copyFrom(OplusExpandableViewStateEx oplusExpandableViewStateEx) {
        setClipWidth(oplusExpandableViewStateEx.getClipWidth());
        setBlurRadio(oplusExpandableViewStateEx.getBlurRadio());
        setAnimationCornerRadius(oplusExpandableViewStateEx.getAnimationCornerRadius());
        setCapsuleProgress(oplusExpandableViewStateEx.getCapsuleProgress());
        setImmersiveProgress(oplusExpandableViewStateEx.getImmersiveProgress());
        setGroupExpansionProgress(oplusExpandableViewStateEx.getGroupExpansionProgress());
        setGroupExpandHeaderAlpha(oplusExpandableViewStateEx.getGroupExpandHeaderAlpha());
        setGroupExpandContentAlpha(oplusExpandableViewStateEx.getGroupExpandContentAlpha());
        setMaterialColorMode(oplusExpandableViewStateEx.getMaterialColorMode());
        setNotificationBlurMode(oplusExpandableViewStateEx.getNotificationBlurMode());
        setColorTransitionProgress(oplusExpandableViewStateEx.getColorTransitionProgress());
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public float getAnimationCornerRadius() {
        return this.animationCornerRadius;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public float getBlurRadio() {
        return this.blurRadio;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public float getCapsuleProgress() {
        return this.capsuleProgress;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public int getClipWidth() {
        return ((RowAnimationStateExImpl) getRowAnimationStateEx()).getClipWidth(null);
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public float getColorTransitionProgress() {
        return this.colorTransitionProgress;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public float getGroupExpandContentAlpha() {
        return this.groupExpandContentAlpha;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public float getGroupExpandHeaderAlpha() {
        return this.groupExpandHeaderAlpha;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public float getGroupExpansionProgress() {
        return this.groupExpansionProgress;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public float getImmersiveProgress() {
        return this.immersiveProgress;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public MaterialColorMode getMaterialColorMode() {
        return this.materialColorMode;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public int getNotGoneIndexWithOutChildren() {
        return this.notGoneIndexWithOutChildren;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public NotificationBlurMode getNotificationBlurMode() {
        return this.notificationBlurMode;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public float getNotificationStackedProgress() {
        return this.notificationStackedProgress;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public RowAnimationStateEx getRowAnimationStateEx() {
        return this.rowAnimationStateEx;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void onHeightAnimationEnd(ExpandableView expandableView, boolean z) {
        ExpandableViewState expandableViewState = (ExpandableViewState) getBase();
        if (expandableViewState == null || !z) {
            return;
        }
        int actualHeight = expandableView.getActualHeight();
        int i = expandableViewState.height;
        if (actualHeight == i) {
            expandableView.setFinalActualHeight(i);
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void setAnimationCornerRadius(float f) {
        this.animationCornerRadius = f;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void setBlurRadio(float f) {
        this.blurRadio = f;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void setCapsuleProgress(float f) {
        this.capsuleProgress = f;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void setClipWidth(int i) {
        if (this.clipWidth != i) {
            ((RowAnimationStateExImpl) getRowAnimationStateEx()).requestClipWidth("clip_width_default", i);
            this.clipWidth = i;
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void setColorTransitionProgress(float f) {
        this.colorTransitionProgress = f;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void setGroupExpandContentAlpha(float f) {
        if (this.groupExpandContentAlpha == f) {
            return;
        }
        this.groupExpandContentAlpha = f;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void setGroupExpandHeaderAlpha(float f) {
        if (this.groupExpandHeaderAlpha == f) {
            return;
        }
        this.groupExpandHeaderAlpha = f;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void setGroupExpansionProgress(float f) {
        if (this.groupExpansionProgress == f) {
            return;
        }
        this.groupExpansionProgress = f;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("set groupExpansionProgress to ", f, "OplusExpandableViewStat-->", "SystemUi--Notification");
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void setImmersiveProgress(float f) {
        this.immersiveProgress = f;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void setMaterialColorMode(MaterialColorMode materialColorMode) {
        if (this.materialColorMode != materialColorMode) {
            this.materialColorMode = materialColorMode;
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void setNotGoneIndexWithOutChildren(int i) {
        this.notGoneIndexWithOutChildren = i;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void setNotificationBlurMode(NotificationBlurMode notificationBlurMode) {
        if (this.notificationBlurMode != notificationBlurMode) {
            this.notificationBlurMode = notificationBlurMode;
        }
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusExpandableViewStateEx
    public void setNotificationStackedProgress(float f) {
        this.notificationStackedProgress = f;
    }

    public String toString() {
        return super.toString() + ", rowAnimationStateEx" + getRowAnimationStateEx() + "; notificationStackedProgress=" + getNotificationStackedProgress() + ";stackedCoverProgressTransformer=" + this.stackedCoverProgressTransformer;
    }
}
