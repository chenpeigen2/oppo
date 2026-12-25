package com.android.systemui.keyguard.data.repository;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.keyguard.shared.model.AuthenticationFlags;
import com.android.systemui.user.data.repository.UserRepository;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StrongAuthTracker extends LockPatternUtils.StrongAuthTracker {
    private final MutableStateFlow _authFlags;
    private final MutableStateFlow _nonStrongBiometricAllowed;
    private final StateFlow currentUserAuthFlags;
    private final Flow isNonStrongBiometricAllowed;
    private final Flow isStrongBiometricAllowed;
    private final Flow selectedUserId;
    private final UserRepository userRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.StrongAuthTracker$isNonStrongBiometricAllowed$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.Z$1 = zBooleanValue2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public StrongAuthTracker(UserRepository userRepository, Context context, Looper looper, CoroutineScope coroutineScope) {
        super(context, looper);
        this.userRepository = userRepository;
        Flow flowSelectedUserInfo = userRepository.selectedUserInfo();
        StrongAuthTracker$special$$inlined$map$1 strongAuthTracker$special$$inlined$map$1 = new StrongAuthTracker$special$$inlined$map$1(0);
        strongAuthTracker$special$$inlined$map$1.$this_unsafeTransform$inlined = flowSelectedUserInfo;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(strongAuthTracker$special$$inlined$map$1);
        this.selectedUserId = flowDistinctUntilChanged;
        this._authFlags = StateFlowKt.MutableStateFlow(new AuthenticationFlags(getCurrentUserId(), getStrongAuthForUser(getCurrentUserId())));
        this._nonStrongBiometricAllowed = StateFlowKt.MutableStateFlow(new Pair(Integer.valueOf(getCurrentUserId()), Boolean.valueOf(isNonStrongBiometricAllowedAfterIdleTimeout(getCurrentUserId()))));
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.transformLatest(flowDistinctUntilChanged, new StrongAuthTracker$special$$inlined$flatMapLatest$1(null, this)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), new AuthenticationFlags(getCurrentUserId(), getStrongAuthForUser(getCurrentUserId())));
        this.currentUserAuthFlags = stateFlowStateIn;
        StrongAuthTracker$special$$inlined$map$2 strongAuthTracker$special$$inlined$map$2 = new StrongAuthTracker$special$$inlined$map$2();
        strongAuthTracker$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowStateIn;
        strongAuthTracker$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.isStrongBiometricAllowed = strongAuthTracker$special$$inlined$map$2;
        this.isNonStrongBiometricAllowed = FlowKt.combine(FlowKt.transformLatest(flowDistinctUntilChanged, new StrongAuthTracker$special$$inlined$flatMapLatest$2(null, this)), strongAuthTracker$special$$inlined$map$2, new AnonymousClass2(3, null));
    }

    private final int getCurrentUserId() {
        return this.userRepository.getSelectedUserInfo().id;
    }

    public final StateFlow getCurrentUserAuthFlags() {
        return this.currentUserAuthFlags;
    }

    public final Flow isNonStrongBiometricAllowed() {
        return this.isNonStrongBiometricAllowed;
    }

    public final Flow isStrongBiometricAllowed() {
        return this.isStrongBiometricAllowed;
    }

    public final void onIsNonStrongBiometricAllowedChanged(int i) {
        boolean zIsNonStrongBiometricAllowedAfterIdleTimeout = isNonStrongBiometricAllowedAfterIdleTimeout(i);
        this._nonStrongBiometricAllowed.setValue(new Pair(Integer.valueOf(i), Boolean.valueOf(zIsNonStrongBiometricAllowedAfterIdleTimeout)));
        StringBuilder sb = new StringBuilder("onIsNonStrongBiometricAllowedChanged for userId: ");
        sb.append(i);
        sb.append(", ");
        ChildHelper$$ExternalSyntheticOutline0.m("BiometricsRepositoryImpl", sb, zIsNonStrongBiometricAllowedAfterIdleTimeout);
    }

    public final void onStrongAuthRequiredChanged(int i) {
        int strongAuthForUser = getStrongAuthForUser(i);
        this._authFlags.setValue(new AuthenticationFlags(i, strongAuthForUser));
        Log.d("BiometricsRepositoryImpl", "onStrongAuthRequiredChanged for userId: " + i + ", flag value: " + strongAuthForUser);
    }
}
