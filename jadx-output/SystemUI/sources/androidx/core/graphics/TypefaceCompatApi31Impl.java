package androidx.core.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.util.Log;
import androidx.core.provider.FontsContractCompat$FontInfo;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TypefaceCompatApi31Impl {
    public static Font findBaseFont(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int matchScore = getMatchScore(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int matchScore2 = getMatchScore(fontStyle, font2.getStyle());
            if (matchScore2 < matchScore) {
                font = font2;
                matchScore = matchScore2;
            }
        }
        return font;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.fonts.FontFamily getFontFamily(androidx.core.provider.FontsContractCompat$FontInfo[] r9, android.content.ContentResolver r10) throws java.io.IOException {
        /*
            int r0 = r9.length
            r1 = 0
            r2 = 0
            r4 = r1
            r3 = r2
        L5:
            if (r3 >= r0) goto Ld4
            r5 = r9[r3]
            android.net.Uri r6 = r5.mUri
            java.lang.String r6 = r6.getScheme()
            java.lang.String r7 = "systemfont"
            boolean r6 = java.util.Objects.equals(r6, r7)
            if (r6 == 0) goto L64
            java.lang.String r6 = r5.getSystemFont()
            if (r6 != 0) goto L1e
            goto L3b
        L1e:
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r6, r2)
            android.graphics.Typeface r7 = android.graphics.Typeface.DEFAULT
            android.graphics.Typeface r7 = android.graphics.Typeface.create(r7, r2)
            if (r6 == 0) goto L31
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L31
            goto L32
        L31:
            r6 = r1
        L32:
            if (r6 != 0) goto L35
            goto L3b
        L35:
            android.graphics.fonts.Font r6 = androidx.core.graphics.TypefaceCompat.guessPrimaryFont(r6)
            if (r6 != 0) goto L3e
        L3b:
            r6 = r1
            goto Lc2
        L3e:
            java.lang.String r7 = r5.getVariationSettings()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L4a
            goto Lc2
        L4a:
            android.graphics.fonts.Font$Builder r7 = new android.graphics.fonts.Font$Builder     // Catch: java.io.IOException -> L5c
            r7.<init>(r6)     // Catch: java.io.IOException -> L5c
            java.lang.String r5 = r5.getVariationSettings()     // Catch: java.io.IOException -> L5c
            android.graphics.fonts.Font$Builder r5 = r7.setFontVariationSettings(r5)     // Catch: java.io.IOException -> L5c
            android.graphics.fonts.Font r6 = r5.build()     // Catch: java.io.IOException -> L5c
            goto Lc2
        L5c:
            java.lang.String r5 = "TypefaceCompatApi31Impl"
            java.lang.String r6 = "Failed to clone Font instance. Fall back to provider font."
            android.util.Log.e(r5, r6)
            goto L3b
        L64:
            android.net.Uri r6 = r5.getUri()     // Catch: java.io.IOException -> L76
            java.lang.String r7 = "r"
            android.os.ParcelFileDescriptor r6 = r10.openFileDescriptor(r6, r7, r1)     // Catch: java.io.IOException -> L76
            if (r6 != 0) goto L78
            if (r6 == 0) goto L3b
            r6.close()     // Catch: java.io.IOException -> L76
            goto L3b
        L76:
            r5 = move-exception
            goto Lb9
        L78:
            android.graphics.fonts.Font$Builder r7 = new android.graphics.fonts.Font$Builder     // Catch: java.lang.Throwable -> La5
            r7.<init>(r6)     // Catch: java.lang.Throwable -> La5
            int r8 = r5.getWeight()     // Catch: java.lang.Throwable -> La5
            android.graphics.fonts.Font$Builder r7 = r7.setWeight(r8)     // Catch: java.lang.Throwable -> La5
            boolean r8 = r5.mItalic     // Catch: java.lang.Throwable -> La5
            android.graphics.fonts.Font$Builder r7 = r7.setSlant(r8)     // Catch: java.lang.Throwable -> La5
            int r8 = r5.getTtcIndex()     // Catch: java.lang.Throwable -> La5
            android.graphics.fonts.Font$Builder r7 = r7.setTtcIndex(r8)     // Catch: java.lang.Throwable -> La5
            java.lang.String r8 = r5.getVariationSettings()     // Catch: java.lang.Throwable -> La5
            boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Throwable -> La5
            if (r8 != 0) goto La7
            java.lang.String r5 = r5.getVariationSettings()     // Catch: java.lang.Throwable -> La5
            r7.setFontVariationSettings(r5)     // Catch: java.lang.Throwable -> La5
            goto La7
        La5:
            r5 = move-exception
            goto Lb0
        La7:
            android.graphics.fonts.Font r5 = r7.build()     // Catch: java.lang.Throwable -> La5
            r6.close()     // Catch: java.io.IOException -> L76
            r6 = r5
            goto Lc2
        Lb0:
            r6.close()     // Catch: java.lang.Throwable -> Lb4
            goto Lb8
        Lb4:
            r6 = move-exception
            r5.addSuppressed(r6)     // Catch: java.io.IOException -> L76
        Lb8:
            throw r5     // Catch: java.io.IOException -> L76
        Lb9:
            java.lang.String r6 = "TypefaceCompatApi29Impl"
            java.lang.String r7 = "Font load failed"
            android.util.Log.w(r6, r7, r5)
            goto L3b
        Lc2:
            if (r6 != 0) goto Lc5
            goto Ld0
        Lc5:
            if (r4 != 0) goto Lcd
            android.graphics.fonts.FontFamily$Builder r4 = new android.graphics.fonts.FontFamily$Builder
            r4.<init>(r6)
            goto Ld0
        Lcd:
            r4.addFont(r6)
        Ld0:
            int r3 = r3 + 1
            goto L5
        Ld4:
            if (r4 != 0) goto Ld7
            return r1
        Ld7:
            android.graphics.fonts.FontFamily r9 = r4.build()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.TypefaceCompatApi31Impl.getFontFamily(androidx.core.provider.FontsContractCompat$FontInfo[], android.content.ContentResolver):android.graphics.fonts.FontFamily");
    }

    public static int getMatchScore(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    public final Typeface createFromFontInfoWithFallback(Context context, int i, List list) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamily = getFontFamily((FontsContractCompat$FontInfo[]) list.get(0), contentResolver);
            if (fontFamily == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamily);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily fontFamily2 = getFontFamily((FontsContractCompat$FontInfo[]) list.get(i2), contentResolver);
                if (fontFamily2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamily2);
                }
            }
            return customFallbackBuilder.setStyle(findBaseFont(fontFamily, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }
}
