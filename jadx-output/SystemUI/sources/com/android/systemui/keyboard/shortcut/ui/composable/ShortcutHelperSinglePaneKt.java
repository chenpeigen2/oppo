package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import com.google.protobuf.DescriptorProtos;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShortcutHelperSinglePaneKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    public static final void CategoriesPanelSinglePane(ShortcutsUiState.Active active, ShortcutCategoryType shortcutCategoryType, Function1 function1, Composer composer, int i) {
        int i2;
        ?? StartRestartGroup = composer.startRestartGroup(-1218050284);
        if ((i & 6) == 0) {
            i2 = (StartRestartGroup.changedInstance(active) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? StartRestartGroup.changed(shortcutCategoryType) : StartRestartGroup.changedInstance(shortcutCategoryType) ? 32 : 16;
        }
        int i3 = 256;
        if ((i & 384) == 0) {
            i2 |= StartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        int i4 = i2;
        if (StartRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1218050284, i4, -1, "com.android.systemui.keyboard.shortcut.ui.composable.CategoriesPanelSinglePane (ShortcutHelperSinglePane.kt:99)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM384spacedBy0680j_4 = Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(2.0f));
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM384spacedBy0680j_4, Alignment.Companion.getStart(), StartRestartGroup, 6);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(StartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = StartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(StartRestartGroup, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            StartRestartGroup.startReplaceGroup(1323981732);
            List<ShortcutCategoryUi> shortcutCategories = active.getShortcutCategories();
            int size = shortcutCategories.size();
            int i5 = 0;
            while (i5 < size) {
                ShortcutCategoryUi shortcutCategoryUi = shortcutCategories.get(i5);
                boolean zAreEqual = Intrinsics.areEqual(shortcutCategoryType, shortcutCategoryUi.getType());
                Shape singlePaneSingleCategory = active.getShortcutCategories().size() == 1 ? ShortcutHelperSinglePane$Shapes.INSTANCE.getSinglePaneSingleCategory() : i5 == 0 ? ShortcutHelperSinglePane$Shapes.INSTANCE.getSinglePaneFirstCategory() : i5 == CollectionsKt__CollectionsKt.getLastIndex(active.getShortcutCategories()) ? ShortcutHelperSinglePane$Shapes.INSTANCE.getSinglePaneLastCategory() : ShortcutHelperSinglePane$Shapes.INSTANCE.getSinglePaneCategory();
                int i6 = size;
                String searchQuery = active.getSearchQuery();
                boolean zChanged = ((i4 & 896) == i3) | StartRestartGroup.changed(zAreEqual) | StartRestartGroup.changedInstance(shortcutCategoryUi);
                ?? RememberedValue = StartRestartGroup.rememberedValue();
                if (zChanged || RememberedValue == Composer.Companion.getEmpty()) {
                    RememberedValue = new ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda6();
                    RememberedValue.f$0 = function1;
                    RememberedValue.f$1 = zAreEqual;
                    RememberedValue.f$2 = shortcutCategoryUi;
                    VarHandle.storeStoreFence();
                    StartRestartGroup.updateRememberedValue(RememberedValue);
                }
                CategoryItemSinglePane(searchQuery, shortcutCategoryUi, zAreEqual, (Function0) RememberedValue, singlePaneSingleCategory, StartRestartGroup, 0);
                i5++;
                size = i6;
                i3 = 256;
            }
            if (ChangeSize$$ExternalSyntheticOutline0.m(StartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            StartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = StartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda7 shortcutHelperSinglePaneKt$$ExternalSyntheticLambda7 = new ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda7();
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda7.f$0 = active;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda7.f$1 = shortcutCategoryType;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda7.f$2 = function1;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda7.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSinglePaneKt$$ExternalSyntheticLambda7);
        }
    }

    public static final void CategoryItemSinglePane(String str, ShortcutCategoryUi shortcutCategoryUi, boolean z, Function0 function0, Shape shape, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2028162576);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changedInstance(shortcutCategoryUi) ? 32 : 16) | (composerStartRestartGroup.changed(z) ? 256 : 128) | (composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024) | (composerStartRestartGroup.changed(shape) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192);
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2028162576, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.CategoryItemSinglePane (ShortcutHelperSinglePane.kt:139)");
            }
            long jM1190getSurfaceBright0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1190getSurfaceBright0d7_KjU();
            ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda8 shortcutHelperSinglePaneKt$$ExternalSyntheticLambda8 = new ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda8();
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda8.f$0 = z;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda8.f$1 = shortcutCategoryUi;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda8.f$2 = str;
            VarHandle.storeStoreFence();
            composer2 = composerStartRestartGroup;
            SurfaceKt.m1641Surfaceo_FOJdg(function0, null, false, shape, jM1190getSurfaceBright0d7_KjU, 0L, 0.0f, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(-1254134789, true, shortcutHelperSinglePaneKt$$ExternalSyntheticLambda8, composerStartRestartGroup, 54), composer2, ((i2 >> 9) & 14) | ((i2 >> 3) & 7168), 6, DescriptorProtos.Edition.EDITION_PROTO2_VALUE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda9 shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9 = new ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda9();
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9.f$0 = str;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9.f$1 = shortcutCategoryUi;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9.f$2 = z;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9.f$3 = function0;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9.f$4 = shape;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RotatingExpandCollapseIcon(boolean r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            r0 = 462550145(0x1b91f481, float:2.4146245E-22)
            androidx.compose.runtime.Composer r6 = r11.startRestartGroup(r0)
            boolean r11 = r6.changed(r10)
            r1 = 2
            if (r11 == 0) goto L10
            r11 = 4
            goto L11
        L10:
            r11 = r1
        L11:
            r11 = r11 | r12
            r12 = r11 & 3
            r9 = 0
            if (r12 == r1) goto L19
            r12 = 1
            goto L1a
        L19:
            r12 = r9
        L1a:
            r1 = r11 & 1
            boolean r12 = r6.shouldExecute(r12, r1)
            if (r12 == 0) goto Lb6
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L2e
            r12 = -1
            java.lang.String r1 = "com.android.systemui.keyboard.shortcut.ui.composable.RotatingExpandCollapseIcon (ShortcutHelperSinglePane.kt:160)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r11, r12, r1)
        L2e:
            if (r10 == 0) goto L34
            r11 = 1127481344(0x43340000, float:180.0)
        L32:
            r1 = r11
            goto L36
        L34:
            r11 = 0
            goto L32
        L36:
            r7 = 3072(0xc00, float:4.305E-42)
            r8 = 22
            r2 = 0
            r3 = 0
            java.lang.String r4 = "Expand icon rotation animation"
            r5 = 0
            androidx.compose.runtime.State r11 = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier$Companion r12 = androidx.compose.ui.Modifier.Companion
            androidx.compose.material3.MaterialTheme r0 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r1 = r0.getColorScheme(r6, r9)
            long r1 = r1.m1192getSurfaceContainerHigh0d7_KjU()
            androidx.compose.foundation.shape.RoundedCornerShape r3 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()
            androidx.compose.ui.Modifier r12 = androidx.compose.foundation.BackgroundKt.m138backgroundbw27NRU(r12, r1, r3)
            boolean r1 = r6.changed(r11)
            java.lang.Object r2 = r6.rememberedValue()
            if (r1 != 0) goto L69
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L76
        L69:
            com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda1 r2 = new com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda1
            r2.<init>()
            r2.f$0 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r2)
        L76:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r12, r2)
            androidx.compose.material.icons.Icons r11 = androidx.compose.material.icons.Icons.INSTANCE
            androidx.compose.material.icons.Icons$Filled r11 = r11.getDefault()
            androidx.compose.ui.graphics.vector.ImageVector r1 = androidx.compose.material.icons.filled.ExpandMoreKt.getExpandMore(r11)
            if (r10 == 0) goto L94
            r11 = 1577013559(0x5dff5137, float:2.2996933E18)
            r12 = 2131956355(0x7f131283, float:1.9549263E38)
            java.lang.String r11 = com.android.compose.animation.scene.SceneTransitionLayoutImpl$$ExternalSyntheticOutline0.m(r6, r11, r12, r6, r9)
        L92:
            r2 = r11
            goto L9f
        L94:
            r11 = 1577124601(0x5e0102f9, float:2.3240666E18)
            r12 = 2131956357(0x7f131285, float:1.9549267E38)
            java.lang.String r11 = com.android.compose.animation.scene.SceneTransitionLayoutImpl$$ExternalSyntheticOutline0.m(r6, r11, r12, r6, r9)
            goto L92
        L9f:
            androidx.compose.material3.ColorScheme r11 = r0.getColorScheme(r6, r9)
            long r4 = r11.m1172getOnSurface0d7_KjU()
            r7 = 0
            r8 = 0
            androidx.compose.material3.IconKt.m1372Iconww6aTOc(r1, r2, r3, r4, r6, r7, r8)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto Lb9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lb9
        Lb6:
            r6.skipToGroupEnd()
        Lb9:
            androidx.compose.runtime.ScopeUpdateScope r11 = r6.endRestartGroup()
            if (r11 == 0) goto Lcc
            com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda2 r12 = new com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda2
            r12.<init>()
            r12.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateScope(r12)
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSinglePaneKt.RotatingExpandCollapseIcon(boolean, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ShortcutCategoryDetailsSinglePane(String str, ShortcutCategoryUi shortcutCategoryUi, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-927134276);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changedInstance(shortcutCategoryUi) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-927134276, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCategoryDetailsSinglePane (ShortcutHelperSinglePane.kt:190)");
            }
            Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(Modifier.Companion, Dp.m4514constructorimpl(16.0f), 0.0f, 2, null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM466paddingVpY3zN4$default);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            composerStartRestartGroup.startReplaceGroup(56510736);
            List<ShortcutSubCategory> subCategories = shortcutCategoryUi.getSubCategories();
            int size = subCategories.size();
            for (int i3 = 0; i3 < size; i3++) {
                ShortcutSubCategorySinglePane(str, subCategories.get(i3), composerStartRestartGroup, i2 & 14);
            }
            if (ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda3 shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3 = new ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda3(0);
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3.f$0 = str;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3.f$1 = shortcutCategoryUi;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ShortcutHelperSinglePane(com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState.Active r26, kotlin.jvm.functions.Function1 r27, com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r28, kotlin.jvm.functions.Function1 r29, kotlin.jvm.functions.Function0 r30, androidx.compose.ui.Modifier r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSinglePaneKt.ShortcutHelperSinglePane(com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState$Active, kotlin.jvm.functions.Function1, com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void ShortcutSubCategorySinglePane(String str, ShortcutSubCategory shortcutSubCategory, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-159867108);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changedInstance(shortcutSubCategory) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-159867108, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutSubCategorySinglePane (ShortcutHelperSinglePane.kt:199)");
            }
            ShortcutHelperSharedComponentsKt.SubCategoryTitle(shortcutSubCategory.getLabel(), null, composerStartRestartGroup, 0, 2);
            List<Shortcut> shortcuts = shortcutSubCategory.getShortcuts();
            int size = shortcuts.size();
            for (int i3 = 0; i3 < size; i3++) {
                Shortcut shortcut = shortcuts.get(i3);
                if (i3 > 0) {
                    composerStartRestartGroup.startReplaceGroup(1476389112);
                    DividerKt.m1248HorizontalDivider9IZ8Weo(null, 0.0f, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1192getSurfaceContainerHigh0d7_KjU(), composerStartRestartGroup, 0, 3);
                } else {
                    composerStartRestartGroup.startReplaceGroup(1468479865);
                }
                composerStartRestartGroup.endReplaceGroup();
                ShortcutHelperSharedComponentsKt.Shortcut(PaddingKt.m466paddingVpY3zN4$default(Modifier.Companion, 0.0f, Dp.m4514constructorimpl(24.0f), 1, null), str, shortcut, false, false, null, composerStartRestartGroup, ((i2 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 6, 56);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda3 shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3 = new ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda3(1);
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3.f$0 = str;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3.f$1 = shortcutSubCategory;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3);
        }
    }
}
