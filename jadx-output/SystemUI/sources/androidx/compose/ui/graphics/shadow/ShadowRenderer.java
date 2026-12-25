package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ShadowRenderer {
    private final Outline outline;
    private Path path;
    private ColorFilter shadowTint;
    public long shadowTintColor = Color.Companion.m3028getUnspecified0d7_KjU();
    public long cornerRadius = CornerRadius.Companion.m2812getZerokKHJgLs();
    public long generatedSize = Size.Companion.m2878getUnspecifiedNHjbRc();
    private LayoutDirection generatedLayoutDirection = LayoutDirection.Ltr;
    public float generatedDensity = 1.0f;

    public ShadowRenderer(Outline outline) {
        this.outline = outline;
    }

    /* renamed from: buildShadow-_SMYjrA */
    public abstract void mo3311buildShadow_SMYjrA(DrawScope drawScope, long j, long j2, Path path);

    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* renamed from: drawShadow-erFMhIw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m3318drawShadowerFMhIw(androidx.compose.ui.graphics.drawscope.DrawScope r12, androidx.compose.ui.graphics.ColorFilter r13, long r14, long r16, androidx.compose.ui.graphics.Brush r18, float r19, int r20) {
        /*
            r11 = this;
            r0 = r16
            androidx.compose.ui.graphics.Outline r2 = r11.outline
            boolean r3 = r2 instanceof androidx.compose.ui.graphics.Outline.Generic
            r4 = 0
            if (r3 == 0) goto L1a
            androidx.compose.ui.graphics.Outline$Generic r2 = (androidx.compose.ui.graphics.Outline.Generic) r2
            androidx.compose.ui.graphics.Path r2 = r2.getPath()
            r11.path = r2
            androidx.compose.ui.geometry.CornerRadius$Companion r2 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r2 = r2.m2812getZerokKHJgLs()
            r11.cornerRadius = r2
            goto L54
        L1a:
            boolean r3 = r2 instanceof androidx.compose.ui.graphics.Outline.Rounded
            if (r3 == 0) goto L46
            androidx.compose.ui.graphics.Outline$Rounded r2 = (androidx.compose.ui.graphics.Outline.Rounded) r2
            androidx.compose.ui.geometry.RoundRect r3 = r2.getRoundRect()
            boolean r3 = androidx.compose.ui.geometry.RoundRectKt.isSimple(r3)
            if (r3 == 0) goto L37
            r11.path = r4
            androidx.compose.ui.geometry.RoundRect r2 = r2.getRoundRect()
            long r2 = r2.m2865getTopLeftCornerRadiuskKHJgLs()
            r11.cornerRadius = r2
            goto L54
        L37:
            androidx.compose.ui.graphics.Path r2 = r2.getRoundRectPath$ui_graphics()
            r11.path = r2
            androidx.compose.ui.geometry.CornerRadius$Companion r2 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r2 = r2.m2812getZerokKHJgLs()
            r11.cornerRadius = r2
            goto L54
        L46:
            boolean r2 = r2 instanceof androidx.compose.ui.graphics.Outline.Rectangle
            if (r2 == 0) goto Lc8
            r11.path = r4
            androidx.compose.ui.geometry.CornerRadius$Companion r2 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r2 = r2.m2812getZerokKHJgLs()
            r11.cornerRadius = r2
        L54:
            if (r13 == 0) goto L58
        L56:
            r8 = r13
            goto L7a
        L58:
            if (r18 != 0) goto L79
            r2 = 16
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L79
            androidx.compose.ui.graphics.ColorFilter r13 = r11.shadowTint
            if (r13 == 0) goto L6e
            long r2 = r11.shadowTintColor
            androidx.compose.ui.graphics.Color$Companion r4 = androidx.compose.ui.graphics.Color.Companion
            boolean r2 = kotlin.ULong.m10838equalsimpl0(r2, r0)
            if (r2 != 0) goto L56
        L6e:
            androidx.compose.ui.graphics.ColorFilter$Companion r13 = androidx.compose.ui.graphics.ColorFilter.Companion
            androidx.compose.ui.graphics.ColorFilter r13 = androidx.compose.ui.graphics.ColorFilter.Companion.m3033tintxETnrds$default(r13, r0)
            r11.shadowTintColor = r0
            r11.shadowTint = r13
            goto L56
        L79:
            r8 = r4
        L7a:
            long r0 = r11.generatedSize
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L86
            goto L9f
        L86:
            boolean r13 = androidx.compose.ui.geometry.Size.m2872equalsimpl0(r0, r14)
            if (r13 == 0) goto L9f
            androidx.compose.ui.unit.LayoutDirection r13 = r11.generatedLayoutDirection
            androidx.compose.ui.unit.LayoutDirection r0 = r12.getLayoutDirection()
            if (r13 != r0) goto L9f
            float r13 = r11.generatedDensity
            float r0 = r12.getDensity()
            int r13 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r13 != 0) goto L9f
            goto Lb7
        L9f:
            long r4 = r11.cornerRadius
            androidx.compose.ui.graphics.Path r6 = r11.path
            r0 = r11
            r1 = r12
            r2 = r14
            r0.mo3311buildShadow_SMYjrA(r1, r2, r4, r6)
            r11.generatedSize = r14
            androidx.compose.ui.unit.LayoutDirection r13 = r12.getLayoutDirection()
            r11.generatedLayoutDirection = r13
            float r13 = r12.getDensity()
            r11.generatedDensity = r13
        Lb7:
            long r4 = r11.cornerRadius
            androidx.compose.ui.graphics.Path r6 = r11.path
            r0 = r11
            r1 = r12
            r2 = r14
            r9 = r18
            r7 = r19
            r10 = r20
            r0.mo3312onDrawShadowMLmccfk(r1, r2, r4, r6, r7, r8, r9, r10)
            return
        Lc8:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.shadow.ShadowRenderer.m3318drawShadowerFMhIw(androidx.compose.ui.graphics.drawscope.DrawScope, androidx.compose.ui.graphics.ColorFilter, long, long, androidx.compose.ui.graphics.Brush, float, int):void");
    }

    public final Outline getOutline() {
        return this.outline;
    }

    /* renamed from: onDrawShadow-MLmccfk */
    public abstract void mo3312onDrawShadowMLmccfk(DrawScope drawScope, long j, long j2, Path path, float f, ColorFilter colorFilter, Brush brush, int i);
}
