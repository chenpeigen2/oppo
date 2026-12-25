package com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm;

import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Score$ScoredComparator implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Double.compare(((Score$ScoredHCT) obj2).score, ((Score$ScoredHCT) obj).score);
    }
}
