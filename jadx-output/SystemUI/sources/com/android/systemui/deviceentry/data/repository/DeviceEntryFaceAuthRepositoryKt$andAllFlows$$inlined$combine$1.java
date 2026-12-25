package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.log.table.TableLogBuffer;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1 implements Flow {
    public /* synthetic */ String $combinedLoggingInfo$inlined;
    public /* synthetic */ Flow[] $flowArray$inlined;
    public /* synthetic */ TableLogBuffer $tableLogBuffer$inlined;
    public /* synthetic */ List $this_andAllFlows$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ Flow[] $flowArray;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new Boolean[this.$flowArray.length];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        final /* synthetic */ String $combinedLoggingInfo$inlined;
        final /* synthetic */ TableLogBuffer $tableLogBuffer$inlined;
        final /* synthetic */ List $this_andAllFlows$inlined;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, TableLogBuffer tableLogBuffer, String str, List list) {
            super(3, continuation);
            this.$tableLogBuffer$inlined = tableLogBuffer;
            this.$combinedLoggingInfo$inlined = str;
            this.$this_andAllFlows$inlined = list;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3((Continuation) obj3, this.$tableLogBuffer$inlined, this.$combinedLoggingInfo$inlined, this.$this_andAllFlows$inlined);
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
                if (boolArr.length == 0) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
                    return null;
                }
                Boolean boolBoxBoolean = boolArr[0];
                int lastIndex = ArraysKt___ArraysKt.getLastIndex(boolArr);
                if (1 <= lastIndex) {
                    int i2 = 1;
                    while (true) {
                        boolean zBooleanValue = boolArr[i2].booleanValue();
                        boolean zBooleanValue2 = boolBoxBoolean.booleanValue();
                        this.$tableLogBuffer$inlined.logChange("", (String) ((Pair) this.$this_andAllFlows$inlined.get(i2)).getSecond(), zBooleanValue);
                        boolBoxBoolean = Boxing.boxBoolean(zBooleanValue2 && zBooleanValue);
                        if (i2 == lastIndex) {
                            break;
                        }
                        i2++;
                    }
                }
                boolean zBooleanValue3 = boolBoxBoolean.booleanValue();
                this.$tableLogBuffer$inlined.logChange("", this.$combinedLoggingInfo$inlined, zBooleanValue3);
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(zBooleanValue3);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean2, this) == coroutine_suspended) {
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

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow[] flowArr = this.$flowArray$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$flowArray = flowArr;
        VarHandle.storeStoreFence();
        Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr, anonymousClass2, new AnonymousClass3(null, this.$tableLogBuffer$inlined, this.$combinedLoggingInfo$inlined, this.$this_andAllFlows$inlined), continuation);
        return objCombineInternal == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCombineInternal : Unit.INSTANCE;
    }
}
