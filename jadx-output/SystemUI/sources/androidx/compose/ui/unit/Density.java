package androidx.compose.ui.unit;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface Density extends FontScaling {
    float getDensity();

    @Override // androidx.compose.ui.unit.FontScaling
    /* synthetic */ float getFontScale();

    /* renamed from: roundToPx--R2X_6o */
    default int mo232roundToPxR2X_6o(long j) {
        return Math.round(mo238toPxR2X_6o(j));
    }

    /* renamed from: roundToPx-0680j_4 */
    default int mo233roundToPx0680j_4(float f) {
        float fMo239toPx0680j_4 = mo239toPx0680j_4(f);
        if (Float.isInfinite(fMo239toPx0680j_4)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fMo239toPx0680j_4);
    }

    /* renamed from: toDp-u2uoSUM */
    default float mo236toDpu2uoSUM(int i) {
        return Dp.m4514constructorimpl(i / getDensity());
    }

    /* renamed from: toDpSize-k-rfVVM */
    default long mo237toDpSizekrfVVM(long j) {
        return j != 9205357640488583168L ? DpKt.m4523DpSizeYgX7TsA(mo235toDpu2uoSUM(Float.intBitsToFloat((int) (j >> 32))), mo235toDpu2uoSUM(Float.intBitsToFloat((int) (j & 4294967295L)))) : DpSize.Companion.m4545getUnspecifiedMYxV2XQ();
    }

    /* renamed from: toPx--R2X_6o */
    default float mo238toPxR2X_6o(long j) {
        if (!TextUnitType.m4595equalsimpl0(TextUnit.m4584getTypeUIouoOA(j), TextUnitType.Companion.m4598getSpUIouoOA())) {
            InlineClassHelperKt.throwIllegalStateException("Only Sp can convert to Px");
        }
        return mo239toPx0680j_4(mo234toDpGaN1DYA(j));
    }

    /* renamed from: toPx-0680j_4 */
    default float mo239toPx0680j_4(float f) {
        return getDensity() * f;
    }

    default Rect toRect(DpRect dpRect) {
        throw null;
    }

    /* renamed from: toSize-XkaWNTQ */
    default long mo240toSizeXkaWNTQ(long j) {
        if (j == 9205357640488583168L) {
            return Size.Companion.m2878getUnspecifiedNHjbRc();
        }
        float fMo239toPx0680j_4 = mo239toPx0680j_4(DpSize.m4542getWidthD9Ej5fM(j));
        float fMo239toPx0680j_42 = mo239toPx0680j_4(DpSize.m4540getHeightD9Ej5fM(j));
        return (Float.floatToRawIntBits(fMo239toPx0680j_4) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_42) & 4294967295L);
    }

    /* renamed from: toSp-kPz2Gy4 */
    default long mo242toSpkPz2Gy4(float f) {
        return mo241toSp0xMU5do(mo235toDpu2uoSUM(f));
    }

    /* renamed from: toDp-u2uoSUM */
    default float mo235toDpu2uoSUM(float f) {
        return Dp.m4514constructorimpl(f / getDensity());
    }
}
