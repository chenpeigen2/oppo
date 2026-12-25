package androidx.compose.ui.text.font;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class AndroidFont implements Font {
    public final int loadingStrategy;
    private final TypefaceLoader typefaceLoader;
    private final FontVariation$Settings variationSettings;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TypefaceLoader {
        Object awaitLoad(Context context, AndroidFont androidFont, Continuation continuation);

        android.graphics.Typeface loadBlocking(Context context, AndroidFont androidFont);
    }

    public AndroidFont(int i, NamedFontLoader namedFontLoader, FontVariation$Settings fontVariation$Settings) {
        this.loadingStrategy = i;
        this.typefaceLoader = namedFontLoader;
        this.variationSettings = fontVariation$Settings;
    }

    @Override // androidx.compose.ui.text.font.Font
    /* renamed from: getLoadingStrategy-PKNRLFQ, reason: not valid java name */
    public final int mo4252getLoadingStrategyPKNRLFQ() {
        return this.loadingStrategy;
    }

    @Override // androidx.compose.ui.text.font.Font
    /* renamed from: getStyle-_-LCdwA, reason: not valid java name */
    public abstract /* synthetic */ int mo4253getStyle_LCdwA();

    public final TypefaceLoader getTypefaceLoader() {
        return this.typefaceLoader;
    }

    public final FontVariation$Settings getVariationSettings() {
        return this.variationSettings;
    }

    @Override // androidx.compose.ui.text.font.Font
    public abstract /* synthetic */ FontWeight getWeight();
}
