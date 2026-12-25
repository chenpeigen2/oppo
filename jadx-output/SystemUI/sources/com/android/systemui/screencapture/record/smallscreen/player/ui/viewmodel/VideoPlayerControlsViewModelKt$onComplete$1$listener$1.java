package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.media.MediaPlayer;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class VideoPlayerControlsViewModelKt$onComplete$1$listener$1 implements MediaPlayer.OnCompletionListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(Unit.INSTANCE);
    }
}
