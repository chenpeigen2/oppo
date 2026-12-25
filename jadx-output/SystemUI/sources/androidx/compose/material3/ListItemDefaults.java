package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material3.tokens.ListTokens;
import androidx.compose.material3.tokens.ReorderListTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListItemDefaults {
    public static final float Elevation;
    public static final float SegmentedGap;
    public static final ListItemDefaults INSTANCE = new ListItemDefaults();
    private static final PaddingValues ContentPadding = PaddingKt.m461PaddingValuesa9UjIt4(ListItemKt.getInteractiveListStartPadding(), ListItemKt.getInteractiveListTopPadding(), ListItemKt.getInteractiveListEndPadding(), ListItemKt.getInteractiveListBottomPadding());

    static {
        ListTokens listTokens = ListTokens.INSTANCE;
        Elevation = listTokens.m2242getItemContainerElevationD9Ej5fM();
        SegmentedGap = listTokens.m2262getSegmentedGapD9Ej5fM();
    }

    /* renamed from: elevation-YgX7TsA$default, reason: not valid java name */
    public static /* synthetic */ ListItemElevation m1437elevationYgX7TsA$default(ListItemDefaults listItemDefaults) {
        ListTokens listTokens = ListTokens.INSTANCE;
        return listItemDefaults.m1441elevationYgX7TsA(listTokens.m2242getItemContainerElevationD9Ej5fM(), listTokens.m2243getItemDraggedContainerElevationD9Ej5fM());
    }

    /* renamed from: getSegmentedGap-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1438getSegmentedGapD9Ej5fM$annotations() {
    }

    public final ListItemColors colors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-138071106, i, -1, "androidx.compose.material3.ListItemDefaults.colors (ListItemDefaults.kt:67)");
        }
        ListItemColors defaultListItemColors$material3 = getDefaultListItemColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultListItemColors$material3;
    }

    /* renamed from: colors-J08w3-E, reason: not valid java name */
    public final ListItemColors m1439colorsJ08w3E(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, Composer composer, int i, int i2) {
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i2 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        long jM3028getUnspecified0d7_KjU7 = (i2 & 64) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j7;
        long jM3028getUnspecified0d7_KjU8 = (i2 & 128) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j8;
        long jM3028getUnspecified0d7_KjU9 = (i2 & 256) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j9;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1193261595, i, -1, "androidx.compose.material3.ListItemDefaults.colors (ListItemDefaults.kt:554)");
        }
        ListItemColors defaultListItemColors$material3 = getDefaultListItemColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        ListItemColors listItemColorsM1400copyKKJ9vVU = defaultListItemColors$material3.m1400copyKKJ9vVU(jM3028getUnspecified0d7_KjU, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU6, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, defaultListItemColors$material3.disabledContainerColor, jM3028getUnspecified0d7_KjU7, jM3028getUnspecified0d7_KjU8, jM3028getUnspecified0d7_KjU9, defaultListItemColors$material3.disabledOverlineContentColor, defaultListItemColors$material3.disabledSupportingContentColor, defaultListItemColors$material3.selectedContainerColor, defaultListItemColors$material3.selectedContentColor, defaultListItemColors$material3.selectedLeadingContentColor, defaultListItemColors$material3.selectedTrailingContentColor, defaultListItemColors$material3.selectedOverlineContentColor, defaultListItemColors$material3.selectedSupportingContentColor, defaultListItemColors$material3.draggedContainerColor, defaultListItemColors$material3.draggedContentColor, defaultListItemColors$material3.draggedLeadingContentColor, defaultListItemColors$material3.draggedTrailingContentColor, defaultListItemColors$material3.draggedOverlineContentColor, defaultListItemColors$material3.draggedSupportingContentColor);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return listItemColorsM1400copyKKJ9vVU;
    }

    /* renamed from: colors-LIdIuno, reason: not valid java name */
    public final ListItemColors m1440colorsLIdIuno(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, Composer composer, int i, int i2, int i3, int i4) {
        long j25;
        long j26;
        long jM3028getUnspecified0d7_KjU = (i4 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i4 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i4 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i4 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i4 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i4 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        long jM3028getUnspecified0d7_KjU7 = (i4 & 64) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j7;
        long jM3028getUnspecified0d7_KjU8 = (i4 & 128) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j8;
        long j27 = jM3028getUnspecified0d7_KjU;
        long jM3028getUnspecified0d7_KjU9 = (i4 & 256) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j9;
        long jM3028getUnspecified0d7_KjU10 = (i4 & 512) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j10;
        long jM3028getUnspecified0d7_KjU11 = (i4 & 1024) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j11;
        long jM3028getUnspecified0d7_KjU12 = (i4 & 2048) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j12;
        long jM3028getUnspecified0d7_KjU13 = (i4 & 4096) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j13;
        long jM3028getUnspecified0d7_KjU14 = (i4 & 8192) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j14;
        long jM3028getUnspecified0d7_KjU15 = (i4 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j15;
        long jM3028getUnspecified0d7_KjU16 = (i4 & 32768) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j16;
        long jM3028getUnspecified0d7_KjU17 = (i4 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j17;
        long jM3028getUnspecified0d7_KjU18 = (i4 & 131072) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j18;
        long jM3028getUnspecified0d7_KjU19 = (i4 & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j19;
        long jM3028getUnspecified0d7_KjU20 = (i4 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j20;
        long jM3028getUnspecified0d7_KjU21 = (i4 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j21;
        long jM3028getUnspecified0d7_KjU22 = (i4 & 2097152) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j22;
        long jM3028getUnspecified0d7_KjU23 = (i4 & 4194304) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j23;
        long jM3028getUnspecified0d7_KjU24 = (i4 & 8388608) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j24;
        if (ComposerKt.isTraceInProgress()) {
            j25 = jM3028getUnspecified0d7_KjU15;
            j26 = jM3028getUnspecified0d7_KjU2;
            ComposerKt.traceEventStart(1918472318, i, i2, "androidx.compose.material3.ListItemDefaults.colors (ListItemDefaults.kt:135)");
        } else {
            j25 = jM3028getUnspecified0d7_KjU15;
            j26 = jM3028getUnspecified0d7_KjU2;
        }
        ListItemColors listItemColorsM1400copyKKJ9vVU = getDefaultListItemColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1400copyKKJ9vVU(j27, j26, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM3028getUnspecified0d7_KjU6, jM3028getUnspecified0d7_KjU7, jM3028getUnspecified0d7_KjU8, jM3028getUnspecified0d7_KjU9, jM3028getUnspecified0d7_KjU10, jM3028getUnspecified0d7_KjU11, jM3028getUnspecified0d7_KjU12, jM3028getUnspecified0d7_KjU13, jM3028getUnspecified0d7_KjU14, j25, jM3028getUnspecified0d7_KjU16, jM3028getUnspecified0d7_KjU17, jM3028getUnspecified0d7_KjU18, jM3028getUnspecified0d7_KjU19, jM3028getUnspecified0d7_KjU20, jM3028getUnspecified0d7_KjU21, jM3028getUnspecified0d7_KjU22, jM3028getUnspecified0d7_KjU23, jM3028getUnspecified0d7_KjU24);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return listItemColorsM1400copyKKJ9vVU;
    }

    /* renamed from: elevation-YgX7TsA, reason: not valid java name */
    public final ListItemElevation m1441elevationYgX7TsA(float f, float f2) {
        ListItemElevation listItemElevation = new ListItemElevation();
        listItemElevation.elevation = f;
        listItemElevation.draggedElevation = f2;
        VarHandle.storeStoreFence();
        return listItemElevation;
    }

    public final long getContainerColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(316428213, i, -1, "androidx.compose.material3.ListItemDefaults.<get-containerColor> (ListItemDefaults.kt:57)");
        }
        long value = ColorSchemeKt.getValue(ListTokens.INSTANCE.getItemContainerColor(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final long getContentColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1754491957, i, -1, "androidx.compose.material3.ListItemDefaults.<get-contentColor> (ListItemDefaults.kt:61)");
        }
        long value = ColorSchemeKt.getValue(ListTokens.INSTANCE.getItemLabelTextColor(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final PaddingValues getContentPadding() {
        return ContentPadding;
    }

    public final ListItemColors getDefaultListItemColors$material3(ColorScheme colorScheme) {
        ListItemColors defaultListItemColorsCached$material3 = colorScheme.getDefaultListItemColorsCached$material3();
        if (defaultListItemColorsCached$material3 != null) {
            return defaultListItemColorsCached$material3;
        }
        ListTokens listTokens = ListTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemContainerColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemLabelTextColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemLeadingIconColor());
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemTrailingIconColor());
        long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemOverlineColor());
        long jFromToken6 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSupportingTextColor());
        long jFromToken7 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSelectedContainerColor());
        long jFromToken8 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSelectedLabelTextColor());
        long jFromToken9 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSelectedLeadingIconColor());
        long jFromToken10 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSelectedTrailingIconColor());
        long jFromToken11 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSelectedOverlineColor());
        long jFromToken12 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSelectedSupportingTextColor());
        long jFromToken13 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemContainerColor());
        long jFromToken14 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemDisabledLabelTextColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken14), Color.m3001getGreenimpl(jFromToken14), Color.m2999getBlueimpl(jFromToken14), listTokens.getItemDisabledLabelTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken14));
        long jFromToken15 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemDisabledLeadingIconColor());
        long jColor2 = ColorKt.Color(Color.m3002getRedimpl(jFromToken15), Color.m3001getGreenimpl(jFromToken15), Color.m2999getBlueimpl(jFromToken15), listTokens.getItemDisabledLeadingIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken15));
        long jFromToken16 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemDisabledTrailingIconColor());
        long jColor3 = ColorKt.Color(Color.m3002getRedimpl(jFromToken16), Color.m3001getGreenimpl(jFromToken16), Color.m2999getBlueimpl(jFromToken16), listTokens.getItemDisabledTrailingIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken16));
        long jFromToken17 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemDisabledOverlineColor());
        long jColor4 = ColorKt.Color(Color.m3002getRedimpl(jFromToken17), Color.m3001getGreenimpl(jFromToken17), Color.m2999getBlueimpl(jFromToken17), listTokens.getItemDisabledOverlineOpacity(), Color.m3000getColorSpaceimpl(jFromToken17));
        long jFromToken18 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemDisabledSupportingTextColor());
        long jColor5 = ColorKt.Color(Color.m3002getRedimpl(jFromToken18), Color.m3001getGreenimpl(jFromToken18), Color.m2999getBlueimpl(jFromToken18), listTokens.getItemDisabledSupportingTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken18));
        ReorderListTokens reorderListTokens = ReorderListTokens.INSTANCE;
        ListItemColors listItemColors = new ListItemColors(jFromToken, jFromToken2, jFromToken3, jFromToken4, jFromToken5, jFromToken6, jFromToken13, jColor, jColor2, jColor3, jColor4, jColor5, jFromToken7, jFromToken8, jFromToken9, jFromToken10, jFromToken11, jFromToken12, ColorSchemeKt.fromToken(colorScheme, reorderListTokens.getItemContainerColor()), ColorSchemeKt.fromToken(colorScheme, reorderListTokens.getItemLabelTextColor()), ColorSchemeKt.fromToken(colorScheme, reorderListTokens.getItemLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, reorderListTokens.getItemTrailingIconColor()), ColorSchemeKt.fromToken(colorScheme, reorderListTokens.getItemOverlineColor()), ColorSchemeKt.fromToken(colorScheme, reorderListTokens.getItemSupportingTextColor()));
        colorScheme.setDefaultListItemColorsCached$material3(listItemColors);
        return listItemColors;
    }

    public final ListItemShapes getDefaultListItemShapes$material3(Shapes shapes) {
        ListItemShapes defaultListItemShapesCached$material3 = shapes.getDefaultListItemShapesCached$material3();
        if (defaultListItemShapesCached$material3 != null) {
            return defaultListItemShapesCached$material3;
        }
        ListTokens listTokens = ListTokens.INSTANCE;
        ListItemShapes listItemShapes = new ListItemShapes(ShapesKt.fromToken(shapes, listTokens.getItemContainerExpressiveShape()), ShapesKt.fromToken(shapes, listTokens.getItemSelectedContainerExpressiveShape()), ShapesKt.fromToken(shapes, listTokens.getItemPressedContainerExpressiveShape()), ShapesKt.fromToken(shapes, listTokens.getItemFocusedContainerExpressiveShape()), ShapesKt.fromToken(shapes, listTokens.getItemHoveredContainerExpressiveShape()), ShapesKt.fromToken(shapes, ReorderListTokens.INSTANCE.getItemShape()));
        shapes.setDefaultListItemShapesCached$material3(listItemShapes);
        return listItemShapes;
    }

    public final ListItemColors getDefaultSegmentedListItemColors$material3(ColorScheme colorScheme) {
        ListItemColors defaultSegmentedListItemColorsCached$material3 = colorScheme.getDefaultSegmentedListItemColorsCached$material3();
        if (defaultSegmentedListItemColorsCached$material3 != null) {
            return defaultSegmentedListItemColorsCached$material3;
        }
        ListTokens listTokens = ListTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSegmentedContainerColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemLabelTextColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemLeadingIconColor());
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemTrailingIconColor());
        long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemOverlineColor());
        long jFromToken6 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSupportingTextColor());
        long jFromToken7 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSelectedContainerColor());
        long jFromToken8 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSelectedLabelTextColor());
        long jFromToken9 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSelectedLeadingIconColor());
        long jFromToken10 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSelectedTrailingIconColor());
        long jFromToken11 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSelectedOverlineColor());
        long jFromToken12 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSelectedSupportingTextColor());
        long jFromToken13 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemSegmentedContainerColor());
        long jFromToken14 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemDisabledLabelTextColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken14), Color.m3001getGreenimpl(jFromToken14), Color.m2999getBlueimpl(jFromToken14), listTokens.getItemDisabledLabelTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken14));
        long jFromToken15 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemDisabledLeadingIconColor());
        long jColor2 = ColorKt.Color(Color.m3002getRedimpl(jFromToken15), Color.m3001getGreenimpl(jFromToken15), Color.m2999getBlueimpl(jFromToken15), listTokens.getItemDisabledLeadingIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken15));
        long jFromToken16 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemDisabledTrailingIconColor());
        long jColor3 = ColorKt.Color(Color.m3002getRedimpl(jFromToken16), Color.m3001getGreenimpl(jFromToken16), Color.m2999getBlueimpl(jFromToken16), listTokens.getItemDisabledTrailingIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken16));
        long jFromToken17 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemDisabledOverlineColor());
        long jColor4 = ColorKt.Color(Color.m3002getRedimpl(jFromToken17), Color.m3001getGreenimpl(jFromToken17), Color.m2999getBlueimpl(jFromToken17), listTokens.getItemDisabledOverlineOpacity(), Color.m3000getColorSpaceimpl(jFromToken17));
        long jFromToken18 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemDisabledSupportingTextColor());
        long jColor5 = ColorKt.Color(Color.m3002getRedimpl(jFromToken18), Color.m3001getGreenimpl(jFromToken18), Color.m2999getBlueimpl(jFromToken18), listTokens.getItemDisabledSupportingTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken18));
        ReorderListTokens reorderListTokens = ReorderListTokens.INSTANCE;
        ListItemColors listItemColors = new ListItemColors(jFromToken, jFromToken2, jFromToken3, jFromToken4, jFromToken5, jFromToken6, jFromToken13, jColor, jColor2, jColor3, jColor4, jColor5, jFromToken7, jFromToken8, jFromToken9, jFromToken10, jFromToken11, jFromToken12, ColorSchemeKt.fromToken(colorScheme, reorderListTokens.getItemContainerColor()), ColorSchemeKt.fromToken(colorScheme, reorderListTokens.getItemLabelTextColor()), ColorSchemeKt.fromToken(colorScheme, reorderListTokens.getItemLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, reorderListTokens.getItemTrailingIconColor()), ColorSchemeKt.fromToken(colorScheme, reorderListTokens.getItemOverlineColor()), ColorSchemeKt.fromToken(colorScheme, reorderListTokens.getItemSupportingTextColor()));
        colorScheme.setDefaultSegmentedListItemColorsCached$material3(listItemColors);
        return listItemColors;
    }

    /* renamed from: getElevation-D9Ej5fM, reason: not valid java name */
    public final float m1442getElevationD9Ej5fM() {
        return Elevation;
    }

    /* renamed from: getSegmentedGap-D9Ej5fM, reason: not valid java name */
    public final float m1443getSegmentedGapD9Ej5fM() {
        return SegmentedGap;
    }

    public final Shape getShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-219539551, i, -1, "androidx.compose.material3.ListItemDefaults.<get-shape> (ListItemDefaults.kt:53)");
        }
        Shape value = ShapesKt.getValue(ListTokens.INSTANCE.getItemContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final ListItemColors segmentedColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1088456616, i, -1, "androidx.compose.material3.ListItemDefaults.segmentedColors (ListItemDefaults.kt:224)");
        }
        ListItemColors defaultSegmentedListItemColors$material3 = getDefaultSegmentedListItemColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultSegmentedListItemColors$material3;
    }

    /* renamed from: segmentedColors-LIdIuno, reason: not valid java name */
    public final ListItemColors m1444segmentedColorsLIdIuno(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, Composer composer, int i, int i2, int i3, int i4) {
        long j25;
        long j26;
        long jM3028getUnspecified0d7_KjU = (i4 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i4 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i4 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i4 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i4 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i4 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        long jM3028getUnspecified0d7_KjU7 = (i4 & 64) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j7;
        long jM3028getUnspecified0d7_KjU8 = (i4 & 128) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j8;
        long j27 = jM3028getUnspecified0d7_KjU;
        long jM3028getUnspecified0d7_KjU9 = (i4 & 256) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j9;
        long jM3028getUnspecified0d7_KjU10 = (i4 & 512) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j10;
        long jM3028getUnspecified0d7_KjU11 = (i4 & 1024) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j11;
        long jM3028getUnspecified0d7_KjU12 = (i4 & 2048) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j12;
        long jM3028getUnspecified0d7_KjU13 = (i4 & 4096) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j13;
        long jM3028getUnspecified0d7_KjU14 = (i4 & 8192) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j14;
        long jM3028getUnspecified0d7_KjU15 = (i4 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j15;
        long jM3028getUnspecified0d7_KjU16 = (i4 & 32768) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j16;
        long jM3028getUnspecified0d7_KjU17 = (i4 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j17;
        long jM3028getUnspecified0d7_KjU18 = (i4 & 131072) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j18;
        long jM3028getUnspecified0d7_KjU19 = (i4 & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j19;
        long jM3028getUnspecified0d7_KjU20 = (i4 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j20;
        long jM3028getUnspecified0d7_KjU21 = (i4 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j21;
        long jM3028getUnspecified0d7_KjU22 = (i4 & 2097152) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j22;
        long jM3028getUnspecified0d7_KjU23 = (i4 & 4194304) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j23;
        long jM3028getUnspecified0d7_KjU24 = (i4 & 8388608) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j24;
        if (ComposerKt.isTraceInProgress()) {
            j25 = jM3028getUnspecified0d7_KjU15;
            j26 = jM3028getUnspecified0d7_KjU2;
            ComposerKt.traceEventStart(538921812, i, i2, "androidx.compose.material3.ListItemDefaults.segmentedColors (ListItemDefaults.kt:293)");
        } else {
            j25 = jM3028getUnspecified0d7_KjU15;
            j26 = jM3028getUnspecified0d7_KjU2;
        }
        ListItemColors listItemColorsM1400copyKKJ9vVU = getDefaultSegmentedListItemColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1400copyKKJ9vVU(j27, j26, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM3028getUnspecified0d7_KjU6, jM3028getUnspecified0d7_KjU7, jM3028getUnspecified0d7_KjU8, jM3028getUnspecified0d7_KjU9, jM3028getUnspecified0d7_KjU10, jM3028getUnspecified0d7_KjU11, jM3028getUnspecified0d7_KjU12, jM3028getUnspecified0d7_KjU13, jM3028getUnspecified0d7_KjU14, j25, jM3028getUnspecified0d7_KjU16, jM3028getUnspecified0d7_KjU17, jM3028getUnspecified0d7_KjU18, jM3028getUnspecified0d7_KjU19, jM3028getUnspecified0d7_KjU20, jM3028getUnspecified0d7_KjU21, jM3028getUnspecified0d7_KjU22, jM3028getUnspecified0d7_KjU23, jM3028getUnspecified0d7_KjU24);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return listItemColorsM1400copyKKJ9vVU;
    }

    public final ListItemShapes segmentedShapes(int i, int i2, ListItemShapes listItemShapes, Composer composer, int i3, int i4) {
        if ((i4 & 4) != 0) {
            listItemShapes = shapes(composer, (i3 >> 9) & 14);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1855526817, i3, -1, "androidx.compose.material3.ListItemDefaults.segmentedShapes (ListItemDefaults.kt:429)");
        }
        Shape value = ShapesKt.getValue(ListTokens.INSTANCE.getContainerShape(), composer, 6);
        boolean zChanged = (((6 ^ (i3 & 14)) > 4 && composer.changed(i)) || (i3 & 6) == 4) | ((((i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(i2)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && composer.changed(listItemShapes)) || (i3 & 384) == 256) | composer.changed(value);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            if (i2 != 1) {
                if (i == 0) {
                    Shape shape = listItemShapes.getShape();
                    if ((shape instanceof CornerBasedShape) && (value instanceof CornerBasedShape)) {
                        CornerBasedShape cornerBasedShape = (CornerBasedShape) value;
                        listItemShapes = listItemShapes.copy(CornerBasedShape.copy$default((CornerBasedShape) shape, cornerBasedShape.getTopStart(), cornerBasedShape.getTopEnd(), null, null, 12), listItemShapes.selectedShape, listItemShapes.pressedShape, listItemShapes.focusedShape, listItemShapes.hoveredShape, listItemShapes.draggedShape);
                    }
                } else if (i == i2 - 1) {
                    Shape shape2 = listItemShapes.getShape();
                    if ((shape2 instanceof CornerBasedShape) && (value instanceof CornerBasedShape)) {
                        CornerBasedShape cornerBasedShape2 = (CornerBasedShape) value;
                        listItemShapes = listItemShapes.copy(CornerBasedShape.copy$default((CornerBasedShape) shape2, null, null, cornerBasedShape2.getBottomEnd(), cornerBasedShape2.getBottomStart(), 3), listItemShapes.selectedShape, listItemShapes.pressedShape, listItemShapes.focusedShape, listItemShapes.hoveredShape, listItemShapes.draggedShape);
                    }
                }
            }
            composer.updateRememberedValue(listItemShapes);
            objRememberedValue = listItemShapes;
        }
        ListItemShapes listItemShapes2 = (ListItemShapes) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return listItemShapes2;
    }

    public final ListItemShapes shapes(Shape shape, Shape shape2, Shape shape3, Shape shape4, Shape shape5, Shape shape6, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            shape = null;
        }
        if ((i2 & 2) != 0) {
            shape2 = null;
        }
        if ((i2 & 4) != 0) {
            shape3 = null;
        }
        if ((i2 & 8) != 0) {
            shape4 = null;
        }
        if ((i2 & 16) != 0) {
            shape5 = null;
        }
        if ((i2 & 32) != 0) {
            shape6 = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(867485652, i, -1, "androidx.compose.material3.ListItemDefaults.shapes (ListItemDefaults.kt:405)");
        }
        ListItemShapes listItemShapesCopy = getDefaultListItemShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6)).copy(shape, shape2, shape3, shape4, shape5, shape6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return listItemShapesCopy;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.ui.Alignment.Vertical verticalAlignment(androidx.compose.runtime.Composer r3, int r4) {
        /*
            r2 = this;
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Lf
            r2 = -1
            java.lang.String r0 = "androidx.compose.material3.ListItemDefaults.verticalAlignment (ListItemDefaults.kt:509)"
            r1 = 1840604264(0x6db56468, float:7.0172713E27)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r2, r0)
        Lf:
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            java.lang.Object r2 = r3.consume(r2)
            androidx.compose.ui.unit.Density r2 = (androidx.compose.ui.unit.Density) r2
            boolean r4 = r3.changed(r2)
            java.lang.Object r0 = r3.rememberedValue()
            if (r4 != 0) goto L2b
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r0 != r4) goto L38
        L2b:
            androidx.compose.material3.ListItemDefaults$$ExternalSyntheticLambda0 r0 = new androidx.compose.material3.ListItemDefaults$$ExternalSyntheticLambda0
            r0.<init>()
            r0.f$0 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateRememberedValue(r0)
        L38:
            androidx.compose.ui.Alignment$Vertical r0 = (androidx.compose.ui.Alignment.Vertical) r0
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L43
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L43:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ListItemDefaults.verticalAlignment(androidx.compose.runtime.Composer, int):androidx.compose.ui.Alignment$Vertical");
    }

    public final ListItemShapes shapes(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1568481222, i, -1, "androidx.compose.material3.ListItemDefaults.shapes (ListItemDefaults.kt:382)");
        }
        ListItemShapes defaultListItemShapes$material3 = getDefaultListItemShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultListItemShapes$material3;
    }
}
