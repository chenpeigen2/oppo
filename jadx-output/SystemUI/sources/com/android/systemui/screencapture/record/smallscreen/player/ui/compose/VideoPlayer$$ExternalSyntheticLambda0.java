package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import android.media.MediaPlayer;
import android.net.Uri;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VideoPlayer$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VideoPlayer f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ VideoPlayer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return this.f$0.videoPlayerViewModelFactory.create((Uri) this.f$1);
            default:
                return this.f$0.videoPlayerControlsViewModelFactory.create((MediaPlayer) this.f$1);
        }
    }
}
