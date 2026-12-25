package com.oplus.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.CombineKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1 implements Flow {
    public /* synthetic */ Object $flowArray$inlined;
    public final /* synthetic */ int $r8$classId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ Flow[] $flowArray;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new KeyguardQuickAffordanceConfig.LockScreenState[this.$flowArray.length];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.domain.interactor.OplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(3, (Continuation) obj3);
            anonymousClass3.L$0 = (FlowCollector) obj;
            anonymousClass3.L$1 = (Object[]) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardQuickAffordanceConfig.LockScreenState[] lockScreenStateArr = (KeyguardQuickAffordanceConfig.LockScreenState[]) objArr;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
                this.label = 1;
                if (flowCollector.emit(lockScreenStateArr, this) == coroutine_suspended) {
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

    public /* synthetic */ OplusKeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow[] flowArr = (Flow[]) this.$flowArray$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$flowArray = flowArr;
                VarHandle.storeStoreFence();
                Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr, anonymousClass2, new AnonymousClass3(3, null), continuation);
                if (objCombineInternal != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                StateFlow stateFlow = (StateFlow) this.$flowArray$inlined;
                OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$filter$1$2 oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$filter$1$2 = new OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$filter$1$2();
                oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$filter$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$filter$1$2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                StateFlow stateFlow2 = (StateFlow) this.$flowArray$inlined;
                OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$map$1$2 oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$map$1$2 = new OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$map$1$2();
                oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = stateFlow2.collect(oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                StateFlow stateFlow3 = (StateFlow) this.$flowArray$inlined;
                OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$map$2$2 oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$map$2$2 = new OplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$map$2$2();
                oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = stateFlow3.collect(oplusKeyguardQuickAffordanceInteractor$oplusQuickAffordance$suspendImpl$$inlined$map$2$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
