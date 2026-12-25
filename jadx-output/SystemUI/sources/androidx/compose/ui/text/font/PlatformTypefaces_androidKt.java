package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class PlatformTypefaces_androidKt {
    public static final PlatformTypefaces PlatformTypefaces() {
        return new PlatformTypefacesApi28();
    }

    public static final String getWeightSuffixForFallbackFamilyName(String str, FontWeight fontWeight) {
        int weight = fontWeight.getWeight() / 100;
        return (weight < 0 || weight >= 2) ? (2 > weight || weight >= 4) ? weight == 4 ? str : weight == 5 ? Bundler$$ExternalSyntheticOutline0.m(str, "-medium") : ((6 > weight || weight >= 8) && 8 <= weight && weight < 11) ? Bundler$$ExternalSyntheticOutline0.m(str, "-black") : str : Bundler$$ExternalSyntheticOutline0.m(str, "-light") : Bundler$$ExternalSyntheticOutline0.m(str, "-thin");
    }

    public static final android.graphics.Typeface setFontVariationSettings(android.graphics.Typeface typeface, FontVariation$Settings fontVariation$Settings, Context context) {
        return TypefaceCompatApi26.INSTANCE.setFontVariationSettings(typeface, fontVariation$Settings, context);
    }
}
