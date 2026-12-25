package androidx.compose.ui.text.platform;

import android.content.Context;
import android.graphics.Typeface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidResourceFontLoaderHelper {
    public static final AndroidResourceFontLoaderHelper INSTANCE = new AndroidResourceFontLoaderHelper();

    public final Typeface create(Context context, int i) {
        return context.getResources().getFont(i);
    }
}
