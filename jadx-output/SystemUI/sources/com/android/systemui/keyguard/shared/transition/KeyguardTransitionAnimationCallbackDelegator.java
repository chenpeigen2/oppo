package com.android.systemui.keyguard.shared.transition;

import com.android.systemui.keyguard.shared.model.KeyguardState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardTransitionAnimationCallbackDelegator implements KeyguardTransitionAnimationCallback {
    private KeyguardTransitionAnimationCallback delegate;

    public final KeyguardTransitionAnimationCallback getDelegate() {
        return this.delegate;
    }

    @Override // com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallback
    public void onAnimationCanceled(KeyguardState keyguardState, KeyguardState keyguardState2) {
        KeyguardTransitionAnimationCallback keyguardTransitionAnimationCallback = this.delegate;
        if (keyguardTransitionAnimationCallback != null) {
            keyguardTransitionAnimationCallback.onAnimationCanceled(keyguardState, keyguardState2);
        }
    }

    @Override // com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallback
    public void onAnimationEnded(KeyguardState keyguardState, KeyguardState keyguardState2) {
        KeyguardTransitionAnimationCallback keyguardTransitionAnimationCallback = this.delegate;
        if (keyguardTransitionAnimationCallback != null) {
            keyguardTransitionAnimationCallback.onAnimationEnded(keyguardState, keyguardState2);
        }
    }

    @Override // com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallback
    public void onAnimationStarted(KeyguardState keyguardState, KeyguardState keyguardState2) {
        KeyguardTransitionAnimationCallback keyguardTransitionAnimationCallback = this.delegate;
        if (keyguardTransitionAnimationCallback != null) {
            keyguardTransitionAnimationCallback.onAnimationStarted(keyguardState, keyguardState2);
        }
    }

    public final void setDelegate(KeyguardTransitionAnimationCallback keyguardTransitionAnimationCallback) {
        this.delegate = keyguardTransitionAnimationCallback;
    }
}
