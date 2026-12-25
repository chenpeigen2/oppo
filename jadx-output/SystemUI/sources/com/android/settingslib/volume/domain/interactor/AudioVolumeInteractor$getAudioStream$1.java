package com.android.settingslib.volume.domain.interactor;

import com.android.settingslib.volume.shared.model.AudioStreamModel;
import com.android.settingslib.volume.shared.model.RingerMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class AudioVolumeInteractor$getAudioStream$1 extends SuspendLambda implements Function4 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ AudioVolumeInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioVolumeInteractor$getAudioStream$1(AudioVolumeInteractor audioVolumeInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = audioVolumeInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = ((RingerMode) obj2).value;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        AudioVolumeInteractor$getAudioStream$1 audioVolumeInteractor$getAudioStream$1 = new AudioVolumeInteractor$getAudioStream$1(this.this$0, (Continuation) obj4);
        audioVolumeInteractor$getAudioStream$1.L$0 = (AudioStreamModel) obj;
        audioVolumeInteractor$getAudioStream$1.I$0 = i;
        audioVolumeInteractor$getAudioStream$1.Z$0 = zBooleanValue;
        return audioVolumeInteractor$getAudioStream$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AudioStreamModel audioStreamModel;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AudioStreamModel audioStreamModel2 = (AudioStreamModel) this.L$0;
            int i2 = this.I$0;
            boolean z = this.Z$0;
            AudioVolumeInteractor audioVolumeInteractor = this.this$0;
            this.L$0 = audioStreamModel2;
            this.I$0 = 0;
            this.label = 1;
            Object objM5385access$processVolumeL0tBgz0 = AudioVolumeInteractor.m5385access$processVolumeL0tBgz0(audioVolumeInteractor, audioStreamModel2, i2, z, this);
            if (objM5385access$processVolumeL0tBgz0 == coroutine_suspended) {
                return coroutine_suspended;
            }
            audioStreamModel = audioStreamModel2;
            obj = objM5385access$processVolumeL0tBgz0;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AudioStreamModel audioStreamModel3 = (AudioStreamModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            audioStreamModel = audioStreamModel3;
        }
        return audioStreamModel.m5397copygJrEJJU(audioStreamModel.audioStream, ((Number) obj).intValue(), audioStreamModel.minVolume, audioStreamModel.maxVolume, audioStreamModel.isAffectedByMute, audioStreamModel.isAffectedByRingerMode, audioStreamModel.isMuted);
    }
}
