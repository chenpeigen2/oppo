package com.oplus.systemui.media.controls.pipeline;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusMediaDataManagerExImpl$onMediaPlayerInfoAdded$1 implements Callable {
    public /* synthetic */ MediaPlayerDataInfo $playerInfo;
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$r8$classId) {
            case 0:
                return "debug: onMediaPlayerAdded playerInfo:" + this.$playerInfo.getOplusMediaPlayerInfo();
            default:
                return FileProvider$$ExternalSyntheticOutline0.m("debug: onMediaPlayerInfoRemoved playerInfo:", this.$playerInfo.getOplusMediaPlayerInfo().getPlayerId());
        }
    }
}
