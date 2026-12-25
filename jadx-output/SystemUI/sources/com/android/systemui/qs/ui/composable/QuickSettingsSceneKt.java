package com.android.systemui.qs.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClipScrollableContainerKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.window.core.layout.WindowSizeClass;
import com.android.compose.animation.scene.AnimateSharedAsStateKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutState;
import com.android.compose.gesture.NestedScrollableBound;
import com.android.compose.lifecycle.LaunchedEffectWithLifecycleKt;
import com.android.compose.windowsizeclass.WindowSizeClassKt;
import com.android.systemui.R;
import com.android.systemui.common.ui.compose.windowinsets.CutoutLocation;
import com.android.systemui.common.ui.compose.windowinsets.DisplayCutout;
import com.android.systemui.common.ui.compose.windowinsets.ScreenDecorProviderKt;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.qs.footer.ui.compose.FooterActionsKt;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import com.android.systemui.qs.shared.ui.QuickSettings$SharedValues;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.ui.composable.ShadeHeaderKt;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class QuickSettingsSceneKt {
    public static final void QuickSettingsContent(ContentScope contentScope, Modifier modifier, QuickSettingsSceneContentViewModel quickSettingsSceneContentViewModel, ShadeHeaderViewModel shadeHeaderViewModel, OverscrollEffect overscrollEffect, Composer composer, int i) {
        int i2;
        float f;
        float f2;
        int i3;
        Composer composer2;
        ContentScope contentScope2 = contentScope;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1528420404);
        int i4 = i | (composerStartRestartGroup.changed(contentScope2) ? 4 : 2) | (composerStartRestartGroup.changedInstance(quickSettingsSceneContentViewModel) ? 256 : 128) | (composerStartRestartGroup.changedInstance(shadeHeaderViewModel) ? 2048 : 1024) | (composerStartRestartGroup.changed(overscrollEffect) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192);
        if (composerStartRestartGroup.shouldExecute((i4 & 9363) != 9362, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1528420404, i4, -1, "com.android.systemui.qs.ui.composable.QuickSettingsContent (QuickSettingsScene.kt:357)");
            }
            CutoutLocation location = ((DisplayCutout) ((Function0) composerStartRestartGroup.consume(ScreenDecorProviderKt.getLocalDisplayCutout())).invoke()).getLocation();
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.notification_panel_margin_horizontal, composerStartRestartGroup, 0);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null);
            if (location != CutoutLocation.CENTER) {
                modifierFillMaxSize$default = modifierFillMaxSize$default.then(WindowInsetsPadding_androidKt.displayCutoutPadding(Modifier.Companion));
            }
            Alignment.Companion companion = Alignment.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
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
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            boolean zChanged = composerStartRestartGroup.changed(lifecycleOwner) | composerStartRestartGroup.changed(quickSettingsSceneContentViewModel);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = quickSettingsSceneContentViewModel.getFooterActionsViewModel(lifecycleOwner);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            FooterActionsViewModel footerActionsViewModel = (FooterActionsViewModel) objRememberedValue;
            int i5 = i4 & 14;
            AnimateSharedAsStateKt.animateContentFloatAsState(contentScope2, 1.0f, QuickSettings$SharedValues.INSTANCE.getTilesSquishiness(), false, composerStartRestartGroup, i5 | 432, 4);
            ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            SceneTransitionLayoutState layoutState = contentScope2.getLayoutState();
            SceneKey sceneKey = Scenes.QuickSettings;
            boolean z = layoutState.isIdle(sceneKey) || SceneTransitionLayoutState.isTransitioning$default(contentScope2.getLayoutState(), sceneKey, 2);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zChanged2 = composerStartRestartGroup.changed(z) | composerStartRestartGroup.changed(scrollStateRememberScrollState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new QuickSettingsSceneKt$QuickSettingsContent$2$1$1(z, scrollStateRememberScrollState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            LaunchedEffectWithLifecycleKt.LaunchedEffectWithLifecycle(boolValueOf, (Lifecycle) null, (Lifecycle.State) null, (CoroutineContext) null, (Function2) objRememberedValue2, composerStartRestartGroup, 0, 14);
            PaddingValues paddingValuesAsPaddingValues = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getNavigationBars(WindowInsets.Companion, composerStartRestartGroup, 6), composerStartRestartGroup, 0);
            boolean showMediaInRow = quickSettingsSceneContentViewModel.getQsContainerViewModel().getShowMediaInRow();
            Alignment.Horizontal centerHorizontally = companion.getCenterHorizontally();
            Modifier.Companion companion3 = Modifier.Companion;
            Modifier modifierPadding = PaddingKt.padding(OverscrollKt.overscroll(SizeKt.fillMaxSize$default(companion3, 0.0f, 1, null), overscrollEffect), paddingValuesAsPaddingValues);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPadding);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxSize$default(companion3, 0.0f, 1, null), 1.0f, false, 2, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getTopStart(), false);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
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
            Modifier modifierSysuiResTag = SysuiTestTagKt.sysuiResTag(boxScopeInstance.align(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(ClipScrollableContainerKt.clipScrollableContainer(ScrollKt.verticalScroll$default(contentScope2.disableSwipesWhenScrolling(companion3, NestedScrollableBound.Any), scrollStateRememberScrollState, z, 12), Orientation.Horizontal), 0.0f, 1, null), null, true, 1, null), companion.getTopCenter()), "expanded_qs_scroll_view");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSysuiResTag);
            Function0 constructor4 = companion2.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl4, measurePolicyColumnMeasurePolicy2, composerM2598constructorimpl4, currentCompositionLocalMap4);
            Updater.m2602setimpl(composerM2598constructorimpl4, modifierMaterializeModifier4, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl4, Integer.valueOf(iHashCode4), composerM2598constructorimpl4));
            composerStartRestartGroup.startReplaceGroup(534766912);
            if (((WindowSizeClass) composerStartRestartGroup.consume(WindowSizeClassKt.getLocalWindowSizeClass())).minWidthDp >= 600) {
                composerStartRestartGroup.startReplaceGroup(1192871107);
                i2 = i5;
                composer2 = composerStartRestartGroup;
                f = fDimensionResource;
                f2 = 16.0f;
                i3 = 2;
                ShadeHeaderKt.CollapsedShadeHeader(contentScope2, shadeHeaderViewModel, false, null, composer2, i2 | 384 | ((i4 >> 6) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT), 4);
                composer2.endReplaceGroup();
            } else {
                i2 = i5;
                f = fDimensionResource;
                f2 = 16.0f;
                i3 = 2;
                composerStartRestartGroup.startReplaceGroup(1192879037);
                ShadeHeaderKt.ExpandedShadeHeader(contentScope, shadeHeaderViewModel, PaddingKt.m466paddingVpY3zN4$default(companion3, Dp.m4514constructorimpl(16.0f), 0.0f, 2, null), composerStartRestartGroup, i2 | 384 | ((i4 >> 6) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT), 0);
                composer2 = composerStartRestartGroup;
                composer2.endReplaceGroup();
            }
            composer2.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m491height3ABfNKs(companion3, Dp.m4514constructorimpl(f2)), composer2, 6);
            Composer composer3 = composer2;
            int i6 = i2;
            QuickSettingsContentKt.QuickSettingsContent(contentScope, quickSettingsSceneContentViewModel.getQsContainerViewModel(), showMediaInRow, PaddingKt.m466paddingVpY3zN4$default(companion3, f, 0.0f, i3, null), null, composer3, i6, 8);
            composer3.endNode();
            composer3.endNode();
            contentScope2 = contentScope;
            FooterActionsKt.FooterActionsWithAnimatedVisibility(contentScope2, footerActionsViewModel, false, 0, PaddingKt.m466paddingVpY3zN4$default(SysuiTestTagKt.sysuiResTag(columnScopeInstance.align(companion3, companion.getCenterHorizontally()), "qs_footer_actions"), f, 0.0f, i3, null), composer3, i6 | 3456, 0);
            composerStartRestartGroup = composer3;
            if (DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            QuickSettingsSceneKt$$ExternalSyntheticLambda10 quickSettingsSceneKt$$ExternalSyntheticLambda10 = new QuickSettingsSceneKt$$ExternalSyntheticLambda10();
            quickSettingsSceneKt$$ExternalSyntheticLambda10.f$0 = contentScope2;
            quickSettingsSceneKt$$ExternalSyntheticLambda10.f$1 = modifier;
            quickSettingsSceneKt$$ExternalSyntheticLambda10.f$2 = quickSettingsSceneContentViewModel;
            quickSettingsSceneKt$$ExternalSyntheticLambda10.f$3 = shadeHeaderViewModel;
            quickSettingsSceneKt$$ExternalSyntheticLambda10.f$4 = overscrollEffect;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(quickSettingsSceneKt$$ExternalSyntheticLambda10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x042a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void QuickSettingsScene(com.android.compose.animation.scene.ContentScope r37, com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView r38, com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel r39, com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel r40, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel r41, androidx.compose.ui.Modifier r42, com.android.systemui.scene.session.ui.composable.SaveableSession r43, com.android.internal.jank.InteractionJankMonitor r44, androidx.compose.runtime.Composer r45, int r46) {
        /*
            Method dump skipped, instructions count: 1241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.ui.composable.QuickSettingsSceneKt.QuickSettingsScene(com.android.compose.animation.scene.ContentScope, com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView, com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel, com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel, com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel, androidx.compose.ui.Modifier, com.android.systemui.scene.session.ui.composable.SaveableSession, com.android.internal.jank.InteractionJankMonitor, androidx.compose.runtime.Composer, int):void");
    }
}
