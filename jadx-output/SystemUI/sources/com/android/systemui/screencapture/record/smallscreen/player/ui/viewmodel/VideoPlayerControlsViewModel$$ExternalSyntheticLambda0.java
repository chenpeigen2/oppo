package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.media.MediaPlayer;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VideoPlayerControlsViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaPlayer mediaPlayer = (MediaPlayer) obj;
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(mediaPlayer.isPlaying());
            default:
                return Integer.valueOf(mediaPlayer.getDuration());
        }
    }
}
