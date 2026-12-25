package androidx.compose.ui.layout;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ValueInsets {
    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3887equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3888toStringimpl(long j) {
        StringBuilder sb = new StringBuilder("ValueInsets(");
        sb.append((int) ((j >>> 48) & 65535));
        sb.append(", ");
        sb.append((int) ((j >>> 32) & 65535));
        sb.append(", ");
        sb.append((int) ((j >>> 16) & 65535));
        sb.append(", ");
        return FloatList$$ExternalSyntheticOutline0.m(sb, (int) (j & 65535), ')');
    }
}
