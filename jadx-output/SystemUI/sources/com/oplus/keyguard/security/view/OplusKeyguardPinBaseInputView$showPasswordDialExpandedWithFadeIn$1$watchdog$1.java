package com.oplus.keyguard.security.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.coui.appcompat.passworddial.COUIPasswordDial;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$1 implements Runnable {
    public /* synthetic */ View $fadeTarget;
    public /* synthetic */ int $generation;
    public /* synthetic */ COUIPasswordDial $passwordDial;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKeyguardPinBaseInputView this$0;

    public /* synthetic */ OplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$watchdog$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView = this.this$0;
                if (oplusKeyguardPinBaseInputView.fbePasswordDialFadeInActive && this.$generation == oplusKeyguardPinBaseInputView.fbePasswordDialFadeInGeneration && oplusKeyguardPinBaseInputView.keyboardWidget == this.$passwordDial) {
                    boolean zIsSystemFbeMode = KeyguardUtils.Companion.isSystemFbeMode(this.this$0.getContext());
                    OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView2 = this.this$0;
                    if (!zIsSystemFbeMode) {
                        oplusKeyguardPinBaseInputView2.cancelFbePasswordDialFadeIn(this.$passwordDial);
                        break;
                    } else {
                        oplusKeyguardPinBaseInputView2.fbePasswordDialFadeInWatchdog = null;
                        if (this.this$0.isAttachedToWindow() && this.this$0.isShown() && this.this$0.getWindowVisibility() == 0 && !this.this$0.isBiometricPage) {
                            KgdLogUtil.i(OplusKeyguardAbsKeyInputView.TAG, "FBE password dial watchdog restore, generation=" + this.$generation + ", alpha=" + this.$fadeTarget.getAlpha());
                            this.this$0.cancelFbePasswordDialFadeIn(this.$passwordDial);
                            this.$passwordDial.animate().cancel();
                            this.$fadeTarget.animate().cancel();
                            this.$passwordDial.showExpandedImmediately();
                            this.$passwordDial.setVisibility(0);
                            this.$passwordDial.setAlpha(1.0f);
                            this.$fadeTarget.setAlpha(1.0f);
                            break;
                        }
                    }
                }
                break;
            default:
                OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView3 = this.this$0;
                if (oplusKeyguardPinBaseInputView3.fbePasswordDialFadeInActive && this.$generation == oplusKeyguardPinBaseInputView3.fbePasswordDialFadeInGeneration && oplusKeyguardPinBaseInputView3.keyboardWidget == this.$passwordDial) {
                    boolean zIsSystemFbeMode2 = KeyguardUtils.Companion.isSystemFbeMode(this.this$0.getContext());
                    OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView4 = this.this$0;
                    if (!zIsSystemFbeMode2) {
                        oplusKeyguardPinBaseInputView4.cancelFbePasswordDialFadeIn(this.$passwordDial);
                        break;
                    } else {
                        oplusKeyguardPinBaseInputView4.fbePasswordDialFadeInRunnable = null;
                        this.$passwordDial.showExpandedImmediately();
                        ViewPropertyAnimator duration = this.$fadeTarget.animate().alpha(1.0f).setDuration(200L);
                        final int i = this.$generation;
                        final View view = this.$fadeTarget;
                        duration.setListener(new AnimatorListenerAdapter() { // from class: com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputView$showPasswordDialExpandedWithFadeIn$1$fadeInRunnable$1$1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                KgdLogUtil.i(OplusKeyguardAbsKeyInputView.TAG, "FBE password dial fade-in canceled, generation=" + i + ", alpha=" + view.getAlpha());
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                KgdLogUtil.i(OplusKeyguardAbsKeyInputView.TAG, "FBE password dial fade-in ended, generation=" + i + ", alpha=" + view.getAlpha());
                                view.animate().setListener(null);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                KgdLogUtil.i(OplusKeyguardAbsKeyInputView.TAG, "FBE password dial fade-in started, generation=" + i + ", alpha=" + view.getAlpha());
                            }
                        }).start();
                        break;
                    }
                }
                break;
        }
    }
}
