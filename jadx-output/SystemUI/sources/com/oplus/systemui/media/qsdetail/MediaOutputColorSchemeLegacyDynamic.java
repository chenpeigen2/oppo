package com.oplus.systemui.media.qsdetail;

import com.android.systemui.monet.ColorScheme;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MediaOutputColorSchemeLegacyDynamic extends OplusExpMediaOutputColorSchemeLegacy {
    public final int mColorButtonBackground;
    public final int mColorConnectedItemBackground;
    public final int mColorDialogBackground;
    public final int mColorItemBackground;
    public final int mColorItemContent;
    public final int mColorPositiveButtonText;
    public final int mColorSeekbarProgress;

    public MediaOutputColorSchemeLegacyDynamic(ColorScheme colorScheme, boolean z, boolean z2) {
        if (!z) {
            this.mColorItemContent = colorScheme.getAccent1().getS800();
            this.mColorSeekbarProgress = colorScheme.getAccent1().getS300();
            this.mColorButtonBackground = colorScheme.getAccent1().getS600();
            this.mColorItemBackground = colorScheme.getAccent2().getS50();
            this.mColorConnectedItemBackground = colorScheme.getAccent1().getS100();
            this.mColorPositiveButtonText = colorScheme.getNeutral1().getS50();
            this.mColorDialogBackground = colorScheme.getBackgroundColor();
            return;
        }
        this.mColorItemContent = colorScheme.getAccent1().getS100();
        this.mColorSeekbarProgress = colorScheme.getAccent2().getS600();
        this.mColorButtonBackground = colorScheme.getAccent1().getS300();
        this.mColorItemBackground = colorScheme.getNeutral2().getS800();
        this.mColorConnectedItemBackground = colorScheme.getAccent2().getS800();
        this.mColorPositiveButtonText = colorScheme.getAccent2().getS800();
        this.mColorDialogBackground = colorScheme.getNeutral1().getS900();
        if (z2) {
            this.mColorSeekbarProgress = colorScheme.getAccent2().getS400();
            this.mColorItemBackground = colorScheme.getNeutral2().getS600();
            this.mColorConnectedItemBackground = colorScheme.getAccent2().getS600();
        }
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorButtonBackground() {
        return this.mColorButtonBackground;
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorConnectedItemBackground() {
        return this.mColorConnectedItemBackground;
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorDialogBackground() {
        return this.mColorDialogBackground;
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorItemBackground() {
        return this.mColorItemBackground;
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorItemContent() {
        return this.mColorItemContent;
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorPositiveButtonText() {
        return this.mColorPositiveButtonText;
    }

    @Override // com.oplus.systemui.media.qsdetail.OplusExpMediaOutputColorSchemeLegacy
    public int getColorSeekbarProgress() {
        return this.mColorSeekbarProgress;
    }
}
