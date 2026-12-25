package com.android.wm.shell.windowdecor.caption;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OccludingElement {
    private final Alignment alignment;
    private final int width;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Alignment {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Alignment[] $VALUES;
        public static final Alignment START = new Alignment("START", 0);
        public static final Alignment END = new Alignment("END", 1);

        private static final /* synthetic */ Alignment[] $values() {
            return new Alignment[]{START, END};
        }

        static {
            Alignment[] alignmentArr$values = $values();
            $VALUES = alignmentArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(alignmentArr$values);
        }

        private Alignment(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Alignment valueOf(String str) {
            return (Alignment) Enum.valueOf(Alignment.class, str);
        }

        public static Alignment[] values() {
            return (Alignment[]) $VALUES.clone();
        }
    }

    public OccludingElement(int i, Alignment alignment) {
        this.width = i;
        this.alignment = alignment;
    }

    public static /* synthetic */ OccludingElement copy$default(OccludingElement occludingElement, int i, Alignment alignment, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = occludingElement.width;
        }
        if ((i2 & 2) != 0) {
            alignment = occludingElement.alignment;
        }
        return occludingElement.copy(i, alignment);
    }

    public final int component1() {
        return this.width;
    }

    public final Alignment component2() {
        return this.alignment;
    }

    public final OccludingElement copy(int i, Alignment alignment) {
        return new OccludingElement(i, alignment);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OccludingElement)) {
            return false;
        }
        OccludingElement occludingElement = (OccludingElement) obj;
        return this.width == occludingElement.width && this.alignment == occludingElement.alignment;
    }

    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return this.alignment.hashCode() + (Integer.hashCode(this.width) * 31);
    }

    public String toString() {
        return "OccludingElement(width=" + this.width + ", alignment=" + this.alignment + ")";
    }
}
