package com.oplus.systemui.media;

import com.oplus.systemui.media.OplusMediaDataFilterExImpl;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusMediaDataFilterExImpl$MediaPlayerData$special$$inlined$compareByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        OplusMediaDataFilterExImpl.MediaPlayerData.MediaSortKey mediaSortKey = (OplusMediaDataFilterExImpl.MediaPlayerData.MediaSortKey) obj2;
        Boolean boolIsPlaying = mediaSortKey.getData().isPlaying();
        Boolean bool = Boolean.TRUE;
        boolean z = false;
        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(boolIsPlaying, bool) && mediaSortKey.getData().getPlaybackLocation() == 0);
        OplusMediaDataFilterExImpl.MediaPlayerData.MediaSortKey mediaSortKey2 = (OplusMediaDataFilterExImpl.MediaPlayerData.MediaSortKey) obj;
        if (Intrinsics.areEqual(mediaSortKey2.getData().isPlaying(), bool) && mediaSortKey2.getData().getPlaybackLocation() == 0) {
            z = true;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(z));
    }
}
