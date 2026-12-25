package androidx.compose.material3.carousel;

import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class KeylinesKt {
    public static final KeylineList createCenterAlignedKeylineList(float f, float f2, float f3, float f4, Arrangement arrangement) {
        int iM1895getCenterNUL3oTo = CarouselAlignment.Companion.m1895getCenterNUL3oTo();
        KeylinesKt$$ExternalSyntheticLambda1 keylinesKt$$ExternalSyntheticLambda1 = new KeylinesKt$$ExternalSyntheticLambda1(1);
        keylinesKt$$ExternalSyntheticLambda1.f$0 = f3;
        keylinesKt$$ExternalSyntheticLambda1.f$1 = arrangement;
        keylinesKt$$ExternalSyntheticLambda1.f$2 = f4;
        VarHandle.storeStoreFence();
        return KeylineListKt.m1905keylineListOfWNYm7Xg(f, f2, iM1895getCenterNUL3oTo, keylinesKt$$ExternalSyntheticLambda1);
    }

    public static final KeylineList createLeftAlignedKeylineList(float f, float f2, float f3, float f4, Arrangement arrangement) {
        int iM1897getStartNUL3oTo = CarouselAlignment.Companion.m1897getStartNUL3oTo();
        KeylinesKt$$ExternalSyntheticLambda1 keylinesKt$$ExternalSyntheticLambda1 = new KeylinesKt$$ExternalSyntheticLambda1(0);
        keylinesKt$$ExternalSyntheticLambda1.f$0 = f3;
        keylinesKt$$ExternalSyntheticLambda1.f$1 = arrangement;
        keylinesKt$$ExternalSyntheticLambda1.f$2 = f4;
        VarHandle.storeStoreFence();
        return KeylineListKt.m1905keylineListOfWNYm7Xg(f, f2, iM1897getStartNUL3oTo, keylinesKt$$ExternalSyntheticLambda1);
    }

    public static final KeylineList heroKeylineList(Density density, float f, Float f2, float f3, int i, boolean z, float f4, float f5) {
        if (f == 0.0f) {
            return KeylineListKt.emptyKeylineList();
        }
        boolean z2 = z && i >= 3;
        int[] iArr = i <= 1 ? new int[]{0} : z2 ? new int[]{2} : new int[]{1};
        float fMin = Math.min(f2 != null ? f2.floatValue() : f, f);
        float fCoerceIn = RangesKt___RangesKt.coerceIn(fMin / 3.0f, f4, f5);
        if (f < (1.25f * f4) + (ArraysKt___ArraysKt.maxOrThrow(iArr) * f4)) {
            iArr = new int[]{0};
        }
        int iCeil = (int) Math.ceil(f / fMin);
        int iMax = (iCeil - Math.max(1, (int) Math.floor(KeylinesKt$$ExternalSyntheticOutline0.m(f4, ArraysKt___ArraysKt.maxOrThrow(iArr), f, fMin)))) + 1;
        int[] iArr2 = new int[iMax];
        for (int i2 = 0; i2 < iMax; i2++) {
            iArr2[i2] = iCeil - i2;
        }
        float fMo239toPx0680j_4 = density.mo239toPx0680j_4(CarouselDefaults.INSTANCE.m1898getAnchorSizeD9Ej5fM$material3());
        Arrangement arrangementFindLowestCostArrangement = Arrangement.Companion.findLowestCostArrangement(f, f3, fCoerceIn, f4, f5, iArr, 0.0f, new int[]{0}, fMin, iArr2);
        return arrangementFindLowestCostArrangement == null ? KeylineListKt.emptyKeylineList() : (!z2 || i < (arrangementFindLowestCostArrangement.largeCount + arrangementFindLowestCostArrangement.mediumCount) + arrangementFindLowestCostArrangement.smallCount) ? createLeftAlignedKeylineList(f, f3, fMo239toPx0680j_4, fMo239toPx0680j_4, arrangementFindLowestCostArrangement) : createCenterAlignedKeylineList(f, f3, fMo239toPx0680j_4, fMo239toPx0680j_4, arrangementFindLowestCostArrangement);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.material3.carousel.KeylineList multiBrowseKeylineList(androidx.compose.ui.unit.Density r15, float r16, float r17, float r18, int r19, float r20, float r21) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.carousel.KeylinesKt.multiBrowseKeylineList(androidx.compose.ui.unit.Density, float, float, float, int, float, float):androidx.compose.material3.carousel.KeylineList");
    }

    public static final KeylineList uncontainedKeylineList(Density density, float f, float f2, float f3) {
        if (f == 0.0f || f2 == 0.0f) {
            return KeylineListKt.emptyKeylineList();
        }
        float fMin = Math.min(f2 + f3, f);
        int iMax = Math.max(1, (int) Math.floor(f / fMin));
        float f4 = f - (iMax * fMin);
        int i = f4 <= 0.0f ? 0 : 1;
        float fMo239toPx0680j_4 = density.mo239toPx0680j_4(CarouselDefaults.INSTANCE.m1898getAnchorSizeD9Ej5fM$material3());
        float fMax = Math.max(1.5f * f4, fMo239toPx0680j_4);
        float f5 = 0.85f * fMin;
        if (fMax > f5) {
            fMax = Math.min(Math.max(f5, f4 * 1.2f), fMin);
        }
        float f6 = fMax;
        return createLeftAlignedKeylineList(f, f3, Math.max(Math.min(fMo239toPx0680j_4, f2), f6 * 0.5f), fMo239toPx0680j_4, new Arrangement(0.0f, f6, fMin, 0, 0, i, iMax));
    }
}
