package com.android.systemui.volume.panel.component.spatial.domain.interactor;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class SpatialAudioComponentInteractor$getAudioDeviceAttributesByBluetoothProfile$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ CachedBluetoothDevice $cachedBluetoothDevice;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ SpatialAudioComponentInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpatialAudioComponentInteractor$getAudioDeviceAttributesByBluetoothProfile$2(CachedBluetoothDevice cachedBluetoothDevice, SpatialAudioComponentInteractor spatialAudioComponentInteractor, Continuation continuation) {
        super(2, continuation);
        this.$cachedBluetoothDevice = cachedBluetoothDevice;
        this.this$0 = spatialAudioComponentInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SpatialAudioComponentInteractor$getAudioDeviceAttributesByBluetoothProfile$2(this.$cachedBluetoothDevice, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SpatialAudioComponentInteractor$getAudioDeviceAttributesByBluetoothProfile$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 1
            r3 = 2
            r4 = 0
            if (r1 == 0) goto L1c
            if (r1 != r2) goto L16
            java.lang.Object r0 = r9.L$0
            com.android.settingslib.bluetooth.LocalBluetoothProfile r0 = (com.android.settingslib.bluetooth.LocalBluetoothProfile) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L8e
        L16:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r4
        L1c:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.settingslib.bluetooth.CachedBluetoothDevice r10 = r9.$cachedBluetoothDevice
            java.util.List r10 = r10.getProfiles()
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            com.android.settingslib.bluetooth.CachedBluetoothDevice r1 = r9.$cachedBluetoothDevice
            java.util.Iterator r10 = r10.iterator()
        L2d:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto L5b
            java.lang.Object r5 = r10.next()
            r6 = r5
            com.android.settingslib.bluetooth.LocalBluetoothProfile r6 = (com.android.settingslib.bluetooth.LocalBluetoothProfile) r6
            com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$Companion r7 = com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.access$getCompanion$p()
            java.util.Set r7 = r7.getAudioProfiles()
            int r8 = r6.getProfileId()
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto L2d
            android.bluetooth.BluetoothDevice r7 = r1.getDevice()
            boolean r6 = r6.isEnabled(r7)
            if (r6 == 0) goto L2d
            goto L5c
        L5b:
            r5 = r4
        L5c:
            com.android.settingslib.bluetooth.LocalBluetoothProfile r5 = (com.android.settingslib.bluetooth.LocalBluetoothProfile) r5
            if (r5 == 0) goto Lbf
            com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor r10 = r9.this$0
            com.android.settingslib.bluetooth.CachedBluetoothDevice r1 = r9.$cachedBluetoothDevice
            int r6 = r5.getProfileId()
            if (r6 == r3) goto La7
            r7 = 21
            if (r6 == r7) goto La0
            r7 = 22
            if (r6 == r7) goto L74
            r10 = r4
            goto Lad
        L74:
            com.android.settingslib.volume.data.repository.AudioRepository r10 = com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor.access$getAudioRepository$p(r10)
            java.lang.String r1 = r1.getAddress()
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r9.L$0 = r5
            r5 = 0
            r9.I$0 = r5
            r9.label = r2
            java.lang.Object r10 = r10.getBluetoothAudioDeviceCategory(r1, r9)
            if (r10 != r0) goto L8e
            return r0
        L8e:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            if (r10 != r3) goto L99
            r10 = 27
            goto L9b
        L99:
            r10 = 26
        L9b:
            java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r10)
            goto Lad
        La0:
            r10 = 23
            java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r10)
            goto Lad
        La7:
            r10 = 8
            java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r10)
        Lad:
            if (r10 == 0) goto Lbf
            com.android.settingslib.bluetooth.CachedBluetoothDevice r9 = r9.$cachedBluetoothDevice
            int r10 = r10.intValue()
            android.media.AudioDeviceAttributes r0 = new android.media.AudioDeviceAttributes
            java.lang.String r9 = r9.getAddress()
            r0.<init>(r3, r10, r9)
            return r0
        Lbf:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.spatial.domain.interactor.SpatialAudioComponentInteractor$getAudioDeviceAttributesByBluetoothProfile$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
