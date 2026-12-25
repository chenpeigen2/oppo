package com.oplus.keyguard.security.anim;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusKsSwitchable {
    void animateTo(OplusKsState oplusKsState, OplusKsState oplusKsState2);

    void applyTo(OplusKsState oplusKsState, OplusKsState oplusKsState2);

    void cancelAnimate();

    boolean isExecutingAppearAnim();

    void setOnStateListener(OnStateChangedListener onStateChangedListener);

    void startAppearAnimator();

    void startAppearAnimatorForBiometric();

    void startBouncerRetractAnimation(Runnable runnable);

    void startDisappearAnimation(Runnable runnable);
}
