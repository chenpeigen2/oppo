package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class EditScreenKt {
    public static final <T> void EditScreen(String str, List<? extends T> list, Function1 function1, Function0 function0, Function1 function12, Function1 function13, Function3 function3, Function1 function14, Function3 function32, Function4 function4, Composer composer, int i) {
        int i2;
        Composer composer2;
        Function1 function15;
        Function3 function33;
        Function4 function42;
        Function1 function16;
        int i3;
        String str2 = str;
        Function1 function17 = function1;
        Function0 function02 = function0;
        Function1 function18 = function12;
        Composer composerStartRestartGroup = composer.startRestartGroup(-699669070);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function17) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function18) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function13) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function14) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function32) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function4) ? 536870912 : 268435456;
        }
        int i4 = i2;
        if (composerStartRestartGroup.shouldExecute((306783379 & i4) != 306783378, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-699669070, i4, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.EditScreen (EditScreen.kt:95)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            Object obj = objRememberedValue;
            if (objRememberedValue == companion.getEmpty()) {
                SnapshotStateList snapshotStateListMutableStateListOf = SnapshotStateKt.mutableStateListOf();
                EditScreenKt$EditScreen$lambda$2$lambda$1$$inlined$sortedBy$1 editScreenKt$EditScreen$lambda$2$lambda$1$$inlined$sortedBy$1 = new EditScreenKt$EditScreen$lambda$2$lambda$1$$inlined$sortedBy$1(0);
                editScreenKt$EditScreen$lambda$2$lambda$1$$inlined$sortedBy$1.$sortKey$inlined = function18;
                VarHandle.storeStoreFence();
                snapshotStateListMutableStateListOf.addAll(CollectionsKt___CollectionsKt.sortedWith(list, editScreenKt$EditScreen$lambda$2$lambda$1$$inlined$sortedBy$1));
                composerStartRestartGroup.updateRememberedValue(snapshotStateListMutableStateListOf);
                obj = snapshotStateListMutableStateListOf;
            }
            List list2 = (List) obj;
            EditScreenKt$EditScreen$selectionHandler$1 editScreenKt$EditScreen$selectionHandler$1 = new EditScreenKt$EditScreen$selectionHandler$1();
            editScreenKt$EditScreen$selectionHandler$1.$currentSelection = list2;
            VarHandle.storeStoreFence();
            Modifier.Companion companion2 = Modifier.Companion;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null);
            Alignment.Companion companion3 = Alignment.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion3.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
            ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
            Function0 constructor = companion4.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion3.getCenterHorizontally(), composerStartRestartGroup, 48);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
            Function0 constructor2 = companion4.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl2, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            int i5 = i4 >> 6;
            int i6 = (i4 & 14) | (i5 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
            str2 = str;
            function02 = function0;
            HeaderKt.Header(str2, function02, null, composerStartRestartGroup, i6, 4);
            function32.invoke(editScreenKt$EditScreen$selectionHandler$1, composerStartRestartGroup, Integer.valueOf((i4 >> 21) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT));
            if (function4 == null) {
                composerStartRestartGroup.startReplaceGroup(-1154233091);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1154233090);
                function4.invoke(list2, editScreenKt$EditScreen$selectionHandler$1, composerStartRestartGroup, 6);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (list2.isEmpty()) {
                composer2 = composerStartRestartGroup;
                function42 = function4;
                i3 = i4;
                function16 = function13;
                composer2.startReplaceGroup(-1153781761);
                NoSelection(composer2, 0);
                composer2.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1154129302);
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                Object obj2 = objRememberedValue2;
                if (objRememberedValue2 == companion.getEmpty()) {
                    EditScreenKt$$ExternalSyntheticLambda3 editScreenKt$$ExternalSyntheticLambda3 = new EditScreenKt$$ExternalSyntheticLambda3(0);
                    editScreenKt$$ExternalSyntheticLambda3.f$0 = list2;
                    VarHandle.storeStoreFence();
                    composerStartRestartGroup.updateRememberedValue(editScreenKt$$ExternalSyntheticLambda3);
                    obj2 = editScreenKt$$ExternalSyntheticLambda3;
                }
                i3 = i4;
                function42 = function4;
                SelectedItems(list2, editScreenKt$EditScreen$selectionHandler$1, (Function0) obj2, function13, function3, function14, composerStartRestartGroup, (i5 & 7168) | 390 | (57344 & i5) | (458752 & i5));
                function16 = function13;
                composer2 = composerStartRestartGroup;
                composer2.endReplaceGroup();
            }
            composer2.endNode();
            int i7 = (i3 & 896) | 54 | ((i3 >> 3) & 7168);
            function17 = function1;
            function18 = function12;
            function15 = function14;
            function33 = function32;
            FloatingSaveButton(boxScopeInstance, list2, function17, function18, null, composer2, i7, 8);
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            function15 = function14;
            function33 = function32;
            function42 = function4;
            function16 = function13;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditScreenKt$$ExternalSyntheticLambda4 editScreenKt$$ExternalSyntheticLambda4 = new EditScreenKt$$ExternalSyntheticLambda4();
            editScreenKt$$ExternalSyntheticLambda4.f$0 = str2;
            editScreenKt$$ExternalSyntheticLambda4.f$1 = list;
            editScreenKt$$ExternalSyntheticLambda4.f$2 = function17;
            editScreenKt$$ExternalSyntheticLambda4.f$3 = function02;
            editScreenKt$$ExternalSyntheticLambda4.f$4 = function18;
            editScreenKt$$ExternalSyntheticLambda4.f$5 = function16;
            editScreenKt$$ExternalSyntheticLambda4.f$6 = function3;
            editScreenKt$$ExternalSyntheticLambda4.f$7 = function15;
            editScreenKt$$ExternalSyntheticLambda4.f$8 = function33;
            editScreenKt$$ExternalSyntheticLambda4.f$9 = function42;
            editScreenKt$$ExternalSyntheticLambda4.f$10 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editScreenKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void FloatingSaveButton(androidx.compose.foundation.layout.BoxScope r27, java.util.List<? extends T> r28, kotlin.jvm.functions.Function1 r29, kotlin.jvm.functions.Function1 r30, androidx.compose.ui.Modifier r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.EditScreenKt.FloatingSaveButton(androidx.compose.foundation.layout.BoxScope, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void Item(T r38, boolean r39, com.android.systemui.notifications.intelligence.rules.ui.composable.SelectionHandler r40, kotlin.jvm.functions.Function3 r41, kotlin.jvm.functions.Function1 r42, androidx.compose.runtime.Composer r43, int r44) {
        /*
            Method dump skipped, instructions count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.EditScreenKt.Item(java.lang.Object, boolean, com.android.systemui.notifications.intelligence.rules.ui.composable.SelectionHandler, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    public static final void NoSelection(Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-365448473);
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-365448473, i, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.NoSelection (EditScreen.kt:243)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.notification_rules_nothing_selected, composerStartRestartGroup, 0), PaddingKt.m468paddingqDBjuR0$default(Modifier.Companion, 0.0f, Dp.m4514constructorimpl(8.0f), 0.0f, 0.0f, 13, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 48, 0, 262140);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditScreenKt$$ExternalSyntheticLambda9 editScreenKt$$ExternalSyntheticLambda9 = new EditScreenKt$$ExternalSyntheticLambda9();
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editScreenKt$$ExternalSyntheticLambda9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SelectedItems(java.util.List r21, com.android.systemui.notifications.intelligence.rules.ui.composable.EditScreenKt$EditScreen$selectionHandler$1 r22, kotlin.jvm.functions.Function0 r23, kotlin.jvm.functions.Function1 r24, kotlin.jvm.functions.Function3 r25, kotlin.jvm.functions.Function1 r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.EditScreenKt.SelectedItems(java.util.List, com.android.systemui.notifications.intelligence.rules.ui.composable.EditScreenKt$EditScreen$selectionHandler$1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }
}
