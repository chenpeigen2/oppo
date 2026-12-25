package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.PointMode;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ SliderPositions f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ long f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        SliderPositions sliderPositions = this.f$1;
        long j2 = this.f$2;
        long j3 = this.f$3;
        long j4 = this.f$4;
        DrawScope drawScope = (DrawScope) obj;
        boolean z = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo3229getCenterF1C5BW0() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32));
        long jFloatToRawIntBits2 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo3229getCenterF1C5BW0() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        long j5 = z ? jFloatToRawIntBits2 : jFloatToRawIntBits;
        if (z) {
            jFloatToRawIntBits2 = jFloatToRawIntBits;
        }
        float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(SliderDefaults.TickSize);
        float fMo239toPx0680j_42 = drawScope.mo239toPx0680j_4(SliderKt.getTrackHeight());
        StrokeCap.Companion companion = StrokeCap.Companion;
        long j6 = jFloatToRawIntBits2;
        drawScope.mo3218drawLineNGM6Ib0(j, j5, j6, fMo239toPx0680j_42, (496 & 16) != 0 ? Stroke.Companion.m3262getDefaultCapKaPHkGw() : companion.m3166getRoundKaPHkGw(), null, (496 & 64) != 0 ? 1.0f : 0.0f, null, DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU());
        int i = (int) (j5 >> 32);
        long jFloatToRawIntBits3 = (Float.floatToRawIntBits((((Number) sliderPositions.getActiveRange().getEndInclusive()).floatValue() * (Float.intBitsToFloat(r2) - Float.intBitsToFloat(i))) + Float.intBitsToFloat(i)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo3229getCenterF1C5BW0() & 4294967295L))) & 4294967295L);
        float fFloatValue = (((Number) sliderPositions.getActiveRange().getStart()).floatValue() * (Float.intBitsToFloat((int) (j6 >> 32)) - Float.intBitsToFloat(i))) + Float.intBitsToFloat(i);
        drawScope.mo3218drawLineNGM6Ib0(j2, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo3229getCenterF1C5BW0() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(fFloatValue) << 32), jFloatToRawIntBits3, fMo239toPx0680j_42, (496 & 16) != 0 ? Stroke.Companion.m3262getDefaultCapKaPHkGw() : companion.m3166getRoundKaPHkGw(), null, (496 & 64) != 0 ? 1.0f : 0.0f, null, DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU());
        float[] tickFractions = sliderPositions.getTickFractions();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = tickFractions.length;
        for (int i2 = 0; i2 < length; i2++) {
            float f = tickFractions[i2];
            Boolean boolValueOf = Boolean.valueOf(f > ((Number) sliderPositions.getActiveRange().getEndInclusive()).floatValue() || f < ((Number) sliderPositions.getActiveRange().getStart()).floatValue());
            Object arrayList = linkedHashMap.get(boolValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(boolValueOf, arrayList);
            }
            ((List) arrayList).add(Float.valueOf(f));
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
            List list = (List) entry.getValue();
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (OffsetKt.m2844lerpWko1d7g(j5, j6, ((Number) list.get(i3)).floatValue()) >> 32));
                arrayList2.add(Offset.m2828boximpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo3229getCenterF1C5BW0() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32)));
            }
            float f2 = fMo239toPx0680j_4;
            drawScope.mo3223drawPointsF8ZwMP8(arrayList2, PointMode.Companion.m3128getPointsr_lszbg(), zBooleanValue ? j3 : j4, f2, StrokeCap.Companion.m3166getRoundKaPHkGw(), null, 1.0f, null, DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU());
            fMo239toPx0680j_4 = f2;
        }
        return Unit.INSTANCE;
    }
}
