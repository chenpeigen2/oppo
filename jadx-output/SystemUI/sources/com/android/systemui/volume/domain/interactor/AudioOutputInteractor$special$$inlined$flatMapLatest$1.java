package com.android.systemui.volume.domain.interactor;

import com.android.settingslib.volume.data.repository.AudioRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AudioOutputInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ AudioRepository $audioRepository$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AudioOutputInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioOutputInteractor$special$$inlined$flatMapLatest$1(Continuation continuation, AudioRepository audioRepository, AudioOutputInteractor audioOutputInteractor) {
        super(3, continuation);
        this.$audioRepository$inlined = audioRepository;
        this.this$0 = audioOutputInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AudioOutputInteractor$special$$inlined$flatMapLatest$1 audioOutputInteractor$special$$inlined$flatMapLatest$1 = new AudioOutputInteractor$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$audioRepository$inlined, this.this$0);
        audioOutputInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        audioOutputInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return audioOutputInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowTransformLatest;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                StateFlow communicationDevice = this.$audioRepository$inlined.getCommunicationDevice();
                AudioOutputInteractor audioOutputInteractor = this.this$0;
                AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1 audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1 = new AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1(0);
                audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1.$this_unsafeTransform$inlined = communicationDevice;
                audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1.this$0 = audioOutputInteractor;
                VarHandle.storeStoreFence();
                flowTransformLatest = audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1;
            } else {
                flowTransformLatest = FlowKt.transformLatest(this.this$0.audioSharingInteractor.isInAudioSharing(), new AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$flatMapLatest$1(null, this.this$0));
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowTransformLatest, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
