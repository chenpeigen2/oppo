package com.oplus.keyguard.security.anim;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKsSwitcher {
    private OplusKsState currentState = OplusKsState.STATE_NORMAL;
    private final OplusKsSwitchable switchable;

    public OplusKsSwitcher(OplusKsSwitchable oplusKsSwitchable) {
        this.switchable = oplusKsSwitchable;
    }

    public final void cancelAnimate() {
        this.switchable.cancelAnimate();
    }

    public final void enterState(OplusKsState oplusKsState, boolean z) {
        OplusKsState oplusKsState2 = this.currentState;
        if (oplusKsState == oplusKsState2) {
            if (z || oplusKsState != OplusKsState.STATE_LOCKOUT) {
                return;
            }
            this.switchable.applyTo(oplusKsState, oplusKsState2);
            return;
        }
        this.currentState = oplusKsState;
        OplusKsSwitchable oplusKsSwitchable = this.switchable;
        if (z) {
            oplusKsSwitchable.animateTo(oplusKsState, oplusKsState2);
        } else {
            oplusKsSwitchable.applyTo(oplusKsState, oplusKsState2);
        }
    }

    public final OplusKsState getState() {
        return this.currentState;
    }

    public final boolean isPasswordAppearing() {
        return this.switchable.isExecutingAppearAnim();
    }

    public final boolean isStateBiometric() {
        return this.currentState == OplusKsState.STATE_BIOMETRIC;
    }

    public final boolean isStateLockout() {
        return this.currentState == OplusKsState.STATE_LOCKOUT;
    }

    public final boolean isStateNormal() {
        return this.currentState == OplusKsState.STATE_NORMAL;
    }

    public final void startAppearAnimator() {
        this.switchable.startAppearAnimator();
    }

    public final void startAppearAnimatorForBiometric() {
        this.currentState = OplusKsState.STATE_BIOMETRIC;
        this.switchable.startAppearAnimatorForBiometric();
    }

    public final void startBouncerRetractAnimation(Runnable runnable) {
        this.switchable.startBouncerRetractAnimation(runnable);
    }

    public final void startDisappearAnimation(Runnable runnable) {
        this.switchable.startDisappearAnimation(runnable);
    }

    public final void startSafeModeAppearAnimator() {
        OplusKsState oplusKsState = this.currentState;
        OplusKsState oplusKsState2 = OplusKsState.STATE_OLOCK;
        this.currentState = oplusKsState2;
        this.switchable.animateTo(oplusKsState2, oplusKsState);
    }
}
