package com.oplus.systemui.volume.repository;

import com.oplus.systemui.volume.repository.AudioDataRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class AudioDataRepository$observeAudioState$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ AudioDataRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioDataRepository$observeAudioState$2(AudioDataRepository audioDataRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioDataRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AudioDataRepository$observeAudioState$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioDataRepository$observeAudioState$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        MutableStateFlow mutableStateFlow = this.this$0._audioState;
        AudioDataRepository audioDataRepository = this.this$0;
        do {
            value = mutableStateFlow.getValue();
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, AudioDataRepository.AudioState.copy$default((AudioDataRepository.AudioState) value, 0, audioDataRepository.getAudioManager().isMusicActive(), audioDataRepository.checkCallActive(), false, false, 25)));
        return Unit.INSTANCE;
    }
}
