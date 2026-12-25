package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.FontStyle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PlatformTypefacesApi28 implements PlatformTypefaces {
    /* renamed from: createAndroidTypefaceApi28-RetOiIg, reason: not valid java name */
    public static android.graphics.Typeface m4290createAndroidTypefaceApi28RetOiIg(String str, FontWeight fontWeight, int i) {
        FontStyle.Companion companion = FontStyle.Companion;
        if (i == companion.m4279getNormal_LCdwA() && Intrinsics.areEqual(fontWeight, FontWeight.Companion.getNormal()) && (str == null || str.length() == 0)) {
            return android.graphics.Typeface.DEFAULT;
        }
        return android.graphics.Typeface.create(str == null ? android.graphics.Typeface.DEFAULT : android.graphics.Typeface.create(str, 0), fontWeight.getWeight(), i == companion.m4278getItalic_LCdwA());
    }

    @Override // androidx.compose.ui.text.font.PlatformTypefaces
    /* renamed from: createDefault-FO1MlWM */
    public android.graphics.Typeface mo4287createDefaultFO1MlWM(FontWeight fontWeight, int i) {
        return m4290createAndroidTypefaceApi28RetOiIg(null, fontWeight, i);
    }

    @Override // androidx.compose.ui.text.font.PlatformTypefaces
    /* renamed from: createNamed-RetOiIg */
    public android.graphics.Typeface mo4288createNamedRetOiIg(GenericFontFamily genericFontFamily, FontWeight fontWeight, int i) {
        return m4290createAndroidTypefaceApi28RetOiIg(genericFontFamily.getName(), fontWeight, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    @Override // androidx.compose.ui.text.font.PlatformTypefaces
    /* renamed from: optionalOnDeviceFontFamilyByName-78DK7lM */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Typeface mo4289optionalOnDeviceFontFamilyByName78DK7lM(java.lang.String r5, androidx.compose.ui.text.font.FontWeight r6, int r7, androidx.compose.ui.text.font.FontVariation$Settings r8, android.content.Context r9) {
        /*
            r4 = this;
            androidx.compose.ui.text.font.FontFamily$Companion r0 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r1 = r0.getSansSerif()
            java.lang.String r1 = r1.getName()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r1 == 0) goto L1a
            androidx.compose.ui.text.font.GenericFontFamily r5 = r0.getSansSerif()
            android.graphics.Typeface r4 = r4.mo4288createNamedRetOiIg(r5, r6, r7)
            goto L93
        L1a:
            androidx.compose.ui.text.font.GenericFontFamily r1 = r0.getSerif()
            java.lang.String r1 = r1.getName()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r1 == 0) goto L31
            androidx.compose.ui.text.font.GenericFontFamily r5 = r0.getSerif()
            android.graphics.Typeface r4 = r4.mo4288createNamedRetOiIg(r5, r6, r7)
            goto L93
        L31:
            androidx.compose.ui.text.font.GenericFontFamily r1 = r0.getMonospace()
            java.lang.String r1 = r1.getName()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r1 == 0) goto L48
            androidx.compose.ui.text.font.GenericFontFamily r5 = r0.getMonospace()
            android.graphics.Typeface r4 = r4.mo4288createNamedRetOiIg(r5, r6, r7)
            goto L93
        L48:
            androidx.compose.ui.text.font.GenericFontFamily r1 = r0.getCursive()
            java.lang.String r1 = r1.getName()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r1 == 0) goto L5f
            androidx.compose.ui.text.font.GenericFontFamily r5 = r0.getCursive()
            android.graphics.Typeface r4 = r4.mo4288createNamedRetOiIg(r5, r6, r7)
            goto L93
        L5f:
            int r4 = r5.length()
            r0 = 0
            if (r4 != 0) goto L68
        L66:
            r4 = r0
            goto L93
        L68:
            android.graphics.Typeface r4 = m4290createAndroidTypefaceApi28RetOiIg(r5, r6, r7)
            androidx.compose.ui.text.font.FontStyle$Companion r5 = androidx.compose.ui.text.font.FontStyle.Companion
            int r5 = r5.m4278getItalic_LCdwA()
            if (r7 != r5) goto L76
            r5 = 1
            goto L77
        L76:
            r5 = 0
        L77:
            androidx.compose.ui.text.font.TypefaceHelperMethodsApi28 r1 = androidx.compose.ui.text.font.TypefaceHelperMethodsApi28.INSTANCE
            android.graphics.Typeface r2 = android.graphics.Typeface.DEFAULT
            int r3 = r6.getWeight()
            android.graphics.Typeface r5 = r1.create(r2, r3, r5)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r5 != 0) goto L66
            android.graphics.Typeface r5 = m4290createAndroidTypefaceApi28RetOiIg(r0, r6, r7)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r5 != 0) goto L66
        L93:
            android.graphics.Typeface r4 = androidx.compose.ui.text.font.PlatformTypefaces_androidKt.setFontVariationSettings(r4, r8, r9)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.PlatformTypefacesApi28.mo4289optionalOnDeviceFontFamilyByName78DK7lM(java.lang.String, androidx.compose.ui.text.font.FontWeight, int, androidx.compose.ui.text.font.FontVariation$Settings, android.content.Context):android.graphics.Typeface");
    }
}
