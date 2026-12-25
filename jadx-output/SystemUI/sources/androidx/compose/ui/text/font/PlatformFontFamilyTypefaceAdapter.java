package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.TypefaceResult;
import androidx.compose.ui.text.platform.AndroidTypeface;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PlatformFontFamilyTypefaceAdapter implements FontFamilyTypefaceAdapter {
    private final PlatformTypefaces platformTypefaceResolver = PlatformTypefaces_androidKt.PlatformTypefaces();

    @Override // androidx.compose.ui.text.font.FontFamilyTypefaceAdapter
    public TypefaceResult resolve(TypefaceRequest typefaceRequest, PlatformFontLoader platformFontLoader, Function1 function1, Function1 function12) {
        android.graphics.Typeface typefaceMo4287createDefaultFO1MlWM;
        FontFamily fontFamily = typefaceRequest.getFontFamily();
        if (fontFamily == null || (fontFamily instanceof DefaultFontFamily)) {
            typefaceMo4287createDefaultFO1MlWM = ((PlatformTypefacesApi28) this.platformTypefaceResolver).mo4287createDefaultFO1MlWM(typefaceRequest.getFontWeight(), typefaceRequest.m4296getFontStyle_LCdwA());
        } else if (fontFamily instanceof GenericFontFamily) {
            typefaceMo4287createDefaultFO1MlWM = ((PlatformTypefacesApi28) this.platformTypefaceResolver).mo4288createNamedRetOiIg((GenericFontFamily) typefaceRequest.getFontFamily(), typefaceRequest.getFontWeight(), typefaceRequest.m4296getFontStyle_LCdwA());
        } else {
            if (!(fontFamily instanceof LoadedFontFamily)) {
                return null;
            }
            typefaceMo4287createDefaultFO1MlWM = ((AndroidTypeface) ((LoadedFontFamily) typefaceRequest.getFontFamily()).getTypeface()).mo4364getNativeTypefacePYhJU0U(typefaceRequest.getFontWeight(), typefaceRequest.m4296getFontStyle_LCdwA(), typefaceRequest.m4297getFontSynthesisGVVA2EU());
        }
        return new TypefaceResult.Immutable(typefaceMo4287createDefaultFO1MlWM, true);
    }
}
