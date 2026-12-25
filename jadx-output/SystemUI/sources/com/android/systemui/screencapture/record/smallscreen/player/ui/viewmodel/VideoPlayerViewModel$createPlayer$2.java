package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class VideoPlayerViewModel$createPlayer$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ VideoPlayerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerViewModel$createPlayer$2(VideoPlayerViewModel videoPlayerViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = videoPlayerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VideoPlayerViewModel$createPlayer$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VideoPlayerViewModel$createPlayer$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        try {
            MediaPlayer mediaPlayer = new MediaPlayer(this.this$0.context);
            VideoPlayerViewModel videoPlayerViewModel = this.this$0;
            mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(3).setUsage(1).build());
            mediaPlayer.setDataSource(videoPlayerViewModel.context, videoPlayerViewModel.getUri());
            mediaPlayer.prepare();
            mediaPlayer.setVideoScalingMode(1);
            mediaPlayer.setVolume(1.0f);
            mediaPlayer.seekTo(0);
            return mediaPlayer;
        } catch (Throwable th) {
            Log.e("VideoPlayerViewModel", "Failed to create a player", th);
            return null;
        }
    }
}
