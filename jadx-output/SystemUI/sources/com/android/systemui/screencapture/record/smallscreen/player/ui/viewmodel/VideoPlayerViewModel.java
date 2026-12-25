package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.android.systemui.lifecycle.HydratedActivatable;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class VideoPlayerViewModel extends HydratedActivatable {
    private final CoroutineContext backgroundContext;
    private final Context context;
    private final VideoPlayerControlsViewModel controlsViewModel;
    private final MutableState player$delegate;
    private final Uri uri;
    private final State videoAspectRatio$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        VideoPlayerViewModel create(Uri uri);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel$onSurfaceCreated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoPlayerViewModel.this.onSurfaceCreated(null, this);
        }
    }

    public VideoPlayerViewModel(Uri uri, Context context, CoroutineContext coroutineContext) {
        super(3, null, false);
        this.uri = uri;
        this.context = context;
        this.backgroundContext = coroutineContext;
        this.player$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        VideoPlayerViewModel$$ExternalSyntheticLambda0 videoPlayerViewModel$$ExternalSyntheticLambda0 = new VideoPlayerViewModel$$ExternalSyntheticLambda0();
        videoPlayerViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.videoAspectRatio$delegate = SnapshotStateKt.derivedStateOf(videoPlayerViewModel$$ExternalSyntheticLambda0);
    }

    private final void setPlayer(MediaPlayer mediaPlayer) {
        this.player$delegate.setValue(mediaPlayer);
    }

    public final VideoPlayerControlsViewModel getControlsViewModel() {
        return this.controlsViewModel;
    }

    public final MediaPlayer getPlayer() {
        return (MediaPlayer) this.player$delegate.getValue();
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final Float getVideoAspectRatio() {
        return (Float) this.videoAspectRatio$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onSurfaceCreated(android.view.Surface r6, kotlin.coroutines.Continuation r7) throws java.lang.IllegalStateException {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel$onSurfaceCreated$1 r0 = (com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel$onSurfaceCreated$1 r0 = new com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel$onSurfaceCreated$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L32
            java.lang.Object r5 = r0.L$1
            com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel r5 = (com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel) r5
            java.lang.Object r6 = r0.L$0
            android.view.Surface r6 = (android.view.Surface) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4f
        L32:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6
            r0.L$1 = r5
            r0.label = r4
            kotlin.coroutines.CoroutineContext r7 = r5.backgroundContext
            com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel$createPlayer$2 r2 = new com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel$createPlayer$2
            r2.<init>(r5, r3)
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L4f
            return r1
        L4f:
            android.media.MediaPlayer r7 = (android.media.MediaPlayer) r7
            if (r7 == 0) goto L5a
            r7.setSurface(r6)
            r7.start()
            r3 = r7
        L5a:
            r5.setPlayer(r3)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel.onSurfaceCreated(android.view.Surface, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onSurfaceDestroyed() {
        MediaPlayer player = getPlayer();
        if (player != null) {
            setPlayer(null);
            player.release();
        }
    }
}
