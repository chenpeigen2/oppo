package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.media.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VideoPlayerControlsViewModelKt$onComplete$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaPlayer f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        MediaPlayer mediaPlayer = this.f$0;
        switch (i) {
            case 0:
                mediaPlayer.setOnCompletionListener(null);
                break;
            default:
                mediaPlayer.setOnSeekCompleteListener(null);
                break;
        }
        return Unit.INSTANCE;
    }
}
