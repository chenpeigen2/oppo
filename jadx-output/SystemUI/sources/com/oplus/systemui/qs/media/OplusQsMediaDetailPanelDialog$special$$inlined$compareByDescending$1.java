package com.oplus.systemui.qs.media;

import com.android.systemui.media.controls.shared.model.MediaData;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsMediaDetailPanelDialog$special$$inlined$compareByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        MediaData mediaData = (MediaData) obj2;
        Boolean boolIsPlaying = mediaData.isPlaying();
        Boolean bool = Boolean.TRUE;
        boolean z = false;
        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(boolIsPlaying, bool) && mediaData.getPlaybackLocation() == 0);
        MediaData mediaData2 = (MediaData) obj;
        if (Intrinsics.areEqual(mediaData2.isPlaying(), bool) && mediaData2.getPlaybackLocation() == 0) {
            z = true;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(z));
    }
}
