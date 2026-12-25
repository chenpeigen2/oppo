package androidx.compose.ui.unit;

import androidx.compose.ui.unit.TextUnitType;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TextUnit {
    public static final Companion Companion = new Companion();
    private static final TextUnitType[] TextUnitTypes;
    public static final long Unspecified;
    public long packedValue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getUnspecified-XSAIIZE$annotations, reason: not valid java name */
        public static /* synthetic */ void m4588getUnspecifiedXSAIIZE$annotations() {
        }

        public final TextUnitType[] getTextUnitTypes$ui_unit() {
            return TextUnit.TextUnitTypes;
        }

        /* renamed from: getUnspecified-XSAIIZE, reason: not valid java name */
        public final long m4589getUnspecifiedXSAIIZE() {
            return TextUnit.Unspecified;
        }
    }

    static {
        TextUnitType.Companion companion = TextUnitType.Companion;
        TextUnitTypes = new TextUnitType[]{TextUnitType.m4594boximpl(companion.m4599getUnspecifiedUIouoOA()), TextUnitType.m4594boximpl(companion.m4598getSpUIouoOA()), TextUnitType.m4594boximpl(companion.m4597getEmUIouoOA())};
        Unspecified = TextUnitKt.pack(Float.NaN, 0L);
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextUnit m4582boximpl(long j) {
        TextUnit textUnit = new TextUnit();
        textUnit.packedValue = j;
        VarHandle.storeStoreFence();
        return textUnit;
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4583equalsimpl0(long j, long j2) {
        return j == j2;
    }

    public static /* synthetic */ void getRawType$annotations() {
    }

    /* renamed from: getType-UIouoOA, reason: not valid java name */
    public static final long m4584getTypeUIouoOA(long j) {
        return TextUnitTypes[(int) ((j & 1095216660480L) >>> 32)].type;
    }

    /* renamed from: getValue-impl, reason: not valid java name */
    public static final float m4585getValueimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* renamed from: isEm-impl, reason: not valid java name */
    public static final boolean m4586isEmimpl(long j) {
        return (j & 1095216660480L) == 8589934592L;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4587toStringimpl(long j) {
        long jM4584getTypeUIouoOA = m4584getTypeUIouoOA(j);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4599getUnspecifiedUIouoOA())) {
            return "Unspecified";
        }
        if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4598getSpUIouoOA())) {
            return m4585getValueimpl(j) + ".sp";
        }
        if (!TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4597getEmUIouoOA())) {
            return "Invalid";
        }
        return m4585getValueimpl(j) + ".em";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TextUnit) && this.packedValue == ((TextUnit) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public String toString() {
        return m4587toStringimpl(this.packedValue);
    }
}
