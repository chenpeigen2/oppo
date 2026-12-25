package androidx.compose.ui.text.font;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ResourceFont implements Font {
    public final int loadingStrategy;
    public final int resId;
    public final int style;
    private final FontVariation$Settings variationSettings;
    private final FontWeight weight;

    public ResourceFont(int i, FontWeight fontWeight, int i2, int i3, FontVariation$Settings fontVariation$Settings) {
        this.resId = i;
        this.weight = fontWeight;
        this.style = i2;
        this.variationSettings = fontVariation$Settings;
        this.loadingStrategy = i3;
    }

    /* renamed from: getLoadingStrategy-PKNRLFQ$annotations, reason: not valid java name */
    public static /* synthetic */ void m4291getLoadingStrategyPKNRLFQ$annotations() {
    }

    /* renamed from: copy-F3nL8kk, reason: not valid java name */
    public final ResourceFont m4292copyF3nL8kk(int i, FontWeight fontWeight, int i2, int i3, FontVariation$Settings fontVariation$Settings) {
        return new ResourceFont(i, fontWeight, i2, i3, fontVariation$Settings);
    }

    /* renamed from: copy-RetOiIg, reason: not valid java name */
    public final ResourceFont m4293copyRetOiIg(int i, FontWeight fontWeight, int i2) {
        return m4292copyF3nL8kk(i, fontWeight, i2, mo4252getLoadingStrategyPKNRLFQ(), this.variationSettings);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceFont)) {
            return false;
        }
        ResourceFont resourceFont = (ResourceFont) obj;
        return this.resId == resourceFont.resId && Intrinsics.areEqual(getWeight(), resourceFont.getWeight()) && mo4253getStyle_LCdwA() == resourceFont.mo4253getStyle_LCdwA() && Intrinsics.areEqual(this.variationSettings, resourceFont.variationSettings) && mo4252getLoadingStrategyPKNRLFQ() == resourceFont.mo4252getLoadingStrategyPKNRLFQ();
    }

    @Override // androidx.compose.ui.text.font.Font
    /* renamed from: getLoadingStrategy-PKNRLFQ */
    public int mo4252getLoadingStrategyPKNRLFQ() {
        return this.loadingStrategy;
    }

    public final int getResId() {
        return this.resId;
    }

    @Override // androidx.compose.ui.text.font.Font
    /* renamed from: getStyle-_-LCdwA */
    public int mo4253getStyle_LCdwA() {
        return this.style;
    }

    public final FontVariation$Settings getVariationSettings() {
        return this.variationSettings;
    }

    @Override // androidx.compose.ui.text.font.Font
    public FontWeight getWeight() {
        return this.weight;
    }

    public final int hashCode() {
        return this.variationSettings.hashCode() + ((Integer.hashCode(mo4252getLoadingStrategyPKNRLFQ()) + ((Integer.hashCode(mo4253getStyle_LCdwA()) + (((this.resId * 31) + getWeight().weight) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "ResourceFont(resId=" + this.resId + ", weight=" + getWeight() + ", style=" + ((Object) FontStyle.m4275toStringimpl(mo4253getStyle_LCdwA())) + ", loadingStrategy=" + ((Object) FontLoadingStrategy.m4267toStringimpl(mo4252getLoadingStrategyPKNRLFQ())) + ')';
    }
}
