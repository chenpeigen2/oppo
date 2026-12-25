package com.android.settingslib.volume.data.repository;

import com.android.settingslib.bluetooth.LeAudioProfileExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ AudioSharingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$2(AudioSharingRepositoryImpl audioSharingRepositoryImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = audioSharingRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$2 audioSharingRepositoryImpl$special$$inlined$flatMapLatest$2 = new AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$2(this.this$0, (Continuation) obj3);
        audioSharingRepositoryImpl$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        audioSharingRepositoryImpl$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return audioSharingRepositoryImpl$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Flow flowFlowOn = ((Boolean) this.L$1).booleanValue() ? FlowKt.flowOn(FlowKt.onStart(LeAudioProfileExtKt.getOnBroadcastToUnicastFallbackGroupChanged(this.this$0.btManager.getProfileManager().getLeAudioProfile()), new AudioSharingRepositoryImpl$primaryGroupId$1$1(this.this$0, null)), this.this$0.backgroundCoroutineContext) : FlowKt.flowOf(Boxing.boxInt(-1));
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOn, this) == coroutine_suspended) {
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
