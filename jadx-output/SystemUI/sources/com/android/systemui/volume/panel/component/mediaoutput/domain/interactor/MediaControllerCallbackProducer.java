package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaControllerChangeModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaControllerCallbackProducer extends MediaController.Callback {
    private final ProducerScope producingScope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaControllerCallbackProducer$send$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MediaControllerChangeModel $change;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MediaControllerChangeModel mediaControllerChangeModel, Continuation continuation) {
            super(2, continuation);
            this.$change = mediaControllerChangeModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaControllerCallbackProducer.this.new AnonymousClass1(this.$change, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope = MediaControllerCallbackProducer.this.producingScope;
                MediaControllerChangeModel mediaControllerChangeModel = this.$change;
                this.label = 1;
                if (producerScope.send(mediaControllerChangeModel, this) == coroutine_suspended) {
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

    public MediaControllerCallbackProducer(ProducerScope producerScope) {
        this.producingScope = producerScope;
    }

    @Override // android.media.session.MediaController.Callback
    public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
        send(new MediaControllerChangeModel.AudioInfoChanged(playbackInfo));
    }

    @Override // android.media.session.MediaController.Callback
    public void onExtrasChanged(Bundle bundle) {
        send(new MediaControllerChangeModel.ExtrasChanged(bundle));
    }

    @Override // android.media.session.MediaController.Callback
    public void onMetadataChanged(MediaMetadata mediaMetadata) {
        send(new MediaControllerChangeModel.MetadataChanged(mediaMetadata));
    }

    @Override // android.media.session.MediaController.Callback
    public void onPlaybackStateChanged(PlaybackState playbackState) {
        send(new MediaControllerChangeModel.PlaybackStateChanged(playbackState));
    }

    @Override // android.media.session.MediaController.Callback
    public void onQueueChanged(List<MediaSession.QueueItem> list) {
        send(new MediaControllerChangeModel.QueueChanged(list));
    }

    @Override // android.media.session.MediaController.Callback
    public void onQueueTitleChanged(CharSequence charSequence) {
        send(new MediaControllerChangeModel.QueueTitleChanged(charSequence));
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionDestroyed() {
        send(MediaControllerChangeModel.SessionDestroyed.INSTANCE);
    }

    @Override // android.media.session.MediaController.Callback
    public void onSessionEvent(String str, Bundle bundle) {
        send(new MediaControllerChangeModel.SessionEvent(str, bundle));
    }

    public final void send(MediaControllerChangeModel mediaControllerChangeModel) {
        CoroutineTracingKt.launchTraced$default(this.producingScope, null, null, null, new AnonymousClass1(mediaControllerChangeModel, null), 7);
    }
}
