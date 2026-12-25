package androidx.compose.foundation.contextmenu;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContextMenuSpec {
    public static final ContextMenuSpec INSTANCE = new ContextMenuSpec();
    public static final float ContainerWidthMin = Dp.m4514constructorimpl(112.0f);
    public static final float ContainerWidthMax = Dp.m4514constructorimpl(280.0f);
    public static final float ListItemHeight = Dp.m4514constructorimpl(48.0f);
    public static final float MenuContainerElevation = Dp.m4514constructorimpl(3.0f);
    public static final float CornerRadius = Dp.m4514constructorimpl(4.0f);
    private static final Alignment.Vertical LabelVerticalTextAlignment = Alignment.Companion.getCenterVertically();
    public static final int LabelHorizontalTextAlignment = TextAlign.Companion.m4457getStarte0LSkKk();
    public static final float HorizontalPadding = Dp.m4514constructorimpl(12.0f);
    public static final float VerticalPadding = Dp.m4514constructorimpl(8.0f);
    public static final float IconSize = Dp.m4514constructorimpl(24.0f);
    public static final float DividerHeight = Dp.m4514constructorimpl(1.0f);
    public static final float DividerVerticalPadding = Dp.m4514constructorimpl(8.0f);
    public static final long FontSize = TextUnitKt.getSp(14);
    private static final FontWeight FontWeight = FontWeight.Companion.getMedium();
    public static final long LineHeight = TextUnitKt.getSp(20);
    public static final long LetterSpacing = TextUnitKt.pack(0.1f, 4294967296L);

    /* renamed from: getContainerWidthMax-D9Ej5fM, reason: not valid java name */
    public final float m213getContainerWidthMaxD9Ej5fM() {
        return ContainerWidthMax;
    }

    /* renamed from: getContainerWidthMin-D9Ej5fM, reason: not valid java name */
    public final float m214getContainerWidthMinD9Ej5fM() {
        return ContainerWidthMin;
    }

    /* renamed from: getCornerRadius-D9Ej5fM, reason: not valid java name */
    public final float m215getCornerRadiusD9Ej5fM() {
        return CornerRadius;
    }

    /* renamed from: getDividerHeight-D9Ej5fM, reason: not valid java name */
    public final float m216getDividerHeightD9Ej5fM() {
        return DividerHeight;
    }

    /* renamed from: getDividerVerticalPadding-D9Ej5fM, reason: not valid java name */
    public final float m217getDividerVerticalPaddingD9Ej5fM() {
        return DividerVerticalPadding;
    }

    /* renamed from: getFontSize-XSAIIZE, reason: not valid java name */
    public final long m218getFontSizeXSAIIZE() {
        return FontSize;
    }

    public final FontWeight getFontWeight() {
        return FontWeight;
    }

    /* renamed from: getHorizontalPadding-D9Ej5fM, reason: not valid java name */
    public final float m219getHorizontalPaddingD9Ej5fM() {
        return HorizontalPadding;
    }

    /* renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m220getIconSizeD9Ej5fM() {
        return IconSize;
    }

    /* renamed from: getLabelHorizontalTextAlignment-e0LSkKk, reason: not valid java name */
    public final int m221getLabelHorizontalTextAlignmente0LSkKk() {
        return LabelHorizontalTextAlignment;
    }

    public final Alignment.Vertical getLabelVerticalTextAlignment() {
        return LabelVerticalTextAlignment;
    }

    /* renamed from: getLetterSpacing-XSAIIZE, reason: not valid java name */
    public final long m222getLetterSpacingXSAIIZE() {
        return LetterSpacing;
    }

    /* renamed from: getLineHeight-XSAIIZE, reason: not valid java name */
    public final long m223getLineHeightXSAIIZE() {
        return LineHeight;
    }

    /* renamed from: getListItemHeight-D9Ej5fM, reason: not valid java name */
    public final float m224getListItemHeightD9Ej5fM() {
        return ListItemHeight;
    }

    /* renamed from: getMenuContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m225getMenuContainerElevationD9Ej5fM() {
        return MenuContainerElevation;
    }

    /* renamed from: getVerticalPadding-D9Ej5fM, reason: not valid java name */
    public final float m226getVerticalPaddingD9Ej5fM() {
        return VerticalPadding;
    }

    /* renamed from: textStyle-8_81llA, reason: not valid java name */
    public final TextStyle m227textStyle8_81llA(long j) {
        return new TextStyle(j, FontSize, FontWeight, null, null, LetterSpacing, 0L, LabelHorizontalTextAlignment, 0, LineHeight, null, null, 16613240);
    }
}
