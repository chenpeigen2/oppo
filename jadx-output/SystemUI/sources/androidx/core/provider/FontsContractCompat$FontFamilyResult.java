package androidx.core.provider;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FontsContractCompat$FontFamilyResult {
    public List mFonts;
    public int mStatusCode;

    public FontsContractCompat$FontInfo[] getFonts() {
        return (FontsContractCompat$FontInfo[]) this.mFonts.get(0);
    }

    public List<FontsContractCompat$FontInfo[]> getFontsWithFallbacks() {
        return this.mFonts;
    }

    public int getStatusCode() {
        return this.mStatusCode;
    }
}
