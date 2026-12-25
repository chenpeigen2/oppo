package com.android.systemui.notifications.intelligence.rules.ui.composable;

import android.content.res.Resources;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowDropDownKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.InteractiveComponentSizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ActionKt {
    public static final void Action(ActionModel actionModel, Function0 function0, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-68021289);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(actionModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-68021289, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.Action (Action.kt:72)");
            }
            int i3 = i2 & 14;
            long color = toColor(actionModel, composerStartRestartGroup, i3);
            Alignment.Companion companion = Alignment.Companion;
            Alignment.Vertical centerVertically = companion.getCenterVertically();
            Modifier.Companion companion2 = Modifier.Companion;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Painter iconPainter = toIconPainter(actionModel, composerStartRestartGroup, i3);
            long jM3018getBlack0d7_KjU = Color.Companion.m3018getBlack0d7_KjU();
            long jColor = ColorKt.Color(Color.m3002getRedimpl(jM3018getBlack0d7_KjU), Color.m3001getGreenimpl(jM3018getBlack0d7_KjU), Color.m2999getBlueimpl(jM3018getBlack0d7_KjU), 0.8f, Color.m3000getColorSpaceimpl(jM3018getBlack0d7_KjU));
            Modifier modifierM504size3ABfNKs = SizeKt.m504size3ABfNKs(companion2, Dp.m4514constructorimpl(32.0f));
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            IconKt.m1371Iconww6aTOc(iconPainter, (String) null, PaddingKt.m464padding3ABfNKs(BackgroundKt.m138backgroundbw27NRU(modifierM504size3ABfNKs, color, materialTheme.getShapes(composerStartRestartGroup, 0).getMedium()), Dp.m4514constructorimpl(4.0f)), jColor, composerStartRestartGroup, 3128, 0);
            TextKt.m1734TextNvy7gAk(toText(actionModel, composerStartRestartGroup, i3), PaddingKt.m468paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, null), Dp.m4514constructorimpl(8.0f), 0.0f, 0.0f, 0.0f, 14, null), color, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getTitleMediumEmphasized(), composerStartRestartGroup, 0, 0, 131064);
            composerStartRestartGroup = composerStartRestartGroup;
            if (function0 == null) {
                composerStartRestartGroup.startReplaceGroup(-405770664);
            } else {
                composerStartRestartGroup.startReplaceGroup(-405770663);
                Modifier modifierM161clickableoSLSa3U$default = ClickableKt.m161clickableoSLSa3U$default(InteractiveComponentSizeKt.minimumInteractiveComponentSize(companion2), true, StringResources_androidKt.stringResource(R.string.notification_rules_modify_action, composerStartRestartGroup, 0), null, function0, 12);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion.getTopStart(), false);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM161clickableoSLSa3U$default);
                Function0 constructor2 = companion3.getConstructor();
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
                ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
                Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                IconKt.m1372Iconww6aTOc(ArrowDropDownKt.getArrowDropDown(Icons.Filled.INSTANCE), (String) null, SizeKt.m504size3ABfNKs(companion2, Dp.m4514constructorimpl(24.0f)), color, composerStartRestartGroup, 432, 0);
                composerStartRestartGroup.endNode();
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ActionKt$$ExternalSyntheticLambda3 actionKt$$ExternalSyntheticLambda3 = new ActionKt$$ExternalSyntheticLambda3();
            actionKt$$ExternalSyntheticLambda3.f$0 = actionModel;
            actionKt$$ExternalSyntheticLambda3.f$1 = function0;
            actionKt$$ExternalSyntheticLambda3.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(actionKt$$ExternalSyntheticLambda3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void EditableAction(com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel r8, kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function1 r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            r0 = -563551255(0xffffffffde68e3e9, float:-4.1953782E18)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            r1 = r12 & 6
            if (r1 != 0) goto L16
            boolean r1 = r11.changedInstance(r8)
            if (r1 == 0) goto L13
            r1 = 4
            goto L14
        L13:
            r1 = 2
        L14:
            r1 = r1 | r12
            goto L17
        L16:
            r1 = r12
        L17:
            r2 = r12 & 48
            r3 = 32
            if (r2 != 0) goto L28
            boolean r2 = r11.changedInstance(r9)
            if (r2 == 0) goto L25
            r2 = r3
            goto L27
        L25:
            r2 = 16
        L27:
            r1 = r1 | r2
        L28:
            r2 = r12 & 384(0x180, float:5.38E-43)
            r4 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L39
            boolean r2 = r11.changedInstance(r10)
            if (r2 == 0) goto L36
            r2 = r4
            goto L38
        L36:
            r2 = 128(0x80, float:1.8E-43)
        L38:
            r1 = r1 | r2
        L39:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            r6 = 0
            r7 = 1
            if (r2 == r5) goto L43
            r2 = r7
            goto L44
        L43:
            r2 = r6
        L44:
            r5 = r1 & 1
            boolean r2 = r11.shouldExecute(r2, r5)
            if (r2 == 0) goto L9a
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L58
            r2 = -1
            java.lang.String r5 = "com.android.systemui.notifications.intelligence.rules.ui.composable.EditableAction (Action.kt:50)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r5)
        L58:
            r0 = r1 & 112(0x70, float:1.57E-43)
            if (r0 != r3) goto L5e
            r0 = r7
            goto L5f
        L5e:
            r0 = r6
        L5f:
            boolean r2 = r11.changedInstance(r8)
            r0 = r0 | r2
            r2 = r1 & 896(0x380, float:1.256E-42)
            if (r2 != r4) goto L69
            r6 = r7
        L69:
            r0 = r0 | r6
            java.lang.Object r2 = r11.rememberedValue()
            if (r0 != 0) goto L78
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L89
        L78:
            com.android.systemui.notifications.intelligence.rules.ui.composable.ActionKt$$ExternalSyntheticLambda0 r2 = new com.android.systemui.notifications.intelligence.rules.ui.composable.ActionKt$$ExternalSyntheticLambda0
            r2.<init>()
            r2.f$0 = r9
            r2.f$1 = r8
            r2.f$2 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r2)
        L89:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r0 = r1 & 14
            Action(r8, r2, r11, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L9d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L9d
        L9a:
            r11.skipToGroupEnd()
        L9d:
            androidx.compose.runtime.ScopeUpdateScope r11 = r11.endRestartGroup()
            if (r11 == 0) goto Lb6
            com.android.systemui.notifications.intelligence.rules.ui.composable.ActionKt$$ExternalSyntheticLambda1 r0 = new com.android.systemui.notifications.intelligence.rules.ui.composable.ActionKt$$ExternalSyntheticLambda1
            r0.<init>()
            r0.f$0 = r8
            r0.f$1 = r9
            r0.f$2 = r10
            r0.f$3 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateScope(r0)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.ActionKt.EditableAction(com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ReadOnlyAction(ActionModel actionModel, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1161504499);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(actionModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1161504499, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ReadOnlyAction (Action.kt:66)");
            }
            Action(actionModel, null, composerStartRestartGroup, (i2 & 14) | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ActionKt$$ExternalSyntheticLambda2 actionKt$$ExternalSyntheticLambda2 = new ActionKt$$ExternalSyntheticLambda2();
            actionKt$$ExternalSyntheticLambda2.f$0 = actionModel;
            actionKt$$ExternalSyntheticLambda2.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(actionKt$$ExternalSyntheticLambda2);
        }
    }

    public static final long toColor(ActionModel actionModel, Composer composer, int i) {
        long jColor;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(122129734, i, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.toColor (Action.kt:153)");
        }
        if (Intrinsics.areEqual(actionModel, ActionModel.HighlightAndAlert.INSTANCE)) {
            jColor = ColorKt.Color(4286702041L);
        } else if (Intrinsics.areEqual(actionModel, ActionModel.Highlight.INSTANCE)) {
            jColor = ColorKt.Color(4287029633L);
        } else if (Intrinsics.areEqual(actionModel, ActionModel.Silence.INSTANCE)) {
            jColor = ColorKt.Color(4292989825L);
        } else if (actionModel instanceof ActionModel.Bundle) {
            jColor = ColorKt.Color(4292980353L);
        } else {
            if (!Intrinsics.areEqual(actionModel, ActionModel.Block.INSTANCE)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0L;
            }
            jColor = ColorKt.Color(4292970881L);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jColor;
    }

    public static final String toDescription(ActionModel actionModel, Composer composer, int i) {
        int i2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1405910113, i, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.toDescription (Action.kt:126)");
        }
        if (Intrinsics.areEqual(actionModel, ActionModel.HighlightAndAlert.INSTANCE)) {
            i2 = R.string.notification_rules_action_highlight_and_alert_description;
        } else if (Intrinsics.areEqual(actionModel, ActionModel.Highlight.INSTANCE)) {
            i2 = R.string.notification_rules_action_highlight_description;
        } else if (Intrinsics.areEqual(actionModel, ActionModel.Silence.INSTANCE)) {
            i2 = R.string.notification_rules_action_silence_description;
        } else if (actionModel instanceof ActionModel.Bundle) {
            i2 = R.string.notification_rules_action_bundle_description;
        } else {
            if (!Intrinsics.areEqual(actionModel, ActionModel.Block.INSTANCE)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            i2 = R.string.notification_rules_action_block_description;
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return strStringResource;
    }

    public static final Painter toIconPainter(ActionModel actionModel, Composer composer, int i) throws Resources.NotFoundException {
        int i2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-390438771, i, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.toIconPainter (Action.kt:140)");
        }
        if (Intrinsics.areEqual(actionModel, ActionModel.HighlightAndAlert.INSTANCE)) {
            i2 = R.drawable.ic_star_shine;
        } else if (Intrinsics.areEqual(actionModel, ActionModel.Highlight.INSTANCE)) {
            i2 = R.drawable.ic_star;
        } else if (Intrinsics.areEqual(actionModel, ActionModel.Silence.INSTANCE)) {
            i2 = R.drawable.ic_notifications_off;
        } else if (actionModel instanceof ActionModel.Bundle) {
            i2 = R.drawable.ic_dynamic_bundle;
        } else {
            if (!Intrinsics.areEqual(actionModel, ActionModel.Block.INSTANCE)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            i2 = R.drawable.ic_block;
        }
        Painter painterPainterResource = PainterResources_androidKt.painterResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return painterPainterResource;
    }

    public static final String toText(ActionModel actionModel, Composer composer, int i) {
        int i2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(546776774, i, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.toText (Action.kt:113)");
        }
        if (Intrinsics.areEqual(actionModel, ActionModel.HighlightAndAlert.INSTANCE)) {
            i2 = R.string.notification_rules_action_highlight_and_alert;
        } else if (Intrinsics.areEqual(actionModel, ActionModel.Highlight.INSTANCE)) {
            i2 = R.string.notification_rules_action_highlight;
        } else if (Intrinsics.areEqual(actionModel, ActionModel.Silence.INSTANCE)) {
            i2 = R.string.notification_rules_action_silence;
        } else if (actionModel instanceof ActionModel.Bundle) {
            i2 = R.string.notification_rules_action_bundle;
        } else {
            if (!Intrinsics.areEqual(actionModel, ActionModel.Block.INSTANCE)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            i2 = R.string.notification_rules_action_block;
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return strStringResource;
    }
}
