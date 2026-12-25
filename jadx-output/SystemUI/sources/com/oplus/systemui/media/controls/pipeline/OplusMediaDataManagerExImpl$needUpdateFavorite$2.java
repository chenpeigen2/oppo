package com.oplus.systemui.media.controls.pipeline;

import android.media.session.MediaSession;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMediaDataManagerExImpl$needUpdateFavorite$2 implements Callable {
    public /* synthetic */ Object $hasHeart;
    public /* synthetic */ Object $oldState;
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$r8$classId) {
            case 0:
                return "needUpdateFavorite: hasHeart = " + ((Boolean) this.$hasHeart) + ", oldState = " + ((Boolean) this.$oldState);
            case 1:
                return CursorUtil$$ExternalSyntheticOutline0.m("debug: findExistingEntry, packageName=", (String) this.$hasHeart, ", foundKey=", (String) this.$oldState);
            case 2:
                return "debug: onNotificationAdded media key=" + ((String) this.$hasHeart) + ",token=" + ((MediaSession.Token) this.$oldState);
            case 3:
                return "debug: removeMediaSession from token=" + ((MediaSession.Token) this.$hasHeart) + ", oldHolder=" + ((OplusMediaDataManagerExImpl.MediaSessionHolder) this.$oldState);
            default:
                return "debug: update media session from playerId, " + ((MediaPlayerDataInfo) ((Map.Entry) this.$hasHeart).getValue()).getOplusMediaPlayerInfo().getPackageName() + " token=" + ((MediaSession.Token) this.$oldState);
        }
    }
}
