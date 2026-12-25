package androidx.compose.ui.unit;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TextUnitType {
    public static final Companion Companion = new Companion();
    public long type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getEm-UIouoOA, reason: not valid java name */
        public final long m4597getEmUIouoOA() {
            return 8589934592L;
        }

        /* renamed from: getSp-UIouoOA, reason: not valid java name */
        public final long m4598getSpUIouoOA() {
            return 4294967296L;
        }

        /* renamed from: getUnspecified-UIouoOA, reason: not valid java name */
        public final long m4599getUnspecifiedUIouoOA() {
            return 0L;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextUnitType m4594boximpl(long j) {
        TextUnitType textUnitType = new TextUnitType();
        textUnitType.type = j;
        VarHandle.storeStoreFence();
        return textUnitType;
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4595equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4596toStringimpl(long j) {
        return m4595equalsimpl0(j, 0L) ? "Unspecified" : m4595equalsimpl0(j, 4294967296L) ? "Sp" : m4595equalsimpl0(j, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TextUnitType) && this.type == ((TextUnitType) obj).type;
    }

    public final int hashCode() {
        return Long.hashCode(this.type);
    }

    public String toString() {
        return m4596toStringimpl(this.type);
    }
}
