package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.material3.tokens.ListTokens;
import androidx.compose.material3.tokens.MenuTokens;
import androidx.compose.material3.tokens.SegmentedMenuTokens;
import androidx.compose.material3.tokens.ShapeTokens;
import androidx.compose.material3.tokens.StandardMenuTokens;
import androidx.compose.material3.tokens.VibrantMenuTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MenuDefaults {
    private static final PaddingValues DropdownMenuGroupContentPadding;
    private static final PaddingValues DropdownMenuGroupLabelHorizontalPadding;
    private static final PaddingValues DropdownMenuItemContentPadding;
    private static final PaddingValues DropdownMenuItemTrailingLabelHorizontalPadding;
    private static final PaddingValues DropdownMenuSelectableItemContentPadding;
    public static final float GroupSpacing;
    private static final PaddingValues HorizontalDividerPadding;
    public static final float LeadingIconSize;
    public static final float TrailingIconSize;
    public static final MenuDefaults INSTANCE = new MenuDefaults();
    public static final float TonalElevation = ElevationTokens.INSTANCE.m2136getLevel0D9Ej5fM();
    public static final float ShadowElevation = MenuTokens.INSTANCE.m2275getContainerElevationD9Ej5fM();

    static {
        SegmentedMenuTokens segmentedMenuTokens = SegmentedMenuTokens.INSTANCE;
        LeadingIconSize = segmentedMenuTokens.m2416getItemLeadingIconSizeD9Ej5fM();
        TrailingIconSize = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? Dp.m4514constructorimpl(24.0f) : segmentedMenuTokens.m2419getItemTrailingIconSizeD9Ej5fM();
        GroupSpacing = segmentedMenuTokens.m2421getSegmentedGapD9Ej5fM();
        HorizontalDividerPadding = PaddingKt.m459PaddingValuesYgX7TsA(Dp.m4514constructorimpl(12.0f), Dp.m4514constructorimpl(2.0f));
        DropdownMenuGroupLabelHorizontalPadding = PaddingKt.m462PaddingValuesa9UjIt4$default(Dp.m4514constructorimpl(12.0f), 0.0f, Dp.m4514constructorimpl(4.0f), 0.0f, 10);
        DropdownMenuItemTrailingLabelHorizontalPadding = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? PaddingKt.m462PaddingValuesa9UjIt4$default(Dp.m4514constructorimpl(0.0f), 0.0f, Dp.m4514constructorimpl(6.0f), 0.0f, 10) : PaddingKt.m458PaddingValues0680j_4(Dp.m4514constructorimpl(0.0f));
        DropdownMenuItemContentPadding = PaddingKt.m459PaddingValuesYgX7TsA(MenuKt.getDropdownMenuItemHorizontalPadding(), Dp.m4514constructorimpl(0.0f));
        float fM4514constructorimpl = Dp.m4514constructorimpl(12.0f);
        DropdownMenuSelectableItemContentPadding = ((Boolean) PrecisionPointer.getShouldUsePrecisionPointerComponentSizing().getValue()).booleanValue() ? PaddingKt.m461PaddingValuesa9UjIt4(Dp.m4514constructorimpl(16.0f), fM4514constructorimpl, Dp.m4514constructorimpl(10.0f), fM4514constructorimpl) : PaddingKt.m459PaddingValuesYgX7TsA(MenuKt.getDropdownMenuItemHorizontalPadding(), fM4514constructorimpl);
        DropdownMenuGroupContentPadding = PaddingKt.m459PaddingValuesYgX7TsA(Dp.m4514constructorimpl(0.0f), MenuKt.getDropdownMenuGroupVerticalPadding());
    }

    public static /* synthetic */ void getDropdownMenuGroupLabelHorizontalPadding$annotations() {
    }

    public static /* synthetic */ void getDropdownMenuItemTrailingLabelHorizontalPadding$annotations() {
    }

    /* renamed from: getGroupSpacing-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m1475getGroupSpacingD9Ej5fM$annotations() {
    }

    public static /* synthetic */ void getHorizontalDividerPadding$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void DropdownMenuItemTrailingLabel(androidx.compose.foundation.layout.PaddingValues r6, kotlin.jvm.functions.Function2 r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
        /*
            r5 = this;
            r0 = -886948382(0xffffffffcb223de2, float:-1.0632674E7)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            r1 = r9 & 6
            if (r1 != 0) goto L1a
            r1 = r10 & 1
            if (r1 != 0) goto L17
            boolean r1 = r8.changed(r6)
            if (r1 == 0) goto L17
            r1 = 4
            goto L18
        L17:
            r1 = 2
        L18:
            r1 = r1 | r9
            goto L1b
        L1a:
            r1 = r9
        L1b:
            r2 = r9 & 48
            if (r2 != 0) goto L2b
            boolean r2 = r8.changedInstance(r7)
            if (r2 == 0) goto L28
            r2 = 32
            goto L2a
        L28:
            r2 = 16
        L2a:
            r1 = r1 | r2
        L2b:
            r2 = r9 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3b
            boolean r2 = r8.changed(r5)
            if (r2 == 0) goto L38
            r2 = 256(0x100, float:3.59E-43)
            goto L3a
        L38:
            r2 = 128(0x80, float:1.8E-43)
        L3a:
            r1 = r1 | r2
        L3b:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            r4 = 1
            if (r2 == r3) goto L44
            r2 = r4
            goto L45
        L44:
            r2 = 0
        L45:
            r3 = r1 & 1
            boolean r2 = r8.shouldExecute(r2, r3)
            if (r2 == 0) goto Laa
            r8.startDefaults()
            r2 = r9 & 1
            if (r2 == 0) goto L65
            boolean r2 = r8.getDefaultsInvalid()
            if (r2 == 0) goto L5b
            goto L65
        L5b:
            r8.skipToGroupEnd()
            r2 = r10 & 1
            if (r2 == 0) goto L6c
        L62:
            r1 = r1 & (-15)
            goto L6c
        L65:
            r2 = r10 & 1
            if (r2 == 0) goto L6c
            androidx.compose.foundation.layout.PaddingValues r6 = androidx.compose.material3.MenuDefaults.DropdownMenuItemTrailingLabelHorizontalPadding
            goto L62
        L6c:
            r8.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L7b
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.MenuDefaults.DropdownMenuItemTrailingLabel (MenuDefaults.kt:357)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L7b:
            androidx.compose.material3.MaterialTheme r0 = androidx.compose.material3.MaterialTheme.INSTANCE
            r1 = 6
            androidx.compose.material3.Typography r0 = r0.getTypography(r8, r1)
            androidx.compose.ui.text.TextStyle r0 = r0.getLabelLarge()
            androidx.compose.material3.MenuDefaults$$ExternalSyntheticLambda0 r1 = new androidx.compose.material3.MenuDefaults$$ExternalSyntheticLambda0
            r1.<init>()
            r1.f$0 = r6
            r1.f$1 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r2 = 54
            r3 = -2074069101(0xffffffff84603793, float:-2.6356592E-36)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r4, r1, r8, r2)
            r2 = 48
            androidx.compose.material3.TextKt.ProvideTextStyle(r0, r1, r8, r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lad
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lad
        Laa:
            r8.skipToGroupEnd()
        Lad:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto Lc8
            androidx.compose.material3.MenuDefaults$$ExternalSyntheticLambda1 r0 = new androidx.compose.material3.MenuDefaults$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r5
            r0.f$1 = r6
            r0.f$2 = r7
            r0.f$3 = r9
            r0.f$4 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateScope(r0)
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MenuDefaults.DropdownMenuItemTrailingLabel(androidx.compose.foundation.layout.PaddingValues, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Label(androidx.compose.ui.Alignment r7, androidx.compose.foundation.layout.PaddingValues r8, kotlin.jvm.functions.Function2 r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MenuDefaults.Label(androidx.compose.ui.Alignment, androidx.compose.foundation.layout.PaddingValues, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    @Deprecated
    public final void LabelWithSupportingText(Function2 function2, Function2 function22, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1578800865);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function22) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1578800865, i2, -1, "androidx.compose.material3.MenuDefaults.LabelWithSupportingText (MenuDefaults.kt:380)");
            }
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextKt.ProvideTextStyle(materialTheme.getTypography(composerStartRestartGroup, 6).getLabelLarge(), function22, composerStartRestartGroup, i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
            TextKt.ProvideTextStyle(materialTheme.getTypography(composerStartRestartGroup, 6).getBodyMedium(), function2, composerStartRestartGroup, (i2 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MenuDefaults$$ExternalSyntheticLambda4 menuDefaults$$ExternalSyntheticLambda4 = new MenuDefaults$$ExternalSyntheticLambda4();
            menuDefaults$$ExternalSyntheticLambda4.f$0 = this;
            menuDefaults$$ExternalSyntheticLambda4.f$1 = function2;
            menuDefaults$$ExternalSyntheticLambda4.f$2 = function22;
            menuDefaults$$ExternalSyntheticLambda4.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(menuDefaults$$ExternalSyntheticLambda4);
        }
    }

    public final long getContainerColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2079969291, i, -1, "androidx.compose.material3.MenuDefaults.<get-containerColor> (MenuDefaults.kt:65)");
        }
        long value = ColorSchemeKt.getValue(MenuTokens.INSTANCE.getContainerColor(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final MenuItemColors getDefaultMenuItemColors$material3(ColorScheme colorScheme) {
        MenuItemColors defaultMenuItemColorsCached$material3 = colorScheme.getDefaultMenuItemColorsCached$material3();
        if (defaultMenuItemColorsCached$material3 != null) {
            return defaultMenuItemColorsCached$material3;
        }
        ListTokens listTokens = ListTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemLabelTextColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemLeadingIconColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemTrailingIconColor());
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemDisabledLabelTextColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken4), Color.m3001getGreenimpl(jFromToken4), Color.m2999getBlueimpl(jFromToken4), listTokens.getItemDisabledLabelTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken4));
        long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemDisabledLeadingIconColor());
        long jColor2 = ColorKt.Color(Color.m3002getRedimpl(jFromToken5), Color.m3001getGreenimpl(jFromToken5), Color.m2999getBlueimpl(jFromToken5), listTokens.getItemDisabledLeadingIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken5));
        long jFromToken6 = ColorSchemeKt.fromToken(colorScheme, listTokens.getItemDisabledTrailingIconColor());
        MenuItemColors menuItemColors = new MenuItemColors(jFromToken, jFromToken2, jFromToken3, jColor, jColor2, ColorKt.Color(Color.m3002getRedimpl(jFromToken6), Color.m3001getGreenimpl(jFromToken6), Color.m2999getBlueimpl(jFromToken6), listTokens.getItemDisabledTrailingIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken6)));
        colorScheme.setDefaultMenuItemColorsCached$material3(menuItemColors);
        return menuItemColors;
    }

    public final MenuGroupShapes getDefaultMenuLeadingGroupShapes$material3(Shapes shapes) {
        MenuGroupShapes defaultMenuLeadingGroupShapesCached$material3 = shapes.getDefaultMenuLeadingGroupShapesCached$material3();
        if (defaultMenuLeadingGroupShapesCached$material3 != null) {
            return defaultMenuLeadingGroupShapesCached$material3;
        }
        ShapeTokens shapeTokens = ShapeTokens.INSTANCE;
        MenuGroupShapes menuGroupShapes = new MenuGroupShapes(new RoundedCornerShape(shapeTokens.getCornerValueLarge(), shapeTokens.getCornerValueLarge(), shapeTokens.getCornerValueSmall(), shapeTokens.getCornerValueSmall()), ShapesKt.fromToken(shapes, SegmentedMenuTokens.INSTANCE.getInactiveContainerShape()));
        shapes.setDefaultMenuLeadingGroupShapesCached$material3(menuGroupShapes);
        return menuGroupShapes;
    }

    public final MenuItemShapes getDefaultMenuLeadingItemShapes$material3(Shapes shapes) {
        MenuItemShapes defaultMenuLeadingItemShapesCached$material3 = shapes.getDefaultMenuLeadingItemShapesCached$material3();
        if (defaultMenuLeadingItemShapesCached$material3 != null) {
            return defaultMenuLeadingItemShapesCached$material3;
        }
        ShapeTokens shapeTokens = ShapeTokens.INSTANCE;
        MenuItemShapes menuItemShapes = new MenuItemShapes(new RoundedCornerShape(shapeTokens.getCornerValueMedium(), shapeTokens.getCornerValueMedium(), shapeTokens.getCornerValueExtraSmall(), shapeTokens.getCornerValueExtraSmall()), ShapesKt.fromToken(shapes, SegmentedMenuTokens.INSTANCE.getItemSelectedShape()));
        shapes.setDefaultMenuLeadingItemShapesCached$material3(menuItemShapes);
        return menuItemShapes;
    }

    public final MenuGroupShapes getDefaultMenuMiddleGroupShapes$material3(Shapes shapes) {
        MenuGroupShapes defaultMenuMiddleGroupShapesCached$material3 = shapes.getDefaultMenuMiddleGroupShapesCached$material3();
        if (defaultMenuMiddleGroupShapesCached$material3 != null) {
            return defaultMenuMiddleGroupShapesCached$material3;
        }
        SegmentedMenuTokens segmentedMenuTokens = SegmentedMenuTokens.INSTANCE;
        MenuGroupShapes menuGroupShapes = new MenuGroupShapes(ShapesKt.fromToken(shapes, segmentedMenuTokens.getGroupShape()), ShapesKt.fromToken(shapes, segmentedMenuTokens.getInactiveContainerShape()));
        shapes.setDefaultMenuMiddleGroupShapesCached$material3(menuGroupShapes);
        return menuGroupShapes;
    }

    public final MenuItemShapes getDefaultMenuMiddleItemShapes$material3(Shapes shapes) {
        MenuItemShapes defaultMenuMiddleItemShapesCached$material3 = shapes.getDefaultMenuMiddleItemShapesCached$material3();
        if (defaultMenuMiddleItemShapesCached$material3 != null) {
            return defaultMenuMiddleItemShapesCached$material3;
        }
        SegmentedMenuTokens segmentedMenuTokens = SegmentedMenuTokens.INSTANCE;
        MenuItemShapes menuItemShapes = new MenuItemShapes(ShapesKt.fromToken(shapes, segmentedMenuTokens.getItemShape()), ShapesKt.fromToken(shapes, segmentedMenuTokens.getItemSelectedShape()));
        shapes.setDefaultMenuMiddleItemShapesCached$material3(menuItemShapes);
        return menuItemShapes;
    }

    public final MenuItemColors getDefaultMenuSelectableItemColors$material3(ColorScheme colorScheme) {
        MenuItemColors defaultMenuSelectableItemColorsCached$material3 = colorScheme.getDefaultMenuSelectableItemColorsCached$material3();
        if (defaultMenuSelectableItemColorsCached$material3 != null) {
            return defaultMenuSelectableItemColorsCached$material3;
        }
        StandardMenuTokens standardMenuTokens = StandardMenuTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, standardMenuTokens.getItemLabelTextColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, standardMenuTokens.getContainerColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, standardMenuTokens.getItemLeadingIconColor());
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, standardMenuTokens.getItemTrailingIconColor());
        long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, standardMenuTokens.getItemDisabledLabelTextColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken5), Color.m3001getGreenimpl(jFromToken5), Color.m2999getBlueimpl(jFromToken5), standardMenuTokens.getItemDisabledLabelTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken5));
        long jFromToken6 = ColorSchemeKt.fromToken(colorScheme, standardMenuTokens.getItemDisabledLeadingIconColor());
        long jColor2 = ColorKt.Color(Color.m3002getRedimpl(jFromToken6), Color.m3001getGreenimpl(jFromToken6), Color.m2999getBlueimpl(jFromToken6), standardMenuTokens.getItemDisabledLeadingIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken6));
        long jFromToken7 = ColorSchemeKt.fromToken(colorScheme, standardMenuTokens.getItemDisabledTrailingIconColor());
        MenuItemColors menuItemColors = new MenuItemColors(jFromToken, jFromToken3, jFromToken4, jColor, jColor2, ColorKt.Color(Color.m3002getRedimpl(jFromToken7), Color.m3001getGreenimpl(jFromToken7), Color.m2999getBlueimpl(jFromToken7), standardMenuTokens.getItemDisabledTrailingIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken7)), jFromToken2, ColorSchemeKt.fromToken(colorScheme, standardMenuTokens.getContainerColor()), ColorSchemeKt.fromToken(colorScheme, standardMenuTokens.getItemSelectedLabelTextColor()), ColorSchemeKt.fromToken(colorScheme, standardMenuTokens.getItemSelectedLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, standardMenuTokens.getItemSelectedTrailingIconColor()), ColorSchemeKt.fromToken(colorScheme, standardMenuTokens.getItemSelectedContainerColor()));
        colorScheme.setDefaultMenuSelectableItemColorsCached$material3(menuItemColors);
        return menuItemColors;
    }

    public final MenuItemColors getDefaultMenuSelectableItemVibrantColors$material3(ColorScheme colorScheme) {
        MenuItemColors defaultMenuSelectableItemVibrantColorsCached$material3 = colorScheme.getDefaultMenuSelectableItemVibrantColorsCached$material3();
        if (defaultMenuSelectableItemVibrantColorsCached$material3 != null) {
            return defaultMenuSelectableItemVibrantColorsCached$material3;
        }
        VibrantMenuTokens vibrantMenuTokens = VibrantMenuTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, vibrantMenuTokens.getItemLabelTextColor());
        long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, vibrantMenuTokens.getContainerColor());
        long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, vibrantMenuTokens.getItemLeadingIconColor());
        long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, vibrantMenuTokens.getItemTrailingIconColor());
        long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, vibrantMenuTokens.getItemDisabledLabelTextColor());
        long jColor = ColorKt.Color(Color.m3002getRedimpl(jFromToken5), Color.m3001getGreenimpl(jFromToken5), Color.m2999getBlueimpl(jFromToken5), vibrantMenuTokens.getItemDisabledLabelTextOpacity(), Color.m3000getColorSpaceimpl(jFromToken5));
        long jFromToken6 = ColorSchemeKt.fromToken(colorScheme, vibrantMenuTokens.getItemDisabledLeadingIconColor());
        long jColor2 = ColorKt.Color(Color.m3002getRedimpl(jFromToken6), Color.m3001getGreenimpl(jFromToken6), Color.m2999getBlueimpl(jFromToken6), vibrantMenuTokens.getItemDisabledLeadingIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken6));
        long jFromToken7 = ColorSchemeKt.fromToken(colorScheme, vibrantMenuTokens.getItemDisabledTrailingIconColor());
        MenuItemColors menuItemColors = new MenuItemColors(jFromToken, jFromToken3, jFromToken4, jColor, jColor2, ColorKt.Color(Color.m3002getRedimpl(jFromToken7), Color.m3001getGreenimpl(jFromToken7), Color.m2999getBlueimpl(jFromToken7), vibrantMenuTokens.getItemDisabledTrailingIconOpacity(), Color.m3000getColorSpaceimpl(jFromToken7)), jFromToken2, ColorSchemeKt.fromToken(colorScheme, vibrantMenuTokens.getContainerColor()), ColorSchemeKt.fromToken(colorScheme, vibrantMenuTokens.getItemSelectedLabelTextColor()), ColorSchemeKt.fromToken(colorScheme, vibrantMenuTokens.getItemSelectedLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, vibrantMenuTokens.getItemSelectedTrailingIconColor()), ColorSchemeKt.fromToken(colorScheme, vibrantMenuTokens.getItemSelectedContainerColor()));
        colorScheme.setDefaultMenuSelectableItemVibrantColorsCached$material3(menuItemColors);
        return menuItemColors;
    }

    public final MenuGroupShapes getDefaultMenuStandaloneGroupShapes$material3(Shapes shapes) {
        MenuGroupShapes defaultMenuStandaloneGroupShapesCached$material3 = shapes.getDefaultMenuStandaloneGroupShapesCached$material3();
        if (defaultMenuStandaloneGroupShapesCached$material3 != null) {
            return defaultMenuStandaloneGroupShapesCached$material3;
        }
        SegmentedMenuTokens segmentedMenuTokens = SegmentedMenuTokens.INSTANCE;
        MenuGroupShapes menuGroupShapes = new MenuGroupShapes(ShapesKt.fromToken(shapes, segmentedMenuTokens.getContainerShape()), ShapesKt.fromToken(shapes, segmentedMenuTokens.getInactiveContainerShape()));
        shapes.setDefaultMenuStandaloneGroupShapesCached$material3(menuGroupShapes);
        return menuGroupShapes;
    }

    public final MenuItemShapes getDefaultMenuStandaloneItemShapes$material3(Shapes shapes) {
        MenuItemShapes defaultMenuStandaloneItemShapesCached$material3 = shapes.getDefaultMenuStandaloneItemShapesCached$material3();
        if (defaultMenuStandaloneItemShapesCached$material3 != null) {
            return defaultMenuStandaloneItemShapesCached$material3;
        }
        SegmentedMenuTokens segmentedMenuTokens = SegmentedMenuTokens.INSTANCE;
        MenuItemShapes menuItemShapes = new MenuItemShapes(ShapesKt.fromToken(shapes, segmentedMenuTokens.getItemShape()), ShapesKt.fromToken(shapes, segmentedMenuTokens.getItemSelectedShape()));
        shapes.setDefaultMenuStandaloneItemShapesCached$material3(menuItemShapes);
        return menuItemShapes;
    }

    public final MenuGroupShapes getDefaultMenuTrailingGroupShapes$material3(Shapes shapes) {
        MenuGroupShapes defaultMenuTrailingGroupShapesCached$material3 = shapes.getDefaultMenuTrailingGroupShapesCached$material3();
        if (defaultMenuTrailingGroupShapesCached$material3 != null) {
            return defaultMenuTrailingGroupShapesCached$material3;
        }
        ShapeTokens shapeTokens = ShapeTokens.INSTANCE;
        MenuGroupShapes menuGroupShapes = new MenuGroupShapes(new RoundedCornerShape(shapeTokens.getCornerValueSmall(), shapeTokens.getCornerValueSmall(), shapeTokens.getCornerValueLarge(), shapeTokens.getCornerValueLarge()), ShapesKt.fromToken(shapes, SegmentedMenuTokens.INSTANCE.getInactiveContainerShape()));
        shapes.setDefaultMenuTrailingGroupShapesCached$material3(menuGroupShapes);
        return menuGroupShapes;
    }

    public final MenuItemShapes getDefaultMenuTrailingItemShapes$material3(Shapes shapes) {
        MenuItemShapes defaultMenuTrailingItemShapesCached$material3 = shapes.getDefaultMenuTrailingItemShapesCached$material3();
        if (defaultMenuTrailingItemShapesCached$material3 != null) {
            return defaultMenuTrailingItemShapesCached$material3;
        }
        ShapeTokens shapeTokens = ShapeTokens.INSTANCE;
        MenuItemShapes menuItemShapes = new MenuItemShapes(new RoundedCornerShape(shapeTokens.getCornerValueExtraSmall(), shapeTokens.getCornerValueExtraSmall(), shapeTokens.getCornerValueMedium(), shapeTokens.getCornerValueMedium()), ShapesKt.fromToken(shapes, SegmentedMenuTokens.INSTANCE.getItemSelectedShape()));
        shapes.setDefaultMenuTrailingItemShapesCached$material3(menuItemShapes);
        return menuItemShapes;
    }

    public final PaddingValues getDropdownMenuGroupContentPadding() {
        return DropdownMenuGroupContentPadding;
    }

    public final PaddingValues getDropdownMenuGroupLabelHorizontalPadding() {
        return DropdownMenuGroupLabelHorizontalPadding;
    }

    public final PaddingValues getDropdownMenuItemContentPadding() {
        return DropdownMenuItemContentPadding;
    }

    public final PaddingValues getDropdownMenuItemTrailingLabelHorizontalPadding() {
        return DropdownMenuItemTrailingLabelHorizontalPadding;
    }

    public final PaddingValues getDropdownMenuSelectableItemContentPadding() {
        return DropdownMenuSelectableItemContentPadding;
    }

    /* renamed from: getGroupSpacing-D9Ej5fM, reason: not valid java name */
    public final float m1476getGroupSpacingD9Ej5fM() {
        return GroupSpacing;
    }

    public final long getGroupStandardContainerColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1413243877, i, -1, "androidx.compose.material3.MenuDefaults.<get-groupStandardContainerColor> (MenuDefaults.kt:78)");
        }
        long value = ColorSchemeKt.getValue(StandardMenuTokens.INSTANCE.getContainerColor(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final long getGroupVibrantContainerColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1621528555, i, -1, "androidx.compose.material3.MenuDefaults.<get-groupVibrantContainerColor> (MenuDefaults.kt:91)");
        }
        long value = ColorSchemeKt.getValue(VibrantMenuTokens.INSTANCE.getContainerColor(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final PaddingValues getHorizontalDividerPadding() {
        return HorizontalDividerPadding;
    }

    public final Shape getInactiveGroupShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(823797139, i, -1, "androidx.compose.material3.MenuDefaults.<get-inactiveGroupShape> (MenuDefaults.kt:169)");
        }
        Shape value = ShapesKt.getValue(SegmentedMenuTokens.INSTANCE.getInactiveContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getLeadingGroupShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1396735891, i, -1, "androidx.compose.material3.MenuDefaults.<get-leadingGroupShape> (MenuDefaults.kt:98)");
        }
        ShapeTokens shapeTokens = ShapeTokens.INSTANCE;
        RoundedCornerShape roundedCornerShape = new RoundedCornerShape(shapeTokens.getCornerValueLarge(), shapeTokens.getCornerValueLarge(), shapeTokens.getCornerValueSmall(), shapeTokens.getCornerValueSmall());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return roundedCornerShape;
    }

    /* renamed from: getLeadingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1477getLeadingIconSizeD9Ej5fM() {
        return LeadingIconSize;
    }

    public final Shape getLeadingItemShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1207397875, i, -1, "androidx.compose.material3.MenuDefaults.<get-leadingItemShape> (MenuDefaults.kt:127)");
        }
        ShapeTokens shapeTokens = ShapeTokens.INSTANCE;
        RoundedCornerShape roundedCornerShape = new RoundedCornerShape(shapeTokens.getCornerValueMedium(), shapeTokens.getCornerValueMedium(), shapeTokens.getCornerValueExtraSmall(), shapeTokens.getCornerValueExtraSmall());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return roundedCornerShape;
    }

    public final Shape getMiddleGroupShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1680742419, i, -1, "androidx.compose.material3.MenuDefaults.<get-middleGroupShape> (MenuDefaults.kt:108)");
        }
        Shape value = ShapesKt.getValue(SegmentedMenuTokens.INSTANCE.getGroupShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getMiddleItemShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-828031119, i, -1, "androidx.compose.material3.MenuDefaults.<get-middleItemShape> (MenuDefaults.kt:137)");
        }
        Shape value = ShapesKt.getValue(SegmentedMenuTokens.INSTANCE.getItemShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getSelectedItemShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(642731453, i, -1, "androidx.compose.material3.MenuDefaults.<get-selectedItemShape> (MenuDefaults.kt:159)");
        }
        Shape value = ShapesKt.getValue(SegmentedMenuTokens.INSTANCE.getItemSelectedShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getShadowElevation-D9Ej5fM, reason: not valid java name */
    public final float m1478getShadowElevationD9Ej5fM() {
        return ShadowElevation;
    }

    public final Shape getShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1323260959, i, -1, "androidx.compose.material3.MenuDefaults.<get-shape> (MenuDefaults.kt:61)");
        }
        Shape value = ShapesKt.getValue(MenuTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getStandaloneGroupShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(555378067, i, -1, "androidx.compose.material3.MenuDefaults.<get-standaloneGroupShape> (MenuDefaults.kt:164)");
        }
        Shape value = ShapesKt.getValue(SegmentedMenuTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final Shape getStandaloneItemShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1501278127, i, -1, "androidx.compose.material3.MenuDefaults.<get-standaloneItemShape> (MenuDefaults.kt:154)");
        }
        Shape middleItemShape = getMiddleItemShape(composer, i & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return middleItemShape;
    }

    /* renamed from: getTonalElevation-D9Ej5fM, reason: not valid java name */
    public final float m1479getTonalElevationD9Ej5fM() {
        return TonalElevation;
    }

    public final Shape getTrailingGroupShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(190977843, i, -1, "androidx.compose.material3.MenuDefaults.<get-trailingGroupShape> (MenuDefaults.kt:115)");
        }
        ShapeTokens shapeTokens = ShapeTokens.INSTANCE;
        RoundedCornerShape roundedCornerShape = new RoundedCornerShape(shapeTokens.getCornerValueSmall(), shapeTokens.getCornerValueSmall(), shapeTokens.getCornerValueLarge(), shapeTokens.getCornerValueLarge());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return roundedCornerShape;
    }

    /* renamed from: getTrailingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1480getTrailingIconSizeD9Ej5fM() {
        return TrailingIconSize;
    }

    public final Shape getTrailingItemShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(159265919, i, -1, "androidx.compose.material3.MenuDefaults.<get-trailingItemShape> (MenuDefaults.kt:144)");
        }
        ShapeTokens shapeTokens = ShapeTokens.INSTANCE;
        RoundedCornerShape roundedCornerShape = new RoundedCornerShape(shapeTokens.getCornerValueExtraSmall(), shapeTokens.getCornerValueExtraSmall(), shapeTokens.getCornerValueMedium(), shapeTokens.getCornerValueMedium());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return roundedCornerShape;
    }

    public final MenuGroupShapes groupShape(int i, int i2, Composer composer, int i3) {
        MenuGroupShapes defaultMenuMiddleGroupShapes$material3;
        composer.startReplaceGroup(169026395);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(169026395, i3, -1, "androidx.compose.material3.MenuDefaults.groupShape (MenuDefaults.kt:194)");
        }
        if (i2 == 1) {
            composer.startReplaceGroup(1763746483);
            MenuGroupShapes defaultMenuStandaloneGroupShapes$material3 = getDefaultMenuStandaloneGroupShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return defaultMenuStandaloneGroupShapes$material3;
        }
        composer.startReplaceGroup(1763827207);
        composer.endReplaceGroup();
        if (i == 0) {
            composer.startReplaceGroup(-774384072);
            defaultMenuMiddleGroupShapes$material3 = getDefaultMenuLeadingGroupShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
            composer.endReplaceGroup();
        } else if (i == i2 - 1) {
            composer.startReplaceGroup(-774381639);
            defaultMenuMiddleGroupShapes$material3 = getDefaultMenuTrailingGroupShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-774379337);
            defaultMenuMiddleGroupShapes$material3 = getDefaultMenuMiddleGroupShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return defaultMenuMiddleGroupShapes$material3;
    }

    public final MenuGroupShapes groupShapes(Shape shape, Shape shape2, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            shape = null;
        }
        if ((i2 & 2) != 0) {
            shape2 = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1616512324, i, -1, "androidx.compose.material3.MenuDefaults.groupShapes (MenuDefaults.kt:284)");
        }
        MenuGroupShapes menuGroupShapesCopy = getDefaultMenuStandaloneGroupShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6)).copy(shape, shape2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return menuGroupShapesCopy;
    }

    public final MenuItemColors itemColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1208055030, i, -1, "androidx.compose.material3.MenuDefaults.itemColors (MenuDefaults.kt:233)");
        }
        MenuItemColors defaultMenuItemColors$material3 = getDefaultMenuItemColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultMenuItemColors$material3;
    }

    /* renamed from: itemColors-5tl4gsc, reason: not valid java name */
    public final MenuItemColors m1481itemColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        long jM3028getUnspecified0d7_KjU = (i2 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i2 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-234858382, i, -1, "androidx.compose.material3.MenuDefaults.itemColors (MenuDefaults.kt:411)");
        }
        MenuItemColors menuItemColorsM1491copytNS2XkQ = getDefaultMenuItemColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1491copytNS2XkQ(jM3028getUnspecified0d7_KjU, jM3028getUnspecified0d7_KjU2, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, jM3028getUnspecified0d7_KjU6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return menuItemColorsM1491copytNS2XkQ;
    }

    public final MenuItemShapes itemShape(int i, int i2, Composer composer, int i3) {
        MenuItemShapes defaultMenuMiddleItemShapes$material3;
        composer.startReplaceGroup(-1676944645);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1676944645, i3, -1, "androidx.compose.material3.MenuDefaults.itemShape (MenuDefaults.kt:217)");
        }
        if (i2 == 1) {
            composer.startReplaceGroup(1201749812);
            MenuItemShapes defaultMenuStandaloneItemShapes$material3 = getDefaultMenuStandaloneItemShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return defaultMenuStandaloneItemShapes$material3;
        }
        composer.startReplaceGroup(1201829575);
        composer.endReplaceGroup();
        if (i == 0) {
            composer.startReplaceGroup(-931060361);
            defaultMenuMiddleItemShapes$material3 = getDefaultMenuLeadingItemShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
            composer.endReplaceGroup();
        } else if (i == i2 - 1) {
            composer.startReplaceGroup(-931057960);
            defaultMenuMiddleItemShapes$material3 = getDefaultMenuTrailingItemShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-931055690);
            defaultMenuMiddleItemShapes$material3 = getDefaultMenuMiddleItemShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return defaultMenuMiddleItemShapes$material3;
    }

    public final MenuItemShapes itemShapes(Shape shape, Shape shape2, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            shape = null;
        }
        if ((i2 & 2) != 0) {
            shape2 = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-402947630, i, -1, "androidx.compose.material3.MenuDefaults.itemShapes (MenuDefaults.kt:250)");
        }
        MenuItemShapes menuItemShapesCopy = getDefaultMenuStandaloneItemShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6)).copy(shape, shape2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return menuItemShapesCopy;
    }

    /* renamed from: selectableItemColors-HlaysQ4, reason: not valid java name */
    public final MenuItemColors m1482selectableItemColorsHlaysQ4(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, Composer composer, int i, int i2, int i3) {
        long j12;
        long j13;
        long jM3028getUnspecified0d7_KjU = (i3 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i3 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i3 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i3 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i3 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i3 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        long jM3028getUnspecified0d7_KjU7 = (i3 & 64) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j7;
        long jM3028getUnspecified0d7_KjU8 = (i3 & 128) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j8;
        long j14 = jM3028getUnspecified0d7_KjU;
        long jM3028getUnspecified0d7_KjU9 = (i3 & 256) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j9;
        long jM3028getUnspecified0d7_KjU10 = (i3 & 512) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j10;
        long jM3028getUnspecified0d7_KjU11 = (i3 & 1024) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j11;
        if (ComposerKt.isTraceInProgress()) {
            j12 = jM3028getUnspecified0d7_KjU10;
            j13 = jM3028getUnspecified0d7_KjU2;
            ComposerKt.traceEventStart(205867483, i, i2, "androidx.compose.material3.MenuDefaults.selectableItemColors (MenuDefaults.kt:457)");
        } else {
            j12 = jM3028getUnspecified0d7_KjU10;
            j13 = jM3028getUnspecified0d7_KjU2;
        }
        MenuItemColors defaultMenuSelectableItemColors$material3 = getDefaultMenuSelectableItemColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        MenuItemColors menuItemColorsM1490copy2qZNXz8 = defaultMenuSelectableItemColors$material3.m1490copy2qZNXz8(j14, j13, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, defaultMenuSelectableItemColors$material3.disabledContainerColor, jM3028getUnspecified0d7_KjU6, jM3028getUnspecified0d7_KjU7, jM3028getUnspecified0d7_KjU9, jM3028getUnspecified0d7_KjU8, j12, jM3028getUnspecified0d7_KjU11);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return menuItemColorsM1490copy2qZNXz8;
    }

    /* renamed from: selectableItemVibrantColors-HlaysQ4, reason: not valid java name */
    public final MenuItemColors m1483selectableItemVibrantColorsHlaysQ4(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, Composer composer, int i, int i2, int i3) {
        long j12;
        long j13;
        long jM3028getUnspecified0d7_KjU = (i3 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j;
        long jM3028getUnspecified0d7_KjU2 = (i3 & 2) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j2;
        long jM3028getUnspecified0d7_KjU3 = (i3 & 4) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j3;
        long jM3028getUnspecified0d7_KjU4 = (i3 & 8) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j4;
        long jM3028getUnspecified0d7_KjU5 = (i3 & 16) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j5;
        long jM3028getUnspecified0d7_KjU6 = (i3 & 32) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j6;
        long jM3028getUnspecified0d7_KjU7 = (i3 & 64) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j7;
        long jM3028getUnspecified0d7_KjU8 = (i3 & 128) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j8;
        long j14 = jM3028getUnspecified0d7_KjU;
        long jM3028getUnspecified0d7_KjU9 = (i3 & 256) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j9;
        long jM3028getUnspecified0d7_KjU10 = (i3 & 512) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j10;
        long jM3028getUnspecified0d7_KjU11 = (i3 & 1024) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : j11;
        if (ComposerKt.isTraceInProgress()) {
            j12 = jM3028getUnspecified0d7_KjU10;
            j13 = jM3028getUnspecified0d7_KjU2;
            ComposerKt.traceEventStart(1727700721, i, i2, "androidx.compose.material3.MenuDefaults.selectableItemVibrantColors (MenuDefaults.kt:508)");
        } else {
            j12 = jM3028getUnspecified0d7_KjU10;
            j13 = jM3028getUnspecified0d7_KjU2;
        }
        MenuItemColors defaultMenuSelectableItemVibrantColors$material3 = getDefaultMenuSelectableItemVibrantColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        MenuItemColors menuItemColorsM1490copy2qZNXz8 = defaultMenuSelectableItemVibrantColors$material3.m1490copy2qZNXz8(j14, j13, jM3028getUnspecified0d7_KjU3, jM3028getUnspecified0d7_KjU4, jM3028getUnspecified0d7_KjU5, defaultMenuSelectableItemVibrantColors$material3.disabledContainerColor, jM3028getUnspecified0d7_KjU6, jM3028getUnspecified0d7_KjU7, jM3028getUnspecified0d7_KjU9, jM3028getUnspecified0d7_KjU8, j12, jM3028getUnspecified0d7_KjU11);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return menuItemColorsM1490copy2qZNXz8;
    }

    public final MenuGroupShapes groupShapes(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1317759024, i, -1, "androidx.compose.material3.MenuDefaults.groupShapes (MenuDefaults.kt:298)");
        }
        MenuGroupShapes defaultMenuStandaloneGroupShapes$material3 = getDefaultMenuStandaloneGroupShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultMenuStandaloneGroupShapes$material3;
    }

    public final MenuItemShapes itemShapes(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-67210362, i, -1, "androidx.compose.material3.MenuDefaults.itemShapes (MenuDefaults.kt:267)");
        }
        MenuItemShapes defaultMenuStandaloneItemShapes$material3 = getDefaultMenuStandaloneItemShapes$material3(MaterialTheme.INSTANCE.getShapes(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultMenuStandaloneItemShapes$material3;
    }
}
