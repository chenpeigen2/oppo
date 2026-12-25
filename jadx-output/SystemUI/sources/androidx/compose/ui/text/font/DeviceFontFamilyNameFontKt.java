package androidx.compose.ui.text.font;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DeviceFontFamilyNameFontKt {
    /* renamed from: Font-vxs03AY, reason: not valid java name */
    public static final Font m4259Fontvxs03AY(String str, FontWeight fontWeight, int i, FontVariation$Settings fontVariation$Settings) {
        return new DeviceFontFamilyNameFont(str, fontWeight, i, fontVariation$Settings);
    }

    /* renamed from: Font-vxs03AY$default, reason: not valid java name */
    public static /* synthetic */ Font m4260Fontvxs03AY$default(String str, FontWeight fontWeight, int i) {
        if ((i & 2) != 0) {
            fontWeight = FontWeight.Companion.getNormal();
        }
        return m4259Fontvxs03AY(str, fontWeight, FontStyle.Companion.m4279getNormal_LCdwA(), new FontVariation$Settings(new FontVariation$Setting[0]));
    }
}
