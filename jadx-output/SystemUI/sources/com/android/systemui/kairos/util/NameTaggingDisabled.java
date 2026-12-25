package com.android.systemui.kairos.util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NameTaggingDisabled implements NameData {
    public static final NameTaggingDisabled INSTANCE = new NameTaggingDisabled();

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof NameTaggingDisabled);
    }

    public final int hashCode() {
        return -1911268058;
    }

    public String toString() {
        return "NameTaggingDisabled";
    }
}
