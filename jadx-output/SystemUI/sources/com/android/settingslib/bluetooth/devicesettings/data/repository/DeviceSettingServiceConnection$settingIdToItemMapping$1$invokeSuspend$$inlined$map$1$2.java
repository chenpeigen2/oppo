package com.android.settingslib.bluetooth.devicesettings.data.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* renamed from: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L73
        L29:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L30:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
            java.util.List r6 = (java.util.List) r6
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r7 = 10
            int r7 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r6, r7)
            int r7 = kotlin.collections.MapsKt__MapsJVMKt.mapCapacity(r7)
            r2 = 16
            if (r7 >= r2) goto L48
            r7 = r2
        L48:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>(r7)
            java.util.Iterator r6 = r6.iterator()
        L51:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L6a
            java.lang.Object r7 = r6.next()
            r4 = r7
            com.android.settingslib.bluetooth.devicesettings.DeviceSetting r4 = (com.android.settingslib.bluetooth.devicesettings.DeviceSetting) r4
            int r4 = r4.getSettingId()
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
            r2.put(r4, r7)
            goto L51
        L6a:
            r0.label = r3
            java.lang.Object r5 = r5.emit(r2, r0)
            if (r5 != r1) goto L73
            return r1
        L73:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.devicesettings.data.repository.DeviceSettingServiceConnection$settingIdToItemMapping$1$invokeSuspend$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
