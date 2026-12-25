package com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuantizerWsmeans$Distance implements Comparable {
    public double distance;
    public int index;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Double.valueOf(this.distance).compareTo(Double.valueOf(((QuantizerWsmeans$Distance) obj).distance));
    }
}
