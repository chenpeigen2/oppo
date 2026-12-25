package com.android.systemui.communal;

import com.android.systemui.CoreStartable;
import com.android.systemui.communal.data.model.SuppressionReason;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalSuppressionStartable implements CoreStartable {
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher bgDispatcher;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final Set<Flow> suppressionFlows;
    private final TableLogBuffer tableLogBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.CommunalSuppressionStartable$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = CommunalSuppressionStartable.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<? extends SuppressionReason> list = (List) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CommunalSuppressionStartable.this.communalSettingsInteractor.setSuppressionReasons(list);
            return Unit.INSTANCE;
        }
    }

    public CommunalSuppressionStartable(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Set<Flow> set, CommunalSettingsInteractor communalSettingsInteractor, TableLogBuffer tableLogBuffer) {
        this.applicationScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.suppressionFlows = set;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.tableLogBuffer = tableLogBuffer;
    }

    private final Flow getSuppressionReasons() {
        if (!this.communalSettingsInteractor.isCommunalFlagEnabled()) {
            return FlowKt.flowOf(CollectionsKt__CollectionsJVMKt.listOf(SuppressionReason.ReasonFlagDisabled.INSTANCE));
        }
        Flow[] flowArr = (Flow[]) CollectionsKt___CollectionsKt.toList(this.suppressionFlows).toArray(new Flow[0]);
        CommunalSuppressionStartable$getSuppressionReasons$$inlined$combine$1 communalSuppressionStartable$getSuppressionReasons$$inlined$combine$1 = new CommunalSuppressionStartable$getSuppressionReasons$$inlined$combine$1();
        communalSuppressionStartable$getSuppressionReasons$$inlined$combine$1.$flowArray$inlined = flowArr;
        VarHandle.storeStoreFence();
        return communalSuppressionStartable$getSuppressionReasons$$inlined$combine$1;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        FlowKt.launchIn(FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.onEach(getSuppressionReasons(), new AnonymousClass1(null)), this.tableLogBuffer, "", "suppressionReasons", CollectionsKt__CollectionsKt.emptyList()), this.bgDispatcher), this.applicationScope);
    }
}
