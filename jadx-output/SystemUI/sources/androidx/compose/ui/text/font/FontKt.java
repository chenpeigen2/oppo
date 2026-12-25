package androidx.compose.ui.text.font;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FontKt {
    /* renamed from: Font-F3nL8kk, reason: not valid java name */
    public static final Font m4265FontF3nL8kk(int i, FontWeight fontWeight, int i2, int i3, FontVariation$Settings fontVariation$Settings) {
        return new ResourceFont(i, fontWeight, i2, i3, fontVariation$Settings);
    }

    /* renamed from: Font-YpTlLL0, reason: not valid java name */
    public static final Font m4266FontYpTlLL0(int i, FontWeight fontWeight, int i2, int i3) {
        return new ResourceFont(i, fontWeight, i2, i3, new FontVariation$Settings(new FontVariation$Setting[0]));
    }

    public static final FontFamily toFontFamily(Font font) {
        return FontFamilyKt.FontFamily(font);
    }
}
