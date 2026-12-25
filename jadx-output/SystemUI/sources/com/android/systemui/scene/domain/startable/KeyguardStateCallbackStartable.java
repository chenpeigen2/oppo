package com.android.systemui.scene.domain.startable;

import com.android.internal.policy.IKeyguardStateCallback;
import com.android.systemui.CoreStartable;
import com.android.systemui.bouncer.domain.interactor.SimBouncerInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.domain.interactor.TrustInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardStateCallbackStartable implements CoreStartable {
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final List<IKeyguardStateCallback> callbacks = new ArrayList();
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final SceneInteractor sceneInteractor;
    private final SelectedUserInteractor selectedUserInteractor;
    private final SimBouncerInteractor simBouncerInteractor;
    private final TrustInteractor trustInteractor;

    public KeyguardStateCallbackStartable(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, SceneInteractor sceneInteractor, SelectedUserInteractor selectedUserInteractor, DeviceEntryInteractor deviceEntryInteractor, SimBouncerInteractor simBouncerInteractor, TrustInteractor trustInteractor) {
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.sceneInteractor = sceneInteractor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.simBouncerInteractor = simBouncerInteractor;
        this.trustInteractor = trustInteractor;
    }

    public final void addCallback(IKeyguardStateCallback iKeyguardStateCallback) {
        throw new IllegalStateException("New code path not supported when SceneContainerFlag is disabled.".toString());
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
