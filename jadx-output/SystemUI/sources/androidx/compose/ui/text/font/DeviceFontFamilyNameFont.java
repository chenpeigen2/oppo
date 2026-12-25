package androidx.compose.ui.text.font;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceFontFamilyNameFont extends AndroidFont {
    private final String familyName;
    public final int style;
    private final FontWeight weight;

    public DeviceFontFamilyNameFont(String str, FontWeight fontWeight, int i, FontVariation$Settings fontVariation$Settings) {
        super(FontLoadingStrategy.Companion.m4270getOptionalLocalPKNRLFQ(), NamedFontLoader.INSTANCE, fontVariation$Settings);
        this.familyName = str;
        this.weight = fontWeight;
        this.style = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceFontFamilyNameFont)) {
            return false;
        }
        DeviceFontFamilyNameFont deviceFontFamilyNameFont = (DeviceFontFamilyNameFont) obj;
        return Intrinsics.areEqual(this.familyName, deviceFontFamilyNameFont.familyName) && Intrinsics.areEqual(getWeight(), deviceFontFamilyNameFont.getWeight()) && mo4253getStyle_LCdwA() == deviceFontFamilyNameFont.mo4253getStyle_LCdwA() && Intrinsics.areEqual(getVariationSettings(), deviceFontFamilyNameFont.getVariationSettings());
    }

    @Override // androidx.compose.ui.text.font.AndroidFont, androidx.compose.ui.text.font.Font
    /* renamed from: getStyle-_-LCdwA */
    public int mo4253getStyle_LCdwA() {
        return this.style;
    }

    @Override // androidx.compose.ui.text.font.AndroidFont, androidx.compose.ui.text.font.Font
    public FontWeight getWeight() {
        return this.weight;
    }

    public final int hashCode() {
        return getVariationSettings().hashCode() + ((Integer.hashCode(mo4253getStyle_LCdwA()) + (((this.familyName.hashCode() * 31) + getWeight().weight) * 31)) * 31);
    }

    public final android.graphics.Typeface loadCached(Context context) {
        return ((PlatformTypefacesApi28) PlatformTypefaces_androidKt.PlatformTypefaces()).mo4289optionalOnDeviceFontFamilyByName78DK7lM(this.familyName, getWeight(), mo4253getStyle_LCdwA(), getVariationSettings(), context);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Font(familyName=\"");
        sb.append((Object) ("DeviceFontFamilyName(name=" + this.familyName + ')'));
        sb.append("\", weight=");
        sb.append(getWeight());
        sb.append(", style=");
        sb.append((Object) FontStyle.m4275toStringimpl(mo4253getStyle_LCdwA()));
        sb.append(')');
        return sb.toString();
    }
}
