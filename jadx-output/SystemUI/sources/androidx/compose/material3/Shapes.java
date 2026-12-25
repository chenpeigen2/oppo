package androidx.compose.material3;

import androidx.compose.foundation.shape.CornerBasedShape;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Shapes {
    private ButtonShapes defaultButtonShapesCached;
    private IconButtonShapes defaultIconButtonShapesCached;
    private IconToggleButtonShapes defaultIconToggleButtonShapesCached;
    private ListItemShapes defaultListItemShapesCached;
    private MenuGroupShapes defaultMenuLeadingGroupShapesCached;
    private MenuItemShapes defaultMenuLeadingItemShapesCached;
    private MenuGroupShapes defaultMenuMiddleGroupShapesCached;
    private MenuItemShapes defaultMenuMiddleItemShapesCached;
    private MenuGroupShapes defaultMenuStandaloneGroupShapesCached;
    private MenuItemShapes defaultMenuStandaloneItemShapesCached;
    private MenuGroupShapes defaultMenuTrailingGroupShapesCached;
    private MenuItemShapes defaultMenuTrailingItemShapesCached;
    private ToggleButtonShapes defaultToggleButtonShapesCached;
    private DragHandleShapes defaultVerticalDragHandleShapesCached;
    private final CornerBasedShape extraExtraLarge;
    private final CornerBasedShape extraLarge;
    private final CornerBasedShape extraLargeIncreased;
    private final CornerBasedShape extraSmall;
    private final CornerBasedShape large;
    private final CornerBasedShape largeIncreased;
    private final CornerBasedShape medium;
    private final CornerBasedShape small;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Shapes() {
        ShapeDefaults shapeDefaults = ShapeDefaults.INSTANCE;
        this(shapeDefaults.getExtraSmall(), shapeDefaults.getSmall(), shapeDefaults.getMedium(), shapeDefaults.getLarge(), shapeDefaults.getExtraLarge());
    }

    public static /* synthetic */ void getDefaultButtonShapesCached$material3$annotations() {
    }

    public static /* synthetic */ void getDefaultIconButtonShapesCached$material3$annotations() {
    }

    public static /* synthetic */ void getDefaultIconToggleButtonShapesCached$material3$annotations() {
    }

    public static /* synthetic */ void getDefaultListItemShapesCached$material3$annotations() {
    }

    public static /* synthetic */ void getDefaultMenuLeadingGroupShapesCached$material3$annotations() {
    }

    public static /* synthetic */ void getDefaultMenuLeadingItemShapesCached$material3$annotations() {
    }

    public static /* synthetic */ void getDefaultMenuMiddleGroupShapesCached$material3$annotations() {
    }

    public static /* synthetic */ void getDefaultMenuMiddleItemShapesCached$material3$annotations() {
    }

    public static /* synthetic */ void getDefaultMenuStandaloneGroupShapesCached$material3$annotations() {
    }

    public static /* synthetic */ void getDefaultMenuStandaloneItemShapesCached$material3$annotations() {
    }

    public static /* synthetic */ void getDefaultMenuTrailingGroupShapesCached$material3$annotations() {
    }

    public static /* synthetic */ void getDefaultMenuTrailingItemShapesCached$material3$annotations() {
    }

    public static /* synthetic */ void getDefaultToggleButtonShapesCached$material3$annotations() {
    }

    public static /* synthetic */ void getExtraExtraLarge$annotations() {
    }

    public static /* synthetic */ void getExtraLargeIncreased$annotations() {
    }

    public static /* synthetic */ void getLargeIncreased$annotations() {
    }

    public final Shapes copy(CornerBasedShape cornerBasedShape, CornerBasedShape cornerBasedShape2, CornerBasedShape cornerBasedShape3, CornerBasedShape cornerBasedShape4, CornerBasedShape cornerBasedShape5, CornerBasedShape cornerBasedShape6, CornerBasedShape cornerBasedShape7, CornerBasedShape cornerBasedShape8) {
        return new Shapes(cornerBasedShape, cornerBasedShape2, cornerBasedShape3, cornerBasedShape4, cornerBasedShape5, cornerBasedShape6, cornerBasedShape7, cornerBasedShape8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shapes)) {
            return false;
        }
        Shapes shapes = (Shapes) obj;
        return Intrinsics.areEqual(this.extraSmall, shapes.extraSmall) && Intrinsics.areEqual(this.small, shapes.small) && Intrinsics.areEqual(this.medium, shapes.medium) && Intrinsics.areEqual(this.large, shapes.large) && Intrinsics.areEqual(this.extraLarge, shapes.extraLarge) && Intrinsics.areEqual(this.largeIncreased, shapes.largeIncreased) && Intrinsics.areEqual(this.extraLargeIncreased, shapes.extraLargeIncreased) && Intrinsics.areEqual(this.extraExtraLarge, shapes.extraExtraLarge);
    }

    public final ButtonShapes getDefaultButtonShapesCached$material3() {
        return this.defaultButtonShapesCached;
    }

    public final IconButtonShapes getDefaultIconButtonShapesCached$material3() {
        return this.defaultIconButtonShapesCached;
    }

    public final IconToggleButtonShapes getDefaultIconToggleButtonShapesCached$material3() {
        return this.defaultIconToggleButtonShapesCached;
    }

    public final ListItemShapes getDefaultListItemShapesCached$material3() {
        return this.defaultListItemShapesCached;
    }

    public final MenuGroupShapes getDefaultMenuLeadingGroupShapesCached$material3() {
        return this.defaultMenuLeadingGroupShapesCached;
    }

    public final MenuItemShapes getDefaultMenuLeadingItemShapesCached$material3() {
        return this.defaultMenuLeadingItemShapesCached;
    }

    public final MenuGroupShapes getDefaultMenuMiddleGroupShapesCached$material3() {
        return this.defaultMenuMiddleGroupShapesCached;
    }

    public final MenuItemShapes getDefaultMenuMiddleItemShapesCached$material3() {
        return this.defaultMenuMiddleItemShapesCached;
    }

    public final MenuGroupShapes getDefaultMenuStandaloneGroupShapesCached$material3() {
        return this.defaultMenuStandaloneGroupShapesCached;
    }

    public final MenuItemShapes getDefaultMenuStandaloneItemShapesCached$material3() {
        return this.defaultMenuStandaloneItemShapesCached;
    }

    public final MenuGroupShapes getDefaultMenuTrailingGroupShapesCached$material3() {
        return this.defaultMenuTrailingGroupShapesCached;
    }

    public final MenuItemShapes getDefaultMenuTrailingItemShapesCached$material3() {
        return this.defaultMenuTrailingItemShapesCached;
    }

    public final ToggleButtonShapes getDefaultToggleButtonShapesCached$material3() {
        return this.defaultToggleButtonShapesCached;
    }

    public final DragHandleShapes getDefaultVerticalDragHandleShapesCached$material3() {
        return this.defaultVerticalDragHandleShapesCached;
    }

    public final CornerBasedShape getExtraExtraLarge() {
        return this.extraExtraLarge;
    }

    public final CornerBasedShape getExtraLarge() {
        return this.extraLarge;
    }

    public final CornerBasedShape getExtraLargeIncreased() {
        return this.extraLargeIncreased;
    }

    public final CornerBasedShape getExtraSmall() {
        return this.extraSmall;
    }

    public final CornerBasedShape getLarge() {
        return this.large;
    }

    public final CornerBasedShape getLargeIncreased() {
        return this.largeIncreased;
    }

    public final CornerBasedShape getMedium() {
        return this.medium;
    }

    public final CornerBasedShape getSmall() {
        return this.small;
    }

    public final int hashCode() {
        return this.extraExtraLarge.hashCode() + ((this.extraLargeIncreased.hashCode() + ((this.largeIncreased.hashCode() + ((this.extraLarge.hashCode() + ((this.large.hashCode() + ((this.medium.hashCode() + ((this.small.hashCode() + (this.extraSmall.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final void setDefaultButtonShapesCached$material3(ButtonShapes buttonShapes) {
        this.defaultButtonShapesCached = buttonShapes;
    }

    public final void setDefaultIconButtonShapesCached$material3(IconButtonShapes iconButtonShapes) {
        this.defaultIconButtonShapesCached = iconButtonShapes;
    }

    public final void setDefaultIconToggleButtonShapesCached$material3(IconToggleButtonShapes iconToggleButtonShapes) {
        this.defaultIconToggleButtonShapesCached = iconToggleButtonShapes;
    }

    public final void setDefaultListItemShapesCached$material3(ListItemShapes listItemShapes) {
        this.defaultListItemShapesCached = listItemShapes;
    }

    public final void setDefaultMenuLeadingGroupShapesCached$material3(MenuGroupShapes menuGroupShapes) {
        this.defaultMenuLeadingGroupShapesCached = menuGroupShapes;
    }

    public final void setDefaultMenuLeadingItemShapesCached$material3(MenuItemShapes menuItemShapes) {
        this.defaultMenuLeadingItemShapesCached = menuItemShapes;
    }

    public final void setDefaultMenuMiddleGroupShapesCached$material3(MenuGroupShapes menuGroupShapes) {
        this.defaultMenuMiddleGroupShapesCached = menuGroupShapes;
    }

    public final void setDefaultMenuMiddleItemShapesCached$material3(MenuItemShapes menuItemShapes) {
        this.defaultMenuMiddleItemShapesCached = menuItemShapes;
    }

    public final void setDefaultMenuStandaloneGroupShapesCached$material3(MenuGroupShapes menuGroupShapes) {
        this.defaultMenuStandaloneGroupShapesCached = menuGroupShapes;
    }

    public final void setDefaultMenuStandaloneItemShapesCached$material3(MenuItemShapes menuItemShapes) {
        this.defaultMenuStandaloneItemShapesCached = menuItemShapes;
    }

    public final void setDefaultMenuTrailingGroupShapesCached$material3(MenuGroupShapes menuGroupShapes) {
        this.defaultMenuTrailingGroupShapesCached = menuGroupShapes;
    }

    public final void setDefaultMenuTrailingItemShapesCached$material3(MenuItemShapes menuItemShapes) {
        this.defaultMenuTrailingItemShapesCached = menuItemShapes;
    }

    public final void setDefaultToggleButtonShapesCached$material3(ToggleButtonShapes toggleButtonShapes) {
        this.defaultToggleButtonShapesCached = toggleButtonShapes;
    }

    public final void setDefaultVerticalDragHandleShapesCached$material3(DragHandleShapes dragHandleShapes) {
        this.defaultVerticalDragHandleShapesCached = dragHandleShapes;
    }

    public String toString() {
        return "Shapes(extraSmall=" + this.extraSmall + ", small=" + this.small + ", medium=" + this.medium + ", large=" + this.large + ", largeIncreased=" + this.largeIncreased + ", extraLarge=" + this.extraLarge + ", extralargeIncreased=" + this.extraLargeIncreased + ", extraExtraLarge=" + this.extraExtraLarge + ')';
    }

    public final Shapes copy(CornerBasedShape cornerBasedShape, CornerBasedShape cornerBasedShape2, CornerBasedShape cornerBasedShape3, CornerBasedShape cornerBasedShape4, CornerBasedShape cornerBasedShape5) {
        return new Shapes(cornerBasedShape, cornerBasedShape2, cornerBasedShape3, cornerBasedShape4, cornerBasedShape5);
    }

    public Shapes(CornerBasedShape cornerBasedShape, CornerBasedShape cornerBasedShape2, CornerBasedShape cornerBasedShape3, CornerBasedShape cornerBasedShape4, CornerBasedShape cornerBasedShape5, CornerBasedShape cornerBasedShape6, CornerBasedShape cornerBasedShape7, CornerBasedShape cornerBasedShape8) {
        this.extraSmall = cornerBasedShape;
        this.small = cornerBasedShape2;
        this.medium = cornerBasedShape3;
        this.large = cornerBasedShape4;
        this.extraLarge = cornerBasedShape5;
        this.largeIncreased = cornerBasedShape6;
        this.extraLargeIncreased = cornerBasedShape7;
        this.extraExtraLarge = cornerBasedShape8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Shapes(CornerBasedShape cornerBasedShape, CornerBasedShape cornerBasedShape2, CornerBasedShape cornerBasedShape3, CornerBasedShape cornerBasedShape4, CornerBasedShape cornerBasedShape5) {
        ShapeDefaults shapeDefaults = ShapeDefaults.INSTANCE;
        this(cornerBasedShape, cornerBasedShape2, cornerBasedShape3, cornerBasedShape4, cornerBasedShape5, shapeDefaults.getLargeIncreased(), shapeDefaults.getExtraLargeIncreased(), shapeDefaults.getExtraExtraLarge());
    }
}
