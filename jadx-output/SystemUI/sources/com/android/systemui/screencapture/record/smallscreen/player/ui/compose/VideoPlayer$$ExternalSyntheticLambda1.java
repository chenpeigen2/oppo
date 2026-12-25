package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import androidx.compose.foundation.AndroidExternalSurfaceScope;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VideoPlayer$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VideoPlayerViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        VideoPlayerViewModel videoPlayerViewModel = this.f$0;
        switch (i) {
            case 0:
                ((AndroidExternalSurfaceScope) obj).onSurface(new VideoPlayer$Content$1$1$1$1$1(videoPlayerViewModel, null));
                break;
            default:
                videoPlayerViewModel.onSurfaceDestroyed();
                break;
        }
        return Unit.INSTANCE;
    }
}
