package com.android.systemui.communal;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.data.repository.CommunalMediaRepository;
import com.android.systemui.communal.data.repository.CommunalMediaRepositoryImpl;
import com.android.systemui.communal.data.repository.CommunalSmartspaceRepository;
import com.android.systemui.communal.data.repository.CommunalSmartspaceRepositoryImpl;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalOngoingContentStartable implements CoreStartable {
    private final CoroutineScope bgScope;
    private final CommunalInteractor communalInteractor;
    private final CommunalMediaRepository communalMediaRepository;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final CommunalSmartspaceRepository communalSmartspaceRepository;
    public final boolean showUmoOnHub;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.CommunalOngoingContentStartable$start$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.CommunalOngoingContentStartable$start$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01551 implements FlowCollector {
            public /* synthetic */ CommunalOngoingContentStartable this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                CommunalOngoingContentStartable communalOngoingContentStartable = this.this$0;
                if (zBooleanValue) {
                    if (communalOngoingContentStartable.showUmoOnHub) {
                        ((CommunalMediaRepositoryImpl) communalOngoingContentStartable.communalMediaRepository).startListening();
                    }
                    ((CommunalSmartspaceRepositoryImpl) communalOngoingContentStartable.communalSmartspaceRepository).startListening();
                } else {
                    if (communalOngoingContentStartable.showUmoOnHub) {
                        ((CommunalMediaRepositoryImpl) communalOngoingContentStartable.communalMediaRepository).stopListening();
                    }
                    ((CommunalSmartspaceRepositoryImpl) communalOngoingContentStartable.communalSmartspaceRepository).stopListening();
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalOngoingContentStartable.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsCommunalEnabled = CommunalOngoingContentStartable.this.communalInteractor.isCommunalEnabled();
                CommunalOngoingContentStartable communalOngoingContentStartable = CommunalOngoingContentStartable.this;
                C01551 c01551 = new C01551();
                c01551.this$0 = communalOngoingContentStartable;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsCommunalEnabled.collect(c01551, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    public CommunalOngoingContentStartable(CoroutineScope coroutineScope, CommunalInteractor communalInteractor, CommunalMediaRepository communalMediaRepository, CommunalSettingsInteractor communalSettingsInteractor, CommunalSmartspaceRepository communalSmartspaceRepository, boolean z) {
        this.bgScope = coroutineScope;
        this.communalInteractor = communalInteractor;
        this.communalMediaRepository = communalMediaRepository;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalSmartspaceRepository = communalSmartspaceRepository;
        this.showUmoOnHub = z;
    }

    public final CoroutineScope getBgScope() {
        return this.bgScope;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.communalSettingsInteractor.isCommunalFlagEnabled()) {
            CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new AnonymousClass1(null), 7);
        }
    }
}
