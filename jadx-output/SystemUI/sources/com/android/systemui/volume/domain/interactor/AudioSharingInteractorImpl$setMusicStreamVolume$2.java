package com.android.systemui.volume.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class AudioSharingInteractorImpl$setMusicStreamVolume$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $volume;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ AudioSharingInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingInteractorImpl$setMusicStreamVolume$2(AudioSharingInteractorImpl audioSharingInteractorImpl, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioSharingInteractorImpl;
        this.$volume = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AudioSharingInteractorImpl$setMusicStreamVolume$2(this.this$0, this.$volume, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioSharingInteractorImpl$setMusicStreamVolume$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0069, code lost:
    
        if (r4.m5389setVolumeZdW0WiI(3, r1, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L17
            java.lang.Object r6 = r6.L$0
            com.android.settingslib.volume.shared.model.AudioStreamModel r6 = (com.android.settingslib.volume.shared.model.AudioStreamModel) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6c
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3b
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl r7 = r6.this$0
            com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor r7 = com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl.access$getAudioVolumeInteractor$p(r7)
            com.android.settingslib.volume.shared.model.AudioStream.m5395constructorimpl(r2)
            kotlinx.coroutines.flow.Flow r7 = r7.m5387getAudioStreamtLTdkI8(r2)
            r6.label = r4
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r7, r6)
            if (r7 != r0) goto L3b
            goto L6b
        L3b:
            com.android.settingslib.volume.shared.model.AudioStreamModel r7 = (com.android.settingslib.volume.shared.model.AudioStreamModel) r7
            int r1 = r6.$volume
            float r1 = (float) r1
            int r4 = r7.getMaxVolume()
            int r5 = r7.getMinVolume()
            int r4 = r4 - r5
            float r4 = (float) r4
            float r1 = r1 * r4
            r4 = 1132396544(0x437f0000, float:255.0)
            float r1 = r1 / r4
            int r1 = java.lang.Math.round(r1)
            com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl r4 = r6.this$0
            com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor r4 = com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl.access$getAudioVolumeInteractor$p(r4)
            com.android.settingslib.volume.shared.model.AudioStream.m5395constructorimpl(r2)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.I$0 = r1
            r6.label = r3
            java.lang.Object r6 = r4.m5389setVolumeZdW0WiI(r2, r1, r6)
            if (r6 != r0) goto L6c
        L6b:
            return r0
        L6c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl$setMusicStreamVolume$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
