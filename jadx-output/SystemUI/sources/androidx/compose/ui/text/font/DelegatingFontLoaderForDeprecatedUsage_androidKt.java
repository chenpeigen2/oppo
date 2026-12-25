package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DelegatingFontLoaderForDeprecatedUsage_androidKt {
    @Deprecated
    public static final FontFamily.Resolver createFontFamilyResolver(Font.ResourceLoader resourceLoader, Context context) {
        return new FontFamilyResolverImpl(new DelegatingFontLoaderForBridgeUsage(resourceLoader, context.getApplicationContext()), (AndroidFontResolveInterceptor) null, (TypefaceRequestCache) null, (FontListFontFamilyTypefaceAdapter) null, 30);
    }

    @Deprecated
    public static final FontFamily.Resolver createFontFamilyResolver(Font.ResourceLoader resourceLoader) {
        return new FontFamilyResolverImpl(new DelegatingFontLoaderForDeprecatedUsage(resourceLoader), (AndroidFontResolveInterceptor) null, (TypefaceRequestCache) null, (FontListFontFamilyTypefaceAdapter) null, 30);
    }
}
