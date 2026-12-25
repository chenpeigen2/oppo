package com.android.settingslib.bluetooth.devicesettings.data.repository;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$lambda$2$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$lambda$2$$inlined$combine$1$3 deviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$lambda$2$$inlined$combine$1$3 = new DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$lambda$2$$inlined$combine$1$3(3, (Continuation) obj3);
        deviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$lambda$2$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        deviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$lambda$2$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return deviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$lambda$2$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            List listFlatten = CollectionsKt__IterablesKt.flatten(ArraysKt___ArraysKt.toList((List[]) ((Object[]) this.L$1)));
            this.label = 1;
            if (flowCollector.emit(listFlatten, this) == coroutine_suspended) {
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
