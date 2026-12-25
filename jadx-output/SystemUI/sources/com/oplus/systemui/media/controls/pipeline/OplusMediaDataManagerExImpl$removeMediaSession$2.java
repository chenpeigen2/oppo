package com.oplus.systemui.media.controls.pipeline;

import android.media.session.MediaSession;
import com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusMediaDataManagerExImpl$removeMediaSession$2 implements Callable {
    public /* synthetic */ String $key;
    public /* synthetic */ OplusMediaDataManagerExImpl.MediaSessionHolder $oldHolder;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaSession.Token $token;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$r8$classId) {
            case 0:
                return "debug: removeMediaSession key=" + this.$key + " token=" + this.$token + ", oldHolder=" + this.$oldHolder;
            default:
                return "debug: tryAddMediaSession media key=" + this.$key + ", token=" + this.$token + ", oldHolder=" + this.$oldHolder;
        }
    }
}
