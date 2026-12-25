package com.android.systemui.keyguard.domain.interactor;

import android.app.trust.TrustManager;
import com.android.internal.policy.IKeyguardStateCallback;
import com.android.systemui.CoreStartable;
import com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.keyguard.DismissCallbackRegistry;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardStateCallbackInteractor implements CoreStartable {
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final List<IKeyguardStateCallback> callbacks = new ArrayList();
    private final DismissCallbackRegistry dismissCallbackRegistry;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final SelectedUserInteractor selectedUserInteractor;
    private final SimBouncerInteractor simBouncerInteractor;
    private final TrustInteractor trustInteractor;
    private final TrustManager trustManager;
    private final WindowManagerLockscreenVisibilityInteractor wmLockscreenVisibilityInteractor;

    public KeyguardStateCallbackInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, SelectedUserInteractor selectedUserInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, TrustInteractor trustInteractor, SimBouncerInteractor simBouncerInteractor, DismissCallbackRegistry dismissCallbackRegistry, WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor, TrustManager trustManager) {
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.selectedUserInteractor = selectedUserInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.trustInteractor = trustInteractor;
        this.simBouncerInteractor = simBouncerInteractor;
        this.dismissCallbackRegistry = dismissCallbackRegistry;
        this.wmLockscreenVisibilityInteractor = windowManagerLockscreenVisibilityInteractor;
        this.trustManager = trustManager;
    }

    public final void addCallback(IKeyguardStateCallback iKeyguardStateCallback) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
        this.callbacks.add(iKeyguardStateCallback);
        KeyguardState currentState = this.keyguardTransitionInteractor.getCurrentState();
        KeyguardState keyguardState = KeyguardState.GONE;
        boolean z = false;
        iKeyguardStateCallback.onShowingStateChanged(!(currentState == keyguardState && this.keyguardTransitionInteractor.getStartedState() == keyguardState), this.selectedUserInteractor.getSelectedUserId());
        if (this.keyguardTransitionInteractor.getCurrentState() == keyguardState && this.keyguardTransitionInteractor.getStartedState() == keyguardState) {
            z = true;
        }
        iKeyguardStateCallback.onInputRestrictedStateChanged(!z);
        iKeyguardStateCallback.onTrustedChanged(((Boolean) this.trustInteractor.isTrusted().getValue()).booleanValue());
        iKeyguardStateCallback.onSimSecureStateChanged(((Boolean) this.simBouncerInteractor.isAnySimSecure().getValue()).booleanValue());
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
