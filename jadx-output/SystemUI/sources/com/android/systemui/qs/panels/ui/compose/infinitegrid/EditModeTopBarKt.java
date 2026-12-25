package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.qs.panels.ui.viewmodel.EditTopBarActionViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class EditModeTopBarKt {
    private static final String OPTIONS_DROP_DOWN_TEST_TAG = "OptionsDropdown";

    public static final void CollapsibleActions(SnapshotStateList snapshotStateList, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-262573494);
        int i2 = i | (composerStartRestartGroup.changed(snapshotStateList) ? 4 : 2) | 48;
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-262573494, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CollapsibleActions (EditModeTopBar.kt:144)");
            }
            if (snapshotStateList.getSize() == 1) {
                composerStartRestartGroup.startReplaceGroup(-1191322001);
                SingleTopBarAction((EditTopBarActionViewModel) CollectionsKt___CollectionsKt.single((List) snapshotStateList), modifier, composerStartRestartGroup, 48);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (snapshotStateList.getSize() > 1) {
                    composerStartRestartGroup.startReplaceGroup(-1191211114);
                    TopBarActionOverflow(snapshotStateList, modifier, composerStartRestartGroup, i2 & 126);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1197144328);
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditModeTopBarKt$$ExternalSyntheticLambda3 editModeTopBarKt$$ExternalSyntheticLambda3 = new EditModeTopBarKt$$ExternalSyntheticLambda3(i3);
            editModeTopBarKt$$ExternalSyntheticLambda3.f$0 = snapshotStateList;
            editModeTopBarKt$$ExternalSyntheticLambda3.f$1 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editModeTopBarKt$$ExternalSyntheticLambda3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DropdownMenuElement(com.android.systemui.qs.panels.ui.viewmodel.EditTopBarActionViewModel r16, kotlin.jvm.functions.Function0 r17, androidx.compose.ui.Modifier r18, androidx.compose.runtime.Composer r19, int r20) {
        /*
            r0 = r16
            r1 = r17
            r2 = -750040466(0xffffffffd34b4a6e, float:-8.731271E11)
            r3 = r19
            androidx.compose.runtime.Composer r12 = r3.startRestartGroup(r2)
            boolean r3 = r12.changed(r0)
            r4 = 2
            r5 = 4
            if (r3 == 0) goto L17
            r3 = r5
            goto L18
        L17:
            r3 = r4
        L18:
            r3 = r20 | r3
            r3 = r3 | 384(0x180, float:5.38E-43)
            r6 = r3 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            r8 = 0
            r9 = 1
            if (r6 == r7) goto L26
            r6 = r9
            goto L27
        L26:
            r6 = r8
        L27:
            r7 = r3 & 1
            boolean r6 = r12.shouldExecute(r6, r7)
            if (r6 == 0) goto Lbf
            androidx.compose.ui.Modifier$Companion r15 = androidx.compose.ui.Modifier.Companion
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L3d
            r6 = -1
            java.lang.String r7 = "com.android.systemui.qs.panels.ui.compose.infinitegrid.DropdownMenuElement (EditModeTopBar.kt:215)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r3, r6, r7)
        L3d:
            com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarDefaults r2 = com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarDefaults.INSTANCE
            r6 = 6
            androidx.compose.material3.MenuItemColors r2 = r2.menuItemColors(r12, r6)
            r6 = 1098907648(0x41800000, float:16.0)
            float r6 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r6)
            androidx.compose.foundation.layout.PaddingValues r10 = androidx.compose.foundation.layout.PaddingKt.m458PaddingValues0680j_4(r6)
            r6 = 1112539136(0x42500000, float:52.0)
            float r6 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r6)
            r7 = 0
            r11 = 0
            androidx.compose.ui.Modifier r6 = androidx.compose.foundation.layout.SizeKt.m493heightInVpY3zN4$default(r15, r6, r7, r4, r11)
            com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarKt$$ExternalSyntheticLambda0 r7 = new com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarKt$$ExternalSyntheticLambda0
            r7.<init>(r4)
            r7.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r4 = 1145919038(0x444d563e, float:821.34753)
            r11 = 54
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r9, r7, r12, r11)
            r3 = r3 & 14
            if (r3 != r5) goto L72
            r8 = r9
        L72:
            java.lang.Object r3 = r12.rememberedValue()
            if (r8 != 0) goto L80
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r3 != r5) goto L8f
        L80:
            com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarKt$$ExternalSyntheticLambda15 r3 = new com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarKt$$ExternalSyntheticLambda15
            r3.<init>()
            r3.f$0 = r0
            r3.f$1 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.updateRememberedValue(r3)
        L8f:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarKt$$ExternalSyntheticLambda0 r5 = new com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarKt$$ExternalSyntheticLambda0
            r7 = 3
            r5.<init>(r7)
            r5.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r7 = -78151807(0xfffffffffb577f81, float:-1.1189299E36)
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r9, r5, r12, r11)
            r13 = 12585990(0xc00c06, float:1.7636728E-38)
            r14 = 304(0x130, float:4.26E-43)
            r7 = 0
            r8 = 0
            r11 = 0
            r9 = r4
            r4 = r3
            r3 = r9
            r9 = r6
            r6 = r5
            r5 = r9
            r9 = r2
            androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Lc4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lc4
        Lbf:
            r12.skipToGroupEnd()
            r15 = r18
        Lc4:
            androidx.compose.runtime.ScopeUpdateScope r2 = r12.endRestartGroup()
            if (r2 == 0) goto Ldb
            com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarKt$$ExternalSyntheticLambda17 r3 = new com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarKt$$ExternalSyntheticLambda17
            r3.<init>()
            r3.f$0 = r0
            r3.f$1 = r1
            r3.f$2 = r15
            java.lang.invoke.VarHandle.storeStoreFence()
            r2.updateScope(r3)
        Ldb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarKt.DropdownMenuElement(com.android.systemui.qs.panels.ui.viewmodel.EditTopBarActionViewModel, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void EditModeExpandableTopBar(kotlin.jvm.functions.Function0 r19, kotlin.jvm.functions.Function3 r20, androidx.compose.ui.Modifier r21, androidx.compose.material3.TopAppBarScrollBehavior r22, androidx.compose.runtime.snapshots.SnapshotStateList r23, kotlin.jvm.functions.Function3 r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarKt.EditModeExpandableTopBar(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, androidx.compose.ui.Modifier, androidx.compose.material3.TopAppBarScrollBehavior, androidx.compose.runtime.snapshots.SnapshotStateList, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* renamed from: NavigationArrow-FNF3uiM, reason: not valid java name */
    public static final void m6456NavigationArrowFNF3uiM(Function0 function0, Modifier modifier, long j, Composer composer, int i) {
        Modifier modifier2;
        long j2;
        Composer composerStartRestartGroup = composer.startRestartGroup(252565862);
        int i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | 432;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            long jM3027getTransparent0d7_KjU = Color.Companion.m3027getTransparent0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(252565862, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.NavigationArrow (EditModeTopBar.kt:122)");
            }
            j2 = jM3027getTransparent0d7_KjU;
            modifier2 = companion;
            IconButtonKt.IconButton(function0, modifier2, false, IconButtonDefaults.INSTANCE.m1358iconButtonColorsro_MJ88(jM3027getTransparent0d7_KjU, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), 0L, 0L, composerStartRestartGroup, 6, 12), (MutableInteractionSource) null, (Shape) null, ComposableSingletons$EditModeTopBarKt.INSTANCE.getLambda$488473604$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), composerStartRestartGroup, (i2 & 14) | 1572912, 52);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
            j2 = j;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditModeTopBarKt$$ExternalSyntheticLambda4 editModeTopBarKt$$ExternalSyntheticLambda4 = new EditModeTopBarKt$$ExternalSyntheticLambda4();
            editModeTopBarKt$$ExternalSyntheticLambda4.f$0 = function0;
            editModeTopBarKt$$ExternalSyntheticLambda4.f$1 = modifier2;
            editModeTopBarKt$$ExternalSyntheticLambda4.f$2 = j2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editModeTopBarKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SingleTopBarAction(com.android.systemui.qs.panels.ui.viewmodel.EditTopBarActionViewModel r25, androidx.compose.ui.Modifier r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBarKt.SingleTopBarAction(com.android.systemui.qs.panels.ui.viewmodel.EditTopBarActionViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void Title(TextStyle textStyle, Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Modifier modifier2;
        Object obj = textStyle;
        Composer composerStartRestartGroup = composer.startRestartGroup(-832835380);
        int i2 = i | (composerStartRestartGroup.changed(obj) ? 4 : 2) | 48;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-832835380, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.Title (EditModeTopBar.kt:107)");
            }
            composer2 = composerStartRestartGroup;
            modifier2 = companion;
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.qs_edit_tiles, composerStartRestartGroup, 0), modifier2, 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.Companion.m4485getEllipsisgIe3tQ8(), false, 2, 0, null, textStyle, composer2, 48, ((i2 << 21) & 29360128) | 24960, 110588);
            obj = textStyle;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditModeTopBarKt$$ExternalSyntheticLambda3 editModeTopBarKt$$ExternalSyntheticLambda3 = new EditModeTopBarKt$$ExternalSyntheticLambda3(1);
            editModeTopBarKt$$ExternalSyntheticLambda3.f$0 = obj;
            editModeTopBarKt$$ExternalSyntheticLambda3.f$1 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editModeTopBarKt$$ExternalSyntheticLambda3);
        }
    }

    public static final void TopBarActionOverflow(SnapshotStateList snapshotStateList, Modifier modifier, Composer composer, int i) {
        int i2;
        int i3;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1938737939);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(snapshotStateList) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1938737939, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TopBarActionOverflow (EditModeTopBar.kt:177)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Object obj = objRememberedValue2;
            if (objRememberedValue2 == companion.getEmpty()) {
                EditModeTopBarKt$$ExternalSyntheticLambda5 editModeTopBarKt$$ExternalSyntheticLambda5 = new EditModeTopBarKt$$ExternalSyntheticLambda5(0);
                editModeTopBarKt$$ExternalSyntheticLambda5.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(editModeTopBarKt$$ExternalSyntheticLambda5);
                obj = editModeTopBarKt$$ExternalSyntheticLambda5;
            }
            Function0 function0 = (Function0) obj;
            IconButtonDefaults iconButtonDefaults = IconButtonDefaults.INSTANCE;
            long jM3027getTransparent0d7_KjU = Color.Companion.m3027getTransparent0d7_KjU();
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            i3 = 0;
            IconButtonKt.IconButton(function0, (Modifier) null, false, iconButtonDefaults.m1358iconButtonColorsro_MJ88(jM3027getTransparent0d7_KjU, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), 0L, 0L, composerStartRestartGroup, 6, 12), (MutableInteractionSource) null, (Shape) null, ComposableSingletons$EditModeTopBarKt.INSTANCE.m6450x4793571a(), composerStartRestartGroup, 1572870, 54);
            boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(26.0f));
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.Companion, OPTIONS_DROP_DOWN_TEST_TAG);
            float fM4514constructorimpl = Dp.m4514constructorimpl(216.0f);
            int i4 = SizeKt.$r8$clinit;
            Modifier modifierM503requiredWidthInVpY3zN4 = SizeKt.m503requiredWidthInVpY3zN4(modifierTestTag, fM4514constructorimpl, Dp.Companion.m4522getUnspecifiedD9Ej5fM());
            long jM1190getSurfaceBright0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1190getSurfaceBright0d7_KjU();
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            Object obj2 = objRememberedValue3;
            if (objRememberedValue3 == companion.getEmpty()) {
                EditModeTopBarKt$$ExternalSyntheticLambda5 editModeTopBarKt$$ExternalSyntheticLambda52 = new EditModeTopBarKt$$ExternalSyntheticLambda5(2);
                editModeTopBarKt$$ExternalSyntheticLambda52.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(editModeTopBarKt$$ExternalSyntheticLambda52);
                obj2 = editModeTopBarKt$$ExternalSyntheticLambda52;
            }
            Function0 function02 = (Function0) obj2;
            EditModeTopBarKt$$ExternalSyntheticLambda1 editModeTopBarKt$$ExternalSyntheticLambda1 = new EditModeTopBarKt$$ExternalSyntheticLambda1(1);
            editModeTopBarKt$$ExternalSyntheticLambda1.f$1 = snapshotStateList;
            editModeTopBarKt$$ExternalSyntheticLambda1.f$0 = mutableState;
            VarHandle.storeStoreFence();
            AndroidMenu_androidKt.m1040DropdownMenuIlH_yew(zBooleanValue, function02, modifierM503requiredWidthInVpY3zN4, 0L, null, null, roundedCornerShapeM637RoundedCornerShape0680j_4, jM1190getSurfaceBright0d7_KjU, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(770076898, true, editModeTopBarKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, 432, 48, 1848);
            Composer composer3 = composerStartRestartGroup;
            composer3.endNode();
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        } else {
            i3 = 0;
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditModeTopBarKt$$ExternalSyntheticLambda8 editModeTopBarKt$$ExternalSyntheticLambda8 = new EditModeTopBarKt$$ExternalSyntheticLambda8(i3);
            editModeTopBarKt$$ExternalSyntheticLambda8.f$0 = snapshotStateList;
            editModeTopBarKt$$ExternalSyntheticLambda8.f$1 = modifier;
            editModeTopBarKt$$ExternalSyntheticLambda8.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editModeTopBarKt$$ExternalSyntheticLambda8);
        }
    }
}
