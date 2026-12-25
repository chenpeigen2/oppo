package com.oplus.systemui.keyguard.customize;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.keyguard.settings.proxy.KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.OplusKeyguardTipsViewAnimController;
import com.oplusos.systemui.keyguard.view.OplusKeyguardTipsView;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGLKgdAffordanceTipAnimHelper {
    private static final String TAG = "OplusGLKgdAffordanceTipAnimHelper";
    private final OplusKeyguardTipsView affordanceTipsView;
    private final OplusKeyguardTipsViewAnimController animController;
    private final View glMessageView;
    public boolean isSimpleTipAnimating;
    private Runnable restoreRunnable;
    private AnimatorSet tmpAlphaAnimSet;
    public static final Companion Companion = new Companion();
    private static final COUIEaseInterpolator ALPHA_INTERPOLATOR = new COUIEaseInterpolator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusGLKgdAffordanceTipAnimHelper(OplusKeyguardTipsView oplusKeyguardTipsView, View view, OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController) {
        this.affordanceTipsView = oplusKeyguardTipsView;
        this.glMessageView = view;
        this.animController = oplusKeyguardTipsViewAnimController;
    }

    public static ValueAnimator createAlphaHideAnimator(float f, View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(ALPHA_INTERPOLATOR);
        OplusGLKgdAffordanceTipAnimHelper$createAlphaHideAnimator$1$1 oplusGLKgdAffordanceTipAnimHelper$createAlphaHideAnimator$1$1 = new OplusGLKgdAffordanceTipAnimHelper$createAlphaHideAnimator$1$1(0);
        oplusGLKgdAffordanceTipAnimHelper$createAlphaHideAnimator$1$1.$targetView = view;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(oplusGLKgdAffordanceTipAnimHelper$createAlphaHideAnimator$1$1);
        return valueAnimatorOfFloat;
    }

    public static ValueAnimator createAlphaShowAnimator(View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(ALPHA_INTERPOLATOR);
        OplusGLKgdAffordanceTipAnimHelper$createAlphaHideAnimator$1$1 oplusGLKgdAffordanceTipAnimHelper$createAlphaHideAnimator$1$1 = new OplusGLKgdAffordanceTipAnimHelper$createAlphaHideAnimator$1$1(1);
        oplusGLKgdAffordanceTipAnimHelper$createAlphaHideAnimator$1$1.$targetView = view;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(oplusGLKgdAffordanceTipAnimHelper$createAlphaHideAnimator$1$1);
        return valueAnimatorOfFloat;
    }

    public final boolean isAnimating() {
        AnimatorSet animatorSet;
        return this.isSimpleTipAnimating || ((animatorSet = this.tmpAlphaAnimSet) != null && animatorSet.isRunning());
    }

    public final void showAffordanceTip(final String str, final String str2, boolean z, boolean z2, final Function0 function0) {
        float alpha;
        stop(z2);
        final int i = 1;
        if (!z) {
            this.isSimpleTipAnimating = true;
            this.animController.showAffordanceTip(str, str2, 0, false, null);
            Runnable runnable = this.restoreRunnable;
            if (runnable != null) {
                this.affordanceTipsView.removeCallbacks(runnable);
            }
            OplusGLKgdAffordanceTipAnimHelper$scheduleRestoreAfterSimpleTip$1 oplusGLKgdAffordanceTipAnimHelper$scheduleRestoreAfterSimpleTip$1 = new OplusGLKgdAffordanceTipAnimHelper$scheduleRestoreAfterSimpleTip$1();
            oplusGLKgdAffordanceTipAnimHelper$scheduleRestoreAfterSimpleTip$1.this$0 = this;
            oplusGLKgdAffordanceTipAnimHelper$scheduleRestoreAfterSimpleTip$1.$onRestorePermanent = function0;
            VarHandle.storeStoreFence();
            this.restoreRunnable = oplusGLKgdAffordanceTipAnimHelper$scheduleRestoreAfterSimpleTip$1;
            this.affordanceTipsView.postDelayed(oplusGLKgdAffordanceTipAnimHelper$scheduleRestoreAfterSimpleTip$1, 3400L);
            return;
        }
        final int i2 = 2;
        final int i3 = 0;
        if (z2) {
            KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("showComplexMarqueePermanent reason=", str, " info=", str2, TAG);
            alpha = this.affordanceTipsView.getVisibility() == 0 ? this.affordanceTipsView.getAlpha() : 0.0f;
            this.tmpAlphaAnimSet = new AnimatorSet();
            ValueAnimator valueAnimatorCreateAlphaHideAnimator = createAlphaHideAnimator(alpha, this.affordanceTipsView);
            ValueAnimator valueAnimatorCreateAlphaShowAnimator = createAlphaShowAnimator(this.affordanceTipsView);
            valueAnimatorCreateAlphaShowAnimator.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.systemui.keyguard.customize.OplusGLKgdAffordanceTipAnimHelper$showComplexGlPermanent$1
                public final /* synthetic */ OplusGLKgdAffordanceTipAnimHelper this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    switch (i) {
                        case 0:
                            this.this$0.affordanceTipsView.setVisibility(0);
                            this.this$0.affordanceTipsView.setText(1, str2);
                            this.this$0.affordanceTipsView.setHasMore(false);
                            this.this$0.affordanceTipsView.startMarqueue(str);
                            break;
                        default:
                            this.this$0.affordanceTipsView.setVisibility(0);
                            this.this$0.affordanceTipsView.setText(1, str2);
                            this.this$0.affordanceTipsView.setHasMore(false);
                            this.this$0.affordanceTipsView.startMarqueue(str);
                            break;
                    }
                }
            });
            ValueAnimator valueAnimatorCreateAlphaHideAnimator2 = createAlphaHideAnimator(1.0f, this.affordanceTipsView);
            valueAnimatorCreateAlphaHideAnimator2.setStartDelay(3000L);
            ValueAnimator valueAnimatorCreateAlphaShowAnimator2 = createAlphaShowAnimator(this.affordanceTipsView);
            valueAnimatorCreateAlphaShowAnimator2.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.keyguard.customize.OplusGLKgdAffordanceTipAnimHelper$showComplexGlPermanent$3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    switch (i) {
                        case 2:
                            ((OplusGLKgdAffordanceTipAnimHelper) function0).affordanceTipsView.setVisibility(8);
                            break;
                        default:
                            super.onAnimationEnd(animator);
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    switch (i) {
                        case 0:
                            ((Function0) function0).invoke();
                            break;
                        case 1:
                            ((Function0) function0).invoke();
                            break;
                        default:
                            super.onAnimationStart(animator);
                            break;
                    }
                }
            });
            AnimatorSet animatorSet = this.tmpAlphaAnimSet;
            if (animatorSet != null) {
                animatorSet.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.systemui.keyguard.customize.OplusGLKgdAffordanceTipAnimHelper$showComplexGlPermanent$4
                    public final /* synthetic */ OplusGLKgdAffordanceTipAnimHelper this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        switch (i) {
                            case 0:
                                this.this$0.tmpAlphaAnimSet = null;
                                this.this$0.affordanceTipsView.setVisibility(8);
                                function0.invoke();
                                break;
                            default:
                                this.this$0.tmpAlphaAnimSet = null;
                                function0.invoke();
                                break;
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        switch (i) {
                            case 0:
                                this.this$0.tmpAlphaAnimSet = null;
                                break;
                            default:
                                this.this$0.tmpAlphaAnimSet = null;
                                break;
                        }
                    }
                });
            }
            AnimatorSet animatorSet2 = this.tmpAlphaAnimSet;
            if (animatorSet2 != null) {
                animatorSet2.playSequentially(valueAnimatorCreateAlphaHideAnimator, valueAnimatorCreateAlphaShowAnimator, valueAnimatorCreateAlphaHideAnimator2, valueAnimatorCreateAlphaShowAnimator2);
            }
            AnimatorSet animatorSet3 = this.tmpAlphaAnimSet;
            if (animatorSet3 != null) {
                animatorSet3.start();
                return;
            }
            return;
        }
        KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("showComplexGlPermanent reason=", str, " info=", str2, TAG);
        alpha = this.glMessageView.getVisibility() == 0 ? this.glMessageView.getAlpha() : 0.0f;
        this.tmpAlphaAnimSet = new AnimatorSet();
        ValueAnimator valueAnimatorCreateAlphaHideAnimator3 = createAlphaHideAnimator(alpha, this.glMessageView);
        ValueAnimator valueAnimatorCreateAlphaShowAnimator3 = createAlphaShowAnimator(this.affordanceTipsView);
        valueAnimatorCreateAlphaShowAnimator3.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.systemui.keyguard.customize.OplusGLKgdAffordanceTipAnimHelper$showComplexGlPermanent$1
            public final /* synthetic */ OplusGLKgdAffordanceTipAnimHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                switch (i3) {
                    case 0:
                        this.this$0.affordanceTipsView.setVisibility(0);
                        this.this$0.affordanceTipsView.setText(1, str2);
                        this.this$0.affordanceTipsView.setHasMore(false);
                        this.this$0.affordanceTipsView.startMarqueue(str);
                        break;
                    default:
                        this.this$0.affordanceTipsView.setVisibility(0);
                        this.this$0.affordanceTipsView.setText(1, str2);
                        this.this$0.affordanceTipsView.setHasMore(false);
                        this.this$0.affordanceTipsView.startMarqueue(str);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorCreateAlphaHideAnimator4 = createAlphaHideAnimator(1.0f, this.affordanceTipsView);
        valueAnimatorCreateAlphaHideAnimator4.setStartDelay(3000L);
        valueAnimatorCreateAlphaHideAnimator4.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.keyguard.customize.OplusGLKgdAffordanceTipAnimHelper$showComplexGlPermanent$3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                switch (i2) {
                    case 2:
                        ((OplusGLKgdAffordanceTipAnimHelper) this).affordanceTipsView.setVisibility(8);
                        break;
                    default:
                        super.onAnimationEnd(animator);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                switch (i2) {
                    case 0:
                        ((Function0) this).invoke();
                        break;
                    case 1:
                        ((Function0) this).invoke();
                        break;
                    default:
                        super.onAnimationStart(animator);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorCreateAlphaShowAnimator4 = createAlphaShowAnimator(this.glMessageView);
        valueAnimatorCreateAlphaShowAnimator4.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.keyguard.customize.OplusGLKgdAffordanceTipAnimHelper$showComplexGlPermanent$3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                switch (i3) {
                    case 2:
                        ((OplusGLKgdAffordanceTipAnimHelper) function0).affordanceTipsView.setVisibility(8);
                        break;
                    default:
                        super.onAnimationEnd(animator);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                switch (i3) {
                    case 0:
                        ((Function0) function0).invoke();
                        break;
                    case 1:
                        ((Function0) function0).invoke();
                        break;
                    default:
                        super.onAnimationStart(animator);
                        break;
                }
            }
        });
        AnimatorSet animatorSet4 = this.tmpAlphaAnimSet;
        if (animatorSet4 != null) {
            animatorSet4.addListener(new AnimatorListenerAdapter(this) { // from class: com.oplus.systemui.keyguard.customize.OplusGLKgdAffordanceTipAnimHelper$showComplexGlPermanent$4
                public final /* synthetic */ OplusGLKgdAffordanceTipAnimHelper this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    switch (i3) {
                        case 0:
                            this.this$0.tmpAlphaAnimSet = null;
                            this.this$0.affordanceTipsView.setVisibility(8);
                            function0.invoke();
                            break;
                        default:
                            this.this$0.tmpAlphaAnimSet = null;
                            function0.invoke();
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    switch (i3) {
                        case 0:
                            this.this$0.tmpAlphaAnimSet = null;
                            break;
                        default:
                            this.this$0.tmpAlphaAnimSet = null;
                            break;
                    }
                }
            });
        }
        AnimatorSet animatorSet5 = this.tmpAlphaAnimSet;
        if (animatorSet5 != null) {
            animatorSet5.playSequentially(valueAnimatorCreateAlphaHideAnimator3, valueAnimatorCreateAlphaShowAnimator3, valueAnimatorCreateAlphaHideAnimator4, valueAnimatorCreateAlphaShowAnimator4);
        }
        AnimatorSet animatorSet6 = this.tmpAlphaAnimSet;
        if (animatorSet6 != null) {
            animatorSet6.start();
        }
    }

    public final void stop(boolean z) {
        this.isSimpleTipAnimating = false;
        Runnable runnable = this.restoreRunnable;
        if (runnable != null) {
            this.affordanceTipsView.removeCallbacks(runnable);
        }
        this.restoreRunnable = null;
        AnimatorSet animatorSet = this.tmpAlphaAnimSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.tmpAlphaAnimSet = null;
        this.animController.stopTipsAnimator();
        if (z) {
            return;
        }
        this.affordanceTipsView.setVisibility(8);
    }
}
