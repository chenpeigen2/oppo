package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class NestedScrollInteropConnectionKt {
    /* renamed from: access$getScrollAxes-k-4lQ0M, reason: not valid java name */
    public static final int m4062access$getScrollAxesk4lQ0M(long j) {
        int i = Math.abs(Float.intBitsToFloat((int) (j >> 32))) >= 0.5f ? 1 : 0;
        return Math.abs(Float.intBitsToFloat((int) (j & 4294967295L))) >= 0.5f ? i | 2 : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c A[PHI: r13
  0x004c: PHI (r13v5 float) = (r13v4 float), (r13v6 float) binds: [B:16:0x0059, B:13:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[PHI: r10
  0x0073: PHI (r10v9 float) = (r10v3 float), (r10v10 float) binds: [B:24:0x0080, B:21:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: access$toOffset-moWRBKg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long m4063access$toOffsetmoWRBKg(long r10, int r12, int r13, int[] r14) {
        /*
            r0 = 0
            r1 = r14[r0]
            int r1 = java.lang.Math.abs(r1)
            r2 = 32
            r3 = 0
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L10
            r1 = r3
            goto L1a
        L10:
            long r5 = r10 >> r2
            int r1 = (int) r5
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r12 = (float) r12
            float r12 = r12 * r4
            float r1 = r1 - r12
        L1a:
            r12 = 1
            r5 = r14[r12]
            int r5 = java.lang.Math.abs(r5)
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r5 != 0) goto L2a
            r5 = r3
            goto L34
        L2a:
            long r8 = r10 & r6
            int r5 = (int) r8
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r13 = (float) r13
            float r13 = r13 * r4
            float r5 = r5 - r13
        L34:
            long r8 = r10 >> r2
            int r13 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r13)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 < 0) goto L4e
            r0 = r14[r0]
            float r0 = (float) r0
            float r0 = r0 * r4
            float r0 = r0 + r1
            float r13 = java.lang.Float.intBitsToFloat(r13)
            int r1 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r1 <= 0) goto L5c
        L4c:
            r0 = r13
            goto L5c
        L4e:
            r0 = r14[r0]
            float r0 = (float) r0
            float r0 = r0 * r4
            float r0 = r0 + r1
            float r13 = java.lang.Float.intBitsToFloat(r13)
            int r1 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r1 >= 0) goto L5c
            goto L4c
        L5c:
            long r10 = r10 & r6
            int r10 = (int) r10
            float r11 = java.lang.Float.intBitsToFloat(r10)
            int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r11 < 0) goto L75
            r11 = r14[r12]
            float r11 = (float) r11
            float r11 = r11 * r4
            float r11 = r11 + r5
            float r10 = java.lang.Float.intBitsToFloat(r10)
            int r12 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r12 <= 0) goto L83
        L73:
            r11 = r10
            goto L83
        L75:
            r11 = r14[r12]
            float r11 = (float) r11
            float r11 = r11 * r4
            float r11 = r11 + r5
            float r10 = java.lang.Float.intBitsToFloat(r10)
            int r12 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r12 >= 0) goto L83
            goto L73
        L83:
            int r10 = java.lang.Float.floatToRawIntBits(r0)
            long r12 = (long) r10
            int r10 = java.lang.Float.floatToRawIntBits(r11)
            long r10 = (long) r10
            long r12 = r12 << r2
            long r10 = r10 & r6
            long r10 = r10 | r12
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.NestedScrollInteropConnectionKt.m4063access$toOffsetmoWRBKg(long, int, int, int[]):long");
    }

    /* renamed from: access$toViewType-GyEprt8, reason: not valid java name */
    public static final int m4064access$toViewTypeGyEprt8(int i) {
        return (i == NestedScrollSource.Companion.m3729getUserInputWNlRxjI() ? 1 : 0) ^ 1;
    }

    public static final int composeToViewOffset(float f) {
        return MathKt.roundToInt(f) * (-1);
    }

    public static final NestedScrollConnection rememberNestedScrollInteropConnection(View view, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            view = (View) composer.consume(AndroidCompositionLocals_androidKt.getLocalView());
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1075877987, i, -1, "androidx.compose.ui.platform.rememberNestedScrollInteropConnection (NestedScrollInteropConnection.android.kt:278)");
        }
        ViewConfiguration viewConfiguration = (ViewConfiguration) composer.consume(CompositionLocalsKt.getLocalViewConfiguration());
        boolean zChanged = composer.changed(view) | composer.changed(viewConfiguration);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new NestedScrollInteropConnection(view, viewConfiguration.getMinimumFlingVelocity());
            composer.updateRememberedValue(objRememberedValue);
        }
        NestedScrollInteropConnection nestedScrollInteropConnection = (NestedScrollInteropConnection) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return nestedScrollInteropConnection;
    }
}
