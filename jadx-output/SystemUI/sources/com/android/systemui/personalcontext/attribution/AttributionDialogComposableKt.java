package com.android.systemui.personalcontext.attribution;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.service.personalcontext.insight.interaction.AttributionDetails;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class AttributionDialogComposableKt {
    private static final String SETTINGS_INTENT_ACTION = "android.settings.PERSONAL_CONTEXT_SETTINGS";
    private static final String TAG = "AttributionDialogCmp";
    private static final String VENDOR_INTELLIGENCE_ROLE = "android.app.role.SYSTEM_VENDOR_INTELLIGENCE";

    public static final void AttributionDialogComposable(AttributionDetails attributionDetails, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1207540146);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(attributionDetails) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1207540146, i2, -1, "com.android.systemui.personalcontext.attribution.AttributionDialogComposable (AttributionDialogComposable.kt:67)");
            }
            AttributionDialogComposableKt$$ExternalSyntheticLambda1 attributionDialogComposableKt$$ExternalSyntheticLambda1 = new AttributionDialogComposableKt$$ExternalSyntheticLambda1(i3);
            attributionDialogComposableKt$$ExternalSyntheticLambda1.f$0 = attributionDetails;
            VarHandle.storeStoreFence();
            MainTheme(false, false, ComposableLambdaKt.rememberComposableLambda(-1793145461, true, attributionDialogComposableKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AttributionDialogComposableKt$$ExternalSyntheticLambda0 attributionDialogComposableKt$$ExternalSyntheticLambda0 = new AttributionDialogComposableKt$$ExternalSyntheticLambda0(1);
            attributionDialogComposableKt$$ExternalSyntheticLambda0.f$0 = attributionDetails;
            attributionDialogComposableKt$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(attributionDialogComposableKt$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0265  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AttributionFooter(androidx.compose.runtime.Composer r31, int r32) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.personalcontext.attribution.AttributionDialogComposableKt.AttributionFooter(androidx.compose.runtime.Composer, int):void");
    }

    public static final void AttributionHeader(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1625871059);
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1625871059, i, -1, "com.android.systemui.personalcontext.attribution.AttributionHeader (AttributionDialogComposable.kt:80)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4514constructorimpl(16.0f), Dp.m4514constructorimpl(16.0f), Dp.m4514constructorimpl(16.0f), 0.0f, 8, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getSpaceBetween(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM468paddingqDBjuR0$default);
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
            String strStringResource = StringResources_androidKt.stringResource(R.string.ace_attribution_dialog_title, composerStartRestartGroup, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextKt.m1734TextNvy7gAk(strStringResource, modifierFillMaxWidth$default, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getBodyMedium(), composerStartRestartGroup, 48, 0, 131064);
            composerStartRestartGroup = composerStartRestartGroup;
            IconKt.m1371Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.magic_cue, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R.string.ace_attribution_header_icon_accessibility_description, composerStartRestartGroup, 0), SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(24.0f)), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), composerStartRestartGroup, 392, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AttributionDialogComposableKt$$ExternalSyntheticLambda9 attributionDialogComposableKt$$ExternalSyntheticLambda9 = new AttributionDialogComposableKt$$ExternalSyntheticLambda9(1);
            attributionDialogComposableKt$$ExternalSyntheticLambda9.f$0 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(attributionDialogComposableKt$$ExternalSyntheticLambda9);
        }
    }

    public static final void Attributions(AttributionDetails attributionDetails, Composer composer, int i) {
        int i2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-458325006);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(attributionDetails) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-458325006, i2, -1, "com.android.systemui.personalcontext.attribution.Attributions (AttributionDialogComposable.kt:106)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(companion, Dp.m4514constructorimpl(16.0f), Dp.m4514constructorimpl(16.0f), Dp.m4514constructorimpl(16.0f), 0.0f, 8, null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(16.0f)), Alignment.Companion.getStart(), composerStartRestartGroup, 6);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM468paddingqDBjuR0$default);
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
            String strStringResource = StringResources_androidKt.stringResource(R.string.ace_attribution_dialog_description, composerStartRestartGroup, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            i3 = 0;
            TextKt.m1734TextNvy7gAk(strStringResource, modifierFillMaxWidth$default, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getTitleSmall(), composerStartRestartGroup, 48, 0, 131064);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.startReplaceGroup(1916323979);
            Iterator it = attributionDetails.getLines().iterator();
            while (it.hasNext()) {
                SingleSourceAttribution((AttributionDetails.AttributionLine) it.next(), composerStartRestartGroup, 0);
            }
            if (ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i3 = 0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AttributionDialogComposableKt$$ExternalSyntheticLambda0 attributionDialogComposableKt$$ExternalSyntheticLambda0 = new AttributionDialogComposableKt$$ExternalSyntheticLambda0(i3);
            attributionDialogComposableKt$$ExternalSyntheticLambda0.f$0 = attributionDetails;
            attributionDialogComposableKt$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(attributionDialogComposableKt$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void MainTheme(boolean r106, boolean r107, kotlin.jvm.functions.Function2 r108, androidx.compose.runtime.Composer r109, int r110, int r111) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.personalcontext.attribution.AttributionDialogComposableKt.MainTheme(boolean, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SingleSourceAttribution(android.service.personalcontext.insight.interaction.AttributionDetails.AttributionLine r34, androidx.compose.runtime.Composer r35, int r36) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.personalcontext.attribution.AttributionDialogComposableKt.SingleSourceAttribution(android.service.personalcontext.insight.interaction.AttributionDetails$AttributionLine, androidx.compose.runtime.Composer, int):void");
    }

    public static final Activity getActivity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return getActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }
}
