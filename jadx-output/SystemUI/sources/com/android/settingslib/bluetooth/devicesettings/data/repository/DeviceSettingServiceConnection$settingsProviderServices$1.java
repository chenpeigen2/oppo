package com.android.settingslib.bluetooth.devicesettings.data.repository;

import android.content.Intent;
import com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DeviceSettingServiceConnection$settingsProviderServices$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ DeviceSettingServiceConnection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceSettingServiceConnection$settingsProviderServices$1(DeviceSettingServiceConnection deviceSettingServiceConnection, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceSettingServiceConnection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeviceSettingServiceConnection$settingsProviderServices$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceSettingServiceConnection$settingsProviderServices$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceSettingServiceConnection deviceSettingServiceConnection = this.this$0;
            this.label = 1;
            obj = DeviceSettingServiceConnection.access$distinctEndPoints(deviceSettingServiceConnection, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        List<DeviceSettingServiceConnection.EndPoint> list = (List) obj;
        if (list == null) {
            return null;
        }
        DeviceSettingServiceConnection deviceSettingServiceConnection2 = this.this$0;
        ArrayList arrayList = new ArrayList();
        for (DeviceSettingServiceConnection.EndPoint endPoint : list) {
            Intent intent = endPoint.toIntent();
            if (intent != null) {
                ConcurrentHashMap concurrentHashMap = deviceSettingServiceConnection2.services;
                DeviceSettingServiceConnection$$ExternalSyntheticLambda0 deviceSettingServiceConnection$$ExternalSyntheticLambda0 = new DeviceSettingServiceConnection$$ExternalSyntheticLambda0(1);
                deviceSettingServiceConnection$$ExternalSyntheticLambda0.f$0 = deviceSettingServiceConnection2;
                deviceSettingServiceConnection$$ExternalSyntheticLambda0.f$1 = intent;
                VarHandle.storeStoreFence();
                DeviceSettingServiceConnection$$ExternalSyntheticLambda1 deviceSettingServiceConnection$$ExternalSyntheticLambda1 = new DeviceSettingServiceConnection$$ExternalSyntheticLambda1(2);
                deviceSettingServiceConnection$$ExternalSyntheticLambda1.f$0 = deviceSettingServiceConnection$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                pair = new Pair(endPoint, concurrentHashMap.computeIfAbsent(endPoint, deviceSettingServiceConnection$$ExternalSyntheticLambda1));
            } else {
                pair = null;
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt__MapsKt.toMap(arrayList);
    }
}
