package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.util.MathHelpersKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RadialGradient extends ShaderBrush implements Interpolatable {
    public final long center;
    private final List<Color> colors;
    public final float radius;
    private final List<Float> stops;
    public final int tileMode;

    public RadialGradient(long j, float f, List list, List list2, int i) {
        this.colors = list;
        this.stops = list2;
        this.center = j;
        this.radius = f;
        this.tileMode = i;
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    /* renamed from: createShader-uvyYCjk */
    public Shader mo2987createShaderuvyYCjk(long j) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        long j2 = this.center;
        if ((9223372034707292159L & j2) == 9205357640488583168L) {
            long jM2880getCenteruvyYCjk = SizeKt.m2880getCenteruvyYCjk(j);
            fIntBitsToFloat = Float.intBitsToFloat((int) (jM2880getCenteruvyYCjk >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM2880getCenteruvyYCjk & 4294967295L));
        } else {
            fIntBitsToFloat = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (j2 >> 32)) == Float.POSITIVE_INFINITY ? j >> 32 : j2 >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (j2 & 4294967295L)) == Float.POSITIVE_INFINITY ? j & 4294967295L : j2 & 4294967295L));
        }
        List<Color> list = this.colors;
        List<Float> list2 = this.stops;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
        float fM2873getMinDimensionimpl = this.radius;
        if (fM2873getMinDimensionimpl == Float.POSITIVE_INFINITY) {
            fM2873getMinDimensionimpl = Size.m2873getMinDimensionimpl(j) / 2.0f;
        }
        return ShaderKt.m3142RadialGradientShader8uybcMk(jFloatToRawIntBits, fM2873getMinDimensionimpl, list, list2, this.tileMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RadialGradient)) {
            return false;
        }
        RadialGradient radialGradient = (RadialGradient) obj;
        return Intrinsics.areEqual(this.colors, radialGradient.colors) && Intrinsics.areEqual(this.stops, radialGradient.stops) && Offset.m2831equalsimpl0(this.center, radialGradient.center) && this.radius == radialGradient.radius && this.tileMode == radialGradient.tileMode;
    }

    /* renamed from: getCenter-F1C5BW0$ui_graphics, reason: not valid java name */
    public final long m3130getCenterF1C5BW0$ui_graphics() {
        return this.center;
    }

    public final List<Color> getColors$ui_graphics() {
        return this.colors;
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public long mo2972getIntrinsicSizeNHjbRc() {
        if ((Float.floatToRawIntBits(this.radius) & Integer.MAX_VALUE) >= 2139095040) {
            return Size.Companion.m2878getUnspecifiedNHjbRc();
        }
        return (Float.floatToRawIntBits(r6 * 2.0f) << 32) | (Float.floatToRawIntBits(r6 * 2.0f) & 4294967295L);
    }

    public final float getRadius$ui_graphics() {
        return this.radius;
    }

    public final List<Float> getStops$ui_graphics() {
        return this.stops;
    }

    /* renamed from: getTileMode-3opZhB0$ui_graphics, reason: not valid java name */
    public final int m3131getTileMode3opZhB0$ui_graphics() {
        return this.tileMode;
    }

    public final int hashCode() {
        int iHashCode = this.colors.hashCode() * 31;
        List<Float> list = this.stops;
        return Integer.hashCode(this.tileMode) + ChangeSize$$ExternalSyntheticOutline0.m(this.radius, ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (list != null ? list.hashCode() : 0)) * 31, 31, this.center), 31);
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
            obj = new RadialGradient(this.center, this.radius, arrayList, this.stops, this.tileMode);
        }
        if (!(obj instanceof RadialGradient)) {
            return null;
        }
        RadialGradient radialGradient = (RadialGradient) obj;
        List<Color> listLerpColorList = BrushKt.lerpColorList(this.colors, radialGradient.colors, f);
        List<Float> listLerpNullableFloatList = BrushKt.lerpNullableFloatList(this.stops, radialGradient.stops, f);
        long jM2844lerpWko1d7g = OffsetKt.m2844lerpWko1d7g(this.center, radialGradient.center, f);
        float fLerp = MathHelpersKt.lerp(this.radius, radialGradient.radius, f);
        if (f >= 0.5f) {
            this = radialGradient;
        }
        return new RadialGradient(jM2844lerpWko1d7g, fLerp, listLerpColorList, listLerpNullableFloatList, this.tileMode);
    }

    public String toString() {
        String str;
        long j = this.center;
        if ((9223372034707292159L & j) != 9205357640488583168L) {
            str = "center=" + ((Object) Offset.m2837toStringimpl(j)) + ", ";
        } else {
            str = "";
        }
        float f = this.radius;
        return "RadialGradient(colors=" + this.colors + ", stops=" + this.stops + ", " + str + ((Float.floatToRawIntBits(f) & Integer.MAX_VALUE) < 2139095040 ? ListPopupWindow$$ExternalSyntheticOutline0.m(f, "radius=", ", ") : "") + "tileMode=" + ((Object) TileMode.m3173toStringimpl(this.tileMode)) + ')';
    }
}
