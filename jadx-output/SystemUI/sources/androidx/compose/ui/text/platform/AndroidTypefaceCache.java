package androidx.compose.ui.text.platform;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.TypedValue;
import androidx.collection.SieveCache;
import androidx.collection.SieveCache$$ExternalSyntheticLambda0;
import androidx.collection.SieveCache$$ExternalSyntheticLambda1;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.ResourceFont;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidTypefaceCache {
    public static final AndroidTypefaceCache INSTANCE = new AndroidTypefaceCache();
    private static final SieveCache cache = new SieveCache(16, 16, new SieveCache$$ExternalSyntheticLambda0(), SieveCache.AnonymousClass2.INSTANCE, new SieveCache$$ExternalSyntheticLambda1());

    public final Typeface getOrCreate(Context context, Font font) throws Resources.NotFoundException {
        if (!(font instanceof ResourceFont)) {
            Gson$$ExternalSyntheticBUOutline0.m(font, "Unknown font type: ");
            return null;
        }
        TypedValue typedValue = new TypedValue();
        ResourceFont resourceFont = (ResourceFont) font;
        context.getResources().getValue(resourceFont.getResId(), typedValue, true);
        CharSequence charSequence = typedValue.string;
        String string = charSequence != null ? charSequence.toString() : null;
        string.getClass();
        String strConcat = "res:".concat(string);
        SieveCache sieveCache = cache;
        Typeface typeface = (Typeface) sieveCache.get(strConcat);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceCreate = AndroidResourceFontLoaderHelper.INSTANCE.create(context, resourceFont.getResId());
        if (typefaceCreate != null) {
            sieveCache.put(strConcat, typefaceCreate);
            return typefaceCreate;
        }
        Gson$$ExternalSyntheticBUOutline0.m(font, "Unable to load font ");
        return null;
    }
}
