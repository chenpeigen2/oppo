package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.modifiers.AnimationModifierNoClipKt;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.R;
import com.android.systemui.scene.session.ui.composable.SaveableSession;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShadeSceneKt {
    public static final void MediaAndQqsLayout(Function2 function2, Function2 function22, boolean z, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1537258301);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 256 : 128) | (composerStartRestartGroup.changed(modifier) ? 2048 : 1024);
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1537258301, i2, -1, "com.android.systemui.shade.ui.composable.MediaAndQqsLayout (ShadeScene.kt:484)");
            }
            Modifier modifierAnimateContentSizeNoClip = AnimationModifierNoClipKt.animateContentSizeNoClip(modifier, MaterialTheme.INSTANCE.getMotionScheme(composerStartRestartGroup, 0).defaultSpatialSpec(), null);
            if (z) {
                composerStartRestartGroup.startReplaceGroup(774605430);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM384spacedBy0680j_4 = Arrangement.INSTANCE.m384spacedBy0680j_4(PrimitiveResources_androidKt.dimensionResource(R.dimen.qs_tile_margin_vertical, composerStartRestartGroup, 0));
                Alignment.Companion companion = Alignment.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM384spacedBy0680j_4, companion.getCenterVertically(), composerStartRestartGroup, 48);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierAnimateContentSizeNoClip);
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
                ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                Modifier.Companion companion3 = Modifier.Companion;
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion3, 1.0f, false, 2, null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion.getTopStart(), false);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
                Function0 constructor2 = companion2.getConstructor();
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
                ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
                Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                function2.invoke(composerStartRestartGroup, 6);
                composerStartRestartGroup.endNode();
                Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, companion3, 1.0f, false, 2, null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getTopStart(), false);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default2);
                Function0 constructor3 = companion2.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM2598constructorimpl3 = Updater.m2598constructorimpl(composerStartRestartGroup);
                ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, composerM2598constructorimpl3, currentCompositionLocalMap3);
                Updater.m2602setimpl(composerM2598constructorimpl3, modifierMaterializeModifier3, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl3, Integer.valueOf(iHashCode3), composerM2598constructorimpl3));
                function22.invoke(composerStartRestartGroup, 6);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(774962705);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(16.0f)), Alignment.Companion.getStart(), composerStartRestartGroup, 6);
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierAnimateContentSizeNoClip);
                ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
                Function0 constructor4 = companion4.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor4);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM2598constructorimpl4 = Updater.m2598constructorimpl(composerStartRestartGroup);
                ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl4, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl4, currentCompositionLocalMap4);
                Updater.m2602setimpl(composerM2598constructorimpl4, modifierMaterializeModifier4, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl4, Integer.valueOf(iHashCode4), composerM2598constructorimpl4));
                function2.invoke(composerStartRestartGroup, 6);
                function22.invoke(composerStartRestartGroup, 6);
                composerStartRestartGroup.endNode();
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
            ShadeSceneKt$$ExternalSyntheticLambda29 shadeSceneKt$$ExternalSyntheticLambda29 = new ShadeSceneKt$$ExternalSyntheticLambda29();
            shadeSceneKt$$ExternalSyntheticLambda29.f$0 = function2;
            shadeSceneKt$$ExternalSyntheticLambda29.f$1 = function22;
            shadeSceneKt$$ExternalSyntheticLambda29.f$2 = z;
            shadeSceneKt$$ExternalSyntheticLambda29.f$3 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shadeSceneKt$$ExternalSyntheticLambda29);
        }
    }

    public static final void ShadeScene(ContentScope contentScope, NotificationScrollView notificationScrollView, ShadeSceneContentViewModel shadeSceneContentViewModel, ShadeHeaderViewModel shadeHeaderViewModel, NotificationsPlaceholderViewModel notificationsPlaceholderViewModel, InteractionJankMonitor interactionJankMonitor, Modifier modifier, SaveableSession saveableSession, Composer composer, int i) {
        int i2;
        ContentScope contentScope2 = contentScope;
        NotificationScrollView notificationScrollView2 = notificationScrollView;
        ShadeSceneContentViewModel shadeSceneContentViewModel2 = shadeSceneContentViewModel;
        ShadeHeaderViewModel shadeHeaderViewModel2 = shadeHeaderViewModel;
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel2 = notificationsPlaceholderViewModel;
        InteractionJankMonitor interactionJankMonitor2 = interactionJankMonitor;
        Modifier modifier2 = modifier;
        SaveableSession saveableSession2 = saveableSession;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1338145046);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(notificationScrollView2) : composerStartRestartGroup.changedInstance(notificationScrollView2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(shadeSceneContentViewModel2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(shadeHeaderViewModel2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(notificationsPlaceholderViewModel2) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(null) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(interactionJankMonitor2) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= (134217728 & i) == 0 ? composerStartRestartGroup.changed(saveableSession2) : composerStartRestartGroup.changedInstance(saveableSession2) ? 67108864 : 33554432;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((38347923 & i2) != 38347922, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1338145046, i2, -1, "com.android.systemui.shade.ui.composable.ShadeScene (ShadeScene.kt:233)");
            }
            boolean zChanged = composerStartRestartGroup.changed(shadeSceneContentViewModel2);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                ShadeSceneKt$$ExternalSyntheticLambda0 shadeSceneKt$$ExternalSyntheticLambda0 = new ShadeSceneKt$$ExternalSyntheticLambda0(i3);
                shadeSceneKt$$ExternalSyntheticLambda0.f$0 = shadeSceneContentViewModel2;
                shadeSceneKt$$ExternalSyntheticLambda0.f$1 = contentScope2;
                VarHandle.storeStoreFence();
                objRememberedValue = SnapshotStateKt.derivedStateOf(shadeSceneKt$$ExternalSyntheticLambda0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            State state = (State) objRememberedValue;
            if (shadeSceneContentViewModel2.getShadeMode() instanceof ShadeMode.Split) {
                composerStartRestartGroup.startReplaceGroup(1208236338);
                int i4 = i2 << 3;
                SplitShade(((i2 << 9) & 1879048192) | (i2 & 14) | 48 | (i4 & 896) | (i4 & 7168) | (i4 & 57344) | (i4 & 458752) | (i4 & 3670016) | (i2 & 29360128) | (i2 & 234881024), composerStartRestartGroup, modifier2, contentScope2, interactionJankMonitor2, saveableSession2, shadeHeaderViewModel2, shadeSceneContentViewModel2, notificationScrollView2, notificationsPlaceholderViewModel2, (Function0) state.getValue());
                composerStartRestartGroup.endReplaceGroup();
                contentScope2 = contentScope;
                notificationScrollView2 = notificationScrollView;
                shadeSceneContentViewModel2 = shadeSceneContentViewModel;
                shadeHeaderViewModel2 = shadeHeaderViewModel;
                notificationsPlaceholderViewModel2 = notificationsPlaceholderViewModel;
                interactionJankMonitor2 = interactionJankMonitor;
                modifier2 = modifier;
                saveableSession2 = saveableSession;
            } else {
                composerStartRestartGroup.startReplaceGroup(1208791858);
                int i5 = i2 << 3;
                int i6 = (i2 & 14) | 48 | (i5 & 896) | (i5 & 7168) | (i5 & 57344) | (i5 & 458752) | (i5 & 3670016) | (i5 & 29360128) | (i5 & 234881024) | (i5 & 1879048192);
                contentScope2 = contentScope;
                notificationScrollView2 = notificationScrollView;
                shadeSceneContentViewModel2 = shadeSceneContentViewModel;
                shadeHeaderViewModel2 = shadeHeaderViewModel;
                notificationsPlaceholderViewModel2 = notificationsPlaceholderViewModel;
                interactionJankMonitor2 = interactionJankMonitor;
                saveableSession2 = saveableSession;
                modifier2 = modifier;
                SingleShade(i6, composerStartRestartGroup, modifier2, contentScope2, interactionJankMonitor2, saveableSession2, shadeHeaderViewModel2, shadeSceneContentViewModel2, notificationScrollView2, notificationsPlaceholderViewModel2, (Function0) state.getValue());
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
            ShadeSceneKt$$ExternalSyntheticLambda1 shadeSceneKt$$ExternalSyntheticLambda1 = new ShadeSceneKt$$ExternalSyntheticLambda1();
            shadeSceneKt$$ExternalSyntheticLambda1.f$0 = contentScope2;
            shadeSceneKt$$ExternalSyntheticLambda1.f$1 = notificationScrollView2;
            shadeSceneKt$$ExternalSyntheticLambda1.f$2 = shadeSceneContentViewModel2;
            shadeSceneKt$$ExternalSyntheticLambda1.f$3 = shadeHeaderViewModel2;
            shadeSceneKt$$ExternalSyntheticLambda1.f$4 = notificationsPlaceholderViewModel2;
            shadeSceneKt$$ExternalSyntheticLambda1.f$6 = interactionJankMonitor2;
            shadeSceneKt$$ExternalSyntheticLambda1.f$7 = modifier2;
            shadeSceneKt$$ExternalSyntheticLambda1.f$8 = saveableSession2;
            shadeSceneKt$$ExternalSyntheticLambda1.f$9 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shadeSceneKt$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SingleShade(int r40, androidx.compose.runtime.Composer r41, androidx.compose.ui.Modifier r42, com.android.compose.animation.scene.ContentScope r43, com.android.internal.jank.InteractionJankMonitor r44, com.android.systemui.scene.session.ui.composable.SaveableSession r45, com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel r46, com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel r47, com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView r48, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel r49, kotlin.jvm.functions.Function0 r50) {
        /*
            Method dump skipped, instructions count: 1238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeSceneKt.SingleShade(int, androidx.compose.runtime.Composer, androidx.compose.ui.Modifier, com.android.compose.animation.scene.ContentScope, com.android.internal.jank.InteractionJankMonitor, com.android.systemui.scene.session.ui.composable.SaveableSession, com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel, com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel, com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x05c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SplitShade(int r46, androidx.compose.runtime.Composer r47, androidx.compose.ui.Modifier r48, com.android.compose.animation.scene.ContentScope r49, com.android.internal.jank.InteractionJankMonitor r50, com.android.systemui.scene.session.ui.composable.SaveableSession r51, com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel r52, com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel r53, com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView r54, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel r55, kotlin.jvm.functions.Function0 r56) {
        /*
            Method dump skipped, instructions count: 1670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ui.composable.ShadeSceneKt.SplitShade(int, androidx.compose.runtime.Composer, androidx.compose.ui.Modifier, com.android.compose.animation.scene.ContentScope, com.android.internal.jank.InteractionJankMonitor, com.android.systemui.scene.session.ui.composable.SaveableSession, com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel, com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel, com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel, kotlin.jvm.functions.Function0):void");
    }
}
