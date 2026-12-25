package com.oplus.systemui.media.controls.pipeline;

import android.media.session.PlaybackState;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaDataManagerExImpl$updateMediaDataFromPlayState$2 implements Callable {
    public /* synthetic */ String $key;
    public /* synthetic */ int $mediaPlayerIndex;
    public /* synthetic */ PlaybackState $playbackState;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.$mediaPlayerIndex;
        String str = this.$key;
        PlaybackState playbackState = this.$playbackState;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "debug: updateMediaDataFromPlayState mediaPlayerIndex:", ", key:", str, ", playbackState:");
        sbM.append(playbackState);
        return sbM.toString();
    }
}
