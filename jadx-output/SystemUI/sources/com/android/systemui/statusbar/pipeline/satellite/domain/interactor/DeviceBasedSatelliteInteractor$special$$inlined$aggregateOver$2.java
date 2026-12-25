package com.android.systemui.statusbar.pipeline.satellite.domain.interactor;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.CombineKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ Object $defaultValue$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.satellite.domain.interactor.DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Flow {
        public /* synthetic */ Flow[] $flowArray$inlined;
        public final /* synthetic */ int $r8$classId;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.satellite.domain.interactor.DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements Function0 {
            public /* synthetic */ Flow[] $flowArray;
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ AnonymousClass2(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (this.$r8$classId) {
                    case 0:
                        return new Boolean[this.$flowArray.length];
                    default:
                        return new Boolean[this.$flowArray.length];
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.satellite.domain.interactor.DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2$1$3, reason: invalid class name */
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
                    Boolean[] boolArr = (Boolean[]) objArr;
                    int length = boolArr.length;
                    boolean z = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z = true;
                            break;
                        }
                        if (!boolArr[i2].booleanValue()) {
                            break;
                        }
                        i2++;
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
                    this.label = 1;
                    if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.Flow
        public final Object collect(FlowCollector flowCollector, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    Flow[] flowArr = this.$flowArray$inlined;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
                    anonymousClass2.$flowArray = flowArr;
                    VarHandle.storeStoreFence();
                    Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr, anonymousClass2, new AnonymousClass3(3, null), continuation);
                    if (objCombineInternal != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    break;
                default:
                    Flow[] flowArr2 = this.$flowArray$inlined;
                    AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
                    anonymousClass22.$flowArray = flowArr2;
                    VarHandle.storeStoreFence();
                    Object objCombineInternal2 = CombineKt.combineInternal(flowCollector, flowArr2, anonymousClass22, new DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$4$1$3(3, null), continuation);
                    if (objCombineInternal2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2(Continuation continuation, Object obj) {
        super(3, continuation);
        this.$defaultValue$inlined = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2 deviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2 = new DeviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2((Continuation) obj3, this.$defaultValue$inlined);
        deviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2.L$0 = (FlowCollector) obj;
        deviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2.L$1 = obj2;
        return deviceBasedSatelliteInteractor$special$$inlined$aggregateOver$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) obj2;
            if (list.isEmpty()) {
                flowFlowOf = FlowKt.flowOf(this.$defaultValue$inlined);
            } else {
                Flow[] flowArr = (Flow[]) CollectionsKt___CollectionsKt.toList(list).toArray(new Flow[0]);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.$flowArray$inlined = flowArr;
                VarHandle.storeStoreFence();
                flowFlowOf = anonymousClass1;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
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
