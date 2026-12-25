package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SelectionRegistrarImpl$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ LayoutCoordinates f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long jM2843getZeroF1C5BW0;
        long jM2843getZeroF1C5BW02;
        long jM2843getZeroF1C5BW03;
        long jMo3829localPositionOfR5De75A;
        LayoutCoordinates layoutCoordinates = this.f$0;
        LayoutCoordinates layoutCoordinates2 = ((Selectable) obj).getLayoutCoordinates();
        LayoutCoordinates layoutCoordinates3 = ((Selectable) obj2).getLayoutCoordinates();
        if (layoutCoordinates2 != null) {
            jM2843getZeroF1C5BW0 = layoutCoordinates.mo3829localPositionOfR5De75A(layoutCoordinates2, Offset.Companion.m2843getZeroF1C5BW0());
            jM2843getZeroF1C5BW02 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jM2843getZeroF1C5BW0 & 4294967295L)) + ((int) (layoutCoordinates2.mo3828getSizeYbymL2g() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jM2843getZeroF1C5BW0 >> 32)) + ((int) (layoutCoordinates2.mo3828getSizeYbymL2g() >> 32))) << 32);
        } else {
            Offset.Companion companion = Offset.Companion;
            jM2843getZeroF1C5BW0 = companion.m2843getZeroF1C5BW0();
            jM2843getZeroF1C5BW02 = companion.m2843getZeroF1C5BW0();
        }
        if (layoutCoordinates3 != null) {
            jMo3829localPositionOfR5De75A = layoutCoordinates.mo3829localPositionOfR5De75A(layoutCoordinates3, Offset.Companion.m2843getZeroF1C5BW0());
            jM2843getZeroF1C5BW03 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jMo3829localPositionOfR5De75A & 4294967295L)) + ((int) (layoutCoordinates3.mo3828getSizeYbymL2g() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jMo3829localPositionOfR5De75A >> 32)) + ((int) (layoutCoordinates3.mo3828getSizeYbymL2g() >> 32))) << 32);
        } else {
            Offset.Companion companion2 = Offset.Companion;
            long jM2843getZeroF1C5BW04 = companion2.m2843getZeroF1C5BW0();
            jM2843getZeroF1C5BW03 = companion2.m2843getZeroF1C5BW0();
            jMo3829localPositionOfR5De75A = jM2843getZeroF1C5BW04;
        }
        int i = (int) (jM2843getZeroF1C5BW02 & 4294967295L);
        int i2 = (int) (jM2843getZeroF1C5BW0 & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i) - Float.intBitsToFloat(i2);
        int i3 = (int) (jM2843getZeroF1C5BW02 >> 32);
        int i4 = (int) (jM2843getZeroF1C5BW0 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4);
        int i5 = (int) (jM2843getZeroF1C5BW03 & 4294967295L);
        int i6 = (int) (4294967295L & jMo3829localPositionOfR5De75A);
        float fIntBitsToFloat3 = Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6);
        int i7 = (int) (jM2843getZeroF1C5BW03 >> 32);
        int i8 = (int) (jMo3829localPositionOfR5De75A >> 32);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i7) - Float.intBitsToFloat(i8);
        float fMax = Math.max(0.0f, Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i5)) - Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i6)));
        float fMax2 = Math.max(0.0f, Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i7)) - Math.max(Float.intBitsToFloat(i4), Float.intBitsToFloat(i8)));
        return Integer.valueOf((((fMax > (fIntBitsToFloat * 0.5f) ? 1 : (fMax == (fIntBitsToFloat * 0.5f) ? 0 : -1)) >= 0 || (fMax > (fIntBitsToFloat3 * 0.5f) ? 1 : (fMax == (fIntBitsToFloat3 * 0.5f) ? 0 : -1)) >= 0) && (fMax2 < fIntBitsToFloat2 * 0.5f && fMax2 < fIntBitsToFloat4 * 0.5f)) ? ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(Float.intBitsToFloat(i4)), Float.valueOf(Float.intBitsToFloat(i8))) : ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(Float.intBitsToFloat(i2)), Float.valueOf(Float.intBitsToFloat(i6))));
    }
}
