package com.android.systemui.inputmethod.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LayoutSpecs {
    public final float afterItemSpacerSize;
    public final float itemBorderRadiusLarge;
    public final float itemBorderRadiusSmall;
    public final float itemDividerSize;
    private final PaddingValues itemPadding;
    public final float itemRowHeight;
    private final PaddingValues itemRowPadding;
    public final float itemRrowSelectedHeight;
    private final TextStyle itemSubtitleStyle;
    private final TextStyle itemTitleStyle;
    public final boolean showSubtypeIconOrShortLabel;
    private final PaddingValues subtypeIconPadding;
    public final float subtypeIconSize;
    private final PaddingValues titleRowPadding;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LayoutSpecs(PaddingValues paddingValues, float f, float f2, PaddingValues paddingValues2, PaddingValues paddingValues3, TextStyle textStyle, TextStyle textStyle2, int i) {
        PaddingValues paddingValuesM461PaddingValuesa9UjIt4;
        if ((i & 1) != 0) {
            paddingValuesM461PaddingValuesa9UjIt4 = PaddingKt.m461PaddingValuesa9UjIt4(Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(20.0f), Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(8.0f));
        } else {
            paddingValuesM461PaddingValuesa9UjIt4 = paddingValues;
        }
        this(paddingValuesM461PaddingValuesa9UjIt4, (i & 2) != 0 ? Dp.m4514constructorimpl(56.0f) : f, (i & 4) != 0 ? Dp.m4514constructorimpl(64.0f) : f2, (i & 8) != 0 ? PaddingKt.m460PaddingValuesYgX7TsA$default(Dp.m4514constructorimpl(16.0f), 0.0f, 2) : paddingValues2, (i & 16) != 0 ? PaddingKt.m459PaddingValuesYgX7TsA(Dp.m4514constructorimpl(16.0f), Dp.m4514constructorimpl(12.0f)) : paddingValues3, textStyle, textStyle2, Dp.m4514constructorimpl(2.0f), Dp.m4514constructorimpl(20.0f), Dp.m4514constructorimpl(4.0f), (i & 1024) == 0, Dp.m4514constructorimpl(24.0f), PaddingKt.m458PaddingValues0680j_4(Dp.m4514constructorimpl(16.0f)), Dp.m4514constructorimpl(16.0f));
    }

    public final PaddingValues component1() {
        return this.titleRowPadding;
    }

    public final PaddingValues component13() {
        return this.subtypeIconPadding;
    }

    public final PaddingValues component4() {
        return this.itemRowPadding;
    }

    public final PaddingValues component5() {
        return this.itemPadding;
    }

    public final TextStyle component6() {
        return this.itemTitleStyle;
    }

    public final TextStyle component7() {
        return this.itemSubtitleStyle;
    }

    /* renamed from: copy-_a03km4, reason: not valid java name */
    public final LayoutSpecs m5813copy_a03km4(PaddingValues paddingValues, float f, float f2, PaddingValues paddingValues2, PaddingValues paddingValues3, TextStyle textStyle, TextStyle textStyle2, float f3, float f4, float f5, boolean z, float f6, PaddingValues paddingValues4, float f7) {
        return new LayoutSpecs(paddingValues, f, f2, paddingValues2, paddingValues3, textStyle, textStyle2, f3, f4, f5, z, f6, paddingValues4, f7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LayoutSpecs)) {
            return false;
        }
        LayoutSpecs layoutSpecs = (LayoutSpecs) obj;
        return Intrinsics.areEqual(this.titleRowPadding, layoutSpecs.titleRowPadding) && Dp.m4515equalsimpl0(this.itemRowHeight, layoutSpecs.itemRowHeight) && Dp.m4515equalsimpl0(this.itemRrowSelectedHeight, layoutSpecs.itemRrowSelectedHeight) && Intrinsics.areEqual(this.itemRowPadding, layoutSpecs.itemRowPadding) && Intrinsics.areEqual(this.itemPadding, layoutSpecs.itemPadding) && Intrinsics.areEqual(this.itemTitleStyle, layoutSpecs.itemTitleStyle) && Intrinsics.areEqual(this.itemSubtitleStyle, layoutSpecs.itemSubtitleStyle) && Dp.m4515equalsimpl0(this.afterItemSpacerSize, layoutSpecs.afterItemSpacerSize) && Dp.m4515equalsimpl0(this.itemBorderRadiusLarge, layoutSpecs.itemBorderRadiusLarge) && Dp.m4515equalsimpl0(this.itemBorderRadiusSmall, layoutSpecs.itemBorderRadiusSmall) && this.showSubtypeIconOrShortLabel == layoutSpecs.showSubtypeIconOrShortLabel && Dp.m4515equalsimpl0(this.subtypeIconSize, layoutSpecs.subtypeIconSize) && Intrinsics.areEqual(this.subtypeIconPadding, layoutSpecs.subtypeIconPadding) && Dp.m4515equalsimpl0(this.itemDividerSize, layoutSpecs.itemDividerSize);
    }

    /* renamed from: getAfterItemSpacerSize-D9Ej5fM, reason: not valid java name */
    public final float m5814getAfterItemSpacerSizeD9Ej5fM() {
        return this.afterItemSpacerSize;
    }

    /* renamed from: getItemBorderRadiusLarge-D9Ej5fM, reason: not valid java name */
    public final float m5815getItemBorderRadiusLargeD9Ej5fM() {
        return this.itemBorderRadiusLarge;
    }

    /* renamed from: getItemBorderRadiusSmall-D9Ej5fM, reason: not valid java name */
    public final float m5816getItemBorderRadiusSmallD9Ej5fM() {
        return this.itemBorderRadiusSmall;
    }

    /* renamed from: getItemDividerSize-D9Ej5fM, reason: not valid java name */
    public final float m5817getItemDividerSizeD9Ej5fM() {
        return this.itemDividerSize;
    }

    public final PaddingValues getItemPadding() {
        return this.itemPadding;
    }

    /* renamed from: getItemRowHeight-D9Ej5fM, reason: not valid java name */
    public final float m5818getItemRowHeightD9Ej5fM() {
        return this.itemRowHeight;
    }

    public final PaddingValues getItemRowPadding() {
        return this.itemRowPadding;
    }

    /* renamed from: getItemRrowSelectedHeight-D9Ej5fM, reason: not valid java name */
    public final float m5819getItemRrowSelectedHeightD9Ej5fM() {
        return this.itemRrowSelectedHeight;
    }

    public final TextStyle getItemSubtitleStyle() {
        return this.itemSubtitleStyle;
    }

    public final TextStyle getItemTitleStyle() {
        return this.itemTitleStyle;
    }

    public final boolean getShowSubtypeIconOrShortLabel() {
        return this.showSubtypeIconOrShortLabel;
    }

    public final PaddingValues getSubtypeIconPadding() {
        return this.subtypeIconPadding;
    }

    /* renamed from: getSubtypeIconSize-D9Ej5fM, reason: not valid java name */
    public final float m5820getSubtypeIconSizeD9Ej5fM() {
        return this.subtypeIconSize;
    }

    public final PaddingValues getTitleRowPadding() {
        return this.titleRowPadding;
    }

    public final int hashCode() {
        int iHashCode = this.titleRowPadding.hashCode() * 31;
        Dp.Companion companion = Dp.Companion;
        return Float.hashCode(this.itemDividerSize) + ((this.subtypeIconPadding.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.subtypeIconSize, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.itemBorderRadiusSmall, ChangeSize$$ExternalSyntheticOutline0.m(this.itemBorderRadiusLarge, ChangeSize$$ExternalSyntheticOutline0.m(this.afterItemSpacerSize, RecordingInputConnection$$ExternalSyntheticOutline0.m(this.itemSubtitleStyle, RecordingInputConnection$$ExternalSyntheticOutline0.m(this.itemTitleStyle, (this.itemPadding.hashCode() + ((this.itemRowPadding.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.itemRrowSelectedHeight, ChangeSize$$ExternalSyntheticOutline0.m(this.itemRowHeight, iHashCode, 31), 31)) * 31)) * 31, 31), 31), 31), 31), 31), 31, this.showSubtypeIconOrShortLabel), 31)) * 31);
    }

    public String toString() {
        PaddingValues paddingValues = this.titleRowPadding;
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.itemRowHeight);
        String strM4516toStringimpl2 = Dp.m4516toStringimpl(this.itemRrowSelectedHeight);
        PaddingValues paddingValues2 = this.itemRowPadding;
        PaddingValues paddingValues3 = this.itemPadding;
        TextStyle textStyle = this.itemTitleStyle;
        TextStyle textStyle2 = this.itemSubtitleStyle;
        String strM4516toStringimpl3 = Dp.m4516toStringimpl(this.afterItemSpacerSize);
        String strM4516toStringimpl4 = Dp.m4516toStringimpl(this.itemBorderRadiusLarge);
        String strM4516toStringimpl5 = Dp.m4516toStringimpl(this.itemBorderRadiusSmall);
        String strM4516toStringimpl6 = Dp.m4516toStringimpl(this.subtypeIconSize);
        PaddingValues paddingValues4 = this.subtypeIconPadding;
        String strM4516toStringimpl7 = Dp.m4516toStringimpl(this.itemDividerSize);
        StringBuilder sb = new StringBuilder("LayoutSpecs(titleRowPadding=");
        sb.append(paddingValues);
        sb.append(", itemRowHeight=");
        sb.append(strM4516toStringimpl);
        sb.append(", itemRrowSelectedHeight=");
        sb.append(strM4516toStringimpl2);
        sb.append(", itemRowPadding=");
        sb.append(paddingValues2);
        sb.append(", itemPadding=");
        sb.append(paddingValues3);
        sb.append(", itemTitleStyle=");
        sb.append(textStyle);
        sb.append(", itemSubtitleStyle=");
        sb.append(textStyle2);
        sb.append(", afterItemSpacerSize=");
        sb.append(strM4516toStringimpl3);
        sb.append(", itemBorderRadiusLarge=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, strM4516toStringimpl4, ", itemBorderRadiusSmall=", strM4516toStringimpl5, ", showSubtypeIconOrShortLabel=");
        DeviceItem$$ExternalSyntheticOutline0.m(", subtypeIconSize=", strM4516toStringimpl6, ", subtypeIconPadding=", sb, this.showSubtypeIconOrShortLabel);
        sb.append(paddingValues4);
        sb.append(", itemDividerSize=");
        sb.append(strM4516toStringimpl7);
        sb.append(")");
        return sb.toString();
    }

    public LayoutSpecs(PaddingValues paddingValues, float f, float f2, PaddingValues paddingValues2, PaddingValues paddingValues3, TextStyle textStyle, TextStyle textStyle2, float f3, float f4, float f5, boolean z, float f6, PaddingValues paddingValues4, float f7) {
        this.titleRowPadding = paddingValues;
        this.itemRowHeight = f;
        this.itemRrowSelectedHeight = f2;
        this.itemRowPadding = paddingValues2;
        this.itemPadding = paddingValues3;
        this.itemTitleStyle = textStyle;
        this.itemSubtitleStyle = textStyle2;
        this.afterItemSpacerSize = f3;
        this.itemBorderRadiusLarge = f4;
        this.itemBorderRadiusSmall = f5;
        this.showSubtypeIconOrShortLabel = z;
        this.subtypeIconSize = f6;
        this.subtypeIconPadding = paddingValues4;
        this.itemDividerSize = f7;
    }
}
