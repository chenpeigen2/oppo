package androidx.compose.ui.unit;

import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TextUnitKt {
    /* renamed from: checkArithmetic--R2X_6o, reason: not valid java name */
    public static final void m4590checkArithmeticR2X_6o(long j) {
        TextUnit.Companion companion = TextUnit.Companion;
        if ((j & 1095216660480L) == 0) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
    }

    /* renamed from: checkArithmetic-NB67dxo, reason: not valid java name */
    public static final void m4591checkArithmeticNB67dxo(long j, long j2) {
        TextUnit.Companion companion = TextUnit.Companion;
        if (!(((j & 1095216660480L) == 0 || (1095216660480L & j2) == 0) ? false : true)) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (TextUnitType.m4595equalsimpl0(TextUnit.m4584getTypeUIouoOA(j), TextUnit.m4584getTypeUIouoOA(j2))) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("Cannot perform operation for " + ((Object) TextUnitType.m4596toStringimpl(TextUnit.m4584getTypeUIouoOA(j))) + " and " + ((Object) TextUnitType.m4596toStringimpl(TextUnit.m4584getTypeUIouoOA(j2))));
    }

    public static final long getSp(double d) {
        return pack((float) d, 4294967296L);
    }

    /* renamed from: lerp-C3pnCVY, reason: not valid java name */
    public static final long m4592lerpC3pnCVY(long j, long j2, float f) {
        m4591checkArithmeticNB67dxo(j, j2);
        return pack(MathHelpersKt.lerp(TextUnit.m4585getValueimpl(j), TextUnit.m4585getValueimpl(j2), f), 1095216660480L & j);
    }

    public static final long pack(float f, long j) {
        long jFloatToRawIntBits = j | (Float.floatToRawIntBits(f) & 4294967295L);
        TextUnit.Companion companion = TextUnit.Companion;
        return jFloatToRawIntBits;
    }

    /* renamed from: takeOrElse-eAf_CNQ, reason: not valid java name */
    public static final long m4593takeOrElseeAf_CNQ(long j, Function0 function0) {
        TextUnit.Companion companion = TextUnit.Companion;
        return !(((1095216660480L & j) > 0L ? 1 : ((1095216660480L & j) == 0L ? 0 : -1)) == 0) ? j : ((TextUnit) function0.invoke()).packedValue;
    }

    public static final long getSp(int i) {
        return pack(i, 4294967296L);
    }
}
