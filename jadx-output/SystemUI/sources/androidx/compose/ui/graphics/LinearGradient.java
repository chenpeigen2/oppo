package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LinearGradient extends ShaderBrush implements Interpolatable {
    private final List<Color> colors;
    public final long end;
    public final long start;
    private final List<Float> stops;
    public final int tileMode;

    public LinearGradient(long j, long j2, List list, List list2, int i) {
        this.colors = list;
        this.stops = list2;
        this.start = j;
        this.end = j2;
        this.tileMode = i;
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    /* renamed from: createShader-uvyYCjk */
    public Shader mo2987createShaderuvyYCjk(long j) {
        long j2 = this.start;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (j2 >> 32)) == Float.POSITIVE_INFINITY ? j >> 32 : j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (j2 & 4294967295L)) == Float.POSITIVE_INFINITY ? j & 4294967295L : j2 & 4294967295L));
        long j3 = this.end;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (j3 >> 32)) == Float.POSITIVE_INFINITY ? j >> 32 : j3 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (j3 & 4294967295L)) == Float.POSITIVE_INFINITY ? j & 4294967295L : j3 & 4294967295L));
        return ShaderKt.m3141LinearGradientShaderVjE6UOU((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L), this.colors, this.stops, this.tileMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinearGradient)) {
            return false;
        }
        LinearGradient linearGradient = (LinearGradient) obj;
        return Intrinsics.areEqual(this.colors, linearGradient.colors) && Intrinsics.areEqual(this.stops, linearGradient.stops) && Offset.m2831equalsimpl0(this.start, linearGradient.start) && Offset.m2831equalsimpl0(this.end, linearGradient.end) && this.tileMode == linearGradient.tileMode;
    }

    public final List<Color> getColors$ui_graphics() {
        return this.colors;
    }

    /* renamed from: getEnd-F1C5BW0$ui_graphics, reason: not valid java name */
    public final long m3088getEndF1C5BW0$ui_graphics() {
        return this.end;
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public long mo2972getIntrinsicSizeNHjbRc() {
        long j = this.start;
        float fAbs = Math.abs(Float.intBitsToFloat((int) (j >> 32)));
        float fAbs2 = Float.NaN;
        long j2 = this.end;
        float fAbs3 = (fAbs > Float.MAX_VALUE || Math.abs(Float.intBitsToFloat((int) (j2 >> 32))) > Float.MAX_VALUE) ? Float.NaN : Math.abs(Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32)));
        if (Math.abs(Float.intBitsToFloat((int) (j & 4294967295L))) <= Float.MAX_VALUE && Math.abs(Float.intBitsToFloat((int) (j2 & 4294967295L))) <= Float.MAX_VALUE) {
            fAbs2 = Math.abs(Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L)));
        }
        return (Float.floatToRawIntBits(fAbs3) << 32) | (Float.floatToRawIntBits(fAbs2) & 4294967295L);
    }

    /* renamed from: getStart-F1C5BW0$ui_graphics, reason: not valid java name */
    public final long m3089getStartF1C5BW0$ui_graphics() {
        return this.start;
    }

    public final List<Float> getStops$ui_graphics() {
        return this.stops;
    }

    /* renamed from: getTileMode-3opZhB0$ui_graphics, reason: not valid java name */
    public final int m3090getTileMode3opZhB0$ui_graphics() {
        return this.tileMode;
    }

    public final int hashCode() {
        int iHashCode = this.colors.hashCode() * 31;
        List<Float> list = this.stops;
        return Integer.hashCode(this.tileMode) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (list != null ? list.hashCode() : 0)) * 31, 31, this.start), 31, this.end);
    }

    @Override // androidx.compose.ui.graphics.Interpolatable
    public Object lerp(Object obj, float f) {
        if (obj == null) {
            obj = new SolidColor(Color.Companion.m3027getTransparent0d7_KjU());
        }
        if (obj instanceof SolidColor) {
            List<Color> list = this.colors;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i).getClass();
                arrayList.add(Color.m2994boximpl(((SolidColor) obj).m3159getValue0d7_KjU()));
            }
            obj = new LinearGradient(this.start, this.end, arrayList, this.stops, this.tileMode);
        }
        if (!(obj instanceof LinearGradient)) {
            return null;
        }
        LinearGradient linearGradient = (LinearGradient) obj;
        List<Color> listLerpColorList = BrushKt.lerpColorList(this.colors, linearGradient.colors, f);
        List<Float> listLerpNullableFloatList = BrushKt.lerpNullableFloatList(this.stops, linearGradient.stops, f);
        long jM2986lerpSafeWko1d7g = BrushKt.m2986lerpSafeWko1d7g(this.start, linearGradient.start, f);
        long jM2986lerpSafeWko1d7g2 = BrushKt.m2986lerpSafeWko1d7g(this.end, linearGradient.end, f);
        if (f >= 0.5f) {
            this = linearGradient;
        }
        return new LinearGradient(jM2986lerpSafeWko1d7g, jM2986lerpSafeWko1d7g2, listLerpColorList, listLerpNullableFloatList, this.tileMode);
    }

    public String toString() {
        String str;
        long j = this.start;
        String str2 = "";
        if (((((j & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str = "start=" + ((Object) Offset.m2837toStringimpl(j)) + ", ";
        } else {
            str = "";
        }
        long j2 = this.end;
        if (((((j2 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str2 = "end=" + ((Object) Offset.m2837toStringimpl(j2)) + ", ";
        }
        return "LinearGradient(colors=" + this.colors + ", stops=" + this.stops + ", " + str + str2 + "tileMode=" + ((Object) TileMode.m3173toStringimpl(this.tileMode)) + ')';
    }
}
