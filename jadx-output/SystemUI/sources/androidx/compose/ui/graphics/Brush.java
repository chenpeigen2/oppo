package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Brush {
    public static final Companion Companion = new Companion();
    public final long intrinsicSize = Size.Companion.m2878getUnspecifiedNHjbRc();

    /* renamed from: applyTo-Pq9zytI, reason: not valid java name */
    public abstract void mo2971applyToPq9zytI(long j, Paint paint, float f);

    /* renamed from: getIntrinsicSize-NH-jbRc, reason: not valid java name */
    public long mo2972getIntrinsicSizeNHjbRc() {
        return this.intrinsicSize;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: composite-7EN7VTw, reason: not valid java name */
        public final Brush m2975composite7EN7VTw(Brush brush, Brush brush2, int i) {
            return new CompositeShaderBrush(BrushKt.toShaderBrush(brush), BrushKt.toShaderBrush(brush2), i);
        }

        /* renamed from: horizontalGradient-8A-3gB4, reason: not valid java name */
        public final Brush m2977horizontalGradient8A3gB4(Pair<Float, Color>[] pairArr, float f, float f2, int i) {
            return m2979linearGradientmHitzGk((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (Float.floatToRawIntBits(0.0f) & 4294967295L) | (Float.floatToRawIntBits(f) << 32), (Float.floatToRawIntBits(0.0f) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), i);
        }

        /* renamed from: linearGradient-mHitzGk, reason: not valid java name */
        public final Brush m2979linearGradientmHitzGk(Pair<Float, Color>[] pairArr, long j, long j2, int i) {
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair<Float, Color> pair : pairArr) {
                arrayList.add(Color.m2994boximpl(pair.getSecond().value));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair<Float, Color> pair2 : pairArr) {
                arrayList2.add(Float.valueOf(pair2.getFirst().floatValue()));
            }
            return new LinearGradient(j, j2, arrayList, arrayList2, i);
        }

        /* renamed from: radialGradient-P_Vx-Ks, reason: not valid java name */
        public final Brush m2981radialGradientP_VxKs(Pair<Float, Color>[] pairArr, long j, float f, int i) {
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair<Float, Color> pair : pairArr) {
                arrayList.add(Color.m2994boximpl(pair.getSecond().value));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair<Float, Color> pair2 : pairArr) {
                arrayList2.add(Float.valueOf(pair2.getFirst().floatValue()));
            }
            return new RadialGradient(j, f, arrayList, arrayList2, i);
        }

        /* renamed from: sweepGradient-Uv8p0NA, reason: not valid java name */
        public final Brush m2983sweepGradientUv8p0NA(Pair<Float, Color>[] pairArr, long j) {
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair<Float, Color> pair : pairArr) {
                arrayList.add(Color.m2994boximpl(pair.getSecond().value));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair<Float, Color> pair2 : pairArr) {
                arrayList2.add(Float.valueOf(pair2.getFirst().floatValue()));
            }
            return new SweepGradient(j, arrayList, arrayList2);
        }

        /* renamed from: verticalGradient-8A-3gB4, reason: not valid java name */
        public final Brush m2985verticalGradient8A3gB4(Pair<Float, Color>[] pairArr, float f, float f2, int i) {
            return m2979linearGradientmHitzGk((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32), i);
        }

        /* renamed from: horizontalGradient-8A-3gB4, reason: not valid java name */
        public final Brush m2976horizontalGradient8A3gB4(List<Color> list, float f, float f2, int i) {
            return m2978linearGradientmHitzGk(list, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), i);
        }

        /* renamed from: verticalGradient-8A-3gB4, reason: not valid java name */
        public final Brush m2984verticalGradient8A3gB4(List<Color> list, float f, float f2, int i) {
            return m2978linearGradientmHitzGk(list, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), i);
        }

        /* renamed from: sweepGradient-Uv8p0NA, reason: not valid java name */
        public final Brush m2982sweepGradientUv8p0NA(List<Color> list, long j) {
            return new SweepGradient(j, list, null);
        }

        /* renamed from: linearGradient-mHitzGk, reason: not valid java name */
        public final Brush m2978linearGradientmHitzGk(List<Color> list, long j, long j2, int i) {
            return new LinearGradient(j, j2, list, null, i);
        }

        /* renamed from: radialGradient-P_Vx-Ks, reason: not valid java name */
        public final Brush m2980radialGradientP_VxKs(List<Color> list, long j, float f, int i) {
            return new RadialGradient(j, f, list, null, i);
        }
    }
}
