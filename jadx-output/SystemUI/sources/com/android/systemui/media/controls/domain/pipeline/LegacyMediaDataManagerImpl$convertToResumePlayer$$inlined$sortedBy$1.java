package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.media.controls.shared.model.MediaData;
import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LegacyMediaDataManagerImpl$convertToResumePlayer$$inlined$sortedBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Pair pair = (Pair) obj;
        Long lValueOf = Long.valueOf(((MediaData) pair.component2()).getLastActive());
        Pair pair2 = (Pair) obj2;
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(((MediaData) pair2.component2()).getLastActive()));
    }
}
