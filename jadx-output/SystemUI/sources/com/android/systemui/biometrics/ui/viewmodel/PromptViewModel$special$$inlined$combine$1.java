package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.PromptPosition;
import com.android.systemui.display.shared.model.DisplayRotation;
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
import kotlinx.coroutines.flow.internal.CombineKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptViewModel$special$$inlined$combine$1 implements Flow {
    public /* synthetic */ Flow[] $flows$inlined;
    public final /* synthetic */ int $r8$classId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$combine$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements Function0 {
        public /* synthetic */ Flow[] $flows;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    return new Object[this.$flows.length];
                case 1:
                    return new Object[this.$flows.length];
                case 2:
                    return new Object[this.$flows.length];
                case 3:
                    return new Object[this.$flows.length];
                case 4:
                    return new Object[this.$flows.length];
                default:
                    return new Object[this.$flows.length];
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$special$$inlined$combine$1$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        int I$0;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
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
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                Object obj5 = objArr[3];
                Object obj6 = objArr[4];
                Object obj7 = objArr[5];
                BiometricModalities biometricModalities = (BiometricModalities) objArr[6];
                boolean zBooleanValue = ((Boolean) obj7).booleanValue();
                DisplayRotation displayRotation = (DisplayRotation) obj6;
                boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                PromptKind promptKind = (PromptKind) obj3;
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                if (zBooleanValue2) {
                    biometricModalities.getHasUdfps();
                }
                PromptPosition promptPosition = (zBooleanValue4 || zBooleanValue3 || zBooleanValue || promptKind.isOnePaneNoSensorLandscapeBiometric()) ? PromptPosition.Bottom : displayRotation == DisplayRotation.ROTATION_90 ? PromptPosition.Right : displayRotation == DisplayRotation.ROTATION_270 ? PromptPosition.Left : (displayRotation == DisplayRotation.ROTATION_180 && biometricModalities.getHasUdfps()) ? PromptPosition.Top : PromptPosition.Bottom;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
                this.label = 1;
                if (flowCollector.emit(promptPosition, this) == coroutine_suspended) {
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

    public /* synthetic */ PromptViewModel$special$$inlined$combine$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Flow[] flowArr = this.$flows$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
                anonymousClass2.$flows = flowArr;
                VarHandle.storeStoreFence();
                Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr, anonymousClass2, new AnonymousClass3(3, null), continuation);
                if (objCombineInternal != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Flow[] flowArr2 = this.$flows$inlined;
                AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
                anonymousClass22.$flows = flowArr2;
                VarHandle.storeStoreFence();
                Object objCombineInternal2 = CombineKt.combineInternal(flowCollector, flowArr2, anonymousClass22, new PromptViewModel$special$$inlined$combine$2$3(3, null), continuation);
                if (objCombineInternal2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                Flow[] flowArr3 = this.$flows$inlined;
                AnonymousClass2 anonymousClass23 = new AnonymousClass2(4);
                anonymousClass23.$flows = flowArr3;
                VarHandle.storeStoreFence();
                Object objCombineInternal3 = CombineKt.combineInternal(flowCollector, flowArr3, anonymousClass23, new PromptViewModel$special$$inlined$combine$5$3(3, null), continuation);
                if (objCombineInternal3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow[] flowArr4 = this.$flows$inlined;
                AnonymousClass2 anonymousClass24 = new AnonymousClass2(5);
                anonymousClass24.$flows = flowArr4;
                VarHandle.storeStoreFence();
                Object objCombineInternal4 = CombineKt.combineInternal(flowCollector, flowArr4, anonymousClass24, new PromptViewModel$special$$inlined$combine$6$3(3, null), continuation);
                if (objCombineInternal4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
