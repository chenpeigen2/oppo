package com.android.systemui.media.remedia.data.repository;

import com.android.systemui.media.controls.data.model.MediaSortKeyModel;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaPipelineRepository$special$$inlined$compareByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        MediaSortKeyModel mediaSortKeyModel = (MediaSortKeyModel) obj2;
        Boolean boolIsPlaying = mediaSortKeyModel.isPlaying();
        Boolean bool = Boolean.TRUE;
        boolean z = false;
        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(boolIsPlaying, bool) && mediaSortKeyModel.getPlaybackLocation() == 0);
        MediaSortKeyModel mediaSortKeyModel2 = (MediaSortKeyModel) obj;
        if (Intrinsics.areEqual(mediaSortKeyModel2.isPlaying(), bool) && mediaSortKeyModel2.getPlaybackLocation() == 0) {
            z = true;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(z));
    }
}
