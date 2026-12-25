package com.oplus.systemui.shade;

import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.util.SeparateModeHelper;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationPanelSeparateAnimationManagerImpl implements NotificationPanelSeparateAnimationManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationPanelSeparateAnimation";
    public static float compensationFactor = 1.0f;
    public boolean forbidDelayWhenInterrupt;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final float getCompensationFactor() {
            return NotificationPanelSeparateAnimationManagerImpl.compensationFactor;
        }

        public final void setCompensationFactor(float f) {
            NotificationPanelSeparateAnimationManagerImpl.compensationFactor = f;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shade.NotificationPanelSeparateAnimationManagerImpl$scheduleHideAnimationsWithDelay$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Function2 $onAnimationStart;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NotificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0 $runAnimations;
        public /* synthetic */ View $view;
        public /* synthetic */ NotificationPanelSeparateAnimationManagerImpl this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.$runAnimations.invoke(NotificationPanelSeparateAnimationManagerImpl.getHideAlphaAnimation(this.$view));
                    Function2 function2 = this.$onAnimationStart;
                    if (function2 != null) {
                        function2.invoke(this.$view, AnimationType.ALPHA);
                        break;
                    }
                    break;
                default:
                    this.$runAnimations.invoke(NotificationPanelSeparateAnimationManagerImpl.getHideAlphaAnimation(this.$view));
                    this.$runAnimations.invoke(NotificationPanelSeparateAnimationManagerImpl.getHideScaleAnimation(this.$view));
                    Function2 function22 = this.$onAnimationStart;
                    if (function22 != null) {
                        function22.invoke(this.$view, AnimationType.ALPHA);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shade.NotificationPanelSeparateAnimationManagerImpl$scheduleShowAnimationsWithDelay$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class RunnableC22491 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Function1 $runAnimations;
        public /* synthetic */ View $view;
        public /* synthetic */ NotificationPanelSeparateAnimationManagerImpl this$0;

        public /* synthetic */ RunnableC22491(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((NotificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0) this.$runAnimations).invoke(NotificationPanelSeparateAnimationManagerImpl.getShowAlphaAnimation(this.$view));
                    break;
                case 1:
                    ((NotificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0) this.$runAnimations).invoke(NotificationPanelSeparateAnimationManagerImpl.getShowScaleAnimation(this.$view));
                    ((NotificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0) this.$runAnimations).invoke(NotificationPanelSeparateAnimationManagerImpl.getShowSpacingAnimation(this.$view));
                    break;
                case 2:
                    ((NotificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0) this.$runAnimations).invoke(NotificationPanelSeparateAnimationManagerImpl.getShowAlphaAnimation(this.$view));
                    ((NotificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0) this.$runAnimations).invoke(NotificationPanelSeparateAnimationManagerImpl.getShowScaleAnimation(this.$view));
                    break;
                default:
                    ((NotificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0) this.$runAnimations).invoke(NotificationPanelSeparateAnimationManagerImpl.getHideScaleAnimation(this.$view));
                    ((NotificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0) this.$runAnimations).invoke(NotificationPanelSeparateAnimationManagerImpl.getHideSpacingAnimation(this.$view));
                    break;
            }
        }
    }

    public static boolean areHideAnimationsRunning(View view) {
        COUISpringAnimation hideScaleAnimation;
        COUISpringAnimation hideSpacingAnimation;
        COUISpringAnimation hideAlphaAnimation = getHideAlphaAnimation(view);
        return hideAlphaAnimation != null && hideAlphaAnimation.mRunning && (hideScaleAnimation = getHideScaleAnimation(view)) != null && hideScaleAnimation.mRunning && (hideSpacingAnimation = getHideSpacingAnimation(view)) != null && hideSpacingAnimation.mRunning;
    }

    public static boolean areShowAnimationsRunning(View view) {
        COUISpringAnimation showScaleAnimation;
        COUISpringAnimation showSpacingAnimation;
        COUISpringAnimation showAlphaAnimation = getShowAlphaAnimation(view);
        return showAlphaAnimation != null && showAlphaAnimation.mRunning && (showScaleAnimation = getShowScaleAnimation(view)) != null && showScaleAnimation.mRunning && (showSpacingAnimation = getShowSpacingAnimation(view)) != null && showSpacingAnimation.mRunning;
    }

    public static void cancelAllAnimation(View view) {
        COUISpringAnimation showAlphaAnimation = getShowAlphaAnimation(view);
        if (showAlphaAnimation != null && showAlphaAnimation.mRunning) {
            showAlphaAnimation.cancel();
        }
        COUISpringAnimation showScaleAnimation = getShowScaleAnimation(view);
        if (showScaleAnimation != null && showScaleAnimation.mRunning) {
            showScaleAnimation.cancel();
        }
        COUISpringAnimation showSpacingAnimation = getShowSpacingAnimation(view);
        if (showSpacingAnimation != null && showSpacingAnimation.mRunning) {
            showSpacingAnimation.cancel();
        }
        COUISpringAnimation hideAlphaAnimation = getHideAlphaAnimation(view);
        if (hideAlphaAnimation != null && hideAlphaAnimation.mRunning) {
            hideAlphaAnimation.cancel();
        }
        COUISpringAnimation hideScaleAnimation = getHideScaleAnimation(view);
        if (hideScaleAnimation != null && hideScaleAnimation.mRunning) {
            hideScaleAnimation.cancel();
        }
        COUISpringAnimation hideSpacingAnimation = getHideSpacingAnimation(view);
        if (hideSpacingAnimation != null && hideSpacingAnimation.mRunning) {
            hideSpacingAnimation.cancel();
        }
        view.setTag(R.id.tag_notification_show_alpha_animation, null);
        view.setTag(R.id.tag_notification_show_scale_animation, null);
        view.setTag(R.id.tag_notification_hide_alpha_animation, null);
        view.setTag(R.id.tag_notification_hide_scale_animation, null);
        view.setTag(R.id.tag_notification_show_expand_spacing_animation, null);
        view.setTag(R.id.tag_notification_hide_expand_spacing_animation, null);
    }

    public static void cancelHideAnimation(View view) {
        COUISpringAnimation hideAlphaAnimation = getHideAlphaAnimation(view);
        if (hideAlphaAnimation != null && hideAlphaAnimation.mRunning) {
            hideAlphaAnimation.cancel();
        }
        COUISpringAnimation hideScaleAnimation = getHideScaleAnimation(view);
        if (hideScaleAnimation != null && hideScaleAnimation.mRunning) {
            hideScaleAnimation.cancel();
        }
        COUISpringAnimation hideSpacingAnimation = getHideSpacingAnimation(view);
        if (hideSpacingAnimation != null && hideSpacingAnimation.mRunning) {
            hideSpacingAnimation.cancel();
        }
        view.setTag(R.id.tag_notification_hide_alpha_animation, null);
        view.setTag(R.id.tag_notification_hide_scale_animation, null);
        view.setTag(R.id.tag_notification_hide_expand_spacing_animation, null);
    }

    public static void cancelShowAnimation(View view) {
        COUISpringAnimation showAlphaAnimation = getShowAlphaAnimation(view);
        if (showAlphaAnimation != null && showAlphaAnimation.mRunning) {
            showAlphaAnimation.cancel();
        }
        COUISpringAnimation showScaleAnimation = getShowScaleAnimation(view);
        if (showScaleAnimation != null && showScaleAnimation.mRunning) {
            showScaleAnimation.cancel();
        }
        COUISpringAnimation showSpacingAnimation = getShowSpacingAnimation(view);
        if (showSpacingAnimation != null && showSpacingAnimation.mRunning) {
            showSpacingAnimation.cancel();
        }
        view.setTag(R.id.tag_notification_show_alpha_animation, null);
        view.setTag(R.id.tag_notification_show_scale_animation, null);
        view.setTag(R.id.tag_notification_show_expand_spacing_animation, null);
    }

    public static COUISpringAnimation getHideAlphaAnimation(View view) {
        Object tag = view.getTag(R.id.tag_notification_hide_alpha_animation);
        if (tag instanceof COUISpringAnimation) {
            return (COUISpringAnimation) tag;
        }
        return null;
    }

    public static COUISpringAnimation getHideScaleAnimation(View view) {
        Object tag = view.getTag(R.id.tag_notification_hide_scale_animation);
        if (tag instanceof COUISpringAnimation) {
            return (COUISpringAnimation) tag;
        }
        return null;
    }

    public static COUISpringAnimation getHideSpacingAnimation(View view) {
        Object tag = view.getTag(R.id.tag_notification_hide_expand_spacing_animation);
        if (tag instanceof COUISpringAnimation) {
            return (COUISpringAnimation) tag;
        }
        return null;
    }

    public static COUISpringAnimation getShowAlphaAnimation(View view) {
        Object tag = view.getTag(R.id.tag_notification_show_alpha_animation);
        if (tag instanceof COUISpringAnimation) {
            return (COUISpringAnimation) tag;
        }
        return null;
    }

    public static COUISpringAnimation getShowScaleAnimation(View view) {
        Object tag = view.getTag(R.id.tag_notification_show_scale_animation);
        if (tag instanceof COUISpringAnimation) {
            return (COUISpringAnimation) tag;
        }
        return null;
    }

    public static COUISpringAnimation getShowSpacingAnimation(View view) {
        Object tag = view.getTag(R.id.tag_notification_show_expand_spacing_animation);
        if (tag instanceof COUISpringAnimation) {
            return (COUISpringAnimation) tag;
        }
        return null;
    }

    public static float mapVelocityToSpringS(float f) {
        float fMin = Math.min(1.0f, Math.max(0.0f, Math.abs(f) / 12000.0f));
        return (3.0f - (2.0f * fMin)) * fMin * fMin;
    }

    public final COUISpringAnimation alphaAnimateTo(View view, boolean z, float f, float f2, Function1 function1, Function3 function3) {
        float f3 = z ? 1.0f : 0.0f;
        if (f == f3) {
            return null;
        }
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        float fMapVelocityToSpringS = mapVelocityToSpringS(f2);
        float f4 = (z ? 0.35f : 0.16f) - (0.1f * fMapVelocityToSpringS);
        float f5 = (0.2f * fMapVelocityToSpringS) + 0.0f;
        StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("alphaAnimateTo isShow=", z, ", startAlpha=", f, ", endMotionVel=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f2, ", s=", fMapVelocityToSpringS, ", response=");
        sbM.append(f4);
        sbM.append(", bounce=");
        sbM.append(f5);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM.toString(), null, 8);
        cOUISpringAnimation.setSpring(new COUISpringForce().setDampingRatio(1.0f).setBounce(f5).setResponse(f4));
        cOUISpringAnimation.setMinimumVisibleChange(0.002f);
        cOUISpringAnimation.setStartValue(0.0f);
        NotificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1 notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1 = new NotificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1(0);
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1.$startAlpha = f;
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1.$endAlpha = f3;
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1.$update = function1;
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1.this$0 = this;
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1.$view = view;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1);
        NotificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2 notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2 = new NotificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2(0);
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2.this$0 = this;
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2.$view = view;
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2.$onAnimationEnd = function3;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2);
        return cOUISpringAnimation;
    }

    @Override // com.oplus.systemui.shade.NotificationPanelSeparateAnimationManager
    public void cancelViewAnimation(View view, String str) {
        cancelAllAnimation(view);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("cancelViewAnimation reason ", str, "NotificationPanelSeparateAnimation-->", "SystemUi--Notification");
        }
    }

    @Override // com.oplus.systemui.shade.NotificationPanelSeparateAnimationManager
    public void clearAllShowAlphaAnimateToPosition(View view, float f) {
        COUISpringAnimation showAlphaAnimation = getShowAlphaAnimation(view);
        if (showAlphaAnimation == null || !showAlphaAnimation.mRunning) {
            return;
        }
        showAlphaAnimation.animateToFinalPosition(f);
    }

    @Override // com.oplus.systemui.shade.NotificationPanelSeparateAnimationManager
    public void clearAllhide(View view, boolean z, Function1 function1, Function1 function12, Function1 function13, Function3 function3) {
        COUISpringAnimation hideScaleAnimation;
        if (!z) {
            cancelAllAnimation(view);
            if (function12 != null) {
                function12.invoke(Float.valueOf(0.0f));
            }
            if (function13 != null) {
                function13.invoke(Float.valueOf(0.85f));
            }
            if (function3 != null) {
                function3.invoke(view, AnimationType.BOTH, Float.valueOf(1.0f));
                return;
            }
            return;
        }
        COUISpringAnimation hideAlphaAnimation = getHideAlphaAnimation(view);
        if (hideAlphaAnimation == null || !hideAlphaAnimation.mRunning || (hideScaleAnimation = getHideScaleAnimation(view)) == null || !hideScaleAnimation.mRunning) {
            cancelShowAnimation(view);
            Pair pair = (Pair) function1.invoke(view);
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            createAlphaAnimation(view, false, fFloatValue, 0.0f, function12, function3);
            createScaleAnimation(view, false, 0, fFloatValue2, 0.0f, function13, function3);
            scheduleHideAnimationsWithDelay(view, 0L, null);
        }
    }

    @Override // com.oplus.systemui.shade.NotificationPanelSeparateAnimationManager
    public void clearAllshow(View view, boolean z, Function1 function1, Function1 function12, Function1 function13, Function3 function3) {
        COUISpringAnimation showScaleAnimation;
        Float fValueOf = Float.valueOf(1.0f);
        if (!z) {
            cancelAllAnimation(view);
            if (function12 != null) {
                function12.invoke(fValueOf);
            }
            if (function13 != null) {
                function13.invoke(fValueOf);
            }
            if (function3 != null) {
                function3.invoke(view, AnimationType.BOTH, fValueOf);
                return;
            }
            return;
        }
        COUISpringAnimation showAlphaAnimation = getShowAlphaAnimation(view);
        if (showAlphaAnimation == null || !showAlphaAnimation.mRunning || (showScaleAnimation = getShowScaleAnimation(view)) == null || !showScaleAnimation.mRunning) {
            cancelHideAnimation(view);
            Pair pair = (Pair) function1.invoke(view);
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            createAlphaAnimation(view, true, fFloatValue, 0.0f, function12, function3);
            createScaleAnimation(view, true, 0, fFloatValue2, 0.0f, function13, function3);
            scheduleShowAnimationsWithDelay(0L, view);
        }
    }

    public final void createAlphaAnimation(View view, boolean z, float f, float f2, Function1 function1, Function3 function3) {
        if (z) {
            COUISpringAnimation showAlphaAnimation = getShowAlphaAnimation(view);
            if (showAlphaAnimation == null || !showAlphaAnimation.mRunning) {
                view.setTag(R.id.tag_notification_show_alpha_animation, alphaAnimateTo(view, true, f, f2, function1, function3));
                return;
            }
            return;
        }
        COUISpringAnimation hideAlphaAnimation = getHideAlphaAnimation(view);
        if (hideAlphaAnimation == null || !hideAlphaAnimation.mRunning) {
            view.setTag(R.id.tag_notification_hide_alpha_animation, alphaAnimateTo(view, false, f, f2, function1, function3));
        }
    }

    public final void createScaleAnimation(View view, boolean z, int i, float f, float f2, Function1 function1, Function3 function3) {
        if (z) {
            COUISpringAnimation showScaleAnimation = getShowScaleAnimation(view);
            if (showScaleAnimation == null || !showScaleAnimation.mRunning) {
                view.setTag(R.id.tag_notification_show_scale_animation, scaleAnimateTo(view, true, i, f, f2, function1, function3));
                return;
            }
            return;
        }
        COUISpringAnimation hideScaleAnimation = getHideScaleAnimation(view);
        if (hideScaleAnimation == null || !hideScaleAnimation.mRunning) {
            view.setTag(R.id.tag_notification_hide_scale_animation, scaleAnimateTo(view, false, i, f, f2, function1, function3));
        }
    }

    public final void createSpacingAnimation(View view, boolean z, int i, float f, Function1 function1) {
        if (z) {
            COUISpringAnimation showSpacingAnimation = getShowSpacingAnimation(view);
            if (showSpacingAnimation == null || !showSpacingAnimation.mRunning) {
                view.setTag(R.id.tag_notification_show_expand_spacing_animation, spacingAnimateTo(view, true, i, f, function1));
                return;
            }
            return;
        }
        COUISpringAnimation hideSpacingAnimation = getHideSpacingAnimation(view);
        if (hideSpacingAnimation == null || !hideSpacingAnimation.mRunning) {
            view.setTag(R.id.tag_notification_hide_expand_spacing_animation, spacingAnimateTo(view, false, i, f, function1));
        }
    }

    @Override // com.oplus.systemui.shade.NotificationPanelSeparateAnimationManager
    public void hide(View view, boolean z, boolean z2, long j, int i, float f, Function1 function1, Function1 function12, Function1 function13, float f2, Function1 function14, Function2 function2) {
        COUISpringAnimation showAlphaAnimation;
        int i2 = i - 1;
        if (z && !z2) {
            if (areHideAnimationsRunning(view)) {
                return;
            }
            long j2 = (this.forbidDelayWhenInterrupt && (showAlphaAnimation = getShowAlphaAnimation(view)) != null && showAlphaAnimation.mRunning) ? 0L : j;
            cancelShowAnimation(view);
            Pair pair = (Pair) function1.invoke(view);
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            createAlphaAnimation(view, false, fFloatValue, f, function12, null);
            createScaleAnimation(view, false, i2, fFloatValue2, f, function13, null);
            createSpacingAnimation(view, false, i2, f2, function14);
            scheduleHideAnimationsWithDelay(view, j2, function2);
            return;
        }
        cancelAllAnimation(view);
        if (function12 == null) {
            view.setTransitionAlpha(0.0f);
        } else {
            function12.invoke(Float.valueOf(0.0f));
        }
        if (function13 == null) {
            view.setScaleX(0.85f);
            view.setScaleY(0.85f);
        } else {
            function13.invoke(Float.valueOf(RangesKt___RangesKt.coerceIn((i2 * (-0.1f)) + 0.85f, 0.0f, 1.0f)));
        }
        if (function14 != null) {
            float f3 = i2;
            float f4 = ((-30.0f) * f3) + 0.0f;
            function14.invoke(Float.valueOf(f4 - (((1.0f - (0.85f - (f3 * 0.1f))) * Math.abs(f4)) * compensationFactor)));
        }
    }

    @Override // com.oplus.systemui.shade.NotificationPanelSeparateAnimationManager
    public boolean isHideAnimationsRunning(View view) {
        return areHideAnimationsRunning(view);
    }

    @Override // com.oplus.systemui.shade.NotificationPanelSeparateAnimationManager
    public boolean isShowAnimationsRunning(View view) {
        return areShowAnimationsRunning(view);
    }

    @Override // com.oplus.systemui.shade.NotificationPanelSeparateAnimationManager
    public boolean isSpacingAnimationRunning(View view) {
        COUISpringAnimation hideSpacingAnimation;
        COUISpringAnimation showSpacingAnimation = getShowSpacingAnimation(view);
        return (showSpacingAnimation != null && showSpacingAnimation.mRunning) || ((hideSpacingAnimation = getHideSpacingAnimation(view)) != null && hideSpacingAnimation.mRunning);
    }

    public final COUISpringAnimation scaleAnimateTo(View view, boolean z, int i, float f, float f2, Function1 function1, Function3 function3) {
        int iCoerceIn = RangesKt___RangesKt.coerceIn(i, 0, 6);
        float fCoerceIn = z ? 1.0f : RangesKt___RangesKt.coerceIn(0.85f - (i * 0.1f), 0.0f, 1.0f);
        if (f == fCoerceIn) {
            return null;
        }
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        float fMapVelocityToSpringS = mapVelocityToSpringS(f2);
        cOUISpringAnimation.setSpring(new COUISpringForce().setDampingRatio(1.0f).setBounce((fMapVelocityToSpringS * 0.2f) + 0.15f).setResponse(((iCoerceIn * 0.05f) + 0.3f) - (0.1f * fMapVelocityToSpringS)));
        cOUISpringAnimation.setMinimumVisibleChange(0.002f);
        cOUISpringAnimation.setStartValue(0.0f);
        NotificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1 notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1 = new NotificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1(1);
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1.$startAlpha = f;
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1.$endAlpha = fCoerceIn;
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1.$update = function1;
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1.this$0 = this;
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1.$view = view;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1);
        NotificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2 notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2 = new NotificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2(1);
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2.this$0 = this;
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2.$view = view;
        notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2.$onAnimationEnd = function3;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(notificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2);
        return cOUISpringAnimation;
    }

    public final void scheduleHideAnimationsWithDelay(View view, long j, Function2 function2) {
        if (getHideAlphaAnimation(view) == null && getHideScaleAnimation(view) == null && getHideSpacingAnimation(view) == null) {
            return;
        }
        int i = 1;
        NotificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0 notificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0 = new NotificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0(1);
        if (!SeparateModeHelper.INSTANCE.getSeparateMode()) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
            anonymousClass1.$runAnimations = notificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0;
            anonymousClass1.this$0 = this;
            anonymousClass1.$view = view;
            anonymousClass1.$onAnimationStart = function2;
            VarHandle.storeStoreFence();
            view.postDelayed(anonymousClass1, j);
            return;
        }
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(0);
        anonymousClass12.$runAnimations = notificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0;
        anonymousClass12.this$0 = this;
        anonymousClass12.$view = view;
        anonymousClass12.$onAnimationStart = function2;
        VarHandle.storeStoreFence();
        view.postDelayed(anonymousClass12, j);
        RunnableC22491 runnableC22491 = new RunnableC22491(3);
        runnableC22491.$runAnimations = notificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0;
        runnableC22491.this$0 = this;
        runnableC22491.$view = view;
        VarHandle.storeStoreFence();
        view.post(runnableC22491);
    }

    public final void scheduleShowAnimationsWithDelay(long j, View view) {
        if (getShowAlphaAnimation(view) == null && getShowScaleAnimation(view) == null && getShowSpacingAnimation(view) == null) {
            return;
        }
        int i = 0;
        NotificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0 notificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0 = new NotificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0(0);
        if (!SeparateModeHelper.INSTANCE.getSeparateMode()) {
            RunnableC22491 runnableC22491 = new RunnableC22491(2);
            runnableC22491.$runAnimations = notificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0;
            runnableC22491.this$0 = this;
            runnableC22491.$view = view;
            VarHandle.storeStoreFence();
            view.postDelayed(runnableC22491, j);
            return;
        }
        RunnableC22491 runnableC224912 = new RunnableC22491(i);
        runnableC224912.$runAnimations = notificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0;
        runnableC224912.this$0 = this;
        runnableC224912.$view = view;
        VarHandle.storeStoreFence();
        view.postDelayed(runnableC224912, j);
        RunnableC22491 runnableC224913 = new RunnableC22491(1);
        runnableC224913.$runAnimations = notificationPanelSeparateAnimationManagerImpl$$ExternalSyntheticLambda0;
        runnableC224913.this$0 = this;
        runnableC224913.$view = view;
        VarHandle.storeStoreFence();
        view.post(runnableC224913);
    }

    @Override // com.oplus.systemui.shade.NotificationPanelSeparateAnimationManager
    public void show(View view, boolean z, boolean z2, long j, int i, float f, Function1 function1, Function1 function12, Function1 function13, float f2, Function1 function14) {
        COUISpringAnimation hideAlphaAnimation;
        Float fValueOf = Float.valueOf(1.0f);
        if (!z) {
            cancelAllAnimation(view);
            if (function12 == null) {
                view.setTransitionAlpha(1.0f);
            } else {
                function12.invoke(fValueOf);
            }
            if (function13 == null) {
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
            } else {
                function13.invoke(fValueOf);
            }
            if (function14 != null) {
                function14.invoke(Float.valueOf(0.0f));
                return;
            }
            return;
        }
        if (areShowAnimationsRunning(view)) {
            return;
        }
        long j2 = (this.forbidDelayWhenInterrupt && (hideAlphaAnimation = getHideAlphaAnimation(view)) != null && hideAlphaAnimation.mRunning) ? 0L : j;
        cancelHideAnimation(view);
        int i2 = i - 1;
        Pair pair = (Pair) function1.invoke(view);
        float fFloatValue = ((Number) pair.component1()).floatValue();
        float fFloatValue2 = ((Number) pair.component2()).floatValue();
        createAlphaAnimation(view, true, fFloatValue, f, function12, null);
        createScaleAnimation(view, true, i2, fFloatValue2, f, function13, null);
        createSpacingAnimation(view, true, i2, f2, function14);
        scheduleShowAnimationsWithDelay(j2, view);
    }

    public final COUISpringAnimation spacingAnimateTo(View view, boolean z, int i, float f, Function1 function1) {
        float fAbs;
        if (z) {
            fAbs = 0.0f;
        } else {
            float f2 = i;
            float f3 = (-30.0f) * f2;
            fAbs = f3 - (((1.0f - (0.85f - (f2 * 0.1f))) * Math.abs(f3)) * compensationFactor);
        }
        if (f == fAbs) {
            return null;
        }
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        cOUISpringAnimation.setSpring(new COUISpringForce().setDampingRatio(1.0f).setBounce(0.2f).setResponse((i * 0.02f) + 0.35f));
        cOUISpringAnimation.setMinimumVisibleChange(0.002f);
        cOUISpringAnimation.setStartValue(0.0f);
        NotificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$1 notificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$1 = new NotificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$1();
        notificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$1.$startSpacing = f;
        notificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$1.$endSpacing = fAbs;
        notificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$1.$update = function1;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(notificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$1);
        NotificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$2 notificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$2 = new NotificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$2();
        notificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$2.this$0 = this;
        notificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$2.$view = view;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(notificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$2);
        return cOUISpringAnimation;
    }
}
