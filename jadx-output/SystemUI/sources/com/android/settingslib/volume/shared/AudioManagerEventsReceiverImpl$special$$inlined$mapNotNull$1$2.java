package com.android.settingslib.volume.shared;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AudioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ AudioManagerEventsReceiverImpl this$0;

    /* renamed from: com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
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
            return AudioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2$1 r0 = (com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2$1 r0 = new com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L31
            if (r2 != r4) goto L2b
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lc6
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
            android.content.Intent r7 = (android.content.Intent) r7
            java.lang.String r8 = r7.getAction()
            if (r8 == 0) goto L76
            int r2 = r8.hashCode()
            r5 = -1315844839(0xffffffffb191cd19, float:-4.2433723E-9)
            if (r2 == r5) goto L6a
            r5 = 100931828(0x60418f4, float:2.4844773E-35)
            if (r2 == r5) goto L5e
            r5 = 1170999219(0x45cc07b3, float:6528.9624)
            if (r2 == r5) goto L52
            goto L76
        L52:
            java.lang.String r2 = "android.media.MASTER_MUTE_CHANGED_ACTION"
            boolean r8 = r8.equals(r2)
            if (r8 != 0) goto L5b
            goto L76
        L5b:
            com.android.settingslib.volume.shared.model.AudioManagerEvent$StreamMasterMuteChanged r3 = com.android.settingslib.volume.shared.model.AudioManagerEvent.StreamMasterMuteChanged.INSTANCE
            goto Lbb
        L5e:
            java.lang.String r2 = "android.media.INTERNAL_RINGER_MODE_CHANGED_ACTION"
            boolean r8 = r8.equals(r2)
            if (r8 != 0) goto L67
            goto L76
        L67:
            com.android.settingslib.volume.shared.model.AudioManagerEvent$InternalRingerModeChanged r3 = com.android.settingslib.volume.shared.model.AudioManagerEvent.InternalRingerModeChanged.INSTANCE
            goto Lbb
        L6a:
            java.lang.String r2 = "android.media.STREAM_DEVICES_CHANGED_ACTION"
            boolean r8 = r8.equals(r2)
            if (r8 != 0) goto L73
            goto L76
        L73:
            com.android.settingslib.volume.shared.model.AudioManagerEvent$StreamDevicesChanged r3 = com.android.settingslib.volume.shared.model.AudioManagerEvent.StreamDevicesChanged.INSTANCE
            goto Lbb
        L76:
            java.lang.String r8 = "android.media.EXTRA_VOLUME_STREAM_TYPE"
            r2 = -1
            int r8 = r7.getIntExtra(r8, r2)
            if (r8 != r2) goto L87
            java.lang.String r7 = "AudioManagerIntentsReceiver"
            java.lang.String r8 = "Intent doesn't have AudioManager.EXTRA_VOLUME_STREAM_TYPE extra"
            android.util.Log.e(r7, r8)
            goto Lbb
        L87:
            com.android.settingslib.volume.shared.model.AudioStream.m5395constructorimpl(r8)
            java.lang.String r7 = r7.getAction()
            if (r7 == 0) goto Lbb
            int r2 = r7.hashCode()
            r5 = -1940635523(0xffffffff8c54407d, float:-1.6351292E-31)
            if (r2 == r5) goto Lad
            r5 = 1920758225(0x727c71d1, float:5.0001804E30)
            if (r2 == r5) goto L9f
            goto Lbb
        L9f:
            java.lang.String r2 = "android.media.STREAM_MUTE_CHANGED_ACTION"
            boolean r7 = r7.equals(r2)
            if (r7 == 0) goto Lbb
            com.android.settingslib.volume.shared.model.AudioManagerEvent$StreamMuteChanged r3 = new com.android.settingslib.volume.shared.model.AudioManagerEvent$StreamMuteChanged
            r3.<init>(r8)
            goto Lbb
        Lad:
            java.lang.String r2 = "android.media.VOLUME_CHANGED_ACTION"
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto Lb6
            goto Lbb
        Lb6:
            com.android.settingslib.volume.shared.model.AudioManagerEvent$StreamVolumeChanged r3 = new com.android.settingslib.volume.shared.model.AudioManagerEvent$StreamVolumeChanged
            r3.<init>(r8)
        Lbb:
            if (r3 == 0) goto Lc6
            r0.label = r4
            java.lang.Object r6 = r6.emit(r3, r0)
            if (r6 != r1) goto Lc6
            return r1
        Lc6:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl$special$$inlined$mapNotNull$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
