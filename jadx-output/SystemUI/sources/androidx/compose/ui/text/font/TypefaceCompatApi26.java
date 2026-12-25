package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Paint;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TypefaceCompatApi26 {
    public static final TypefaceCompatApi26 INSTANCE = new TypefaceCompatApi26();
    private static ThreadLocal<Paint> threadLocalPaint = new ThreadLocal<>();

    public final android.graphics.Typeface setFontVariationSettings(android.graphics.Typeface typeface, FontVariation$Settings fontVariation$Settings, Context context) {
        if (typeface == null) {
            return null;
        }
        if (fontVariation$Settings.getSettings().isEmpty()) {
            return typeface;
        }
        Paint paint = threadLocalPaint.get();
        if (paint == null) {
            paint = new Paint();
            threadLocalPaint.set(paint);
        }
        paint.setFontVariationSettings(null);
        paint.setTypeface(typeface);
        paint.setFontVariationSettings(PlatformFontVariationSettings_androidKt.toAndroidString(fontVariation$Settings, context));
        return paint.getTypeface();
    }
}
