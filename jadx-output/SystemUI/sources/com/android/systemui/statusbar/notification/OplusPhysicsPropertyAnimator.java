package com.android.systemui.statusbar.notification;

import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.mergeanimator.OplusMergedAnimator;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPhysicsPropertyAnimator {
    private static final String TAG = "OplusPhysicsPropertyAnimator";
    public static boolean isMiddleOrHighAnimLevel;
    public static final OplusPhysicsPropertyAnimator INSTANCE = new OplusPhysicsPropertyAnimator();
    private static final Lazy DEBUG$delegate = LazyKt__LazyJVMKt.lazy(new OplusPhysicsPropertyAnimator$$ExternalSyntheticLambda1());
    public static final OplusPhysicsProperty Y_TRANSLATION = new OplusPhysicsProperty(R.id.translation_y_animator_tag, (Property<View, Float>) View.TRANSLATION_Y, 1.0f);
    public static final OplusPhysicsProperty X_SCALE = new OplusPhysicsProperty(R.id.scale_x_animator_tag, (Property<View, Float>) View.SCALE_X, 0.002f);
    public static final OplusPhysicsProperty Y_SCALE = new OplusPhysicsProperty(R.id.scale_y_animator_tag, (Property<View, Float>) View.SCALE_Y, 0.002f);
    public static final OplusPhysicsProperty ALPHA = new OplusPhysicsProperty(R.id.alpha_animator_tag, (Property<View, Float>) View.ALPHA, 0.00390625f);
    public static final OplusPhysicsProperty HEIGHT_PROPERTY = new OplusPhysicsProperty(R.id.height_animator_tag, (Property) ExpandableView.HEIGHT_PROPERTY.getProperty(), 0);

    public static final void abortAnimation(View view, int i) {
        Property<View, Float> bindProperty;
        COUISpringAnimation animator;
        OplusPropertyData propertyData = OplusPhysicsPropertyAnimatorKt.getPropertyData(view, i);
        if (propertyData != null) {
            if (INSTANCE.getDEBUG() && ((propertyData.getMergedAnimator() != null || propertyData.getAnimator() != null) && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION))) {
                Log.d("SystemUi--Notification", "OplusPhysicsPropertyAnimator-->".concat("[abortAnimation] " + OplusPhysicsPropertyAnimatorKt.simpleNameAndHash(view) + " propertyData=" + propertyData));
            }
            Runnable delayRunnable = propertyData.getDelayRunnable();
            if (delayRunnable != null) {
                view.removeCallbacks(delayRunnable);
                COUISpringAnimation animator2 = propertyData.getAnimator();
                if (animator2 != null && !animator2.mRunning && (animator = propertyData.getAnimator()) != null) {
                    animator.start();
                }
            }
            COUISpringAnimation animator3 = propertyData.getAnimator();
            if (animator3 != null) {
                animator3.cancelComplete();
            }
            propertyData.setOffset(0.0f);
            if (propertyData.getForceSetFinalValue() && (bindProperty = propertyData.getBindProperty()) != null) {
                bindProperty.set(view, Float.valueOf(propertyData.getFinalValue()));
            }
            propertyData.setForceSetFinalValue(false);
            OplusMergedAnimator mergedAnimator = propertyData.getMergedAnimator();
            if (mergedAnimator != null) {
                mergedAnimator.splitFrom(view, i);
            }
            propertyData.setMergedAnimator(null);
            propertyData.setDelayRunnable(null);
            propertyData.setAnimator(null);
        }
    }

    private final boolean getDEBUG() {
        return ((Boolean) DEBUG$delegate.getValue()).booleanValue();
    }

    public static final boolean isAnimating(View view, int i) {
        OplusPropertyData propertyData = OplusPhysicsPropertyAnimatorKt.getPropertyData(view, i);
        if (propertyData != null) {
            return propertyData.isRunning();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x026f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void setProperty(android.view.View r29, com.android.systemui.statusbar.notification.OplusPhysicsProperty r30, float r31, com.android.systemui.statusbar.notification.stack.AnimationProperties r32, boolean r33, com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener r34) {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator.setProperty(android.view.View, com.android.systemui.statusbar.notification.OplusPhysicsProperty, float, com.android.systemui.statusbar.notification.stack.AnimationProperties, boolean, com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation$OnAnimationEndListener):void");
    }

    public static /* synthetic */ void setProperty$default(View view, OplusPhysicsProperty oplusPhysicsProperty, float f, AnimationProperties animationProperties, boolean z, int i) {
        if ((i & 8) != 0) {
            animationProperties = null;
        }
        AnimationProperties animationProperties2 = animationProperties;
        if ((i & 16) != 0) {
            z = false;
        }
        setProperty(view, oplusPhysicsProperty, f, animationProperties2, z, null);
    }

    public final Pair<Float, Float> getBounceAndResponse(AnimationProperties animationProperties, View view, OplusPhysicsProperty oplusPhysicsProperty) {
        Pair<Float, Float> pair;
        Interpolator customInterpolator = animationProperties != null ? animationProperties.getCustomInterpolator(oplusPhysicsProperty.getProperty()) : null;
        OplusPhysicsInterpolator oplusPhysicsInterpolator = customInterpolator instanceof OplusPhysicsInterpolator ? (OplusPhysicsInterpolator) customInterpolator : null;
        return (oplusPhysicsInterpolator == null || (pair = TuplesKt.to(Float.valueOf((float) oplusPhysicsInterpolator.getBounce()), Float.valueOf((float) oplusPhysicsInterpolator.getResponse()))) == null) ? TuplesKt.to(Float.valueOf(0.11f), Float.valueOf(0.3f)) : pair;
    }

    public static final void setProperty(View view, OplusPhysicsProperty oplusPhysicsProperty, float f, AnimationProperties animationProperties) {
        setProperty$default(view, oplusPhysicsProperty, f, animationProperties, false, 48);
    }

    public static final void setProperty(View view, OplusPhysicsProperty oplusPhysicsProperty, float f, AnimationProperties animationProperties, boolean z) {
        setProperty$default(view, oplusPhysicsProperty, f, animationProperties, z, 32);
    }

    public static final void setProperty(View view, OplusPhysicsProperty oplusPhysicsProperty, float f) {
        setProperty$default(view, oplusPhysicsProperty, f, null, false, 56);
    }
}
