package com.android.systemui.accessibility.data.repository;

import android.annotation.SuppressLint;
import android.view.accessibility.CaptioningManager;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.user.utils.UserScopedService;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CaptioningRepositoryImpl implements CaptioningRepository {
    private final CoroutineContext backgroundCoroutineContext;

    @SuppressLint({"NonInjectedService"})
    private final StateFlow captioningManager;
    private final StateFlow captioningModel;
    private final UserScopedService userScopedCaptioningManagerProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.data.repository.CaptioningRepositoryImpl$setIsSystemAudioCaptioningEnabled$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isEnabled;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$isEnabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CaptioningRepositoryImpl.this.new AnonymousClass2(this.$isEnabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CaptioningManager captioningManager = (CaptioningManager) CaptioningRepositoryImpl.this.captioningManager.getValue();
            if (captioningManager != null) {
                captioningManager.setSystemAudioCaptioningEnabled(this.$isEnabled);
            }
            return Unit.INSTANCE;
        }
    }

    public CaptioningRepositoryImpl(UserScopedService userScopedService, UserRepository userRepository, CoroutineContext coroutineContext, CoroutineScope coroutineScope) {
        this.userScopedCaptioningManagerProvider = userScopedService;
        this.backgroundCoroutineContext = coroutineContext;
        StateFlow selectedUser = userRepository.getSelectedUser();
        CaptioningRepositoryImpl$special$$inlined$map$1 captioningRepositoryImpl$special$$inlined$map$1 = new CaptioningRepositoryImpl$special$$inlined$map$1(0);
        captioningRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = selectedUser;
        captioningRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFlowOn = FlowKt.flowOn(captioningRepositoryImpl$special$$inlined$map$1, coroutineContext);
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowFlowOn, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.captioningManager = stateFlowStateIn;
        this.captioningModel = FlowKt.stateIn(FlowKt.transformLatest(FlowKt.filterNotNull(stateFlowStateIn), new CaptioningRepositoryImpl$special$$inlined$flatMapLatest$1(null, this)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
    }

    public static final Flow access$captioningModel(CaptioningRepositoryImpl captioningRepositoryImpl, CaptioningManager captioningManager) {
        captioningRepositoryImpl.getClass();
        Flow flowOnStart = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new CaptioningRepositoryImpl$captioningModel$2(captioningManager, null)), new CaptioningRepositoryImpl$captioningModel$3(2, null));
        CaptioningRepositoryImpl$special$$inlined$map$1 captioningRepositoryImpl$special$$inlined$map$1 = new CaptioningRepositoryImpl$special$$inlined$map$1(1);
        captioningRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        captioningRepositoryImpl$special$$inlined$map$1.this$0 = captioningManager;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(captioningRepositoryImpl$special$$inlined$map$1, captioningRepositoryImpl.backgroundCoroutineContext);
    }

    @Override // com.android.systemui.accessibility.data.repository.CaptioningRepository
    public StateFlow getCaptioningModel() {
        return this.captioningModel;
    }

    @Override // com.android.systemui.accessibility.data.repository.CaptioningRepository
    public Object setIsSystemAudioCaptioningEnabled(boolean z, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundCoroutineContext, new AnonymousClass2(z, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
