package androidx.compose.material3.tokens;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ReorderListTokens {
    public static final ReorderListTokens INSTANCE = new ReorderListTokens();
    private static final ColorSchemeKeyTokens ItemContainerColor = ColorSchemeKeyTokens.TertiaryContainer;
    private static final ColorSchemeKeyTokens ItemDropZoneColor = ColorSchemeKeyTokens.SurfaceContainerLow;
    private static final ColorSchemeKeyTokens ItemLabelTextColor;
    private static final ColorSchemeKeyTokens ItemLeadingIconColor;
    private static final ColorSchemeKeyTokens ItemOverlineColor;
    private static final ShapeKeyTokens ItemShape;
    private static final ColorSchemeKeyTokens ItemSupportingTextColor;
    private static final ColorSchemeKeyTokens ItemTrailingIconColor;
    private static final ColorSchemeKeyTokens ItemTrailingSupportingTextColor;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnTertiaryContainer;
        ItemLabelTextColor = colorSchemeKeyTokens;
        ItemLeadingIconColor = colorSchemeKeyTokens;
        ItemOverlineColor = colorSchemeKeyTokens;
        ItemShape = ShapeKeyTokens.CornerLarge;
        ItemSupportingTextColor = colorSchemeKeyTokens;
        ItemTrailingIconColor = colorSchemeKeyTokens;
        ItemTrailingSupportingTextColor = colorSchemeKeyTokens;
    }

    public final ColorSchemeKeyTokens getItemContainerColor() {
        return ItemContainerColor;
    }

    public final ColorSchemeKeyTokens getItemDropZoneColor() {
        return ItemDropZoneColor;
    }

    public final ColorSchemeKeyTokens getItemLabelTextColor() {
        return ItemLabelTextColor;
    }

    public final ColorSchemeKeyTokens getItemLeadingIconColor() {
        return ItemLeadingIconColor;
    }

    public final ColorSchemeKeyTokens getItemOverlineColor() {
        return ItemOverlineColor;
    }

    public final ShapeKeyTokens getItemShape() {
        return ItemShape;
    }

    public final ColorSchemeKeyTokens getItemSupportingTextColor() {
        return ItemSupportingTextColor;
    }

    public final ColorSchemeKeyTokens getItemTrailingIconColor() {
        return ItemTrailingIconColor;
    }

    public final ColorSchemeKeyTokens getItemTrailingSupportingTextColor() {
        return ItemTrailingSupportingTextColor;
    }
}
