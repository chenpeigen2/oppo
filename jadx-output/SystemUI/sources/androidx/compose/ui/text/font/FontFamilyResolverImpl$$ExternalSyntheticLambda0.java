package androidx.compose.ui.text.font;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FontFamilyResolverImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FontFamilyResolverImpl f$0;

    public /* synthetic */ FontFamilyResolverImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        FontFamilyResolverImpl fontFamilyResolverImpl = this.f$0;
        TypefaceRequest typefaceRequest = (TypefaceRequest) obj;
        switch (i) {
            case 0:
                return fontFamilyResolverImpl.resolve(typefaceRequest.m4295copye1PVR60(null, typefaceRequest.fontWeight, typefaceRequest.fontStyle, typefaceRequest.fontSynthesis, typefaceRequest.resourceLoaderCacheKey)).getValue();
            default:
                return FontFamilyResolverImpl.$r8$lambda$Qeb1b_Sm9krOS8DzOqWH4OENd3I(fontFamilyResolverImpl, typefaceRequest);
        }
    }
}
