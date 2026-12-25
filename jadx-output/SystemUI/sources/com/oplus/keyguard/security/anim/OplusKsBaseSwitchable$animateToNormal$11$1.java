package com.oplus.keyguard.security.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.oplus.keyguard.security.view.OplusKeyguardInputViewController$switcher$2$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKsBaseSwitchable$animateToNormal$11$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ OplusKsState $oldState;
    public final /* synthetic */ int $r8$classId;
    public boolean canceled;
    public final /* synthetic */ OplusKsBaseSwitchable this$0;

    public /* synthetic */ OplusKsBaseSwitchable$animateToNormal$11$1(OplusKsBaseSwitchable oplusKsBaseSwitchable, OplusKsState oplusKsState, int i) {
        this.$r8$classId = i;
        this.this$0 = oplusKsBaseSwitchable;
        this.$oldState = oplusKsState;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.canceled = true;
                View view = this.this$0.olockForgetHelpButton;
                if (view != null) {
                    view.setAlpha(0.0f);
                    break;
                }
                break;
            case 1:
                this.canceled = true;
                break;
            case 2:
                this.canceled = true;
                break;
            default:
                this.canceled = true;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        OnStateChangedListener onStateChangedListener;
        switch (this.$r8$classId) {
            case 0:
                if (!this.canceled) {
                    this.this$0.currentAnimtor = null;
                    OnStateChangedListener onStateChangedListener2 = this.this$0.stateListener;
                    if (onStateChangedListener2 != null) {
                        ((OplusKeyguardInputViewController$switcher$2$1) onStateChangedListener2).onStateChangeFinish(this.$oldState, OplusKsState.STATE_NORMAL);
                    }
                }
                this.canceled = false;
                break;
            case 1:
                if (!this.canceled) {
                    this.this$0.currentAnimtor = null;
                    OnStateChangedListener onStateChangedListener3 = this.this$0.stateListener;
                    if (onStateChangedListener3 != null) {
                        ((OplusKeyguardInputViewController$switcher$2$1) onStateChangedListener3).onStateChangeFinish(this.$oldState, OplusKsState.STATE_BIOMETRIC);
                    }
                }
                this.canceled = false;
                break;
            case 2:
                if (!this.canceled) {
                    View view = this.this$0.keyboardView;
                    if (view != null) {
                        view.setVisibility(4);
                    }
                    this.this$0.currentAnimtor = null;
                    OnStateChangedListener onStateChangedListener4 = this.this$0.stateListener;
                    if (onStateChangedListener4 != null) {
                        ((OplusKeyguardInputViewController$switcher$2$1) onStateChangedListener4).onStateChangeFinish(this.$oldState, OplusKsState.STATE_LOCKOUT);
                    }
                }
                this.canceled = false;
                break;
            default:
                if (!this.canceled && (onStateChangedListener = this.this$0.stateListener) != null) {
                    ((OplusKeyguardInputViewController$switcher$2$1) onStateChangedListener).onStateChangeFinish(this.$oldState, OplusKsState.STATE_OLOCK);
                }
                this.canceled = false;
                break;
        }
    }
}
