package com.android.systemui.keyguard.shared.model;

import com.android.compose.animation.scene.TransitionKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardTransitionKeys {
    public static final KeyguardTransitionKeys INSTANCE = new KeyguardTransitionKeys();
    private static final TransitionKey WithAnimationOverLockscreen = new TransitionKey("WithNotificationLaunchAnimation");
    private static final TransitionKey AodToGoneTransition = new TransitionKey("AodToGoneTransition");

    public final TransitionKey getAodToGoneTransition() {
        return AodToGoneTransition;
    }

    public final TransitionKey getWithAnimationOverLockscreen() {
        return WithAnimationOverLockscreen;
    }
}
