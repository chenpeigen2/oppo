package com.android.settingslib.bluetooth.devicesettings.data.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class DeviceSettingServiceConnection$settingIdToItemMapping$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeviceSettingServiceConnection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceSettingServiceConnection$settingIdToItemMapping$1(DeviceSettingServiceConnection deviceSettingServiceConnection, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceSettingServiceConnection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceSettingServiceConnection$settingIdToItemMapping$1 deviceSettingServiceConnection$settingIdToItemMapping$1 = new DeviceSettingServiceConnection$settingIdToItemMapping$1(this.this$0, continuation);
        deviceSettingServiceConnection$settingIdToItemMapping$1.L$0 = obj;
        return deviceSettingServiceConnection$settingIdToItemMapping$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceSettingServiceConnection$settingIdToItemMapping$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f1, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r1, r13, r12) == r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0103, code lost:
    
        if (r1.emit(r13, r12) != r0) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$settingIdToItemMapping$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
