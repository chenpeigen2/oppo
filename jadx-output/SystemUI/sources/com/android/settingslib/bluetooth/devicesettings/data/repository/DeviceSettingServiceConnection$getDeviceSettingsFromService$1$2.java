package com.android.settingslib.bluetooth.devicesettings.data.repository;

import android.os.DeadObjectException;
import android.util.Log;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DeviceSettingServiceConnection$getDeviceSettingsFromService$1$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceSettingServiceConnection$getDeviceSettingsFromService$1$2 deviceSettingServiceConnection$getDeviceSettingsFromService$1$2 = new DeviceSettingServiceConnection$getDeviceSettingsFromService$1$2(3, (Continuation) obj3);
        deviceSettingServiceConnection$getDeviceSettingsFromService$1$2.L$0 = (FlowCollector) obj;
        deviceSettingServiceConnection$getDeviceSettingsFromService$1$2.L$1 = (Throwable) obj2;
        return deviceSettingServiceConnection$getDeviceSettingsFromService$1$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Throwable th = (Throwable) this.L$1;
            if (!(th instanceof DeadObjectException)) {
                throw th;
            }
            Log.e(DeviceSettingServiceConnection.TAG, "DeadObjectException happens when registering listener.", th);
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(listEmptyList, this) == coroutine_suspended) {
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
