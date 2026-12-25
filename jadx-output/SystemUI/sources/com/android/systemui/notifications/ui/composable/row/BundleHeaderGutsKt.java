package com.android.systemui.notifications.ui.composable.row;

import android.content.Context;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.SettingsKt;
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
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BundleHeaderGutsKt {
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BottomRow(com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel r40, androidx.compose.ui.Modifier r41, androidx.compose.runtime.Composer r42, int r43) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.BundleHeaderGutsKt.BottomRow(com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void BundleHeaderGuts(BundleHeaderGutsViewModel bundleHeaderGutsViewModel, Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(326981391);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(bundleHeaderGutsViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(326981391, i3, -1, "com.android.systemui.notifications.ui.composable.row.BundleHeaderGuts (BundleHeaderGuts.kt:72)");
            }
            Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(modifier, Dp.m4514constructorimpl(16.0f), 0.0f, 2, null);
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
            int i5 = i3 & 14;
            TopRow(bundleHeaderGutsViewModel, null, composerStartRestartGroup, i5);
            ContentRow(bundleHeaderGutsViewModel, null, composerStartRestartGroup, i5);
            BottomRow(bundleHeaderGutsViewModel, null, composerStartRestartGroup, i5);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BundleHeaderGutsKt$$ExternalSyntheticLambda0 bundleHeaderGutsKt$$ExternalSyntheticLambda0 = new BundleHeaderGutsKt$$ExternalSyntheticLambda0();
            bundleHeaderGutsKt$$ExternalSyntheticLambda0.f$0 = bundleHeaderGutsViewModel;
            bundleHeaderGutsKt$$ExternalSyntheticLambda0.f$1 = modifier;
            bundleHeaderGutsKt$$ExternalSyntheticLambda0.f$2 = i;
            bundleHeaderGutsKt$$ExternalSyntheticLambda0.f$3 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bundleHeaderGutsKt$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ContentRow(com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel r32, androidx.compose.ui.Modifier r33, androidx.compose.runtime.Composer r34, int r35) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.BundleHeaderGutsKt.ContentRow(com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void TopRow(BundleHeaderGutsViewModel bundleHeaderGutsViewModel, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(799806808);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(bundleHeaderGutsViewModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(799806808, i3, -1, "com.android.systemui.notifications.ui.composable.row.TopRow (BundleHeaderGuts.kt:81)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(companion, 0.0f, Dp.m4514constructorimpl(16.0f), 1, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM466paddingVpY3zN4$default);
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
            NotificationRowPrimitivesKt.BundleIcon(Integer.valueOf(bundleHeaderGutsViewModel.getBundleIcon()), true, PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, 0.0f, Dp.m4514constructorimpl(16.0f), 0.0f, 11, null), composerStartRestartGroup, 432, 0);
            String strStringResource = StringResources_androidKt.stringResource(bundleHeaderGutsViewModel.getTitleText(), composerStartRestartGroup, 0);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextStyle titleMediumEmphasized = materialTheme.getTypography(composerStartRestartGroup, 0).getTitleMediumEmphasized();
            long jM1180getPrimary0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU();
            int iM4485getEllipsisgIe3tQ8 = TextOverflow.Companion.m4485getEllipsisgIe3tQ8();
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
            modifier2 = companion;
            TextKt.m1734TextNvy7gAk(strStringResource, modifierWeight$default, jM1180getPrimary0d7_KjU, null, 0L, null, null, null, 0L, null, null, 0L, iM4485getEllipsisgIe3tQ8, false, 1, 0, null, titleMediumEmphasized, composerStartRestartGroup, 0, 24960, 110584);
            ImageKt.Image(SettingsKt.getSettings(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.accessibility_long_click_tile, composerStartRestartGroup, 0), ClickableKt.m159clickableO2vRcR0$default(SizeKt.m504size3ABfNKs(modifier2, Dp.m4514constructorimpl(24.0f)), null, null, false, null, null, bundleHeaderGutsViewModel.getOnSettingsClicked(), 28), (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m3036tintxETnrds(materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), BlendMode.Companion.m2964getSrcIn0nO6VwU()), composerStartRestartGroup, 0, 56);
            composerStartRestartGroup = composerStartRestartGroup;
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
            BundleHeaderGutsKt$$ExternalSyntheticLambda3 bundleHeaderGutsKt$$ExternalSyntheticLambda3 = new BundleHeaderGutsKt$$ExternalSyntheticLambda3(2);
            bundleHeaderGutsKt$$ExternalSyntheticLambda3.f$0 = bundleHeaderGutsViewModel;
            bundleHeaderGutsKt$$ExternalSyntheticLambda3.f$1 = modifier2;
            bundleHeaderGutsKt$$ExternalSyntheticLambda3.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bundleHeaderGutsKt$$ExternalSyntheticLambda3);
        }
    }

    public static final ComposeView createBundleHeaderGutsComposeView(Context context) {
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        RepeatWhenAttachedKt.repeatWhenAttached$default(composeView, null, new BundleHeaderGutsKt$createBundleHeaderGutsComposeView$1$1(composeView, null), 3);
        return composeView;
    }
}
