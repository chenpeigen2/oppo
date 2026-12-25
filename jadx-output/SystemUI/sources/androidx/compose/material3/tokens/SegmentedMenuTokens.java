package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SegmentedMenuTokens {
    private static final ShapeKeyTokens GroupShape;
    public static final float HorizontalContainerBottomSpace;
    public static final float HorizontalContainerTopSpace;
    public static final float HorizontalIconOnlyItemBottomSpace;
    public static final float HorizontalIconOnlyItemLeadingSpace;
    private static final ShapeKeyTokens HorizontalIconOnlyItemSelectedShape;
    public static final float HorizontalIconOnlyItemTopSpace;
    public static final float HorizontalIconOnlyItemTrailingSpace;
    public static final float HorizontalIconOnlySegmentedGap;
    public static final float HorizontalItemBetweenSpace;
    public static final float HorizontalItemBottomSpace;
    private static final ShapeKeyTokens HorizontalItemFocusedShape;
    private static final ShapeKeyTokens HorizontalItemHoveredShape;
    public static final float HorizontalItemLeadingSpace;
    private static final ShapeKeyTokens HorizontalItemPressedShape;
    private static final ShapeKeyTokens HorizontalItemSelectedFocusedShape;
    private static final ShapeKeyTokens HorizontalItemSelectedHoveredShape;
    private static final ShapeKeyTokens HorizontalItemSelectedPressedShape;
    public static final float HorizontalItemTopSpace;
    public static final float HorizontalItemTrailingSpace;
    public static final float HorizontalSegmentedGap;
    private static final ShapeKeyTokens InactiveContainerShape;
    public static final float Item;
    public static final float ItemBetweenSpace;
    public static final float ItemBottomSpace;
    private static final ShapeKeyTokens ItemFirstChildInnerCornerCornerSize;
    private static final ShapeKeyTokens ItemFirstChildShape;
    private static final ColorSchemeKeyTokens ItemFocusIndicatorColor;
    private static final TypographyKeyTokens ItemLabelTextFont;
    private static final ShapeKeyTokens ItemLastChildInnerCornerCornerSize;
    private static final ShapeKeyTokens ItemLastChildShape;
    public static final float ItemLeadingIconSize;
    public static final float ItemLeadingSpace;
    private static final ShapeKeyTokens ItemSelectedShape;
    private static final ShapeKeyTokens ItemShape;
    private static final TypographyKeyTokens ItemSupportingTextFont;
    public static final float ItemTopSpace;
    public static final float ItemTrailingIconSize;
    public static final float ItemTrailingSpace;
    private static final TypographyKeyTokens ItemTrailingSupportingTextFont;
    public static final float SegmentedGap;
    public static final SegmentedMenuTokens INSTANCE = new SegmentedMenuTokens();
    public static final float ActiveContainerShape = Dp.m4514constructorimpl(24.0f);
    public static final float ContainerElevation = ElevationTokens.INSTANCE.m2138getLevel2D9Ej5fM();
    private static final ShapeKeyTokens ContainerShape = ShapeKeyTokens.CornerLarge;
    private static final ColorSchemeKeyTokens GroupContainerColor = ColorSchemeKeyTokens.SurfaceContainerLow;
    public static final float GroupPadding = Dp.m4514constructorimpl(4.0f);

    static {
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerSmall;
        GroupShape = shapeKeyTokens;
        HorizontalContainerBottomSpace = Dp.m4514constructorimpl(8.0f);
        HorizontalContainerTopSpace = Dp.m4514constructorimpl(8.0f);
        HorizontalIconOnlyItemBottomSpace = Dp.m4514constructorimpl(16.0f);
        HorizontalIconOnlyItemLeadingSpace = Dp.m4514constructorimpl(16.0f);
        ShapeKeyTokens shapeKeyTokens2 = ShapeKeyTokens.CornerFull;
        HorizontalIconOnlyItemSelectedShape = shapeKeyTokens2;
        HorizontalIconOnlyItemTopSpace = Dp.m4514constructorimpl(16.0f);
        HorizontalIconOnlyItemTrailingSpace = Dp.m4514constructorimpl(16.0f);
        HorizontalIconOnlySegmentedGap = Dp.m4514constructorimpl(4.0f);
        HorizontalItemBetweenSpace = Dp.m4514constructorimpl(12.0f);
        HorizontalItemBottomSpace = Dp.m4514constructorimpl(6.0f);
        ShapeKeyTokens shapeKeyTokens3 = ShapeKeyTokens.CornerMedium;
        HorizontalItemFocusedShape = shapeKeyTokens3;
        HorizontalItemHoveredShape = shapeKeyTokens3;
        HorizontalItemLeadingSpace = Dp.m4514constructorimpl(12.0f);
        HorizontalItemPressedShape = shapeKeyTokens3;
        HorizontalItemSelectedFocusedShape = shapeKeyTokens2;
        HorizontalItemSelectedHoveredShape = shapeKeyTokens2;
        HorizontalItemSelectedPressedShape = shapeKeyTokens2;
        HorizontalItemTopSpace = Dp.m4514constructorimpl(6.0f);
        HorizontalItemTrailingSpace = Dp.m4514constructorimpl(12.0f);
        HorizontalSegmentedGap = Dp.m4514constructorimpl(2.0f);
        InactiveContainerShape = shapeKeyTokens;
        Item = Dp.m4514constructorimpl(44.0f);
        ItemBetweenSpace = Dp.m4514constructorimpl(12.0f);
        ItemBottomSpace = Dp.m4514constructorimpl(8.0f);
        ShapeKeyTokens shapeKeyTokens4 = ShapeKeyTokens.CornerExtraSmall;
        ItemFirstChildInnerCornerCornerSize = shapeKeyTokens4;
        ItemFirstChildShape = shapeKeyTokens3;
        ItemFocusIndicatorColor = ColorSchemeKeyTokens.Secondary;
        ItemLabelTextFont = TypographyKeyTokens.BodyLarge;
        ItemLastChildInnerCornerCornerSize = shapeKeyTokens4;
        ItemLastChildShape = shapeKeyTokens3;
        ItemLeadingIconSize = Dp.m4514constructorimpl(20.0f);
        ItemLeadingSpace = Dp.m4514constructorimpl(16.0f);
        ItemSelectedShape = shapeKeyTokens3;
        ItemShape = shapeKeyTokens4;
        ItemSupportingTextFont = TypographyKeyTokens.BodyMedium;
        ItemTopSpace = Dp.m4514constructorimpl(8.0f);
        ItemTrailingIconSize = Dp.m4514constructorimpl(20.0f);
        ItemTrailingSpace = Dp.m4514constructorimpl(16.0f);
        ItemTrailingSupportingTextFont = TypographyKeyTokens.LabelSmall;
        SegmentedGap = Dp.m4514constructorimpl(2.0f);
    }

    /* renamed from: getActiveContainerShape-D9Ej5fM, reason: not valid java name */
    public final float m2397getActiveContainerShapeD9Ej5fM() {
        return ActiveContainerShape;
    }

    /* renamed from: getContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m2398getContainerElevationD9Ej5fM() {
        return ContainerElevation;
    }

    public final ShapeKeyTokens getContainerShape() {
        return ContainerShape;
    }

    public final ColorSchemeKeyTokens getGroupContainerColor() {
        return GroupContainerColor;
    }

    /* renamed from: getGroupPadding-D9Ej5fM, reason: not valid java name */
    public final float m2399getGroupPaddingD9Ej5fM() {
        return GroupPadding;
    }

    public final ShapeKeyTokens getGroupShape() {
        return GroupShape;
    }

    /* renamed from: getHorizontalContainerBottomSpace-D9Ej5fM, reason: not valid java name */
    public final float m2400getHorizontalContainerBottomSpaceD9Ej5fM() {
        return HorizontalContainerBottomSpace;
    }

    /* renamed from: getHorizontalContainerTopSpace-D9Ej5fM, reason: not valid java name */
    public final float m2401getHorizontalContainerTopSpaceD9Ej5fM() {
        return HorizontalContainerTopSpace;
    }

    /* renamed from: getHorizontalIconOnlyItemBottomSpace-D9Ej5fM, reason: not valid java name */
    public final float m2402getHorizontalIconOnlyItemBottomSpaceD9Ej5fM() {
        return HorizontalIconOnlyItemBottomSpace;
    }

    /* renamed from: getHorizontalIconOnlyItemLeadingSpace-D9Ej5fM, reason: not valid java name */
    public final float m2403getHorizontalIconOnlyItemLeadingSpaceD9Ej5fM() {
        return HorizontalIconOnlyItemLeadingSpace;
    }

    public final ShapeKeyTokens getHorizontalIconOnlyItemSelectedShape() {
        return HorizontalIconOnlyItemSelectedShape;
    }

    /* renamed from: getHorizontalIconOnlyItemTopSpace-D9Ej5fM, reason: not valid java name */
    public final float m2404getHorizontalIconOnlyItemTopSpaceD9Ej5fM() {
        return HorizontalIconOnlyItemTopSpace;
    }

    /* renamed from: getHorizontalIconOnlyItemTrailingSpace-D9Ej5fM, reason: not valid java name */
    public final float m2405getHorizontalIconOnlyItemTrailingSpaceD9Ej5fM() {
        return HorizontalIconOnlyItemTrailingSpace;
    }

    /* renamed from: getHorizontalIconOnlySegmentedGap-D9Ej5fM, reason: not valid java name */
    public final float m2406getHorizontalIconOnlySegmentedGapD9Ej5fM() {
        return HorizontalIconOnlySegmentedGap;
    }

    /* renamed from: getHorizontalItemBetweenSpace-D9Ej5fM, reason: not valid java name */
    public final float m2407getHorizontalItemBetweenSpaceD9Ej5fM() {
        return HorizontalItemBetweenSpace;
    }

    /* renamed from: getHorizontalItemBottomSpace-D9Ej5fM, reason: not valid java name */
    public final float m2408getHorizontalItemBottomSpaceD9Ej5fM() {
        return HorizontalItemBottomSpace;
    }

    public final ShapeKeyTokens getHorizontalItemFocusedShape() {
        return HorizontalItemFocusedShape;
    }

    public final ShapeKeyTokens getHorizontalItemHoveredShape() {
        return HorizontalItemHoveredShape;
    }

    /* renamed from: getHorizontalItemLeadingSpace-D9Ej5fM, reason: not valid java name */
    public final float m2409getHorizontalItemLeadingSpaceD9Ej5fM() {
        return HorizontalItemLeadingSpace;
    }

    public final ShapeKeyTokens getHorizontalItemPressedShape() {
        return HorizontalItemPressedShape;
    }

    public final ShapeKeyTokens getHorizontalItemSelectedFocusedShape() {
        return HorizontalItemSelectedFocusedShape;
    }

    public final ShapeKeyTokens getHorizontalItemSelectedHoveredShape() {
        return HorizontalItemSelectedHoveredShape;
    }

    public final ShapeKeyTokens getHorizontalItemSelectedPressedShape() {
        return HorizontalItemSelectedPressedShape;
    }

    /* renamed from: getHorizontalItemTopSpace-D9Ej5fM, reason: not valid java name */
    public final float m2410getHorizontalItemTopSpaceD9Ej5fM() {
        return HorizontalItemTopSpace;
    }

    /* renamed from: getHorizontalItemTrailingSpace-D9Ej5fM, reason: not valid java name */
    public final float m2411getHorizontalItemTrailingSpaceD9Ej5fM() {
        return HorizontalItemTrailingSpace;
    }

    /* renamed from: getHorizontalSegmentedGap-D9Ej5fM, reason: not valid java name */
    public final float m2412getHorizontalSegmentedGapD9Ej5fM() {
        return HorizontalSegmentedGap;
    }

    public final ShapeKeyTokens getInactiveContainerShape() {
        return InactiveContainerShape;
    }

    /* renamed from: getItem-D9Ej5fM, reason: not valid java name */
    public final float m2413getItemD9Ej5fM() {
        return Item;
    }

    /* renamed from: getItemBetweenSpace-D9Ej5fM, reason: not valid java name */
    public final float m2414getItemBetweenSpaceD9Ej5fM() {
        return ItemBetweenSpace;
    }

    /* renamed from: getItemBottomSpace-D9Ej5fM, reason: not valid java name */
    public final float m2415getItemBottomSpaceD9Ej5fM() {
        return ItemBottomSpace;
    }

    public final ShapeKeyTokens getItemFirstChildInnerCornerCornerSize() {
        return ItemFirstChildInnerCornerCornerSize;
    }

    public final ShapeKeyTokens getItemFirstChildShape() {
        return ItemFirstChildShape;
    }

    public final ColorSchemeKeyTokens getItemFocusIndicatorColor() {
        return ItemFocusIndicatorColor;
    }

    public final TypographyKeyTokens getItemLabelTextFont() {
        return ItemLabelTextFont;
    }

    public final ShapeKeyTokens getItemLastChildInnerCornerCornerSize() {
        return ItemLastChildInnerCornerCornerSize;
    }

    public final ShapeKeyTokens getItemLastChildShape() {
        return ItemLastChildShape;
    }

    /* renamed from: getItemLeadingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m2416getItemLeadingIconSizeD9Ej5fM() {
        return ItemLeadingIconSize;
    }

    /* renamed from: getItemLeadingSpace-D9Ej5fM, reason: not valid java name */
    public final float m2417getItemLeadingSpaceD9Ej5fM() {
        return ItemLeadingSpace;
    }

    public final ShapeKeyTokens getItemSelectedShape() {
        return ItemSelectedShape;
    }

    public final ShapeKeyTokens getItemShape() {
        return ItemShape;
    }

    public final TypographyKeyTokens getItemSupportingTextFont() {
        return ItemSupportingTextFont;
    }

    /* renamed from: getItemTopSpace-D9Ej5fM, reason: not valid java name */
    public final float m2418getItemTopSpaceD9Ej5fM() {
        return ItemTopSpace;
    }

    /* renamed from: getItemTrailingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m2419getItemTrailingIconSizeD9Ej5fM() {
        return ItemTrailingIconSize;
    }

    /* renamed from: getItemTrailingSpace-D9Ej5fM, reason: not valid java name */
    public final float m2420getItemTrailingSpaceD9Ej5fM() {
        return ItemTrailingSpace;
    }

    public final TypographyKeyTokens getItemTrailingSupportingTextFont() {
        return ItemTrailingSupportingTextFont;
    }

    /* renamed from: getSegmentedGap-D9Ej5fM, reason: not valid java name */
    public final float m2421getSegmentedGapD9Ej5fM() {
        return SegmentedGap;
    }
}
