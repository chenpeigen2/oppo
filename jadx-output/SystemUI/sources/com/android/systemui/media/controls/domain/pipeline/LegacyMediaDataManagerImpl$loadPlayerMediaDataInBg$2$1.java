package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaSession;
import com.oplus.media.OplusMediaPlayerInfo;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LegacyMediaDataManagerImpl$loadPlayerMediaDataInBg$2$1 implements Callable {
    public /* synthetic */ boolean $isPlaying;
    public /* synthetic */ OplusMediaPlayerInfo $mediaPlayerInfo;
    public /* synthetic */ int $state;
    public /* synthetic */ MediaSession.Token $token;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return "loadPlayerMediaDataInBg pkgName=" + this.$mediaPlayerInfo.getPackageName() + " token=" + this.$token + ", isPlaying=" + this.$isPlaying + ", state=" + this.$state;
    }
}
