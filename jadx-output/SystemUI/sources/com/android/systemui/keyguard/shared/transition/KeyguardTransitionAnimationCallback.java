package com.android.systemui.keyguard.shared.transition;

import com.android.systemui.keyguard.shared.model.KeyguardState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface KeyguardTransitionAnimationCallback {
    void onAnimationCanceled(KeyguardState keyguardState, KeyguardState keyguardState2);

    void onAnimationEnded(KeyguardState keyguardState, KeyguardState keyguardState2);

    void onAnimationStarted(KeyguardState keyguardState, KeyguardState keyguardState2);
}
