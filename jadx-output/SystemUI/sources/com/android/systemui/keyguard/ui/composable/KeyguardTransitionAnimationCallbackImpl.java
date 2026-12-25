package com.android.systemui.keyguard.ui.composable;

import android.view.View;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardTransitionAnimationCallbackImpl implements KeyguardTransitionAnimationCallback {
    private final KeyguardClockInteractor clockInteractor;
    private final InteractionJankMonitor interactionJankMonitor;
    private final View view;

    public KeyguardTransitionAnimationCallbackImpl(View view, InteractionJankMonitor interactionJankMonitor, KeyguardClockInteractor keyguardClockInteractor) {
        this.view = view;
        this.interactionJankMonitor = interactionJankMonitor;
        this.clockInteractor = keyguardClockInteractor;
    }

    public static Integer cujOrNull(KeyguardState keyguardState, KeyguardState keyguardState2) {
        KeyguardState keyguardState3 = KeyguardState.AOD;
        if (keyguardState == keyguardState3) {
            return 23;
        }
        if (keyguardState2 == keyguardState3) {
            return 24;
        }
        return keyguardState2 == KeyguardState.DOZING ? 159 : null;
    }

    @Override // com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallback
    public void onAnimationCanceled(KeyguardState keyguardState, KeyguardState keyguardState2) {
        Integer numCujOrNull = cujOrNull(keyguardState, keyguardState2);
        if (numCujOrNull != null) {
            this.interactionJankMonitor.cancel(numCujOrNull.intValue());
        }
    }

    @Override // com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallback
    public void onAnimationEnded(KeyguardState keyguardState, KeyguardState keyguardState2) {
        Integer numCujOrNull = cujOrNull(keyguardState, keyguardState2);
        if (numCujOrNull != null) {
            this.interactionJankMonitor.end(numCujOrNull.intValue());
        }
    }

    @Override // com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallback
    public void onAnimationStarted(KeyguardState keyguardState, KeyguardState keyguardState2) {
        Integer numCujOrNull = cujOrNull(keyguardState, keyguardState2);
        if (numCujOrNull != null) {
            this.interactionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withView(numCujOrNull.intValue(), this.view).setTag(this.clockInteractor.getRenderedClockId()));
        }
    }
}
