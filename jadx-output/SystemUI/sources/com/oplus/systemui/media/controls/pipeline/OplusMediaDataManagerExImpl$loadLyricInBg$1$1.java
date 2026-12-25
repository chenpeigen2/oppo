package com.oplus.systemui.media.controls.pipeline;

import com.android.systemui.media.controls.models.player.OplusMediaLyricData;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMediaDataManagerExImpl$loadLyricInBg$1$1 implements Callable {
    public /* synthetic */ OplusMediaLyricData $lyricData;
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$r8$classId) {
            case 0:
                return "loadLyricInBg reason: song changed, lyric= " + this.$lyricData;
            default:
                return "loadLyricInBg reason: lyric is avilable, lyric= " + this.$lyricData;
        }
    }
}
