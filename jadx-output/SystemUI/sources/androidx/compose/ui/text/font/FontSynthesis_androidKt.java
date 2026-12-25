package androidx.compose.ui.text.font;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FontSynthesis_androidKt {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* renamed from: synthesizeTypeface-FxwP2eA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m4286synthesizeTypefaceFxwP2eA(int r4, java.lang.Object r5, androidx.compose.ui.text.font.Font r6, androidx.compose.ui.text.font.FontWeight r7, int r8) {
        /*
            boolean r0 = r5 instanceof android.graphics.Typeface
            if (r0 != 0) goto L5
            return r5
        L5:
            r0 = r4 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L31
            androidx.compose.ui.text.font.FontWeight r0 = r6.getWeight()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 != 0) goto L31
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r3 = androidx.compose.ui.text.font.AndroidFontUtils_androidKt.getAndroidBold(r0)
            int r3 = r7.compareTo(r3)
            if (r3 < 0) goto L31
            androidx.compose.ui.text.font.FontWeight r3 = r6.getWeight()
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.ui.text.font.AndroidFontUtils_androidKt.getAndroidBold(r0)
            int r0 = r3.compareTo(r0)
            if (r0 >= 0) goto L31
            r0 = r2
            goto L32
        L31:
            r0 = r1
        L32:
            r4 = r4 & 2
            if (r4 == 0) goto L3f
            int r4 = r6.mo4253getStyle_LCdwA()
            if (r8 != r4) goto L3d
            goto L3f
        L3d:
            r4 = r2
            goto L40
        L3f:
            r4 = r1
        L40:
            if (r4 != 0) goto L45
            if (r0 != 0) goto L45
            return r5
        L45:
            if (r0 == 0) goto L4c
            int r7 = r7.getWeight()
            goto L54
        L4c:
            androidx.compose.ui.text.font.FontWeight r7 = r6.getWeight()
            int r7 = r7.getWeight()
        L54:
            if (r4 == 0) goto L60
            androidx.compose.ui.text.font.FontStyle$Companion r4 = androidx.compose.ui.text.font.FontStyle.Companion
            int r4 = r4.m4278getItalic_LCdwA()
            if (r8 != r4) goto L6d
        L5e:
            r1 = r2
            goto L6d
        L60:
            int r4 = r6.mo4253getStyle_LCdwA()
            androidx.compose.ui.text.font.FontStyle$Companion r6 = androidx.compose.ui.text.font.FontStyle.Companion
            int r6 = r6.m4278getItalic_LCdwA()
            if (r4 != r6) goto L6d
            goto L5e
        L6d:
            androidx.compose.ui.text.font.TypefaceHelperMethodsApi28 r4 = androidx.compose.ui.text.font.TypefaceHelperMethodsApi28.INSTANCE
            android.graphics.Typeface r5 = (android.graphics.Typeface) r5
            android.graphics.Typeface r4 = r4.create(r5, r7, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.FontSynthesis_androidKt.m4286synthesizeTypefaceFxwP2eA(int, java.lang.Object, androidx.compose.ui.text.font.Font, androidx.compose.ui.text.font.FontWeight, int):java.lang.Object");
    }
}
