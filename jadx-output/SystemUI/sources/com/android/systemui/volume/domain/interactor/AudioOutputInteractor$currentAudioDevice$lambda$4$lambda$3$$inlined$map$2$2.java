package com.android.systemui.volume.domain.interactor;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ AudioOutputInteractor this$0;

    /* renamed from: com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2$1 r0 = (com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2$1 r0 = new com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L33
            java.lang.Object r6 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r0.L$1
            com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2$1 r6 = (com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lc5
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
            r2 = r7
            com.android.settingslib.media.MediaDevice r2 = (com.android.settingslib.media.MediaDevice) r2
            if (r2 == 0) goto La1
            com.android.systemui.volume.domain.interactor.AudioOutputInteractor r6 = r6.this$0
            r6.getClass()
            boolean r6 = r2 instanceof com.android.settingslib.media.BluetoothMediaDevice
            if (r6 == 0) goto L61
            com.android.systemui.volume.domain.model.AudioOutputDevice$Bluetooth r6 = new com.android.systemui.volume.domain.model.AudioOutputDevice$Bluetooth
            com.android.settingslib.media.BluetoothMediaDevice r2 = (com.android.settingslib.media.BluetoothMediaDevice) r2
            java.lang.String r3 = r2.getName()
            android.graphics.drawable.Drawable r5 = r2.getIcon()
            com.android.settingslib.bluetooth.CachedBluetoothDevice r2 = r2.getCachedDevice()
            r6.<init>(r3, r5, r2)
        L5f:
            r3 = r6
            goto La1
        L61:
            int r6 = r2.getDeviceType()
            r3 = 3
            if (r6 == r3) goto L93
            int r6 = r2.getDeviceType()
            r3 = 2
            if (r6 != r3) goto L70
            goto L93
        L70:
            int r6 = r2.getDeviceType()
            r3 = 6
            if (r6 != r3) goto L85
            com.android.systemui.volume.domain.model.AudioOutputDevice$Remote r6 = new com.android.systemui.volume.domain.model.AudioOutputDevice$Remote
            java.lang.String r3 = r2.getName()
            android.graphics.drawable.Drawable r2 = r2.getIcon()
            r6.<init>(r3, r2)
            goto L5f
        L85:
            com.android.systemui.volume.domain.model.AudioOutputDevice$BuiltIn r6 = new com.android.systemui.volume.domain.model.AudioOutputDevice$BuiltIn
            java.lang.String r3 = r2.getName()
            android.graphics.drawable.Drawable r2 = r2.getIcon()
            r6.<init>(r3, r2)
            goto L5f
        L93:
            com.android.systemui.volume.domain.model.AudioOutputDevice$Wired r6 = new com.android.systemui.volume.domain.model.AudioOutputDevice$Wired
            java.lang.String r3 = r2.getName()
            android.graphics.drawable.Drawable r2 = r2.getIcon()
            r6.<init>(r3, r2)
            goto L5f
        La1:
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$1 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$2 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$3 = r6
            r6 = 0
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r6 = r8.emit(r3, r0)
            if (r6 != r1) goto Lc5
            return r1
        Lc5:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.domain.interactor.AudioOutputInteractor$currentAudioDevice$lambda$4$lambda$3$$inlined$map$2$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
