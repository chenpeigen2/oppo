package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ModeTileDimension {
    public static final Companion Companion = new Companion();
    private static final ModeTileDimension Default;
    private final FontWeight subtitleFontWeight;
    private final TextStyle subtitleStyle;
    private final FontWeight titleFontWeight;
    private final TextStyle titleStyle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ModeTileDimension getDefault() {
            return ModeTileDimension.Default;
        }

        public final ModeTileDimension getDesktopSizingDimens(Composer composer, int i) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1713402293, i, -1, "com.android.systemui.statusbar.policy.ui.dialog.composable.ModeTileDimension.Companion.<get-DesktopSizingDimens> (ModeTile.kt:82)");
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            ModeTileDimension modeTileDimension = new ModeTileDimension(null, materialTheme.getTypography(composer, 0).getTitleSmallEmphasized(), null, materialTheme.getTypography(composer, 0).getLabelMedium());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return modeTileDimension;
        }
    }

    static {
        FontWeight.Companion companion = FontWeight.Companion;
        Default = new ModeTileDimension(companion.getW500(), null, companion.getW400(), null);
    }

    public ModeTileDimension(FontWeight fontWeight, TextStyle textStyle, FontWeight fontWeight2, TextStyle textStyle2) {
        this.titleFontWeight = fontWeight;
        this.titleStyle = textStyle;
        this.subtitleFontWeight = fontWeight2;
        this.subtitleStyle = textStyle2;
    }

    public final FontWeight component1() {
        return this.titleFontWeight;
    }

    public final TextStyle component2() {
        return this.titleStyle;
    }

    public final FontWeight component3() {
        return this.subtitleFontWeight;
    }

    public final TextStyle component4() {
        return this.subtitleStyle;
    }

    public final ModeTileDimension copy(FontWeight fontWeight, TextStyle textStyle, FontWeight fontWeight2, TextStyle textStyle2) {
        return new ModeTileDimension(fontWeight, textStyle, fontWeight2, textStyle2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModeTileDimension)) {
            return false;
        }
        ModeTileDimension modeTileDimension = (ModeTileDimension) obj;
        return Intrinsics.areEqual(this.titleFontWeight, modeTileDimension.titleFontWeight) && Intrinsics.areEqual(this.titleStyle, modeTileDimension.titleStyle) && Intrinsics.areEqual(this.subtitleFontWeight, modeTileDimension.subtitleFontWeight) && Intrinsics.areEqual(this.subtitleStyle, modeTileDimension.subtitleStyle);
    }

    public final FontWeight getSubtitleFontWeight() {
        return this.subtitleFontWeight;
    }

    public final TextStyle getSubtitleStyle() {
        return this.subtitleStyle;
    }

    public final FontWeight getTitleFontWeight() {
        return this.titleFontWeight;
    }

    public final TextStyle getTitleStyle() {
        return this.titleStyle;
    }

    public final int hashCode() {
        FontWeight fontWeight = this.titleFontWeight;
        int i = (fontWeight == null ? 0 : fontWeight.weight) * 31;
        TextStyle textStyle = this.titleStyle;
        int iHashCode = (i + (textStyle == null ? 0 : textStyle.hashCode())) * 31;
        FontWeight fontWeight2 = this.subtitleFontWeight;
        int i2 = (iHashCode + (fontWeight2 == null ? 0 : fontWeight2.weight)) * 31;
        TextStyle textStyle2 = this.subtitleStyle;
        return i2 + (textStyle2 != null ? textStyle2.hashCode() : 0);
    }

    public String toString() {
        return "ModeTileDimension(titleFontWeight=" + this.titleFontWeight + ", titleStyle=" + this.titleStyle + ", subtitleFontWeight=" + this.subtitleFontWeight + ", subtitleStyle=" + this.subtitleStyle + ")";
    }
}
