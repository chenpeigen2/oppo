package com.android.systemui.statusbar.notification.stack;

import android.animation.ObjectAnimator;
import android.view.View;
import com.android.systemui.notification.NotificationEx;
import com.android.systemui.statusbar.notification.AnimatableProperty;
import com.android.systemui.statusbar.notification.PhysicsProperty;
import com.android.systemui.statusbar.notification.animation.RowAnimationStateEx;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface OplusExpandableViewStateEx extends OplusViewStateEx, NotificationEx {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String KEY_CLIP_WIDTH_DEFAULT = "clip_width_default";
    public static final String KEY_CLIP_WIDTH_TOUCH_SCALE = "clip_width_touch_scale";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String KEY_CLIP_WIDTH_DEFAULT = "clip_width_default";
        public static final String KEY_CLIP_WIDTH_TOUCH_SCALE = "clip_width_touch_scale";
    }

    static /* synthetic */ void animatePropertyIfChanged$default(OplusExpandableViewStateEx oplusExpandableViewStateEx, ExpandableView expandableView, AnimationProperties animationProperties, Float f, float f2, AnimatableProperty animatableProperty, boolean z, int i) {
        if ((i & 32) != 0) {
            z = false;
        }
        oplusExpandableViewStateEx.animatePropertyIfChanged(expandableView, animationProperties, f, f2, animatableProperty, z, 0.1f);
    }

    void animatePropertyIfChanged(ExpandableView expandableView, AnimationProperties animationProperties, Float f, float f2, AnimatableProperty animatableProperty, boolean z, float f3);

    void beforeAnimateTo(View view, AnimationProperties animationProperties);

    void beforeApplyToView(View view);

    default void cancelAnimations(View view) {
    }

    default void copyFrom(OplusExpandableViewStateEx oplusExpandableViewStateEx) {
    }

    float getAnimationCornerRadius();

    @Override // com.android.systemui.statusbar.notification.stack.OplusViewStateEx, com.oplusos.systemui.common.BaseBinder
    /* synthetic */ Object getBase();

    float getBlurRadio();

    float getCapsuleProgress();

    int getClipWidth();

    float getColorTransitionProgress();

    float getGroupExpandContentAlpha();

    float getGroupExpandHeaderAlpha();

    float getGroupExpansionProgress();

    float getImmersiveProgress();

    MaterialColorMode getMaterialColorMode();

    int getNotGoneIndexWithOutChildren();

    NotificationBlurMode getNotificationBlurMode();

    float getNotificationStackedProgress();

    RowAnimationStateEx getRowAnimationStateEx();

    @Override // com.android.systemui.statusbar.notification.stack.OplusViewStateEx
    /* bridge */ /* synthetic */ default boolean isSummaryHeader(View view) {
        return super.isSummaryHeader(view);
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusViewStateEx
    /* bridge */ /* synthetic */ default void onBeforeStartYTranslationAnimation(ObjectAnimator objectAnimator, AnimationProperties animationProperties) {
        super.onBeforeStartYTranslationAnimation(objectAnimator, animationProperties);
    }

    void onHeightAnimationEnd(ExpandableView expandableView, boolean z);

    void setAnimationCornerRadius(float f);

    @Override // com.android.systemui.statusbar.notification.stack.OplusViewStateEx, com.oplusos.systemui.common.BaseBinder
    /* synthetic */ void setBase(Object obj);

    void setBlurRadio(float f);

    void setCapsuleProgress(float f);

    void setClipWidth(int i);

    void setColorTransitionProgress(float f);

    void setGroupExpandContentAlpha(float f);

    void setGroupExpandHeaderAlpha(float f);

    void setGroupExpansionProgress(float f);

    void setImmersiveProgress(float f);

    void setMaterialColorMode(MaterialColorMode materialColorMode);

    void setNotGoneIndexWithOutChildren(int i);

    void setNotificationBlurMode(NotificationBlurMode notificationBlurMode);

    void setNotificationStackedProgress(float f);

    @Override // com.android.systemui.statusbar.notification.stack.OplusViewStateEx
    /* bridge */ /* synthetic */ default boolean shouldFilterAnimateY(View view, float f) {
        return super.shouldFilterAnimateY(view, f);
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusViewStateEx
    /* bridge */ /* synthetic */ default boolean shouldUsePhysicsForMovement(View view, PhysicsProperty physicsProperty) {
        return super.shouldUsePhysicsForMovement(view, physicsProperty);
    }
}
