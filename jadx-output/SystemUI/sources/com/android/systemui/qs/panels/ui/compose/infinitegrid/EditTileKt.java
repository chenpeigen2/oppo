package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsSizeKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.text.InlineTextContent;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.PlaceholderVerticalAlign;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.compose.TextExtKt;
import com.android.systemui.keyguard.ui.viewmodel.DozingToGoneTransitionViewModel$$ExternalSyntheticLambda0;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.model.GridCell;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class EditTileKt {
    private static final String AVAILABLE_TILES_GRID_TEST_TAG = "AvailableTilesGrid";
    private static final String AVAILABLE_TILE_TEST_TAG = "AvailableTileTestTag";
    private static final String CURRENT_TILES_GRID_TEST_TAG = "CurrentTilesGrid";
    private static final String EDIT_MODE_ROOT_TEST_TAG = "EditModeRoot";

    public static final void AnimatedAvailableTilesGrid(List list, EditTileListState editTileListState, MutableSelectionState mutableSelectionState, boolean z, Function1 function1, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1253029313);
        int i2 = i | (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | (composerStartRestartGroup.changedInstance(editTileListState) ? 32 : 16) | (composerStartRestartGroup.changed(mutableSelectionState) ? 256 : 128) | (composerStartRestartGroup.changed(z) ? 2048 : 1024) | (composerStartRestartGroup.changedInstance(function1) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) | 1572864;
        if (composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1253029313, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.AnimatedAvailableTilesGrid (EditTile.kt:700)");
            }
            Modifier modifierAnimateContentSize$default = AnimationModifierKt.animateContentSize$default(SizeKt.m496requiredHeightInVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), EditModeTileDefaults.INSTANCE.m6453getAvailableTilesGridMinHeightD9Ej5fM(), 0.0f, 2), null, 3);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierAnimateContentSize$default);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            EditTileKt$$ExternalSyntheticLambda5 editTileKt$$ExternalSyntheticLambda5 = new EditTileKt$$ExternalSyntheticLambda5(2);
            editTileKt$$ExternalSyntheticLambda5.f$1 = modifier2;
            editTileKt$$ExternalSyntheticLambda5.f$4 = list;
            editTileKt$$ExternalSyntheticLambda5.f$2 = mutableSelectionState;
            editTileKt$$ExternalSyntheticLambda5.f$0 = editTileListState;
            editTileKt$$ExternalSyntheticLambda5.f$3 = function1;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(z, (Modifier) null, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(1903174557, true, editTileKt$$ExternalSyntheticLambda5, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 9) & 14) | 200064, 18);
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
            EditTileKt$$ExternalSyntheticLambda53 editTileKt$$ExternalSyntheticLambda53 = new EditTileKt$$ExternalSyntheticLambda53();
            editTileKt$$ExternalSyntheticLambda53.f$0 = list;
            editTileKt$$ExternalSyntheticLambda53.f$1 = editTileListState;
            editTileKt$$ExternalSyntheticLambda53.f$2 = mutableSelectionState;
            editTileKt$$ExternalSyntheticLambda53.f$3 = z;
            editTileKt$$ExternalSyntheticLambda53.f$5 = function1;
            editTileKt$$ExternalSyntheticLambda53.f$6 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda53);
        }
    }

    /* renamed from: AppIconText-uDo3WH8, reason: not valid java name */
    public static final void m6457AppIconTextuDo3WH8(BoxScope boxScope, Icon.Loaded loaded, AnnotatedString annotatedString, long j, Modifier modifier, Composer composer, int i) throws Throwable {
        Composer composer2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-637776886);
        int i2 = i | (composerStartRestartGroup.changed(loaded) ? 32 : 16) | (composerStartRestartGroup.changed(annotatedString) ? 256 : 128) | (composerStartRestartGroup.changed(j) ? 2048 : 1024) | 24576;
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-637776886, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.AppIconText (EditTile.kt:1232)");
            }
            long jPack = TextUnitKt.pack(PrimitiveResources_androidKt.dimensionResource(R.dimen.qs_edit_mode_app_icon, composerStartRestartGroup, 0), 4294967296L);
            boolean z = (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.getEmpty()) {
                Placeholder placeholder = new Placeholder(jPack, jPack, PlaceholderVerticalAlign.Companion.m4172getCenterJ6kI3mc());
                EditTileKt$$ExternalSyntheticLambda2 editTileKt$$ExternalSyntheticLambda2 = new EditTileKt$$ExternalSyntheticLambda2(2);
                editTileKt$$ExternalSyntheticLambda2.f$0 = loaded;
                VarHandle.storeStoreFence();
                objRememberedValue = MapsKt__MapsJVMKt.mapOf(new Pair("appIcon", new InlineTextContent(placeholder, ComposableLambdaKt.composableLambdaInstance(1232115651, true, editTileKt$$ExternalSyntheticLambda2))));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            int iM4485getEllipsisgIe3tQ8 = TextOverflow.Companion.m4485getEllipsisgIe3tQ8();
            int iM4452getCentere0LSkKk = TextAlign.Companion.m4452getCentere0LSkKk();
            TextStyle labelMedium = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 0).getLabelMedium();
            composer2 = composerStartRestartGroup;
            TextKt.m1735TextZ58ophY(annotatedString, boxScope.align(companion, Alignment.Companion.getTopCenter()), j, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(iM4452getCentere0LSkKk), 0L, iM4485getEllipsisgIe3tQ8, false, 2, 0, (Map) objRememberedValue, null, labelMedium.m4232copyp1EtxEg((16645977 & 1) != 0 ? labelMedium.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? labelMedium.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? labelMedium.spanStyle.getFontWeight() : null, labelMedium.spanStyle.m4191getFontStyle4Lr2A7w(), labelMedium.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? labelMedium.spanStyle.getFontFamily() : null, labelMedium.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? labelMedium.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, labelMedium.spanStyle.m4188getBaselineShift5SSeXJ0(), labelMedium.spanStyle.getTextGeometricTransform(), labelMedium.spanStyle.getLocaleList(), labelMedium.spanStyle.m4187getBackground0d7_KjU(), labelMedium.spanStyle.getTextDecoration(), labelMedium.spanStyle.getShadow(), labelMedium.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? labelMedium.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? labelMedium.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? labelMedium.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, labelMedium.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? labelMedium.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? labelMedium.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? labelMedium.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? labelMedium.paragraphStyle.m4156getHyphensvmbZdU8() : Hyphens.Companion.m4403getAutovmbZdU8(), labelMedium.paragraphStyle.getTextMotion()), composer2, ((i2 >> 6) & 14) | ((i2 >> 3) & 896), 24960, 175096);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda69 editTileKt$$ExternalSyntheticLambda69 = new EditTileKt$$ExternalSyntheticLambda69();
            editTileKt$$ExternalSyntheticLambda69.f$0 = boxScope;
            editTileKt$$ExternalSyntheticLambda69.f$1 = loaded;
            editTileKt$$ExternalSyntheticLambda69.f$2 = annotatedString;
            editTileKt$$ExternalSyntheticLambda69.f$3 = j;
            editTileKt$$ExternalSyntheticLambda69.f$4 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda69);
        }
    }

    public static final void AutoScrollGrid(EditTileListState editTileListState, ScrollState scrollState, PaddingValues paddingValues, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1082946662);
        int i2 = i | (composerStartRestartGroup.changedInstance(editTileListState) ? 4 : 2) | (composerStartRestartGroup.changed(scrollState) ? 32 : 16) | (composerStartRestartGroup.changed(paddingValues) ? 256 : 128);
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1082946662, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.AutoScrollGrid (EditTile.kt:468)");
            }
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            boolean zChanged = composerStartRestartGroup.changed(density);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = TuplesKt.to(Integer.valueOf(density.mo233roundToPx0680j_4(paddingValues.mo431calculateTopPaddingD9Ej5fM())), Integer.valueOf(density.mo233roundToPx0680j_4(paddingValues.mo428calculateBottomPaddingD9Ej5fM())));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Pair pair = (Pair) objRememberedValue;
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            boolean zChanged2 = composerStartRestartGroup.changed(editTileListState);
            int i4 = i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
            boolean zChanged3 = zChanged2 | (i4 == 32) | composerStartRestartGroup.changed(iIntValue) | composerStartRestartGroup.changed(iIntValue2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                EditTileKt$$ExternalSyntheticLambda35 editTileKt$$ExternalSyntheticLambda35 = new EditTileKt$$ExternalSyntheticLambda35();
                editTileKt$$ExternalSyntheticLambda35.f$0 = editTileListState;
                editTileKt$$ExternalSyntheticLambda35.f$1 = iIntValue;
                editTileKt$$ExternalSyntheticLambda35.f$2 = scrollState;
                editTileKt$$ExternalSyntheticLambda35.f$3 = iIntValue2;
                VarHandle.storeStoreFence();
                objRememberedValue2 = SnapshotStateKt.derivedStateOf(editTileKt$$ExternalSyntheticLambda35);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            State state = (State) objRememberedValue2;
            Integer num = (Integer) state.getValue();
            boolean zChanged4 = (i4 == 32) | composerStartRestartGroup.changed(state);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                objRememberedValue3 = new EditTileKt$AutoScrollGrid$2$1(state, scrollState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            EffectsKt.LaunchedEffect(num, (Function2) objRememberedValue3, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda27 editTileKt$$ExternalSyntheticLambda27 = new EditTileKt$$ExternalSyntheticLambda27(i3);
            editTileKt$$ExternalSyntheticLambda27.f$0 = editTileListState;
            editTileKt$$ExternalSyntheticLambda27.f$1 = scrollState;
            editTileKt$$ExternalSyntheticLambda27.f$2 = paddingValues;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda27);
        }
    }

    public static final void AutoSelectTiles(EditTileListState editTileListState, MutableSelectionState mutableSelectionState, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1845410206);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(editTileListState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(mutableSelectionState) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1845410206, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.AutoSelectTiles (EditTile.kt:439)");
            }
            List<TileSpec> listTileSpecs = editTileListState.tileSpecs();
            int i3 = i2;
            TileSpec selection = mutableSelectionState.getSelection();
            Boolean boolValueOf = Boolean.valueOf(editTileListState.getDragInProgress());
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(editTileListState) | composerStartRestartGroup.changed(selection) | composerStartRestartGroup.changedInstance(listTileSpecs) | ((i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                EditTileKt$AutoSelectTiles$1$1 editTileKt$AutoSelectTiles$1$1 = new EditTileKt$AutoSelectTiles$1$1(editTileListState, selection, listTileSpecs, mutableSelectionState, null);
                composerStartRestartGroup.updateRememberedValue(editTileKt$AutoSelectTiles$1$1);
                objRememberedValue = editTileKt$AutoSelectTiles$1$1;
            }
            EffectsKt.LaunchedEffect(boolValueOf, selection, listTileSpecs, (Function2) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda15 editTileKt$$ExternalSyntheticLambda15 = new EditTileKt$$ExternalSyntheticLambda15();
            editTileKt$$ExternalSyntheticLambda15.f$0 = editTileListState;
            editTileKt$$ExternalSyntheticLambda15.f$1 = mutableSelectionState;
            editTileKt$$ExternalSyntheticLambda15.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda15);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AvailableTileGrid(java.util.List r29, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState r30, int r31, kotlin.jvm.functions.Function1 r32, com.android.systemui.qs.panels.ui.compose.DragAndDropState r33, androidx.compose.runtime.Composer r34, int r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.AvailableTileGrid(java.util.List, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState, int, kotlin.jvm.functions.Function1, com.android.systemui.qs.panels.ui.compose.DragAndDropState, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AvailableTileGridCell(com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel r49, com.android.systemui.qs.panels.ui.compose.DragAndDropState r50, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState r51, kotlin.jvm.functions.Function1 r52, androidx.compose.ui.Modifier r53, androidx.compose.runtime.Composer r54, int r55) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.AvailableTileGridCell(com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel, com.android.systemui.qs.panels.ui.compose.DragAndDropState, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void CategoryHeader(TileCategory tileCategory, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-476934284);
        int i3 = i | (composerStartRestartGroup.changed(tileCategory.ordinal()) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-476934284, i3, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.CategoryHeader (EditTile.kt:1099)");
            }
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(8.0f)), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            Painter painterPainterResource = PainterResources_androidKt.painterResource(tileCategory.getIconId(), composerStartRestartGroup, 0);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            IconKt.m1371Iconww6aTOc(painterPainterResource, (String) null, (Modifier) null, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), composerStartRestartGroup, 56, 4);
            String strLoad = TextExtKt.load(tileCategory.getLabel(), composerStartRestartGroup, 0);
            if (strLoad == null) {
                strLoad = "";
            }
            TextStyle titleMediumEmphasized = materialTheme.getTypography(composerStartRestartGroup, 0).getTitleMediumEmphasized();
            long jM1172getOnSurface0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU();
            i2 = 1;
            TextKt.m1734TextNvy7gAk(strLoad, null, jM1172getOnSurface0d7_KjU, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, titleMediumEmphasized, composerStartRestartGroup, 0, 0, 131066);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i2 = 1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda37 editTileKt$$ExternalSyntheticLambda37 = new EditTileKt$$ExternalSyntheticLambda37(i2);
            editTileKt$$ExternalSyntheticLambda37.f$1 = tileCategory;
            editTileKt$$ExternalSyntheticLambda37.f$0 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda37);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CurrentTilesGrid(com.android.systemui.qs.panels.ui.compose.EditTileListState r22, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState r23, kotlin.jvm.functions.Function1 r24, androidx.compose.runtime.Composer r25, int r26) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.CurrentTilesGrid(com.android.systemui.qs.panels.ui.compose.EditTileListState, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DefaultEditTileGrid(com.android.systemui.qs.panels.ui.compose.EditTileListState r24, java.util.List<com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel> r25, com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel r26, androidx.compose.runtime.snapshots.SnapshotStateList r27, androidx.compose.ui.Modifier r28, androidx.compose.foundation.ScrollState r29, kotlin.jvm.functions.Function0 r30, kotlin.jvm.functions.Function1 r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 702
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.DefaultEditTileGrid(com.android.systemui.qs.panels.ui.compose.EditTileListState, java.util.List, com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel, androidx.compose.runtime.snapshots.SnapshotStateList, androidx.compose.ui.Modifier, androidx.compose.foundation.ScrollState, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void EditModeScrollableColumn(com.android.systemui.qs.panels.ui.compose.EditTileListState r23, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState r24, androidx.compose.foundation.layout.PaddingValues r25, androidx.compose.foundation.ScrollState r26, kotlin.jvm.functions.Function1 r27, androidx.compose.ui.Modifier r28, kotlin.jvm.functions.Function3 r29, androidx.compose.runtime.Composer r30, int r31) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.EditModeScrollableColumn(com.android.systemui.qs.panels.ui.compose.EditTileListState, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.ScrollState, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014c  */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void EditTile(com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel r27, com.android.systemui.qs.panels.ui.compose.selection.ResizingState r28, kotlin.jvm.functions.Function0 r29, com.android.systemui.qs.panels.ui.compose.infinitegrid.TileColors r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.EditTile(com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel, com.android.systemui.qs.panels.ui.compose.selection.ResizingState, kotlin.jvm.functions.Function0, com.android.systemui.qs.panels.ui.compose.infinitegrid.TileColors, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void EditTiles(LazyGridScope lazyGridScope, EditTileListState editTileListState, MutableSelectionState mutableSelectionState, LazyGridState lazyGridState, CoroutineScope coroutineScope, Function1 function1, Function1 function12) {
        List<GridCell> tiles = editTileListState.getTiles();
        EditTileKt$$ExternalSyntheticLambda12 editTileKt$$ExternalSyntheticLambda12 = new EditTileKt$$ExternalSyntheticLambda12();
        EditTileKt$$ExternalSyntheticLambda13 editTileKt$$ExternalSyntheticLambda13 = new EditTileKt$$ExternalSyntheticLambda13();
        int size = tiles.size();
        EditTileKt$EditTile$2$1$1 editTileKt$EditTile$2$1$1 = new EditTileKt$EditTile$2$1$1(1);
        editTileKt$EditTile$2$1$1.$colors = editTileKt$$ExternalSyntheticLambda12;
        editTileKt$EditTile$2$1$1.$progress = tiles;
        VarHandle.storeStoreFence();
        EditTileKt$EditTiles$$inlined$itemsIndexed$2 editTileKt$EditTiles$$inlined$itemsIndexed$2 = new EditTileKt$EditTiles$$inlined$itemsIndexed$2();
        editTileKt$EditTiles$$inlined$itemsIndexed$2.$span = editTileKt$$ExternalSyntheticLambda13;
        editTileKt$EditTiles$$inlined$itemsIndexed$2.$items = tiles;
        VarHandle.storeStoreFence();
        EditTileKt$EditTiles$$inlined$itemsIndexed$3 editTileKt$EditTiles$$inlined$itemsIndexed$3 = new EditTileKt$EditTiles$$inlined$itemsIndexed$3();
        editTileKt$EditTiles$$inlined$itemsIndexed$3.$items = tiles;
        VarHandle.storeStoreFence();
        EditTileKt$EditTiles$$inlined$itemsIndexed$4 editTileKt$EditTiles$$inlined$itemsIndexed$4 = new EditTileKt$EditTiles$$inlined$itemsIndexed$4();
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$items = tiles;
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$listState$inlined = editTileListState;
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$selectionState$inlined = mutableSelectionState;
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$gridState$inlined = lazyGridState;
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$onResize$inlined = function12;
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$onRemoveTile$inlined = function1;
        editTileKt$EditTiles$$inlined$itemsIndexed$4.$coroutineScope$inlined = coroutineScope;
        VarHandle.storeStoreFence();
        lazyGridScope.items(size, editTileKt$EditTile$2$1$1, editTileKt$EditTiles$$inlined$itemsIndexed$2, editTileKt$EditTiles$$inlined$itemsIndexed$3, ComposableLambdaKt.composableLambdaInstance(-1942245546, true, editTileKt$EditTiles$$inlined$itemsIndexed$4));
    }

    public static final void NavBarInsetScrollZone(Modifier modifier, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2090685226);
        int i2 = i | 6;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2090685226, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.NavBarInsetScrollZone (EditTile.kt:414)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null);
            Alignment.Companion companion = Alignment.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            function2.invoke(composerStartRestartGroup, 6);
            Modifier modifierWindowInsetsBottomHeight = WindowInsetsSizeKt.windowInsetsBottomHeight(SizeKt.fillMaxWidth$default(ZIndexModifierKt.zIndex(boxScopeInstance.align(modifier, companion.getBottomCenter()), 2.0f), 0.0f, 1, null), WindowInsets_androidKt.getNavigationBars(WindowInsets.Companion, composerStartRestartGroup, 6));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new DozingToGoneTransitionViewModel$$ExternalSyntheticLambda0();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            BoxKt.Box(ScrollableKt.scrollable(modifierWindowInsetsBottomHeight, ScrollableStateKt.rememberScrollableState((Function1) objRememberedValue, composerStartRestartGroup, 6), Orientation.Vertical, true, false, null, null), composerStartRestartGroup, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda37 editTileKt$$ExternalSyntheticLambda37 = new EditTileKt$$ExternalSyntheticLambda37(0);
            editTileKt$$ExternalSyntheticLambda37.f$0 = modifier;
            editTileKt$$ExternalSyntheticLambda37.f$1 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda37);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RemoveButton(androidx.compose.ui.Modifier r19, kotlin.jvm.functions.Function0 r20, boolean r21, androidx.compose.runtime.Composer r22, int r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.RemoveButton(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.Composer, int):void");
    }

    public static final void SpacerGridCell(Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(607813919);
        int i2 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(607813919, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.SpacerGridCell (EditTile.kt:1268)");
            }
            BoxKt.Box(SizeKt.fillMaxWidth$default(SizeKt.m491height3ABfNKs(modifier, CommonTileDefaults.INSTANCE.getTileHeight(composerStartRestartGroup, 6)), 0.0f, 1, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda17 editTileKt$$ExternalSyntheticLambda17 = new EditTileKt$$ExternalSyntheticLambda17();
            editTileKt$$ExternalSyntheticLambda17.f$0 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:173:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TileGridCell(androidx.compose.foundation.lazy.grid.LazyGridItemScope r28, com.android.systemui.qs.panels.ui.model.TileGridCell r29, int r30, com.android.systemui.qs.panels.ui.compose.DragAndDropState r31, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState r32, androidx.compose.foundation.lazy.grid.LazyGridState r33, kotlin.jvm.functions.Function1 r34, kotlin.jvm.functions.Function1 r35, kotlinx.coroutines.CoroutineScope r36, int r37, androidx.compose.ui.Modifier r38, androidx.compose.runtime.Composer r39, int r40) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1107
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.TileGridCell(androidx.compose.foundation.lazy.grid.LazyGridItemScope, com.android.systemui.qs.panels.ui.model.TileGridCell, int, com.android.systemui.qs.panels.ui.compose.DragAndDropState, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState, androidx.compose.foundation.lazy.grid.LazyGridState, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlinx.coroutines.CoroutineScope, int, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void TileLazyGrid(GridCells.Fixed fixed, Modifier modifier, LazyGridState lazyGridState, PaddingValues paddingValues, Function1 function1, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2141089133);
        int i2 = i | (composerStartRestartGroup.changed(fixed) ? 4 : 2) | (composerStartRestartGroup.changed(modifier) ? 32 : 16) | (composerStartRestartGroup.changed(lazyGridState) ? 256 : 128) | (composerStartRestartGroup.changedInstance(function1) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192);
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2141089133, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileLazyGrid (EditTile.kt:678)");
            }
            Arrangement arrangement = Arrangement.INSTANCE;
            CommonTileDefaults commonTileDefaults = CommonTileDefaults.INSTANCE;
            LazyGridDslKt.LazyVerticalGrid(fixed, modifier, lazyGridState, paddingValues, false, arrangement.m384spacedBy0680j_4(commonTileDefaults.m6445getTileArrangementPaddingD9Ej5fM()), arrangement.m384spacedBy0680j_4(commonTileDefaults.m6445getTileArrangementPaddingD9Ej5fM()), null, false, null, function1, composerStartRestartGroup, (i2 & 14) | 102432768 | (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i2 & 896) | 3072, (i2 >> 12) & 14, 656);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda58 editTileKt$$ExternalSyntheticLambda58 = new EditTileKt$$ExternalSyntheticLambda58();
            editTileKt$$ExternalSyntheticLambda58.f$0 = fixed;
            editTileKt$$ExternalSyntheticLambda58.f$1 = modifier;
            editTileKt$$ExternalSyntheticLambda58.f$2 = lazyGridState;
            editTileKt$$ExternalSyntheticLambda58.f$3 = paddingValues;
            editTileKt$$ExternalSyntheticLambda58.f$4 = function1;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda58);
        }
    }

    public static final void TopBarSubtitle(EditTileListState editTileListState, MutableSelectionState mutableSelectionState, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-709347409);
        int i2 = i | (composerStartRestartGroup.changedInstance(editTileListState) ? 4 : 2) | (composerStartRestartGroup.changed(mutableSelectionState) ? 32 : 16);
        int i3 = 0;
        boolean z = true;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-709347409, i2, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.TopBarSubtitle (EditTile.kt:541)");
            }
            int i4 = i2 & 126;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-413675054, i4, -1, "com.android.systemui.qs.panels.ui.compose.infinitegrid.rememberEditModeState (EditTile.kt:519)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf(EditModeHeaderState.Idle, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Boolean boolValueOf = Boolean.valueOf(editTileListState.getDragInProgress());
            Boolean boolValueOf2 = Boolean.valueOf(mutableSelectionState.getSelected());
            Boolean boolValueOf3 = Boolean.valueOf(mutableSelectionState.getPlacementEnabled());
            if ((((i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) <= 32 || !composerStartRestartGroup.changed(mutableSelectionState)) && (i2 & 48) != 32) {
                z = false;
            }
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new EditTileKt$rememberEditModeState$1$1(mutableState, mutableSelectionState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, boolValueOf3, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            AnimatedContentKt.AnimatedContent((EditModeHeaderState) mutableState.getValue(), modifier, null, null, "EditModeTopBarSubtitle", null, ComposableSingletons$EditTileKt.INSTANCE.getLambda$1159725213$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), composerStartRestartGroup, 1597488, 44);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda27 editTileKt$$ExternalSyntheticLambda27 = new EditTileKt$$ExternalSyntheticLambda27(i3);
            editTileKt$$ExternalSyntheticLambda27.f$0 = editTileListState;
            editTileKt$$ExternalSyntheticLambda27.f$1 = mutableSelectionState;
            editTileKt$$ExternalSyntheticLambda27.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda27);
        }
    }
}
