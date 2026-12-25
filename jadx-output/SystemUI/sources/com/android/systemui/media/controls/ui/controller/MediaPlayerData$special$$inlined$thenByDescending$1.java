package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.media.controls.ui.controller.MediaPlayerData;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaPlayerData$special$$inlined$thenByDescending$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_thenByDescending;

    public /* synthetic */ MediaPlayerData$special$$inlined$thenByDescending$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                int iCompare = ((MediaPlayerData$special$$inlined$compareByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                MediaPlayerData.MediaSortKey mediaSortKey = (MediaPlayerData.MediaSortKey) obj2;
                Boolean boolIsPlaying = mediaSortKey.getData().isPlaying();
                Boolean bool = Boolean.TRUE;
                Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(boolIsPlaying, bool) && mediaSortKey.getData().getPlaybackLocation() == 1);
                MediaPlayerData.MediaSortKey mediaSortKey2 = (MediaPlayerData.MediaSortKey) obj;
                if (Intrinsics.areEqual(mediaSortKey2.getData().isPlaying(), bool) && mediaSortKey2.getData().getPlaybackLocation() == 1) {
                    z = true;
                }
                return ComparisonsKt__ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(z));
            case 1:
                int iCompare2 = ((MediaPlayerData$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(((MediaPlayerData.MediaSortKey) obj2).getData().getActive()), Boolean.valueOf(((MediaPlayerData.MediaSortKey) obj).getData().getActive()));
            case 2:
                int iCompare3 = ((MediaPlayerData$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(!((MediaPlayerData.MediaSortKey) obj2).getData().getResumption()), Boolean.valueOf(!((MediaPlayerData.MediaSortKey) obj).getData().getResumption()));
            case 3:
                int iCompare4 = ((MediaPlayerData$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                return ComparisonsKt__ComparisonsKt.compareValues(Boolean.valueOf(((MediaPlayerData.MediaSortKey) obj2).getData().getPlaybackLocation() != 2), Boolean.valueOf(((MediaPlayerData.MediaSortKey) obj).getData().getPlaybackLocation() != 2));
            case 4:
                int iCompare5 = ((MediaPlayerData$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare5 != 0 ? iCompare5 : ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((MediaPlayerData.MediaSortKey) obj2).getData().getLastActive()), Long.valueOf(((MediaPlayerData.MediaSortKey) obj).getData().getLastActive()));
            case 5:
                int iCompare6 = ((MediaPlayerData$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare6 != 0 ? iCompare6 : ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((MediaPlayerData.MediaSortKey) obj2).getUpdateTime()), Long.valueOf(((MediaPlayerData.MediaSortKey) obj).getUpdateTime()));
            default:
                int iCompare7 = ((MediaPlayerData$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare7 != 0 ? iCompare7 : ComparisonsKt__ComparisonsKt.compareValues(((MediaPlayerData.MediaSortKey) obj2).getData().getNotificationKey(), ((MediaPlayerData.MediaSortKey) obj).getData().getNotificationKey());
        }
    }
}
