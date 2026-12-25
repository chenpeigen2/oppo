package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.media.MediaPlayer;
import com.android.systemui.kairos.BuildScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaPlayer $this_currentPositionFlow;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1(MediaPlayer mediaPlayer, Continuation continuation) {
        super(2, continuation);
        this.$this_currentPositionFlow = mediaPlayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1 videoPlayerControlsViewModelKt$currentPositionFlow$seeking$1 = new VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1(this.$this_currentPositionFlow, continuation);
        videoPlayerControlsViewModelKt$currentPositionFlow$seeking$1.L$0 = obj;
        return videoPlayerControlsViewModelKt$currentPositionFlow$seeking$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1$listener$1 videoPlayerControlsViewModelKt$currentPositionFlow$seeking$1$listener$1 = new VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1$listener$1();
            videoPlayerControlsViewModelKt$currentPositionFlow$seeking$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$this_currentPositionFlow.setOnSeekCompleteListener(videoPlayerControlsViewModelKt$currentPositionFlow$seeking$1$listener$1);
            MediaPlayer mediaPlayer = this.$this_currentPositionFlow;
            VideoPlayerControlsViewModelKt$onComplete$1$$ExternalSyntheticLambda0 videoPlayerControlsViewModelKt$onComplete$1$$ExternalSyntheticLambda0 = new VideoPlayerControlsViewModelKt$onComplete$1$$ExternalSyntheticLambda0(1);
            videoPlayerControlsViewModelKt$onComplete$1$$ExternalSyntheticLambda0.f$0 = mediaPlayer;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(videoPlayerControlsViewModelKt$currentPositionFlow$seeking$1$listener$1);
            this.label = 1;
            if (BuildScopeKt.awaitClose(videoPlayerControlsViewModelKt$onComplete$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
