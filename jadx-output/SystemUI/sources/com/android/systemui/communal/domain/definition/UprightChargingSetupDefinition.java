package com.android.systemui.communal.domain.definition;

import android.content.res.Resources;
import android.util.IndentingPrintWriter;
import com.android.systemui.communal.data.repository.ContextualSetupRepository;
import com.android.systemui.communal.data.repository.SetupState;
import com.android.systemui.communal.domain.interactor.UprightChargingInteractor;
import com.android.systemui.communal.domain.preconditions.CommonSetupPreconditions;
import com.android.systemui.util.kotlin.FlowDumper;
import com.android.systemui.util.kotlin.SimpleFlowDumper;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UprightChargingSetupDefinition implements ContextualSetupDefinition, FlowDumper {
    public static final Companion Companion = new Companion();
    public static final String FLOW_ID = "upright_charging_mode";
    private final CommonSetupPreconditions commonConditions;
    private final ContextualSetupRepository contextualSetupRepo;
    private final Flow isReady;
    private final Lazy priority$delegate;
    private final Resources resources;
    private final Lazy target$delegate;
    private final UprightChargingInteractor uprightChargingInteractor;
    public final /* synthetic */ SimpleFlowDumper $$delegate_0 = new SimpleFlowDumper();
    private final String id = FLOW_ID;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.definition.UprightChargingSetupDefinition$isReady$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.L$0 = (SetupState) obj;
            anonymousClass1.Z$0 = zBooleanValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SetupState setupState = (SetupState) this.L$0;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean((setupState instanceof SetupState.NotStarted) && z);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public UprightChargingSetupDefinition(CommonSetupPreconditions commonSetupPreconditions, UprightChargingInteractor uprightChargingInteractor, ContextualSetupRepository contextualSetupRepository, Resources resources) {
        this.commonConditions = commonSetupPreconditions;
        this.uprightChargingInteractor = uprightChargingInteractor;
        this.contextualSetupRepo = contextualSetupRepository;
        this.resources = resources;
        UprightChargingSetupDefinition$target$2 uprightChargingSetupDefinition$target$2 = new UprightChargingSetupDefinition$target$2();
        uprightChargingSetupDefinition$target$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.target$delegate = LazyKt__LazyJVMKt.lazy(uprightChargingSetupDefinition$target$2);
        UprightChargingSetupDefinition$$ExternalSyntheticLambda0 uprightChargingSetupDefinition$$ExternalSyntheticLambda0 = new UprightChargingSetupDefinition$$ExternalSyntheticLambda0();
        uprightChargingSetupDefinition$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.priority$delegate = LazyKt__LazyJVMKt.lazy(uprightChargingSetupDefinition$$ExternalSyntheticLambda0);
        this.isReady = dumpWhileCollecting(FlowKt.transformLatest(FlowKt.distinctUntilChanged(FlowKt.flowCombine(contextualSetupRepository.setupState(getId()), commonSetupPreconditions.getAllMet(), new AnonymousClass1(3, null))), new UprightChargingSetupDefinition$special$$inlined$flatMapLatest$1(null, this)), "isReady");
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("UprightChargingSetupDefinition:");
        printWriter.println("  id: " + getId());
        printWriter.println("  target: " + getTarget());
        dumpFlows(new IndentingPrintWriter(printWriter, "  "));
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public void dumpFlows(IndentingPrintWriter indentingPrintWriter) {
        this.$$delegate_0.dumpFlows(indentingPrintWriter);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends SharedFlow> F dumpReplayCache(F f, String str) {
        return (F) this.$$delegate_0.dumpReplayCache(f, str);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public <T, F extends StateFlow> F dumpValue(F f, String str) {
        return (F) this.$$delegate_0.dumpValue(f, str);
    }

    @Override // com.android.systemui.util.kotlin.FlowDumper
    public <T> Flow dumpWhileCollecting(Flow flow, String str) {
        return this.$$delegate_0.dumpWhileCollecting(flow, str);
    }

    @Override // com.android.systemui.communal.domain.definition.ContextualSetupDefinition
    public String getId() {
        return this.id;
    }

    @Override // com.android.systemui.communal.domain.definition.ContextualSetupDefinition
    public int getPriority() {
        return ((Number) this.priority$delegate.getValue()).intValue();
    }

    @Override // com.android.systemui.communal.domain.definition.ContextualSetupDefinition
    public SetupTarget getTarget() {
        return (SetupTarget) this.target$delegate.getValue();
    }

    @Override // com.android.systemui.communal.domain.definition.ContextualSetupDefinition
    public Flow isReady() {
        return this.isReady;
    }
}
