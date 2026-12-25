package androidx.compose.material3;

import androidx.compose.material3.tokens.PlainTooltipTokens;
import androidx.compose.material3.tokens.RichTooltipTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TooltipDefaults {
    private static final DefaultTooltipCaretShape DefaultCaretShape;
    public static final TooltipDefaults INSTANCE = new TooltipDefaults();
    public static final long caretSize;
    public static final float plainTooltipMaxWidth;
    public static final float richTooltipMaxWidth;

    static {
        long jM4523DpSizeYgX7TsA = DpKt.m4523DpSizeYgX7TsA(Dp.m4514constructorimpl(16.0f), Dp.m4514constructorimpl(8.0f));
        caretSize = jM4523DpSizeYgX7TsA;
        plainTooltipMaxWidth = Dp.m4514constructorimpl(200.0f);
        richTooltipMaxWidth = Dp.m4514constructorimpl(320.0f);
        DefaultCaretShape = new DefaultTooltipCaretShape(jM4523DpSizeYgX7TsA);
    }

    public final DefaultTooltipCaretShape caretShape() {
        return DefaultCaretShape;
    }

    /* renamed from: caretShape-EaSLcWc, reason: not valid java name */
    public final Shape m1847caretShapeEaSLcWc(long j) {
        return new DefaultTooltipCaretShape(j);
    }

    /* renamed from: getCaretSize-MYxV2XQ, reason: not valid java name */
    public final long m1848getCaretSizeMYxV2XQ() {
        return caretSize;
    }

    public final DefaultTooltipCaretShape getDefaultCaretShape$material3() {
        return DefaultCaretShape;
    }

    public final RichTooltipColors getDefaultRichTooltipColors$material3(ColorScheme colorScheme) {
        RichTooltipColors defaultRichTooltipColorsCached$material3 = colorScheme.getDefaultRichTooltipColorsCached$material3();
        if (defaultRichTooltipColorsCached$material3 != null) {
            return defaultRichTooltipColorsCached$material3;
        }
        RichTooltipTokens richTooltipTokens = RichTooltipTokens.INSTANCE;
        RichTooltipColors richTooltipColors = new RichTooltipColors(ColorSchemeKt.fromToken(colorScheme, richTooltipTokens.getContainerColor()), ColorSchemeKt.fromToken(colorScheme, richTooltipTokens.getSupportingTextColor()), ColorSchemeKt.fromToken(colorScheme, richTooltipTokens.getSubheadColor()), ColorSchemeKt.fromToken(colorScheme, richTooltipTokens.getActionLabelTextColor()));
        colorScheme.setDefaultRichTooltipColorsCached$material3(richTooltipColors);
        return richTooltipColors;
    }

    public final long getPlainTooltipContainerColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(102696215, i, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerColor> (Tooltip.kt:491)");
        }
        long value = ColorSchemeKt.getValue(PlainTooltipTokens.INSTANCE.getContainerColor(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getPlainTooltipContainerShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(49570325, i, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerShape> (Tooltip.kt:487)");
        }
        Shape value = ShapesKt.getValue(PlainTooltipTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final long getPlainTooltipContentColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1982928937, i, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContentColor> (Tooltip.kt:495)");
        }
        long value = ColorSchemeKt.getValue(PlainTooltipTokens.INSTANCE.getSupportingTextColor(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getPlainTooltipMaxWidth-D9Ej5fM, reason: not valid java name */
    public final float m1849getPlainTooltipMaxWidthD9Ej5fM() {
        return plainTooltipMaxWidth;
    }

    public final Shape getRichTooltipContainerShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1138709783, i, -1, "androidx.compose.material3.TooltipDefaults.<get-richTooltipContainerShape> (Tooltip.kt:499)");
        }
        Shape value = ShapesKt.getValue(RichTooltipTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getRichTooltipMaxWidth-D9Ej5fM, reason: not valid java name */
    public final float m1850getRichTooltipMaxWidthD9Ej5fM() {
        return richTooltipMaxWidth;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    @kotlin.Deprecated
    /* renamed from: rememberPlainTooltipPositionProvider-kHDZbjc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.ui.window.PopupPositionProvider m1851rememberPlainTooltipPositionProviderkHDZbjc(float r2, androidx.compose.runtime.Composer r3, int r4, int r5) {
        /*
            r1 = this;
            r1 = r5 & 1
            if (r1 == 0) goto L8
            float r2 = androidx.compose.material3.TooltipKt.getSpacingBetweenTooltipAndAnchor()
        L8:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r5 = "androidx.compose.material3.TooltipDefaults.rememberPlainTooltipPositionProvider (Tooltip.kt:572)"
            r0 = 1047866909(0x3e752e1d, float:0.23943372)
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r1, r5)
        L17:
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            java.lang.Object r1 = r3.consume(r1)
            androidx.compose.ui.unit.Density r1 = (androidx.compose.ui.unit.Density) r1
            int r1 = r1.mo233roundToPx0680j_4(r2)
            boolean r2 = r3.changed(r1)
            java.lang.Object r4 = r3.rememberedValue()
            if (r2 != 0) goto L37
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto L44
        L37:
            androidx.compose.material3.TooltipDefaults$rememberPlainTooltipPositionProvider$1$1 r4 = new androidx.compose.material3.TooltipDefaults$rememberPlainTooltipPositionProvider$1$1
            r4.<init>()
            r4.$tooltipAnchorSpacing = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateRememberedValue(r4)
        L44:
            androidx.compose.material3.TooltipDefaults$rememberPlainTooltipPositionProvider$1$1 r4 = (androidx.compose.material3.TooltipDefaults$rememberPlainTooltipPositionProvider$1$1) r4
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L4f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TooltipDefaults.m1851rememberPlainTooltipPositionProviderkHDZbjc(float, androidx.compose.runtime.Composer, int, int):androidx.compose.ui.window.PopupPositionProvider");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    @kotlin.Deprecated
    /* renamed from: rememberRichTooltipPositionProvider-kHDZbjc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.ui.window.PopupPositionProvider m1852rememberRichTooltipPositionProviderkHDZbjc(float r2, androidx.compose.runtime.Composer r3, int r4, int r5) {
        /*
            r1 = this;
            r1 = r5 & 1
            if (r1 == 0) goto L8
            float r2 = androidx.compose.material3.TooltipKt.getSpacingBetweenTooltipAndAnchor()
        L8:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r5 = "androidx.compose.material3.TooltipDefaults.rememberRichTooltipPositionProvider (Tooltip.kt:611)"
            r0 = -1538806795(0xffffffffa447abf5, float:-4.32969E-17)
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r1, r5)
        L17:
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            java.lang.Object r1 = r3.consume(r1)
            androidx.compose.ui.unit.Density r1 = (androidx.compose.ui.unit.Density) r1
            int r1 = r1.mo233roundToPx0680j_4(r2)
            boolean r2 = r3.changed(r1)
            java.lang.Object r4 = r3.rememberedValue()
            if (r2 != 0) goto L37
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto L44
        L37:
            androidx.compose.material3.TooltipDefaults$rememberRichTooltipPositionProvider$1$1 r4 = new androidx.compose.material3.TooltipDefaults$rememberRichTooltipPositionProvider$1$1
            r4.<init>()
            r4.$tooltipAnchorSpacing = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateRememberedValue(r4)
        L44:
            androidx.compose.material3.TooltipDefaults$rememberRichTooltipPositionProvider$1$1 r4 = (androidx.compose.material3.TooltipDefaults$rememberRichTooltipPositionProvider$1$1) r4
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L4f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TooltipDefaults.m1852rememberRichTooltipPositionProviderkHDZbjc(float, androidx.compose.runtime.Composer, int, int):androidx.compose.ui.window.PopupPositionProvider");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* renamed from: rememberTooltipPositionProvider-Hu5FAss, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.ui.window.PopupPositionProvider m1853rememberTooltipPositionProviderHu5FAss(int r4, float r5, androidx.compose.runtime.Composer r6, int r7, int r8) {
        /*
            r3 = this;
            r3 = r8 & 2
            if (r3 == 0) goto L8
            float r5 = androidx.compose.material3.TooltipKt.getSpacingBetweenTooltipAndAnchor()
        L8:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L17
            r3 = -1
            java.lang.String r8 = "androidx.compose.material3.TooltipDefaults.rememberTooltipPositionProvider (Tooltip.kt:714)"
            r0 = -573803578(0xffffffffddcc73c6, float:-1.841542E18)
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r7, r3, r8)
        L17:
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            java.lang.Object r3 = r6.consume(r3)
            androidx.compose.ui.unit.Density r3 = (androidx.compose.ui.unit.Density) r3
            int r3 = r3.mo233roundToPx0680j_4(r5)
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalWindowInfo()
            java.lang.Object r5 = r6.consume(r5)
            androidx.compose.ui.platform.WindowInfo r5 = (androidx.compose.ui.platform.WindowInfo) r5
            androidx.compose.ui.platform.LazyWindowInfo r5 = (androidx.compose.ui.platform.LazyWindowInfo) r5
            long r0 = r5.mo4045getContainerSizeYbymL2g()
            boolean r5 = r6.changed(r3)
            r8 = r7 & 14
            r8 = r8 ^ 6
            r2 = 4
            if (r8 <= r2) goto L46
            boolean r8 = r6.changed(r4)
            if (r8 != 0) goto L4a
        L46:
            r7 = r7 & 6
            if (r7 != r2) goto L4c
        L4a:
            r7 = 1
            goto L4d
        L4c:
            r7 = 0
        L4d:
            r5 = r5 | r7
            boolean r7 = r6.changed(r0)
            r5 = r5 | r7
            java.lang.Object r7 = r6.rememberedValue()
            if (r5 != 0) goto L61
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r7 != r5) goto L72
        L61:
            androidx.compose.material3.TooltipPositionProviderImpl r7 = new androidx.compose.material3.TooltipPositionProviderImpl
            r7.<init>()
            r7.type = r4
            r7.tooltipAnchorSpacing = r3
            r7.windowContainerSize = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r7)
        L72:
            androidx.compose.material3.TooltipPositionProviderImpl r7 = (androidx.compose.material3.TooltipPositionProviderImpl) r7
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L7d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TooltipDefaults.m1853rememberTooltipPositionProviderHu5FAss(int, float, androidx.compose.runtime.Composer, int, int):androidx.compose.ui.window.PopupPositionProvider");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    @kotlin.Deprecated
    /* renamed from: rememberTooltipPositionProvider-kHDZbjc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.ui.window.PopupPositionProvider m1854rememberTooltipPositionProviderkHDZbjc(float r2, androidx.compose.runtime.Composer r3, int r4, int r5) {
        /*
            r1 = this;
            r1 = r5 & 1
            if (r1 == 0) goto L8
            float r2 = androidx.compose.material3.TooltipKt.getSpacingBetweenTooltipAndAnchor()
        L8:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r5 = "androidx.compose.material3.TooltipDefaults.rememberTooltipPositionProvider (Tooltip.kt:664)"
            r0 = -1613894159(0xffffffff9fcdedf1, float:-8.721452E-20)
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r1, r5)
        L17:
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            java.lang.Object r1 = r3.consume(r1)
            androidx.compose.ui.unit.Density r1 = (androidx.compose.ui.unit.Density) r1
            int r1 = r1.mo233roundToPx0680j_4(r2)
            boolean r2 = r3.changed(r1)
            java.lang.Object r4 = r3.rememberedValue()
            if (r2 != 0) goto L37
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto L44
        L37:
            androidx.compose.material3.TooltipDefaults$rememberTooltipPositionProvider$1$1 r4 = new androidx.compose.material3.TooltipDefaults$rememberTooltipPositionProvider$1$1
            r4.<init>()
            r4.$tooltipAnchorSpacing = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateRememberedValue(r4)
        L44:
            androidx.compose.material3.TooltipDefaults$rememberTooltipPositionProvider$1$1 r4 = (androidx.compose.material3.TooltipDefaults$rememberTooltipPositionProvider$1$1) r4
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L4f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TooltipDefaults.m1854rememberTooltipPositionProviderkHDZbjc(float, androidx.compose.runtime.Composer, int, int):androidx.compose.ui.window.PopupPositionProvider");
    }

    public final RichTooltipColors richTooltipColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1622312141, i, -1, "androidx.compose.material3.TooltipDefaults.richTooltipColors (Tooltip.kt:525)");
        }
        RichTooltipColors defaultRichTooltipColors$material3 = getDefaultRichTooltipColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultRichTooltipColors$material3;
    }

    /* renamed from: richTooltipColors-ro_MJ88, reason: not valid java name */
    public final RichTooltipColors m1855richTooltipColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            j = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 2) != 0) {
            j2 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 4) != 0) {
            j3 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 8) != 0) {
            j4 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1498555081, i, -1, "androidx.compose.material3.TooltipDefaults.richTooltipColors (Tooltip.kt:538)");
        }
        long j5 = j2;
        long j6 = j;
        RichTooltipColors richTooltipColorsM1549copyjRlVdoo = getDefaultRichTooltipColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1549copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return richTooltipColorsM1549copyjRlVdoo;
    }
}
