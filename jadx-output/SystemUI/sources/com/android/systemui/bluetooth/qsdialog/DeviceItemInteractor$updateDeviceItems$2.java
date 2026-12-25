package com.android.systemui.bluetooth.qsdialog;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DeviceItemInteractor$updateDeviceItems$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ DeviceFetchTrigger $trigger;
    long J$0;
    private /* synthetic */ Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ DeviceItemInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceItemInteractor$updateDeviceItems$2(DeviceItemInteractor deviceItemInteractor, DeviceFetchTrigger deviceFetchTrigger, Context context, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceItemInteractor;
        this.$trigger = deviceFetchTrigger;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceItemInteractor$updateDeviceItems$2 deviceItemInteractor$updateDeviceItems$2 = new DeviceItemInteractor$updateDeviceItems$2(this.this$0, this.$trigger, this.$context, continuation);
        deviceItemInteractor$updateDeviceItems$2.L$0 = obj;
        return deviceItemInteractor$updateDeviceItems$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceItemInteractor$updateDeviceItems$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0149  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.qsdialog.DeviceItemInteractor$updateDeviceItems$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
