package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.keyguard.DismissCallbackRegistry;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.data.repository.TrustRepository;
import com.android.systemui.keyguard.shared.model.KeyguardDone;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardDismissInteractor {
    private final AlternateBouncerInteractor alternateBouncerInteractor;
    private final Flow biometricAuthenticatedRequestDismissKeyguard;
    private final DismissCallbackRegistry dismissCallbackRegistry;
    private final Flow dismissKeyguardRequest;
    private final Flow dismissKeyguardRequestWithImmediateDismissAction;
    private final Flow dismissKeyguardRequestWithoutImmediateDismissAction;
    private final Flow keyguardDone;
    private final KeyguardRepository keyguardRepository;
    private final CoroutineDispatcher mainDispatcher;
    private final Flow onTrustGrantedRequestDismissKeyguard;
    private final Flow primaryAuthenticated;
    private final PrimaryBouncerInteractor primaryBouncerInteractor;
    private final CoroutineScope scope;
    private final SelectedUserInteractor selectedUserInteractor;
    private final Flow userRequestedBouncerWhenAlreadyAuthenticated;

    public KeyguardDismissInteractor(CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, KeyguardRepository keyguardRepository, PrimaryBouncerInteractor primaryBouncerInteractor, SelectedUserInteractor selectedUserInteractor, DismissCallbackRegistry dismissCallbackRegistry, AlternateBouncerInteractor alternateBouncerInteractor, TrustRepository trustRepository, PowerInteractor powerInteractor) {
        this.mainDispatcher = coroutineDispatcher;
        this.scope = coroutineScope;
        this.keyguardRepository = keyguardRepository;
        this.primaryBouncerInteractor = primaryBouncerInteractor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.dismissCallbackRegistry = dismissCallbackRegistry;
        this.alternateBouncerInteractor = alternateBouncerInteractor;
        Flow keyguardAuthenticatedBiometrics = primaryBouncerInteractor.getKeyguardAuthenticatedBiometrics();
        int i = 0;
        KeyguardDismissInteractor$special$$inlined$map$1 keyguardDismissInteractor$special$$inlined$map$1 = new KeyguardDismissInteractor$special$$inlined$map$1(i);
        keyguardDismissInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = keyguardAuthenticatedBiometrics;
        VarHandle.storeStoreFence();
        this.biometricAuthenticatedRequestDismissKeyguard = keyguardDismissInteractor$special$$inlined$map$1;
        Flow trustAgentRequestingToDismissKeyguard = trustRepository.getTrustAgentRequestingToDismissKeyguard();
        KeyguardDismissInteractor$special$$inlined$filter$1 keyguardDismissInteractor$special$$inlined$filter$1 = new KeyguardDismissInteractor$special$$inlined$filter$1();
        keyguardDismissInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = trustAgentRequestingToDismissKeyguard;
        keyguardDismissInteractor$special$$inlined$filter$1.this$0 = this;
        keyguardDismissInteractor$special$$inlined$filter$1.$powerInteractor$inlined = powerInteractor;
        VarHandle.storeStoreFence();
        KeyguardDismissInteractor$special$$inlined$map$2 keyguardDismissInteractor$special$$inlined$map$2 = new KeyguardDismissInteractor$special$$inlined$map$2(i);
        keyguardDismissInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = keyguardDismissInteractor$special$$inlined$filter$1;
        VarHandle.storeStoreFence();
        this.onTrustGrantedRequestDismissKeyguard = keyguardDismissInteractor$special$$inlined$map$2;
        Flow keyguardAuthenticatedPrimaryAuth = primaryBouncerInteractor.getKeyguardAuthenticatedPrimaryAuth();
        KeyguardDismissInteractor$special$$inlined$filter$2 keyguardDismissInteractor$special$$inlined$filter$2 = new KeyguardDismissInteractor$special$$inlined$filter$2(i);
        keyguardDismissInteractor$special$$inlined$filter$2.$this_unsafeTransform$inlined = keyguardAuthenticatedPrimaryAuth;
        keyguardDismissInteractor$special$$inlined$filter$2.this$0 = this;
        VarHandle.storeStoreFence();
        int i2 = 1;
        KeyguardDismissInteractor$special$$inlined$map$2 keyguardDismissInteractor$special$$inlined$map$22 = new KeyguardDismissInteractor$special$$inlined$map$2(i2);
        keyguardDismissInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = keyguardDismissInteractor$special$$inlined$filter$2;
        VarHandle.storeStoreFence();
        this.primaryAuthenticated = keyguardDismissInteractor$special$$inlined$map$22;
        Flow userRequestedBouncerWhenAlreadyAuthenticated = primaryBouncerInteractor.getUserRequestedBouncerWhenAlreadyAuthenticated();
        KeyguardDismissInteractor$special$$inlined$filter$2 keyguardDismissInteractor$special$$inlined$filter$22 = new KeyguardDismissInteractor$special$$inlined$filter$2(i2);
        keyguardDismissInteractor$special$$inlined$filter$22.$this_unsafeTransform$inlined = userRequestedBouncerWhenAlreadyAuthenticated;
        keyguardDismissInteractor$special$$inlined$filter$22.this$0 = this;
        VarHandle.storeStoreFence();
        int i3 = 2;
        KeyguardDismissInteractor$special$$inlined$map$2 keyguardDismissInteractor$special$$inlined$map$23 = new KeyguardDismissInteractor$special$$inlined$map$2(i3);
        keyguardDismissInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = keyguardDismissInteractor$special$$inlined$filter$22;
        VarHandle.storeStoreFence();
        this.userRequestedBouncerWhenAlreadyAuthenticated = keyguardDismissInteractor$special$$inlined$map$23;
        this.keyguardDone = keyguardRepository.getKeyguardDone();
        Flow flowSample = FlowKt.sample(kotlinx.coroutines.flow.FlowKt.merge(keyguardDismissInteractor$special$$inlined$map$1, keyguardDismissInteractor$special$$inlined$map$2, keyguardDismissInteractor$special$$inlined$map$22, keyguardDismissInteractor$special$$inlined$map$23), keyguardRepository.getDismissAction());
        this.dismissKeyguardRequest = flowSample;
        KeyguardDismissInteractor$special$$inlined$map$1 keyguardDismissInteractor$special$$inlined$map$12 = new KeyguardDismissInteractor$special$$inlined$map$1(i2);
        keyguardDismissInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowSample;
        VarHandle.storeStoreFence();
        KeyguardDismissInteractor$special$$inlined$map$2 keyguardDismissInteractor$special$$inlined$map$24 = new KeyguardDismissInteractor$special$$inlined$map$2(3);
        keyguardDismissInteractor$special$$inlined$map$24.$this_unsafeTransform$inlined = keyguardDismissInteractor$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        this.dismissKeyguardRequestWithImmediateDismissAction = keyguardDismissInteractor$special$$inlined$map$24;
        KeyguardDismissInteractor$special$$inlined$map$1 keyguardDismissInteractor$special$$inlined$map$13 = new KeyguardDismissInteractor$special$$inlined$map$1(i3);
        keyguardDismissInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = flowSample;
        VarHandle.storeStoreFence();
        KeyguardDismissInteractor$special$$inlined$map$2 keyguardDismissInteractor$special$$inlined$map$25 = new KeyguardDismissInteractor$special$$inlined$map$2(4);
        keyguardDismissInteractor$special$$inlined$map$25.$this_unsafeTransform$inlined = keyguardDismissInteractor$special$$inlined$map$13;
        VarHandle.storeStoreFence();
        this.dismissKeyguardRequestWithoutImmediateDismissAction = keyguardDismissInteractor$special$$inlined$map$25;
    }

    public final Flow getDismissKeyguardRequestWithImmediateDismissAction() {
        return this.dismissKeyguardRequestWithImmediateDismissAction;
    }

    public final Flow getDismissKeyguardRequestWithoutImmediateDismissAction() {
        return this.dismissKeyguardRequestWithoutImmediateDismissAction;
    }

    public final Flow getKeyguardDone() {
        return this.keyguardDone;
    }

    public final Object setKeyguardDone(KeyguardDone keyguardDone, Continuation continuation) {
        Object keyguardDone2 = this.keyguardRepository.setKeyguardDone(keyguardDone, continuation);
        return keyguardDone2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? keyguardDone2 : Unit.INSTANCE;
    }
}
