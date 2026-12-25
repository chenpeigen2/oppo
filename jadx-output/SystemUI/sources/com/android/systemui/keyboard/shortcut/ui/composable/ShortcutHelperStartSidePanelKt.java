package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DefaultDrawerItemsColor;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.NavigationDrawerItemColors;
import androidx.compose.material3.NavigationDrawerItemDefaults;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.ui.model.IconSource;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShortcutHelperStartSidePanelKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4 */
    public static final void CategoriesPanelTwoPane(List list, ShortcutCategoryType shortcutCategoryType, Function1 function1, Composer composer, int i) {
        ?? StartRestartGroup = composer.startRestartGroup(-787085919);
        int i2 = (StartRestartGroup.changedInstance(list) ? 4 : 2) | i | (StartRestartGroup.changed(shortcutCategoryType) ? 32 : 16) | (StartRestartGroup.changedInstance(function1) ? 256 : 128);
        if (StartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-787085919, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.CategoriesPanelTwoPane (ShortcutHelperStartSidePanel.kt:86)");
            }
            Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(ScrollKt.verticalScroll$default(Modifier.Companion, ScrollKt.rememberScrollState(0, StartRestartGroup, 0, 1), false, 14), 0.0f, Dp.m4514constructorimpl(4.0f), 1, null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), StartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(StartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = StartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(StartRestartGroup, modifierM466paddingVpY3zN4$default);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
            if (StartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            StartRestartGroup.startReusableNode();
            if (StartRestartGroup.getInserting()) {
                StartRestartGroup.createNode(constructor);
            } else {
                StartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(StartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            StartRestartGroup.startReplaceGroup(1166091000);
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                ShortcutCategoryUi shortcutCategoryUi = (ShortcutCategoryUi) list.get(i3);
                String label = shortcutCategoryUi.getLabel();
                IconSource iconSource = shortcutCategoryUi.getIconSource();
                boolean zAreEqual = Intrinsics.areEqual(shortcutCategoryType, shortcutCategoryUi.getType());
                boolean zChangedInstance = ((i2 & 896) == 256) | StartRestartGroup.changedInstance(shortcutCategoryUi);
                ?? RememberedValue = StartRestartGroup.rememberedValue();
                if (zChangedInstance || RememberedValue == Composer.Companion.getEmpty()) {
                    RememberedValue = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda5();
                    RememberedValue.f$0 = function1;
                    RememberedValue.f$1 = shortcutCategoryUi;
                    VarHandle.storeStoreFence();
                    StartRestartGroup.updateRememberedValue(RememberedValue);
                }
                CategoryItemTwoPane(label, iconSource, zAreEqual, (Function0) RememberedValue, null, StartRestartGroup, 64);
            }
            if (ChangeSize$$ExternalSyntheticOutline0.m(StartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            StartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = StartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6 shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6 = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6();
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6.f$0 = list;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6.f$1 = shortcutCategoryType;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6.f$2 = function1;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6);
        }
    }

    public static final void CategoryItemTwoPane(String str, IconSource iconSource, boolean z, Function0 function0, NavigationDrawerItemColors navigationDrawerItemColors, Composer composer, int i) {
        Composer composer2;
        NavigationDrawerItemColors navigationDrawerItemColors2;
        NavigationDrawerItemColors navigationDrawerItemColorsM1509colorsoq7We08;
        Composer composer3;
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-175166660);
        int i3 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changedInstance(iconSource) ? 32 : 16) | (composerStartRestartGroup.changed(z) ? 256 : 128) | (composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024) | 8192;
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                navigationDrawerItemColorsM1509colorsoq7We08 = NavigationDrawerItemDefaults.INSTANCE.m1509colorsoq7We08(0L, Color.Companion.m3027getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 48, 253);
                composer3 = composerStartRestartGroup;
                i2 = i3 & (-57345);
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                i2 = i3 & (-57345);
                composer3 = composerStartRestartGroup;
                navigationDrawerItemColorsM1509colorsoq7We08 = navigationDrawerItemColors;
            }
            composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-175166660, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.CategoryItemTwoPane (ShortcutHelperStartSidePanel.kt:108)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Object objRememberedValue = composer3.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda0();
                composer3.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m493heightInVpY3zN4$default(SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue), Dp.m4514constructorimpl(64.0f), 0.0f, 2, null), 0.0f, 1, null);
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(28.0f));
            int i4 = i2 >> 6;
            DefaultDrawerItemsColor defaultDrawerItemsColor = (DefaultDrawerItemsColor) navigationDrawerItemColorsM1509colorsoq7We08;
            long j = ((Color) defaultDrawerItemsColor.containerColor(z, composer3, i4 & 14).getValue()).value;
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            InteractionsConfig interactionsConfig = new InteractionsConfig(materialTheme.getColorScheme(composer3, 0).m1172getOnSurface0d7_KjU(), materialTheme.getColorScheme(composer3, 0).m1172getOnSurface0d7_KjU(), materialTheme.getColorScheme(composer3, 0).m1185getSecondary0d7_KjU(), Dp.m4514constructorimpl(3.0f), Dp.m4514constructorimpl(2.0f), Dp.m4514constructorimpl(28.0f), Dp.m4514constructorimpl(33.0f), 0.0f, 1536);
            ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1 shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1 = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1();
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1.f$0 = defaultDrawerItemsColor;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1.f$1 = z;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1.f$2 = iconSource;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1.f$3 = str;
            VarHandle.storeStoreFence();
            composer2 = composer3;
            SurfacesKt.m5925SelectableShortcutSurfaceOEDXJ1M(z, function0, modifierFillMaxWidth$default, false, roundedCornerShapeM637RoundedCornerShape0680j_4, j, 0L, 0.0f, 0.0f, null, null, interactionsConfig, ComposableLambdaKt.rememberComposableLambda(1634048937, true, shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1, composer3, 54), composer2, i4 & 126, 384, 1992);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            navigationDrawerItemColors2 = defaultDrawerItemsColor;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            navigationDrawerItemColors2 = navigationDrawerItemColors;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2 shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2 = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2();
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2.f$0 = str;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2.f$1 = iconSource;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2.f$2 = z;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2.f$3 = function0;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2.f$4 = navigationDrawerItemColors2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void StartSidePanel(Function1 function1, Modifier modifier, List<ShortcutCategoryUi> list, Function0 function0, ShortcutCategoryType shortcutCategoryType, Function1 function12, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-263918350);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? composerStartRestartGroup.changed(shortcutCategoryType) : composerStartRestartGroup.changedInstance(shortcutCategoryType) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function12) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-263918350, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.StartSidePanel (ShortcutHelperStartSidePanel.kt:61)");
            }
            ProvidedValue providedValueProvides = CompositionLocalsKt.getLocalDensity().provides(DensityKt.Density(((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).getDensity(), RangesKt___RangesKt.coerceIn(((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).getFontScale(), 1.0f, 1.5f)));
            ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3 shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3 = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3();
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3.f$0 = modifier;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3.f$1 = function1;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3.f$2 = function0;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3.f$3 = list;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3.f$4 = shortcutCategoryType;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3.f$5 = function12;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1840500686, true, shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4 shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4 = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4();
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$0 = function1;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$1 = modifier;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$2 = list;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$3 = function0;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$4 = shortcutCategoryType;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$5 = function12;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4);
        }
    }
}
