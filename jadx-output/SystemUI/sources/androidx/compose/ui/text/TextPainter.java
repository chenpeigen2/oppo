package androidx.compose.ui.text;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextPainter {
    public static final TextPainter INSTANCE = new TextPainter();

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11, types: [long] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void paint(androidx.compose.ui.graphics.Canvas r12, androidx.compose.ui.text.TextLayoutResult r13) {
        /*
            r11 = this;
            boolean r11 = r13.getHasVisualOverflow()
            if (r11 == 0) goto L19
            androidx.compose.ui.text.TextLayoutInput r11 = r13.getLayoutInput()
            int r11 = r11.m4202getOverflowgIe3tQ8()
            androidx.compose.ui.text.style.TextOverflow$Companion r0 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r0 = r0.m4488getVisiblegIe3tQ8()
            if (r11 != r0) goto L17
            goto L19
        L17:
            r11 = 1
            goto L1a
        L19:
            r11 = 0
        L1a:
            if (r11 == 0) goto L4e
            long r0 = r13.m4205getSizeYbymL2g()
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            float r0 = (float) r0
            long r3 = r13.m4205getSizeYbymL2g()
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r1 = (int) r3
            float r1 = (float) r1
            androidx.compose.ui.geometry.Offset$Companion r3 = androidx.compose.ui.geometry.Offset.Companion
            long r3 = r3.m2843getZeroF1C5BW0()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r7 = (long) r0
            int r0 = java.lang.Float.floatToRawIntBits(r1)
            long r0 = (long) r0
            long r7 = r7 << r2
            long r0 = r0 & r5
            long r0 = r0 | r7
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.RectKt.m2861Recttz77jQw(r3, r0)
            r12.save()
            androidx.compose.ui.graphics.Canvas.m2990clipRectmtrdDE$default(r12, r0)
        L4e:
            androidx.compose.ui.text.TextLayoutInput r0 = r13.getLayoutInput()
            androidx.compose.ui.text.TextStyle r0 = r0.getStyle()
            androidx.compose.ui.text.SpanStyle r0 = r0.getSpanStyle$ui_text()
            androidx.compose.ui.text.style.TextDecoration r1 = r0.getTextDecoration()
            if (r1 != 0) goto L66
            androidx.compose.ui.text.style.TextDecoration$Companion r1 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r1 = r1.getNone()
        L66:
            r7 = r1
            androidx.compose.ui.graphics.Shadow r1 = r0.getShadow()
            if (r1 != 0) goto L73
            androidx.compose.ui.graphics.Shadow$Companion r1 = androidx.compose.ui.graphics.Shadow.Companion
            androidx.compose.ui.graphics.Shadow r1 = r1.getNone()
        L73:
            r6 = r1
            androidx.compose.ui.graphics.drawscope.DrawStyle r1 = r0.getDrawStyle()
            if (r1 != 0) goto L7c
            androidx.compose.ui.graphics.drawscope.Fill r1 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
        L7c:
            r8 = r1
            androidx.compose.ui.graphics.Brush r4 = r0.getBrush()     // Catch: java.lang.Throwable -> La8
            if (r4 == 0) goto Lab
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r0.getTextForegroundStyle$ui_text()     // Catch: java.lang.Throwable -> La8
            androidx.compose.ui.text.style.TextForegroundStyle$Unspecified r2 = androidx.compose.ui.text.style.TextForegroundStyle.Unspecified.INSTANCE     // Catch: java.lang.Throwable -> La8
            if (r1 == r2) goto L99
            androidx.compose.ui.text.style.TextForegroundStyle r0 = r0.getTextForegroundStyle$ui_text()     // Catch: java.lang.Throwable -> L95
            float r0 = r0.getAlpha()     // Catch: java.lang.Throwable -> L95
        L93:
            r5 = r0
            goto L9c
        L95:
            r0 = move-exception
            r13 = r0
            r3 = r12
            goto Ld5
        L99:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L93
        L9c:
            androidx.compose.ui.text.MultiParagraph r2 = r13.getMultiParagraph()     // Catch: java.lang.Throwable -> La8
            r3 = r12
            androidx.compose.ui.text.MultiParagraph.m4136painthn5TExg$default(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> La5
            goto Lcf
        La5:
            r0 = move-exception
        La6:
            r13 = r0
            goto Ld5
        La8:
            r0 = move-exception
            r3 = r12
            goto La6
        Lab:
            r3 = r12
            androidx.compose.ui.text.style.TextForegroundStyle r12 = r0.getTextForegroundStyle$ui_text()     // Catch: java.lang.Throwable -> La5
            androidx.compose.ui.text.style.TextForegroundStyle$Unspecified r1 = androidx.compose.ui.text.style.TextForegroundStyle.Unspecified.INSTANCE     // Catch: java.lang.Throwable -> La5
            if (r12 == r1) goto Lbe
            androidx.compose.ui.text.style.TextForegroundStyle r12 = r0.getTextForegroundStyle$ui_text()     // Catch: java.lang.Throwable -> La5
            long r0 = r12.mo4398getColor0d7_KjU()     // Catch: java.lang.Throwable -> La5
        Lbc:
            r4 = r0
            goto Lc5
        Lbe:
            androidx.compose.ui.graphics.Color$Companion r12 = androidx.compose.ui.graphics.Color.Companion     // Catch: java.lang.Throwable -> La5
            long r0 = r12.m3018getBlack0d7_KjU()     // Catch: java.lang.Throwable -> La5
            goto Lbc
        Lc5:
            androidx.compose.ui.text.MultiParagraph r2 = r13.getMultiParagraph()     // Catch: java.lang.Throwable -> La5
            r9 = 0
            r10 = 32
            androidx.compose.ui.text.MultiParagraph.m4135paintLG529CI$default(r2, r3, r4, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> La5
        Lcf:
            if (r11 == 0) goto Ld4
            r3.restore()
        Ld4:
            return
        Ld5:
            if (r11 == 0) goto Lda
            r3.restore()
        Lda:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.TextPainter.paint(androidx.compose.ui.graphics.Canvas, androidx.compose.ui.text.TextLayoutResult):void");
    }
}
