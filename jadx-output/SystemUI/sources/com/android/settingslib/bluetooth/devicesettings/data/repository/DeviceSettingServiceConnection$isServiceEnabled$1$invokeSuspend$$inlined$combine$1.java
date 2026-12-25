package com.android.settingslib.bluetooth.devicesettings.data.repository;

import com.android.settingslib.bluetooth.devicesettings.data.model.ServiceConnectionStatus;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$1 implements Flow {
    public /* synthetic */ Flow[] $flowArray$inlined;
    public final /* synthetic */ int $r8$classId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$1$2, reason: invalid class name */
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
                    return new ServiceConnectionStatus[this.$flowArray.length];
                case 1:
                    return new List[this.$flowArray.length];
                default:
                    return new List[this.$flowArray.length];
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$1$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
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
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                List list = ArraysKt___ArraysKt.toList((ServiceConnectionStatus[]) ((Object[]) this.L$1));
                this.label = 1;
                if (flowCollector.emit(list, this) == coroutine_suspended) {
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

    public /* synthetic */ DeviceSettingServiceConnection$isServiceEnabled$1$invokeSuspend$$inlined$combine$1(int i) {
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
            case 1:
                Flow[] flowArr2 = this.$flowArray$inlined;
                AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
                anonymousClass22.$flowArray = flowArr2;
                VarHandle.storeStoreFence();
                Object objCombineInternal2 = CombineKt.combineInternal(flowCollector, flowArr2, anonymousClass22, new DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$lambda$2$$inlined$combine$1$3(3, null), continuation);
                if (objCombineInternal2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow[] flowArr3 = this.$flowArray$inlined;
                AnonymousClass2 anonymousClass23 = new AnonymousClass2(2);
                anonymousClass23.$flowArray = flowArr3;
                VarHandle.storeStoreFence();
                Object objCombineInternal3 = CombineKt.combineInternal(flowCollector, flowArr3, anonymousClass23, new DeviceSettingServiceConnection$waitUntilNonOptionalProviderReady$lambda$3$$inlined$combine$1$3(3, null), continuation);
                if (objCombineInternal3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
