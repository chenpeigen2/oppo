package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OplusStackedMobileIconDimensions {
    public static final Companion Companion = new Companion();
    public final float contentStartPadding;
    public final float mobileSignalIconStartPadding;
    public final float mobileTextMinWidth;
    public final float networkTypeTextBottomPadding;
    public final float networkTypeTextEndPadding;
    public final long networkTypeTextPrefixFontSize;
    public final float networkTypeTextStartPadding;
    public final long networkTypeTextSuffixFontSize;
    public final float roamingContentBottomPadding;
    public final float roamingTextEndPadding;
    public final long roamingTextFontSize;
    public final float roamingTextStartPadding;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusStackedMobileIconDimensions bigType() {
            OplusStackedMobileIconDimensions oplusStackedMobileIconDimensionsM6838default = m6838default();
            float fM4514constructorimpl = Dp.m4514constructorimpl(2.0f);
            float fM4514constructorimpl2 = Dp.m4514constructorimpl(2.0f);
            return oplusStackedMobileIconDimensionsM6838default.m6825copyEiCO8V4(oplusStackedMobileIconDimensionsM6838default.contentStartPadding, oplusStackedMobileIconDimensionsM6838default.mobileTextMinWidth, TextUnitKt.getSp(12), TextUnitKt.getSp(9), fM4514constructorimpl, fM4514constructorimpl2, oplusStackedMobileIconDimensionsM6838default.networkTypeTextBottomPadding, oplusStackedMobileIconDimensionsM6838default.mobileSignalIconStartPadding, oplusStackedMobileIconDimensionsM6838default.roamingTextFontSize, oplusStackedMobileIconDimensionsM6838default.roamingTextStartPadding, oplusStackedMobileIconDimensionsM6838default.roamingTextEndPadding, oplusStackedMobileIconDimensionsM6838default.roamingContentBottomPadding);
        }

        /* renamed from: default, reason: not valid java name */
        public final OplusStackedMobileIconDimensions m6838default() {
            return new OplusStackedMobileIconDimensions(Dp.m4514constructorimpl(2.0f), Dp.m4514constructorimpl(5.0f), TextUnitKt.getSp(6.5d), TextUnitKt.getSp(4.5d), Dp.m4514constructorimpl(0.2f), Dp.m4514constructorimpl(14.6f), Dp.m4514constructorimpl(7.7f), Dp.m4514constructorimpl(0.0f), TextUnitKt.getSp(6.5d), Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(0.34f), Dp.m4514constructorimpl(0.0f));
        }
    }

    public OplusStackedMobileIconDimensions(float f, float f2, long j, long j2, float f3, float f4, float f5, float f6, long j3, float f7, float f8, float f9) {
        this.contentStartPadding = f;
        this.mobileTextMinWidth = f2;
        this.networkTypeTextPrefixFontSize = j;
        this.networkTypeTextSuffixFontSize = j2;
        this.networkTypeTextStartPadding = f3;
        this.networkTypeTextEndPadding = f4;
        this.networkTypeTextBottomPadding = f5;
        this.mobileSignalIconStartPadding = f6;
        this.roamingTextFontSize = j3;
        this.roamingTextStartPadding = f7;
        this.roamingTextEndPadding = f8;
        this.roamingContentBottomPadding = f9;
    }

    /* renamed from: copy-EiCO8V4, reason: not valid java name */
    public final OplusStackedMobileIconDimensions m6825copyEiCO8V4(float f, float f2, long j, long j2, float f3, float f4, float f5, float f6, long j3, float f7, float f8, float f9) {
        return new OplusStackedMobileIconDimensions(f, f2, j, j2, f3, f4, f5, f6, j3, f7, f8, f9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusStackedMobileIconDimensions)) {
            return false;
        }
        OplusStackedMobileIconDimensions oplusStackedMobileIconDimensions = (OplusStackedMobileIconDimensions) obj;
        return Dp.m4515equalsimpl0(this.contentStartPadding, oplusStackedMobileIconDimensions.contentStartPadding) && Dp.m4515equalsimpl0(this.mobileTextMinWidth, oplusStackedMobileIconDimensions.mobileTextMinWidth) && TextUnit.m4583equalsimpl0(this.networkTypeTextPrefixFontSize, oplusStackedMobileIconDimensions.networkTypeTextPrefixFontSize) && TextUnit.m4583equalsimpl0(this.networkTypeTextSuffixFontSize, oplusStackedMobileIconDimensions.networkTypeTextSuffixFontSize) && Dp.m4515equalsimpl0(this.networkTypeTextStartPadding, oplusStackedMobileIconDimensions.networkTypeTextStartPadding) && Dp.m4515equalsimpl0(this.networkTypeTextEndPadding, oplusStackedMobileIconDimensions.networkTypeTextEndPadding) && Dp.m4515equalsimpl0(this.networkTypeTextBottomPadding, oplusStackedMobileIconDimensions.networkTypeTextBottomPadding) && Dp.m4515equalsimpl0(this.mobileSignalIconStartPadding, oplusStackedMobileIconDimensions.mobileSignalIconStartPadding) && TextUnit.m4583equalsimpl0(this.roamingTextFontSize, oplusStackedMobileIconDimensions.roamingTextFontSize) && Dp.m4515equalsimpl0(this.roamingTextStartPadding, oplusStackedMobileIconDimensions.roamingTextStartPadding) && Dp.m4515equalsimpl0(this.roamingTextEndPadding, oplusStackedMobileIconDimensions.roamingTextEndPadding) && Dp.m4515equalsimpl0(this.roamingContentBottomPadding, oplusStackedMobileIconDimensions.roamingContentBottomPadding);
    }

    /* renamed from: getContentStartPadding-D9Ej5fM, reason: not valid java name */
    public final float m6826getContentStartPaddingD9Ej5fM() {
        return this.contentStartPadding;
    }

    /* renamed from: getMobileSignalIconStartPadding-D9Ej5fM, reason: not valid java name */
    public final float m6827getMobileSignalIconStartPaddingD9Ej5fM() {
        return this.mobileSignalIconStartPadding;
    }

    /* renamed from: getMobileTextMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m6828getMobileTextMinWidthD9Ej5fM() {
        return this.mobileTextMinWidth;
    }

    /* renamed from: getNetworkTypeTextBottomPadding-D9Ej5fM, reason: not valid java name */
    public final float m6829getNetworkTypeTextBottomPaddingD9Ej5fM() {
        return this.networkTypeTextBottomPadding;
    }

    /* renamed from: getNetworkTypeTextEndPadding-D9Ej5fM, reason: not valid java name */
    public final float m6830getNetworkTypeTextEndPaddingD9Ej5fM() {
        return this.networkTypeTextEndPadding;
    }

    /* renamed from: getNetworkTypeTextPrefixFontSize-XSAIIZE, reason: not valid java name */
    public final long m6831getNetworkTypeTextPrefixFontSizeXSAIIZE() {
        return this.networkTypeTextPrefixFontSize;
    }

    /* renamed from: getNetworkTypeTextStartPadding-D9Ej5fM, reason: not valid java name */
    public final float m6832getNetworkTypeTextStartPaddingD9Ej5fM() {
        return this.networkTypeTextStartPadding;
    }

    /* renamed from: getNetworkTypeTextSuffixFontSize-XSAIIZE, reason: not valid java name */
    public final long m6833getNetworkTypeTextSuffixFontSizeXSAIIZE() {
        return this.networkTypeTextSuffixFontSize;
    }

    /* renamed from: getRoamingContentBottomPadding-D9Ej5fM, reason: not valid java name */
    public final float m6834getRoamingContentBottomPaddingD9Ej5fM() {
        return this.roamingContentBottomPadding;
    }

    /* renamed from: getRoamingTextEndPadding-D9Ej5fM, reason: not valid java name */
    public final float m6835getRoamingTextEndPaddingD9Ej5fM() {
        return this.roamingTextEndPadding;
    }

    /* renamed from: getRoamingTextFontSize-XSAIIZE, reason: not valid java name */
    public final long m6836getRoamingTextFontSizeXSAIIZE() {
        return this.roamingTextFontSize;
    }

    /* renamed from: getRoamingTextStartPadding-D9Ej5fM, reason: not valid java name */
    public final float m6837getRoamingTextStartPaddingD9Ej5fM() {
        return this.roamingTextStartPadding;
    }

    public final int hashCode() {
        Dp.Companion companion = Dp.Companion;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.mobileTextMinWidth, Float.hashCode(this.contentStartPadding) * 31, 31);
        TextUnit.Companion companion2 = TextUnit.Companion;
        return Float.hashCode(this.roamingContentBottomPadding) + ChangeSize$$ExternalSyntheticOutline0.m(this.roamingTextEndPadding, ChangeSize$$ExternalSyntheticOutline0.m(this.roamingTextStartPadding, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.mobileSignalIconStartPadding, ChangeSize$$ExternalSyntheticOutline0.m(this.networkTypeTextBottomPadding, ChangeSize$$ExternalSyntheticOutline0.m(this.networkTypeTextEndPadding, ChangeSize$$ExternalSyntheticOutline0.m(this.networkTypeTextStartPadding, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(iM, 31, this.networkTypeTextPrefixFontSize), 31, this.networkTypeTextSuffixFontSize), 31), 31), 31), 31), 31, this.roamingTextFontSize), 31), 31);
    }

    public String toString() {
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.contentStartPadding);
        String strM4516toStringimpl2 = Dp.m4516toStringimpl(this.mobileTextMinWidth);
        String strM4587toStringimpl = TextUnit.m4587toStringimpl(this.networkTypeTextPrefixFontSize);
        String strM4587toStringimpl2 = TextUnit.m4587toStringimpl(this.networkTypeTextSuffixFontSize);
        String strM4516toStringimpl3 = Dp.m4516toStringimpl(this.networkTypeTextStartPadding);
        String strM4516toStringimpl4 = Dp.m4516toStringimpl(this.networkTypeTextEndPadding);
        String strM4516toStringimpl5 = Dp.m4516toStringimpl(this.networkTypeTextBottomPadding);
        String strM4516toStringimpl6 = Dp.m4516toStringimpl(this.mobileSignalIconStartPadding);
        String strM4587toStringimpl3 = TextUnit.m4587toStringimpl(this.roamingTextFontSize);
        String strM4516toStringimpl7 = Dp.m4516toStringimpl(this.roamingTextStartPadding);
        String strM4516toStringimpl8 = Dp.m4516toStringimpl(this.roamingTextEndPadding);
        String strM4516toStringimpl9 = Dp.m4516toStringimpl(this.roamingContentBottomPadding);
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("OplusStackedMobileIconDimensions(contentStartPadding=", strM4516toStringimpl, ", mobileTextMinWidth=", strM4516toStringimpl2, ", networkTypeTextPrefixFontSize=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM4587toStringimpl, ", networkTypeTextSuffixFontSize=", strM4587toStringimpl2, ", networkTypeTextStartPadding=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl3, ", networkTypeTextEndPadding=", strM4516toStringimpl4, ", networkTypeTextBottomPadding=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl5, ", mobileSignalIconStartPadding=", strM4516toStringimpl6, ", roamingTextFontSize=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM4587toStringimpl3, ", roamingTextStartPadding=", strM4516toStringimpl7, ", roamingTextEndPadding=");
        return FontRequest$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl8, ", roamingContentBottomPadding=", strM4516toStringimpl9, ")");
    }
}
