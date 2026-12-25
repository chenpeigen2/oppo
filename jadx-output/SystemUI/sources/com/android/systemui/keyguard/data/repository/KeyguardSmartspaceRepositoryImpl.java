package com.android.systemui.keyguard.data.repository;

import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardSmartspaceRepositoryImpl implements KeyguardSmartspaceRepository {
    private final MutableStateFlow _bcSmartspaceVisibility;
    private final CoroutineScope applicationScope;
    private final StateFlow bcSmartspaceVisibility;
    private final StateFlow isWeatherEnabled;
    private final SecureSettings secureSettings;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardSmartspaceRepositoryImpl$isWeatherEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public KeyguardSmartspaceRepositoryImpl(SecureSettings secureSettings, UserTracker userTracker, CoroutineScope coroutineScope) {
        this.secureSettings = secureSettings;
        this.userTracker = userTracker;
        this.applicationScope = coroutineScope;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(8);
        this._bcSmartspaceVisibility = MutableStateFlow;
        this.bcSmartspaceVisibility = FlowKt.asStateFlow(MutableStateFlow);
        Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(secureSettings, -1, "lockscreen_weather_enabled"), new AnonymousClass1(2, null));
        KeyguardSmartspaceRepositoryImpl$special$$inlined$map$1 keyguardSmartspaceRepositoryImpl$special$$inlined$map$1 = new KeyguardSmartspaceRepositoryImpl$special$$inlined$map$1();
        keyguardSmartspaceRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        keyguardSmartspaceRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isWeatherEnabled = FlowKt.stateIn(keyguardSmartspaceRepositoryImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.valueOf(getLockscreenWeatherEnabled()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getLockscreenWeatherEnabled() {
        return this.secureSettings.getIntForUser("lockscreen_weather_enabled", 1, this.userTracker.getUserId()) == 1;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardSmartspaceRepository
    public StateFlow getBcSmartspaceVisibility() {
        return this.bcSmartspaceVisibility;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardSmartspaceRepository
    public StateFlow isWeatherEnabled() {
        return this.isWeatherEnabled;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardSmartspaceRepository
    public void setBcSmartspaceVisibility(int i) {
        this._bcSmartspaceVisibility.setValue(Integer.valueOf(i));
    }
}
