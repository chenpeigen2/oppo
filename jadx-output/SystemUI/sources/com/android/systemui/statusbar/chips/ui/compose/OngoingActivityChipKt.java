package com.android.systemui.statusbar.chips.ui.compose;

import android.content.Context;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.common.ui.compose.IconKt;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class OngoingActivityChipKt {
    private static final String STATUS_BAR_CHIP_CONTENT_ID = "ongoing_activity_chip_content";
    private static final String TAG = "OngoingActivityChip";

    /* renamed from: ChipBody-942rkJo, reason: not valid java name */
    public static final void m6727ChipBody942rkJo(OngoingActivityChipModel.Active active, NotificationIconContainerViewBinder.IconViewStore iconViewStore, float f, Modifier modifier, Composer composer, int i) throws Throwable {
        Modifier modifier2;
        float fM4514constructorimpl;
        ComposeUiNode.Companion companion;
        Throwable th;
        Composer composerStartRestartGroup = composer.startRestartGroup(-973474601);
        int i2 = i | (composerStartRestartGroup.changedInstance(active) ? 4 : 2) | (composerStartRestartGroup.changed(iconViewStore) ? 32 : 16) | (composerStartRestartGroup.changed(f) ? 256 : 128) | 3072;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            Modifier.Companion companion2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-973474601, i2, -1, "com.android.systemui.statusbar.chips.ui.compose.ChipBody (OngoingActivityChip.kt:170)");
            }
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Alignment.Companion companion3 = Alignment.Companion;
            Alignment.Vertical centerVertically = companion3.getCenterVertically();
            Modifier modifierM511widthInVpY3zN4$default = SizeKt.m511widthInVpY3zN4$default(SizeKt.m493heightInVpY3zN4$default(companion2, PrimitiveResources_androidKt.dimensionResource(R.dimen.ongoing_appops_chip_height, composerStartRestartGroup, 0), 0.0f, 2, null), f, 0.0f, 2);
            OngoingActivityChipModel.ChipIcon icon = active.getIcon();
            if (icon == null || !icon.getHasEmbeddedPadding()) {
                composerStartRestartGroup.startReplaceGroup(-1161502225);
                composerStartRestartGroup.endReplaceGroup();
                fM4514constructorimpl = Dp.m4514constructorimpl(6.0f);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1161707042);
                fM4514constructorimpl = PrimitiveResources_androidKt.dimensionResource(R.dimen.ongoing_activity_chip_side_padding_for_embedded_padding_icon, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(modifierM511widthInVpY3zN4$default, fM4514constructorimpl, 0.0f, 2, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM466paddingVpY3zN4$default);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            OngoingActivityChipModel.ChipIcon icon2 = active.getIcon();
            if (icon2 == null) {
                composerStartRestartGroup.startReplaceGroup(-2014467004);
            } else {
                composerStartRestartGroup.startReplaceGroup(-2014467003);
                ChipIcon(icon2, iconViewStore, active.getColors(), null, composerStartRestartGroup, i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (active.getContent() instanceof OngoingActivityChipModel.Content.IconOnly) {
                companion = companion4;
                modifier2 = companion2;
                th = null;
                composerStartRestartGroup.startReplaceGroup(-2022906257);
            } else {
                composerStartRestartGroup.startReplaceGroup(-2014247461);
                companion = companion4;
                modifier2 = companion2;
                th = null;
                ChipContentKt.ChipContent(active.getContent(), active.getIcon(), active.getColors(), SysuiTestTagKt.sysuiResTag(companion2, STATUS_BAR_CHIP_CONTENT_ID), composerStartRestartGroup, 3072, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            OngoingActivityChipModel.DecorativeIcon decorativeIcon = active.getDecorativeIcon();
            if (decorativeIcon == null) {
                composerStartRestartGroup.startReplaceGroup(-2013959968);
            } else {
                composerStartRestartGroup.startReplaceGroup(-2013959967);
                Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                Modifier modifierM138backgroundbw27NRU = BackgroundKt.m138backgroundbw27NRU(SizeKt.m506sizeVpY3zN4(modifier2, Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(16.0f)), ColorKt.Color(decorativeIcon.getColors().background(context).getDefaultColor()), decorativeIcon.getBackgroundShape());
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion3.getTopStart(), false);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM138backgroundbw27NRU);
                Function0 constructor2 = companion.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw th;
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composerStartRestartGroup);
                ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
                Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                IconKt.m5562IconFNF3uiM(decorativeIcon.getIcon(), SizeKt.m504size3ABfNKs(BoxScopeInstance.INSTANCE.align(modifier2, companion3.getCenter()), Dp.m4514constructorimpl(14.0f)), ColorKt.Color(decorativeIcon.getColors().text(context)), composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endNode();
                SpacerKt.Spacer(SizeKt.m509width3ABfNKs(modifier2, Dp.m4514constructorimpl(4.0f)), composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            OngoingActivityChipKt$$ExternalSyntheticLambda6 ongoingActivityChipKt$$ExternalSyntheticLambda6 = new OngoingActivityChipKt$$ExternalSyntheticLambda6();
            ongoingActivityChipKt$$ExternalSyntheticLambda6.f$0 = active;
            ongoingActivityChipKt$$ExternalSyntheticLambda6.f$1 = iconViewStore;
            ongoingActivityChipKt$$ExternalSyntheticLambda6.f$2 = f;
            ongoingActivityChipKt$$ExternalSyntheticLambda6.f$3 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(ongoingActivityChipKt$$ExternalSyntheticLambda6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ChipIcon(com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.ChipIcon r9, com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.IconViewStore r10, com.android.systemui.statusbar.chips.ui.model.ColorsModel r11, androidx.compose.ui.Modifier r12, androidx.compose.runtime.Composer r13, int r14) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.compose.OngoingActivityChipKt.ChipIcon(com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$ChipIcon, com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$IconViewStore, com.android.systemui.statusbar.chips.ui.model.ColorsModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void OngoingActivityChip(com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active r34, com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.IconViewStore r35, androidx.compose.ui.Modifier r36, androidx.compose.runtime.Composer r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.compose.OngoingActivityChipKt.OngoingActivityChip(com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active, com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$IconViewStore, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void StatusBarIcon(com.android.systemui.statusbar.chips.ui.model.ColorsModel r10, java.lang.String r11, androidx.compose.ui.Modifier r12, kotlin.jvm.functions.Function0 r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.compose.OngoingActivityChipKt.StatusBarIcon(com.android.systemui.statusbar.chips.ui.model.ColorsModel, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }
}
