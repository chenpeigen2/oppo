package com.oplus.systemui.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.R;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.keyguard.view.OplusKeyguardTipsView;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardTipsViewAnimController {
    private static final String TAG = "OplusKeyguardTipsViewAnimController";
    private final Context context;
    private final Lazy immersiveAlphaAnimation$delegate;
    private final OplusKeyguardTipsViewAnimController$immersiveAlphaEndListenser$1 immersiveAlphaEndListenser;
    private final OplusKeyguardTipsView oplusKeyguardTipsView;
    private AnimatorSet tmpAlphaAnimSet;
    public static final Companion Companion = new Companion();
    private static final COUIEaseInterpolator ALPHA_SHOW_INTERPOLATOR = new COUIEaseInterpolator();
    private static final COUIEaseInterpolator ALPHA_HIDE_INTERPOLATOR = new COUIEaseInterpolator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardTipsViewAnimController$createAlphaHideAnimator$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ String $text;
        public final /* synthetic */ OplusKeyguardTipsViewAnimController this$0;

        public /* synthetic */ AnonymousClass1(String str, OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController, int i) {
            this.$r8$classId = i;
            this.$text = str;
            this.this$0 = oplusKeyguardTipsViewAnimController;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    super.onAnimationEnd(animator);
                    KeyguardVFXController$$ExternalSyntheticOutline0.m("createAlphaHideAnimator onAnimationEnd, text=", this.$text, OplusKeyguardTipsViewAnimController.TAG);
                    break;
                default:
                    super.onAnimationEnd(animator);
                    KeyguardVFXController$$ExternalSyntheticOutline0.m("createAlphaShowAnimator onAnimationEnd,text=", this.$text, OplusKeyguardTipsViewAnimController.TAG);
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    super.onAnimationStart(animator);
                    KgdLogUtil.i(OplusKeyguardTipsViewAnimController.TAG, "createAlphaHideAnimator onAnimationStart, text=" + this.$text + ",alpha=" + this.this$0.oplusKeyguardTipsView.getAlpha());
                    break;
                default:
                    super.onAnimationStart(animator);
                    KgdLogUtil.i(OplusKeyguardTipsViewAnimController.TAG, "createAlphaShowAnimator onAnimationStart,text=" + this.$text + ",alpha=" + this.this$0.oplusKeyguardTipsView.getAlpha());
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusKeyguardTipsViewAnimController$createAlphaHideAnimator$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKeyguardTipsViewAnimController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.oplusKeyguardTipsView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                default:
                    this.this$0.oplusKeyguardTipsView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
            }
        }
    }

    public OplusKeyguardTipsViewAnimController(Context context, OplusKeyguardTipsView oplusKeyguardTipsView) throws Resources.NotFoundException {
        this.context = context;
        this.oplusKeyguardTipsView = oplusKeyguardTipsView;
        OplusKeyguardTipsViewAnimController$$ExternalSyntheticLambda0 oplusKeyguardTipsViewAnimController$$ExternalSyntheticLambda0 = new OplusKeyguardTipsViewAnimController$$ExternalSyntheticLambda0();
        oplusKeyguardTipsViewAnimController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.immersiveAlphaAnimation$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardTipsViewAnimController$$ExternalSyntheticLambda0);
        OplusKeyguardTipsViewAnimController$immersiveAlphaEndListenser$1 oplusKeyguardTipsViewAnimController$immersiveAlphaEndListenser$1 = new OplusKeyguardTipsViewAnimController$immersiveAlphaEndListenser$1();
        oplusKeyguardTipsViewAnimController$immersiveAlphaEndListenser$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.immersiveAlphaEndListenser = oplusKeyguardTipsViewAnimController$immersiveAlphaEndListenser$1;
        context.getResources().getDimensionPixelSize(R.dimen.keyguard_slide_finger_transient_tip_view_animation_up_distance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final COUISpringAnimation getImmersiveAlphaAnimation() {
        return (COUISpringAnimation) this.immersiveAlphaAnimation$delegate.getValue();
    }

    public final ValueAnimator createAlphaHideAnimator(float f, String str) {
        int i = 0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(ALPHA_HIDE_INTERPOLATOR);
        valueAnimatorOfFloat.addListener(new AnonymousClass1(str, this, i));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass2);
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator createAlphaShowAnimator(float f, String str) {
        int i = 1;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(ALPHA_SHOW_INTERPOLATOR);
        valueAnimatorOfFloat.addListener(new AnonymousClass1(str, this, i));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass2);
        return valueAnimatorOfFloat;
    }

    public final void immersiveAnimateTo(float f, float f2) {
        KgdLogUtil.i(TAG, "animateTo startValue=" + f + ",endValue=" + f2);
        if (this.oplusKeyguardTipsView.getVisibility() != 0) {
            KgdLogUtil.w(TAG, "animateTo return invisible");
            return;
        }
        getImmersiveAlphaAnimation().setStartValue(f);
        getImmersiveAlphaAnimation().addEndListener(this.immersiveAlphaEndListenser);
        getImmersiveAlphaAnimation().animateToFinalPosition(f2);
    }

    public final void showAffordanceTip(final String str, final String str2, final int i, final boolean z, final String str3) {
        float f = 0.0f;
        final int i2 = 0;
        final int i3 = 1;
        if (i == 0) {
            this.oplusKeyguardTipsView.setText(1, str2);
            this.oplusKeyguardTipsView.setHasMore(false);
            this.oplusKeyguardTipsView.startMarqueue(str);
            KgdLogUtil.i(TAG, "startAffordanceShowAnim");
            stopTipsAnimator();
            float alpha = this.oplusKeyguardTipsView.getAlpha();
            if (this.oplusKeyguardTipsView.getVisibility() != 0) {
                this.oplusKeyguardTipsView.setVisibility(0);
            } else {
                f = alpha;
            }
            this.tmpAlphaAnimSet = new AnimatorSet();
            ValueAnimator valueAnimatorCreateAlphaShowAnimator = createAlphaShowAnimator(f, str2);
            ValueAnimator valueAnimatorCreateAlphaHideAnimator = createAlphaHideAnimator(1.0f, str2);
            valueAnimatorCreateAlphaHideAnimator.setStartDelay(3000L);
            AnimatorSet animatorSet = this.tmpAlphaAnimSet;
            if (animatorSet != null) {
                animatorSet.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.systemui.keyguard.OplusKeyguardTipsViewAnimController$startAffordanceShowAnim$1
                    public final /* synthetic */ OplusKeyguardTipsViewAnimController this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        switch (i2) {
                            case 0:
                                super.onAnimationEnd(animator);
                                this.this$0.tmpAlphaAnimSet = null;
                                this.this$0.oplusKeyguardTipsView.setVisibility(8);
                                break;
                            default:
                                super.onAnimationEnd(animator);
                                this.this$0.tmpAlphaAnimSet = null;
                                break;
                        }
                    }
                });
            }
            AnimatorSet animatorSet2 = this.tmpAlphaAnimSet;
            if (animatorSet2 != null) {
                animatorSet2.playSequentially(valueAnimatorCreateAlphaShowAnimator, valueAnimatorCreateAlphaHideAnimator);
            }
            AnimatorSet animatorSet3 = this.tmpAlphaAnimSet;
            if (animatorSet3 != null) {
                animatorSet3.start();
                return;
            }
            return;
        }
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("startAffordanceComplexShowAnim,reason=", str, ",affordanceInfo=", str2, ",type=");
        sbM.append(i);
        sbM.append(",tipsInfo=");
        sbM.append(str3);
        KgdLogUtil.i(TAG, sbM.toString());
        stopTipsAnimator();
        float alpha2 = this.oplusKeyguardTipsView.getAlpha();
        if (this.oplusKeyguardTipsView.getVisibility() != 0) {
            this.oplusKeyguardTipsView.setVisibility(0);
            alpha2 = 0.0f;
        }
        this.tmpAlphaAnimSet = new AnimatorSet();
        ValueAnimator valueAnimatorCreateAlphaHideAnimator2 = createAlphaHideAnimator(alpha2, str3);
        ValueAnimator valueAnimatorCreateAlphaShowAnimator2 = createAlphaShowAnimator(0.0f, str2);
        valueAnimatorCreateAlphaShowAnimator2.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.keyguard.OplusKeyguardTipsViewAnimController$startAffordanceComplexShowAnim$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                this.this$0.oplusKeyguardTipsView.setText(1, str2);
                this.this$0.oplusKeyguardTipsView.setHasMore(false);
                this.this$0.oplusKeyguardTipsView.startMarqueue(str);
            }
        });
        ValueAnimator valueAnimatorCreateAlphaHideAnimator3 = createAlphaHideAnimator(1.0f, str2);
        valueAnimatorCreateAlphaHideAnimator3.setStartDelay(3000L);
        ValueAnimator valueAnimatorCreateAlphaShowAnimator3 = createAlphaShowAnimator(0.0f, str3);
        valueAnimatorCreateAlphaShowAnimator3.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.keyguard.OplusKeyguardTipsViewAnimController$startAffordanceComplexShowAnim$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                String str4 = str3;
                if (str4 != null) {
                    OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController = this;
                    int i4 = i;
                    boolean z2 = z;
                    String str5 = str;
                    oplusKeyguardTipsViewAnimController.oplusKeyguardTipsView.setText(i4, str4);
                    oplusKeyguardTipsViewAnimController.oplusKeyguardTipsView.setHasMore(z2);
                    oplusKeyguardTipsViewAnimController.oplusKeyguardTipsView.startMarqueue(str5);
                }
            }
        });
        AnimatorSet animatorSet4 = this.tmpAlphaAnimSet;
        if (animatorSet4 != null) {
            animatorSet4.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.systemui.keyguard.OplusKeyguardTipsViewAnimController$startAffordanceShowAnim$1
                public final /* synthetic */ OplusKeyguardTipsViewAnimController this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    switch (i3) {
                        case 0:
                            super.onAnimationEnd(animator);
                            this.this$0.tmpAlphaAnimSet = null;
                            this.this$0.oplusKeyguardTipsView.setVisibility(8);
                            break;
                        default:
                            super.onAnimationEnd(animator);
                            this.this$0.tmpAlphaAnimSet = null;
                            break;
                    }
                }
            });
        }
        AnimatorSet animatorSet5 = this.tmpAlphaAnimSet;
        if (animatorSet5 != null) {
            animatorSet5.playSequentially(valueAnimatorCreateAlphaHideAnimator2, valueAnimatorCreateAlphaShowAnimator2, valueAnimatorCreateAlphaHideAnimator3, valueAnimatorCreateAlphaShowAnimator3);
        }
        AnimatorSet animatorSet6 = this.tmpAlphaAnimSet;
        if (animatorSet6 != null) {
            animatorSet6.start();
        }
    }

    public final void stopTipsAnimator() {
        AnimatorSet animatorSet = this.tmpAlphaAnimSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.tmpAlphaAnimSet = null;
    }
}
