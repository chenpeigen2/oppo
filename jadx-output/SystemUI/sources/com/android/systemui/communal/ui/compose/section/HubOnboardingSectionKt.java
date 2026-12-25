package com.android.systemui.communal.ui.compose.section;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.ChargingStationKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HubOnboardingSectionKt {
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void HubOnboardingBottomSheet(com.android.systemui.statusbar.phone.SystemUIDialogFactory r8, kotlin.jvm.functions.Function0 r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            r0 = -1353420450(0xffffffffaf54715e, float:-1.9321564E-10)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            boolean r1 = r10.changedInstance(r8)
            if (r1 == 0) goto L10
            r1 = 32
            goto L12
        L10:
            r1 = 16
        L12:
            r11 = r11 | r1
            boolean r1 = r10.changedInstance(r9)
            r2 = 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L1d
            r1 = r2
            goto L1f
        L1d:
            r1 = 128(0x80, float:1.8E-43)
        L1f:
            r11 = r11 | r1
            r1 = r11 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            r4 = 0
            r5 = 1
            if (r1 == r3) goto L2a
            r1 = r5
            goto L2b
        L2a:
            r1 = r4
        L2b:
            r3 = r11 & 1
            boolean r1 = r10.shouldExecute(r1, r3)
            if (r1 == 0) goto La6
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L3f
            r1 = -1
            java.lang.String r3 = "com.android.systemui.communal.ui.compose.section.HubOnboardingBottomSheet (HubOnboardingSection.kt:98)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r11, r1, r3)
        L3f:
            java.lang.Object r0 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r1.getEmpty()
            if (r0 != r3) goto L53
            r0 = 0
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0)
            r10.updateRememberedValue(r0)
        L53:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            java.lang.Object r3 = r10.rememberedValue()
            java.lang.Object r6 = r1.getEmpty()
            if (r3 != r6) goto L68
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3)
            r10.updateRememberedValue(r3)
        L68:
            androidx.compose.runtime.MutableState r3 = (androidx.compose.runtime.MutableState) r3
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r7 = r10.changedInstance(r8)
            r11 = r11 & 896(0x380, float:1.256E-42)
            if (r11 != r2) goto L75
            r4 = r5
        L75:
            r11 = r7 | r4
            java.lang.Object r2 = r10.rememberedValue()
            if (r11 != 0) goto L83
            java.lang.Object r11 = r1.getEmpty()
            if (r2 != r11) goto L96
        L83:
            com.android.systemui.communal.ui.compose.section.HubOnboardingSectionKt$$ExternalSyntheticLambda0 r2 = new com.android.systemui.communal.ui.compose.section.HubOnboardingSectionKt$$ExternalSyntheticLambda0
            r2.<init>()
            r2.f$1 = r8
            r2.f$2 = r0
            r2.f$3 = r9
            r2.f$4 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r2)
        L96:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r11 = 6
            androidx.compose.runtime.EffectsKt.DisposableEffect(r6, r2, r10, r11)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto La9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La9
        La6:
            r10.skipToGroupEnd()
        La9:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto Lbe
            com.android.systemui.communal.ui.compose.section.HubOnboardingSectionKt$$ExternalSyntheticLambda1 r11 = new com.android.systemui.communal.ui.compose.section.HubOnboardingSectionKt$$ExternalSyntheticLambda1
            r11.<init>()
            r11.f$1 = r8
            r11.f$2 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r11)
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.section.HubOnboardingSectionKt.HubOnboardingBottomSheet(com.android.systemui.statusbar.phone.SystemUIDialogFactory, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void HubOnboardingBottomSheetContent(Function0 function0, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-242266728);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-242266728, i, -1, "com.android.systemui.communal.ui.compose.section.HubOnboardingBottomSheetContent (HubOnboardingSection.kt:136)");
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            ColorScheme colorScheme = materialTheme.getColorScheme(composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4514constructorimpl(48.0f));
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, companion2.getCenterHorizontally(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM464padding3ABfNKs);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            IconKt.m1372Iconww6aTOc(ChargingStationKt.getChargingStation(Icons.Outlined.INSTANCE), (String) null, SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(32.0f)), 0L, composerStartRestartGroup, 432, 8);
            SpacerKt.Spacer(SizeKt.m491height3ABfNKs(companion, Dp.m4514constructorimpl(16.0f)), composerStartRestartGroup, 6);
            String strStringResource = StringResources_androidKt.stringResource(R.string.hub_onboarding_bottom_sheet_title, composerStartRestartGroup, 0);
            TextStyle headlineMedium = materialTheme.getTypography(composerStartRestartGroup, 0).getHeadlineMedium();
            TextAlign.Companion companion4 = TextAlign.Companion;
            TextKt.m1734TextNvy7gAk(strStringResource, null, 0L, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(companion4.m4452getCentere0LSkKk()), 0L, 0, false, 0, 0, null, headlineMedium, composerStartRestartGroup, 0, 0, 130046);
            SpacerKt.Spacer(SizeKt.m491height3ABfNKs(companion, Dp.m4514constructorimpl(32.0f)), composerStartRestartGroup, 6);
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.hub_onboarding_bg, composerStartRestartGroup, 0), (String) null, (Modifier) null, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 56, 124);
            SpacerKt.Spacer(SizeKt.m491height3ABfNKs(companion, Dp.m4514constructorimpl(32.0f)), composerStartRestartGroup, 6);
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.hub_onboarding_bottom_sheet_text, composerStartRestartGroup, 0), SizeKt.m509width3ABfNKs(companion, Dp.m4514constructorimpl(300.0f)), 0L, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(companion4.m4452getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer2, 48, 0, 261116);
            SpacerKt.Spacer(SizeKt.m491height3ABfNKs(companion, Dp.m4514constructorimpl(32.0f)), composer2, 6);
            ButtonKt.Button(function0, columnScopeInstance.align(companion, companion2.getEnd()), false, (Shape) null, ButtonDefaults.INSTANCE.m1092buttonColorsro_MJ88(colorScheme.m1180getPrimary0d7_KjU(), colorScheme.m1164getOnPrimary0d7_KjU(), 0L, 0L, composer2, 0, 12), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$HubOnboardingSectionKt.INSTANCE.m5669x1c7a532(), composer2, 805306374, 492);
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            HubOnboardingSectionKt$$ExternalSyntheticLambda4 hubOnboardingSectionKt$$ExternalSyntheticLambda4 = new HubOnboardingSectionKt$$ExternalSyntheticLambda4();
            hubOnboardingSectionKt$$ExternalSyntheticLambda4.f$0 = function0;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(hubOnboardingSectionKt$$ExternalSyntheticLambda4);
        }
    }
}
