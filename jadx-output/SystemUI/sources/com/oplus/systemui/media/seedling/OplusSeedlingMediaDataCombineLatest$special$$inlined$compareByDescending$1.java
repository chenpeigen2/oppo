package com.oplus.systemui.media.seedling;

import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusSeedlingMediaDataCombineLatest$special$$inlined$compareByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        SeedlingMediaData seedlingMediaData = (SeedlingMediaData) obj2;
        SeedlingMediaData.Companion companion = SeedlingMediaData.Companion;
        boolean z = false;
        Boolean boolValueOf = Boolean.valueOf(companion.isPlayState(seedlingMediaData.getState()) && seedlingMediaData.getPlaybackLocation() == 0);
        SeedlingMediaData seedlingMediaData2 = (SeedlingMediaData) obj;
        if (companion.isPlayState(seedlingMediaData2.getState()) && seedlingMediaData2.getPlaybackLocation() == 0) {
            z = true;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(z));
    }
}
