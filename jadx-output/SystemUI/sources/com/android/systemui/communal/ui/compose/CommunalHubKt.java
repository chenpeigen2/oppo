package com.android.systemui.communal.ui.compose;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Icon;
import android.widget.RemoteViews;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.WidgetsKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ColorScheme;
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
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.window.core.layout.WindowSizeClass;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import com.android.compose.windowsizeclass.WindowSizeClassKt;
import com.android.systemui.R;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.model.CommunalContentSize;
import com.android.systemui.communal.ui.compose.CommunalHubKt$WidgetContent$3$1;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.CommunalEditModeViewModel;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import com.android.systemui.communal.util.DensityUtils;
import com.android.systemui.communal.util.WindowSizeUtils;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import com.oplus.zoom.common.ZoomParameterHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class CommunalHubKt {
    private static final String COMMUNAL_HUB_TEST_TAG = "communal_hub";

    public static final void AccessibilityContainer(BaseCommunalViewModel baseCommunalViewModel, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1963144233);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(baseCommunalViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        int i3 = 1;
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1963144233, i2, -1, "com.android.systemui.communal.ui.compose.AccessibilityContainer (CommunalHub.kt:2059)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(baseCommunalViewModel.isFocusable(), Boolean.FALSE, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 48, 14);
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null);
            if (((Boolean) stateCollectAsStateWithLifecycle.getValue()).booleanValue() && !baseCommunalViewModel.isEditMode()) {
                Modifier modifierFocusable$default = FocusableKt.focusable$default(companion, ((Boolean) stateCollectAsStateWithLifecycle.getValue()).booleanValue(), null, 2);
                CommunalHubKt$WidgetContent$3$1.AnonymousClass1 anonymousClass1 = new CommunalHubKt$WidgetContent$3$1.AnonymousClass1(i3);
                anonymousClass1.$model = context;
                anonymousClass1.$viewModel = baseCommunalViewModel;
                VarHandle.storeStoreFence();
                modifierWrapContentHeight$default = modifierWrapContentHeight$default.then(SemanticsModifierKt.semantics(modifierFocusable$default, false, anonymousClass1));
            }
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentHeight$default);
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
            if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function2, composerStartRestartGroup, (i2 >> 3) & 14)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda15 communalHubKt$$ExternalSyntheticLambda15 = new CommunalHubKt$$ExternalSyntheticLambda15(i4);
            communalHubKt$$ExternalSyntheticLambda15.f$0 = baseCommunalViewModel;
            communalHubKt$$ExternalSyntheticLambda15.f$1 = function2;
            communalHubKt$$ExternalSyntheticLambda15.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda15);
        }
    }

    public static final void AnimatedWidgetPlaceholder(Modifier modifier, Function0 function0, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(846136219);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(846136219, i2, -1, "com.android.systemui.communal.ui.compose.AnimatedWidgetPlaceholder (CommunalHub.kt:1565)");
            }
            HighlightedItem(modifier, ((Number) AnimateAsStateKt.animateFloatAsState(((Number) function0.invoke()).floatValue(), null, 0.0f, "PlaceholderAlpha", null, composerStartRestartGroup, 3072, 22).getValue()).floatValue(), composerStartRestartGroup, i2 & 14, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda15 communalHubKt$$ExternalSyntheticLambda15 = new CommunalHubKt$$ExternalSyntheticLambda15(i3);
            communalHubKt$$ExternalSyntheticLambda15.f$0 = modifier;
            communalHubKt$$ExternalSyntheticLambda15.f$1 = function0;
            communalHubKt$$ExternalSyntheticLambda15.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda15);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x02e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CommunalContent(com.android.systemui.communal.domain.model.CommunalContentModel r26, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r27, android.util.SizeF r28, boolean r29, androidx.compose.ui.Modifier r30, com.android.systemui.communal.widgets.WidgetConfigurator r31, int r32, com.android.systemui.communal.ui.compose.ContentListState r33, android.widget.RemoteViews.InteractionHandler r34, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection r35, com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel r36, com.android.compose.animation.scene.ContentScope r37, boolean r38, kotlin.jvm.functions.Function0 r39, androidx.compose.runtime.Composer r40, int r41, int r42) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.CommunalContent(com.android.systemui.communal.domain.model.CommunalContentModel, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel, android.util.SizeF, boolean, androidx.compose.ui.Modifier, com.android.systemui.communal.widgets.WidgetConfigurator, int, com.android.systemui.communal.ui.compose.ContentListState, android.widget.RemoteViews$InteractionHandler, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection, com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel, com.android.compose.animation.scene.ContentScope, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0693 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x07bf  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d A[PHI: r16
  0x008d: PHI (r16v12 int) = (r16v0 int), (r16v6 int), (r16v7 int) binds: [B:50:0x008b, B:60:0x00a8, B:59:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0120  */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CommunalHub(androidx.compose.ui.Modifier r39, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r40, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection r41, android.widget.RemoteViews.InteractionHandler r42, com.android.systemui.statusbar.phone.SystemUIDialogFactory r43, com.android.systemui.communal.widgets.WidgetConfigurator r44, kotlin.jvm.functions.Function0 r45, kotlin.jvm.functions.Function0 r46, com.android.compose.animation.scene.ContentScope r47, androidx.compose.runtime.Composer r48, int r49, int r50) {
        /*
            Method dump skipped, instructions count: 2266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.CommunalHub(androidx.compose.ui.Modifier, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection, android.widget.RemoteViews$InteractionHandler, com.android.systemui.statusbar.phone.SystemUIDialogFactory, com.android.systemui.communal.widgets.WidgetConfigurator, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, com.android.compose.animation.scene.ContentScope, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final long CommunalHub$lambda$14(MutableState mutableState) {
        return ((Offset) mutableState.getValue()).packedValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v13, types: [T, androidx.compose.runtime.snapshots.SnapshotStateList] */
    /* JADX WARN: Type inference failed for: r5v17, types: [T, com.android.systemui.communal.ui.compose.GridDragDropState] */
    /* renamed from: CommunalHubLazyGrid-4jxnFak, reason: not valid java name */
    public static final void m5602CommunalHubLazyGrid4jxnFak(BoxScope boxScope, List list, BaseCommunalViewModel baseCommunalViewModel, PaddingValues paddingValues, State state, int i, long j, LazyGridState lazyGridState, ContentListState contentListState, Function1 function1, Function1 function12, Function1 function13, WidgetConfigurator widgetConfigurator, RemoteViews.InteractionHandler interactionHandler, CommunalAppWidgetSection communalAppWidgetSection, ContentScope contentScope, Function1 function14, Composer composer, int i2) {
        PaddingValues paddingValues2;
        Composer composer2;
        int i3;
        BaseCommunalViewModel baseCommunalViewModel2;
        LazyGridState lazyGridState2;
        BoxScope boxScope2;
        long j2;
        Object obj;
        float fM5631getItemSpacingD9Ej5fM;
        LazyGridState lazyGridState3;
        Ref$ObjectRef ref$ObjectRef;
        WidgetConfigurator widgetConfigurator2;
        ContentListState contentListState2;
        Composer composer3;
        MutableState mutableState;
        BaseCommunalViewModel baseCommunalViewModel3;
        MutableState mutableState2;
        WindowSizeUtils.WindowSizeCategory windowSizeCategory;
        Modifier modifier;
        Float fValueOf = Float.valueOf(1.0f);
        Composer composerStartRestartGroup = composer.startRestartGroup(1977591980);
        int i4 = i2 | (composerStartRestartGroup.changedInstance(list) ? 32 : 16) | (composerStartRestartGroup.changedInstance(baseCommunalViewModel) ? 256 : 128) | (composerStartRestartGroup.changed(paddingValues) ? 2048 : 1024) | (composerStartRestartGroup.changed(state) ? 16384 : 8192);
        boolean zChanged = composerStartRestartGroup.changed(i);
        int i5 = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        int i6 = i4 | (zChanged ? 131072 : 65536);
        boolean zChanged2 = composerStartRestartGroup.changed(j);
        int i7 = OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        int i8 = i6 | (zChanged2 ? 1048576 : 524288) | (composerStartRestartGroup.changed(lazyGridState) ? 8388608 : 4194304) | (composerStartRestartGroup.changedInstance(contentListState) ? 67108864 : 33554432);
        int i9 = 54 | (composerStartRestartGroup.changed(widgetConfigurator) ? 256 : 128) | (composerStartRestartGroup.changedInstance(interactionHandler) ? 2048 : 1024) | (composerStartRestartGroup.changedInstance(communalAppWidgetSection) ? 16384 : 8192);
        if (composerStartRestartGroup.changed(contentScope)) {
            i5 = 131072;
        }
        int i10 = i9 | i5;
        if (composerStartRestartGroup.changedInstance(function14)) {
            i7 = 1048576;
        }
        int i11 = i10 | i7;
        if (composerStartRestartGroup.shouldExecute(((i8 & 306783379) == 306783378 && (599187 & i11) == 599186) ? false : true, i8 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1977591980, i8, i11, "com.android.systemui.communal.ui.compose.CommunalHubLazyGrid (CommunalHub.kt:955)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Alignment.Companion companion2 = Alignment.Companion;
            Modifier modifierAlign = boxScope.align(companion, companion2.getTopStart());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion3 = Composer.Companion;
            if (objRememberedValue == companion3.getEmpty()) {
                CommunalHubKt$$ExternalSyntheticLambda0 communalHubKt$$ExternalSyntheticLambda0 = new CommunalHubKt$$ExternalSyntheticLambda0(2);
                communalHubKt$$ExternalSyntheticLambda0.f$0 = function1;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(communalHubKt$$ExternalSyntheticLambda0);
                obj = communalHubKt$$ExternalSyntheticLambda0;
            } else {
                obj = objRememberedValue;
            }
            Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierAlign, (Function1) obj);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion3.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue2;
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = list;
            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            composerStartRestartGroup.startReplaceGroup(2090383743);
            composerStartRestartGroup.startReplaceGroup(2090384573);
            boolean zIsCompactWindow = isCompactWindow(composerStartRestartGroup, 0);
            composerStartRestartGroup.endReplaceGroup();
            if (zIsCompactWindow) {
                composerStartRestartGroup.startReplaceGroup(2090385534);
                composerStartRestartGroup.endReplaceGroup();
                fM5631getItemSpacingD9Ej5fM = Dimensions.Companion.m5632getItemSpacingCompactD9Ej5fM();
            } else {
                composerStartRestartGroup.startReplaceGroup(2090387580);
                boolean zIsMediumWindow = isMediumWindow(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                if (zIsMediumWindow) {
                    composerStartRestartGroup.startReplaceGroup(2090388605);
                    fM5631getItemSpacingD9Ej5fM = getHubDimensions(composerStartRestartGroup, 0).m5620getItemSpacingMediumD9Ej5fM();
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(2090389943);
                    composerStartRestartGroup.endReplaceGroup();
                    fM5631getItemSpacingD9Ej5fM = Dimensions.Companion.m5631getItemSpacingD9Ej5fM();
                }
            }
            float f = fM5631getItemSpacingD9Ej5fM;
            composerStartRestartGroup.endReplaceGroup();
            WindowSizeUtils.WindowSizeCategory windowSizeCategory2 = WindowSizeUtils.getWindowSizeCategory((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()));
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion3.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt.mutableStateOf(fValueOf, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue3;
            if (baseCommunalViewModel.isEditMode() && (baseCommunalViewModel instanceof CommunalEditModeViewModel)) {
                composerStartRestartGroup.startReplaceGroup(377862972);
                ref$ObjectRef2.element = contentListState.getList();
                int i12 = i8 >> 21;
                int i13 = i12 & 14;
                ref$ObjectRef3.element = GridDragDropStateKt.rememberGridDragDropState(lazyGridState, contentListState, function13, composerStartRestartGroup, (i12 & 126) | 384);
                mutableState2 = mutableState3;
                windowSizeCategory = windowSizeCategory2;
                mutableState = mutableState4;
                ref$ObjectRef = ref$ObjectRef2;
                Modifier modifierM5650dragContainerA5_d8yw = GridDragDropStateKt.m5650dragContainerA5_d8yw(SizeKt.fillMaxSize$default(modifierOnGloballyPositioned, 0.0f, 1, null), (GridDragDropState) ref$ObjectRef3.element, (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection()), i, j, baseCommunalViewModel);
                baseCommunalViewModel3 = baseCommunalViewModel;
                SizeInfo sizeInfo = (SizeInfo) mutableState2.getValue();
                CommunalEditModeViewModel communalEditModeViewModel = (CommunalEditModeViewModel) baseCommunalViewModel3;
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                Object obj2 = objRememberedValue4;
                if (objRememberedValue4 == companion3.getEmpty()) {
                    CommunalHubKt$$ExternalSyntheticLambda21 communalHubKt$$ExternalSyntheticLambda21 = new CommunalHubKt$$ExternalSyntheticLambda21(5);
                    communalHubKt$$ExternalSyntheticLambda21.f$0 = mutableState;
                    VarHandle.storeStoreFence();
                    composerStartRestartGroup.updateRememberedValue(communalHubKt$$ExternalSyntheticLambda21);
                    obj2 = communalHubKt$$ExternalSyntheticLambda21;
                }
                widgetConfigurator2 = widgetConfigurator;
                DragAndDropTargetState dragAndDropTargetStateM5640rememberDragAndDropTargetStateLiby8ZU = DragAndDropTargetStateKt.m5640rememberDragAndDropTargetStateLiby8ZU(lazyGridState, sizeInfo, j, contentListState, communalEditModeViewModel, function14, (Function1) obj2, composerStartRestartGroup, i13 | 1572864 | ((i8 >> 12) & 896) | ((i8 >> 15) & 7168) | ((i11 >> 3) & 458752));
                lazyGridState3 = lazyGridState;
                j2 = j;
                contentListState2 = contentListState;
                composer3 = composerStartRestartGroup;
                Modifier modifierDragAndDropTarget = DragAndDropTargetStateKt.dragAndDropTarget(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), dragAndDropTargetStateM5640rememberDragAndDropTargetStateLiby8ZU, composer3, 6);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierDragAndDropTarget);
                ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
                Function0 constructor = companion4.getConstructor();
                if (composer3.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor);
                } else {
                    composer3.useNode();
                }
                Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer3);
                ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                composer3.endNode();
                composer3.endReplaceGroup();
                modifier = modifierM5650dragContainerA5_d8yw;
            } else {
                lazyGridState3 = lazyGridState;
                j2 = j;
                ref$ObjectRef = ref$ObjectRef2;
                widgetConfigurator2 = widgetConfigurator;
                contentListState2 = contentListState;
                composer3 = composerStartRestartGroup;
                mutableState = mutableState4;
                baseCommunalViewModel3 = baseCommunalViewModel;
                mutableState2 = mutableState3;
                windowSizeCategory = windowSizeCategory2;
                composer3.startReplaceGroup(379341207);
                composer3.endReplaceGroup();
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(modifierOnGloballyPositioned, 0.0f, 1, null);
                mutableState.setValue(fValueOf);
                modifier = modifierFillMaxSize$default;
            }
            GridDragDropState gridDragDropState = (GridDragDropState) ref$ObjectRef3.element;
            CommunalHubKt$$ExternalSyntheticLambda53 communalHubKt$$ExternalSyntheticLambda53 = new CommunalHubKt$$ExternalSyntheticLambda53();
            communalHubKt$$ExternalSyntheticLambda53.f$0 = ref$ObjectRef;
            communalHubKt$$ExternalSyntheticLambda53.f$1 = mutableState2;
            communalHubKt$$ExternalSyntheticLambda53.f$2 = state;
            communalHubKt$$ExternalSyntheticLambda53.f$3 = windowSizeCategory;
            communalHubKt$$ExternalSyntheticLambda53.f$4 = baseCommunalViewModel3;
            communalHubKt$$ExternalSyntheticLambda53.f$5 = lazyGridState3;
            communalHubKt$$ExternalSyntheticLambda53.f$6 = ref$ObjectRef3;
            communalHubKt$$ExternalSyntheticLambda53.f$7 = paddingValues;
            communalHubKt$$ExternalSyntheticLambda53.f$8 = contentListState2;
            communalHubKt$$ExternalSyntheticLambda53.f$9 = interactionHandler;
            communalHubKt$$ExternalSyntheticLambda53.f$10 = communalAppWidgetSection;
            communalHubKt$$ExternalSyntheticLambda53.f$11 = contentScope;
            communalHubKt$$ExternalSyntheticLambda53.f$12 = widgetConfigurator2;
            communalHubKt$$ExternalSyntheticLambda53.f$13 = mutableState;
            VarHandle.storeStoreFence();
            composer2 = composer3;
            i3 = i;
            baseCommunalViewModel2 = baseCommunalViewModel3;
            lazyGridState2 = lazyGridState3;
            boxScope2 = boxScope;
            m5603HorizontalGridWrappertOXsyB8(paddingValues, lazyGridState2, gridDragDropState, function12, f, f, modifier, communalHubKt$$ExternalSyntheticLambda53, composer2, ((i8 >> 9) & 14) | ((i8 >> 18) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 3072);
            paddingValues2 = paddingValues;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            paddingValues2 = paddingValues;
            composer2 = composerStartRestartGroup;
            i3 = i;
            baseCommunalViewModel2 = baseCommunalViewModel;
            lazyGridState2 = lazyGridState;
            boxScope2 = boxScope;
            j2 = j;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda54 communalHubKt$$ExternalSyntheticLambda54 = new CommunalHubKt$$ExternalSyntheticLambda54();
            communalHubKt$$ExternalSyntheticLambda54.f$0 = boxScope2;
            communalHubKt$$ExternalSyntheticLambda54.f$1 = list;
            communalHubKt$$ExternalSyntheticLambda54.f$2 = baseCommunalViewModel2;
            communalHubKt$$ExternalSyntheticLambda54.f$3 = paddingValues2;
            communalHubKt$$ExternalSyntheticLambda54.f$4 = state;
            communalHubKt$$ExternalSyntheticLambda54.f$5 = i3;
            communalHubKt$$ExternalSyntheticLambda54.f$6 = j2;
            communalHubKt$$ExternalSyntheticLambda54.f$7 = lazyGridState2;
            communalHubKt$$ExternalSyntheticLambda54.f$8 = contentListState;
            communalHubKt$$ExternalSyntheticLambda54.f$9 = function1;
            communalHubKt$$ExternalSyntheticLambda54.f$10 = function12;
            communalHubKt$$ExternalSyntheticLambda54.f$11 = function13;
            communalHubKt$$ExternalSyntheticLambda54.f$12 = widgetConfigurator;
            communalHubKt$$ExternalSyntheticLambda54.f$13 = interactionHandler;
            communalHubKt$$ExternalSyntheticLambda54.f$14 = communalAppWidgetSection;
            communalHubKt$$ExternalSyntheticLambda54.f$15 = contentScope;
            communalHubKt$$ExternalSyntheticLambda54.f$16 = function14;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda54);
        }
    }

    public static final void CtaTileInViewModeContent(BaseCommunalViewModel baseCommunalViewModel, Modifier modifier, Composer composer, int i) {
        int i2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1975660102);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(baseCommunalViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1975660102, i2, -1, "com.android.systemui.communal.ui.compose.CtaTileInViewModeContent (CommunalHub.kt:1575)");
            }
            ColorScheme colorScheme = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0);
            CardColors cardColorsM1128cardColorsro_MJ88 = CardDefaults.INSTANCE.m1128cardColorsro_MJ88(colorScheme.m1180getPrimary0d7_KjU(), colorScheme.m1164getOnPrimary0d7_KjU(), 0L, 0L, composerStartRestartGroup, 0, 12);
            DensityUtils.Companion companion = DensityUtils.Companion;
            RoundedCornerShape roundedCornerShapeM638RoundedCornerShapea9UjIt4 = RoundedCornerShapeKt.m638RoundedCornerShapea9UjIt4(companion.m5671getAdjustedDpu2uoSUM(68), companion.m5671getAdjustedDpu2uoSUM(34), companion.m5671getAdjustedDpu2uoSUM(68), companion.m5671getAdjustedDpu2uoSUM(34));
            CommunalHubKt$$ExternalSyntheticLambda34 communalHubKt$$ExternalSyntheticLambda34 = new CommunalHubKt$$ExternalSyntheticLambda34(i4);
            communalHubKt$$ExternalSyntheticLambda34.f$0 = colorScheme;
            communalHubKt$$ExternalSyntheticLambda34.f$1 = baseCommunalViewModel;
            VarHandle.storeStoreFence();
            i3 = 1;
            CardKt.Card(modifier, roundedCornerShapeM638RoundedCornerShapea9UjIt4, cardColorsM1128cardColorsro_MJ88, null, null, ComposableLambdaKt.rememberComposableLambda(-2139731156, true, communalHubKt$$ExternalSyntheticLambda34, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 3) & 14) | 196608, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i3 = 1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda2 communalHubKt$$ExternalSyntheticLambda2 = new CommunalHubKt$$ExternalSyntheticLambda2(i3);
            communalHubKt$$ExternalSyntheticLambda2.f$0 = baseCommunalViewModel;
            communalHubKt$$ExternalSyntheticLambda2.f$1 = modifier;
            communalHubKt$$ExternalSyntheticLambda2.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DisabledWidgetPlaceholder(com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent.DisabledWidget r24, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r25, androidx.compose.ui.Modifier r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.DisabledWidgetPlaceholder(com.android.systemui.communal.domain.model.CommunalContentModel$WidgetContent$DisabledWidget, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void DisclaimerBottomSheetContent(Function0 function0, Composer composer, int i) {
        Function0 function02;
        Composer composer2;
        Object obj;
        Composer composerStartRestartGroup = composer.startRestartGroup(31097356);
        int i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(31097356, i2, -1, "com.android.systemui.communal.ui.compose.DisclaimerBottomSheetContent (CommunalHub.kt:602)");
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            ColorScheme colorScheme = materialTheme.getColorScheme(composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM465paddingVpY3zN4 = PaddingKt.m465paddingVpY3zN4(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m4514constructorimpl(32.0f), Dp.m4514constructorimpl(24.0f));
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getCenter(), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM465paddingVpY3zN4);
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
            IconKt.m1372Iconww6aTOc(WidgetsKt.getWidgets(Icons.Outlined.INSTANCE), (String) null, SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(32.0f)), colorScheme.m1180getPrimary0d7_KjU(), composerStartRestartGroup, 432, 0);
            SpacerKt.Spacer(SizeKt.m491height3ABfNKs(companion, Dp.m4514constructorimpl(16.0f)), composerStartRestartGroup, 6);
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.communal_widgets_disclaimer_title, composerStartRestartGroup, 0), null, colorScheme.m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getHeadlineMedium(), composerStartRestartGroup, 0, 0, 130042);
            SpacerKt.Spacer(SizeKt.m491height3ABfNKs(companion, Dp.m4514constructorimpl(16.0f)), composerStartRestartGroup, 6);
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.communal_widgets_disclaimer_text, composerStartRestartGroup, 0), null, colorScheme.m1173getOnSurfaceVariant0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 0, 0, 262138);
            Modifier modifierM493heightInVpY3zN4$default = SizeKt.m493heightInVpY3zN4$default(SizeKt.m511widthInVpY3zN4$default(PaddingKt.m465paddingVpY3zN4(companion, Dp.m4514constructorimpl(26.0f), Dp.m4514constructorimpl(16.0f)), Dp.m4514constructorimpl(200.0f), 0.0f, 2), Dp.m4514constructorimpl(56.0f), 0.0f, 2, null);
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.getEmpty()) {
                CommunalHubKt$$ExternalSyntheticLambda36 communalHubKt$$ExternalSyntheticLambda36 = new CommunalHubKt$$ExternalSyntheticLambda36(0);
                function02 = function0;
                communalHubKt$$ExternalSyntheticLambda36.f$0 = function02;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(communalHubKt$$ExternalSyntheticLambda36);
                obj = communalHubKt$$ExternalSyntheticLambda36;
            } else {
                function02 = function0;
                obj = objRememberedValue;
            }
            composer2 = composerStartRestartGroup;
            ButtonKt.Button((Function0) obj, modifierM493heightInVpY3zN4$default, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$CommunalHubKt.INSTANCE.getLambda$878073318$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), composer2, 805306416, 508);
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function02 = function0;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda37 communalHubKt$$ExternalSyntheticLambda37 = new CommunalHubKt$$ExternalSyntheticLambda37(0);
            communalHubKt$$ExternalSyntheticLambda37.f$0 = function02;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda37);
        }
    }

    public static final void EmptyStateCta(PaddingValues paddingValues, BaseCommunalViewModel baseCommunalViewModel, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1754062866);
        int i2 = i | (composerStartRestartGroup.changed(paddingValues) ? 4 : 2) | (composerStartRestartGroup.changedInstance(baseCommunalViewModel) ? 32 : 16);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1754062866, i2, -1, "com.android.systemui.communal.ui.compose.EmptyStateCta (CommunalHub.kt:1192)");
            }
            ColorScheme colorScheme = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getCenter(), false);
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
            Modifier modifierPadding = PaddingKt.padding(SizeKt.m491height3ABfNKs(companion, getHubDimensions(composerStartRestartGroup, 0).m5618getGridHeightD9Ej5fM()), paddingValues);
            CardColors cardColorsM1128cardColorsro_MJ88 = CardDefaults.INSTANCE.m1128cardColorsro_MJ88(colorScheme.m1180getPrimary0d7_KjU(), colorScheme.m1164getOnPrimary0d7_KjU(), 0L, 0L, composerStartRestartGroup, 0, 12);
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(80));
            CommunalHubKt$$ExternalSyntheticLambda34 communalHubKt$$ExternalSyntheticLambda34 = new CommunalHubKt$$ExternalSyntheticLambda34(i3);
            communalHubKt$$ExternalSyntheticLambda34.f$0 = colorScheme;
            communalHubKt$$ExternalSyntheticLambda34.f$1 = baseCommunalViewModel;
            VarHandle.storeStoreFence();
            CardKt.Card(modifierPadding, roundedCornerShapeM637RoundedCornerShape0680j_4, cardColorsM1128cardColorsro_MJ88, null, null, ComposableLambdaKt.rememberComposableLambda(1122335462, true, communalHubKt$$ExternalSyntheticLambda34, composerStartRestartGroup, 54), composerStartRestartGroup, 196608, 24);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda28 communalHubKt$$ExternalSyntheticLambda28 = new CommunalHubKt$$ExternalSyntheticLambda28(1);
            communalHubKt$$ExternalSyntheticLambda28.f$0 = paddingValues;
            communalHubKt$$ExternalSyntheticLambda28.f$1 = baseCommunalViewModel;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda28);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void HighlightedItem(androidx.compose.ui.Modifier r9, float r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
        /*
            r0 = -1602272507(0xffffffffa07f4305, float:-2.1621515E-19)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            r1 = r13 & 1
            if (r1 == 0) goto Le
            r2 = r12 | 6
            goto L1e
        Le:
            r2 = r12 & 6
            if (r2 != 0) goto L1d
            boolean r2 = r11.changed(r9)
            if (r2 == 0) goto L1a
            r2 = 4
            goto L1b
        L1a:
            r2 = 2
        L1b:
            r2 = r2 | r12
            goto L1e
        L1d:
            r2 = r12
        L1e:
            r3 = r13 & 2
            r4 = 32
            if (r3 == 0) goto L27
            r2 = r2 | 48
            goto L36
        L27:
            r5 = r12 & 48
            if (r5 != 0) goto L36
            boolean r5 = r11.changed(r10)
            if (r5 == 0) goto L33
            r5 = r4
            goto L35
        L33:
            r5 = 16
        L35:
            r2 = r2 | r5
        L36:
            r5 = r2 & 19
            r6 = 18
            r7 = 0
            r8 = 1
            if (r5 == r6) goto L40
            r5 = r8
            goto L41
        L40:
            r5 = r7
        L41:
            r6 = r2 & 1
            boolean r5 = r11.shouldExecute(r5, r6)
            if (r5 == 0) goto Lb7
            if (r1 == 0) goto L4d
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
        L4d:
            if (r3 == 0) goto L51
            r10 = 1065353216(0x3f800000, float:1.0)
        L51:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L5d
            r1 = -1
            java.lang.String r3 = "com.android.systemui.communal.ui.compose.HighlightedItem (CommunalHub.kt:1541)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r3)
        L5d:
            androidx.compose.ui.graphics.SolidColor r0 = new androidx.compose.ui.graphics.SolidColor
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r11, r7)
            long r5 = r1.m1180getPrimary0d7_KjU()
            r0.<init>(r5)
            r1 = 17104904(0x1050008, float:2.4428264E-38)
            r3 = 6
            float r1 = androidx.compose.ui.res.PrimitiveResources_androidKt.dimensionResource(r1, r11, r3)
            boolean r3 = r11.changed(r1)
            boolean r5 = r11.changed(r0)
            r3 = r3 | r5
            r2 = r2 & 112(0x70, float:1.57E-43)
            if (r2 != r4) goto L82
            goto L83
        L82:
            r8 = r7
        L83:
            r2 = r3 | r8
            java.lang.Object r3 = r11.rememberedValue()
            if (r2 != 0) goto L93
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto La4
        L93:
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda16 r3 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda16
            r3.<init>()
            r3.f$0 = r1
            r3.f$1 = r0
            r3.f$2 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r3)
        La4:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.DrawModifierKt.drawBehind(r9, r3)
            androidx.compose.foundation.layout.BoxKt.Box(r0, r11, r7)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lba
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lba
        Lb7:
            r11.skipToGroupEnd()
        Lba:
            androidx.compose.runtime.ScopeUpdateScope r11 = r11.endRestartGroup()
            if (r11 == 0) goto Ld3
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda17 r0 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda17
            r0.<init>()
            r0.f$0 = r9
            r0.f$1 = r10
            r0.f$2 = r12
            r0.f$3 = r13
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateScope(r0)
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.HighlightedItem(androidx.compose.ui.Modifier, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* renamed from: HorizontalGridWrapper-tOXsyB8, reason: not valid java name */
    public static final void m5603HorizontalGridWrappertOXsyB8(PaddingValues paddingValues, LazyGridState lazyGridState, GridDragDropState gridDragDropState, Function1 function1, float f, float f2, Modifier modifier, CommunalHubKt$$ExternalSyntheticLambda53 communalHubKt$$ExternalSyntheticLambda53, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(875835493);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(paddingValues) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(lazyGridState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(gridDragDropState) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= composerStartRestartGroup.changed(f2) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(communalHubKt$$ExternalSyntheticLambda53) ? 8388608 : 4194304;
        }
        if (composerStartRestartGroup.shouldExecute((4793491 & i2) != 4793490, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(875835493, i2, -1, "com.android.systemui.communal.ui.compose.HorizontalGridWrapper (CommunalHub.kt:888)");
            }
            boolean z = (gridDragDropState != null ? gridDragDropState.getDraggingItemKey() : null) != null;
            composerStartRestartGroup.startReplaceGroup(89336860);
            int i3 = i2 << 6;
            ResponsiveLazyHorizontalGridKt.m5658ResponsiveLazyHorizontalGridhW5Ac_0(isCompactWindow(composerStartRestartGroup, 0) ? 0.0f : 1.5f, modifier, lazyGridState, function1, paddingValues, true, f, f2, LazyGridSnapLayoutInfoProviderKt.rememberSnapFlingBehavior(lazyGridState, SnapPosition.Start.INSTANCE, composerStartRestartGroup, ((i2 >> 3) & 14) | 48, 0), !z, null, communalHubKt$$ExternalSyntheticLambda53, composerStartRestartGroup, 196608 | ((i2 >> 15) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | ((i2 << 3) & 896) | (i2 & 7168) | ((i2 << 12) & 57344) | (i3 & 3670016) | (i3 & 29360128), (i2 >> 18) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT, 1024);
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda56 communalHubKt$$ExternalSyntheticLambda56 = new CommunalHubKt$$ExternalSyntheticLambda56();
            communalHubKt$$ExternalSyntheticLambda56.f$0 = paddingValues;
            communalHubKt$$ExternalSyntheticLambda56.f$1 = lazyGridState;
            communalHubKt$$ExternalSyntheticLambda56.f$2 = gridDragDropState;
            communalHubKt$$ExternalSyntheticLambda56.f$3 = function1;
            communalHubKt$$ExternalSyntheticLambda56.f$4 = f;
            communalHubKt$$ExternalSyntheticLambda56.f$5 = f2;
            communalHubKt$$ExternalSyntheticLambda56.f$6 = modifier;
            communalHubKt$$ExternalSyntheticLambda56.f$7 = communalHubKt$$ExternalSyntheticLambda53;
            communalHubKt$$ExternalSyntheticLambda56.f$8 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda56);
        }
    }

    public static final void ObserveNewWidgetAddedEffect(List list, LazyGridState lazyGridState, BaseCommunalViewModel baseCommunalViewModel, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1770238181);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(lazyGridState) ? 32 : 16;
        }
        int i3 = i2;
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1770238181, i3, -1, "com.android.systemui.communal.ui.compose.ObserveNewWidgetAddedEffect (CommunalHub.kt:705)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new ArrayList();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            List list2 = (List) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState = (MutableState) objRememberedValue3;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(list2) | ((i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32) | composerStartRestartGroup.changedInstance(coroutineScope);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == companion.getEmpty()) {
                CommunalHubKt$ObserveNewWidgetAddedEffect$1$1 communalHubKt$ObserveNewWidgetAddedEffect$1$1 = new CommunalHubKt$ObserveNewWidgetAddedEffect$1$1(list, list2, lazyGridState, coroutineScope, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(communalHubKt$ObserveNewWidgetAddedEffect$1$1);
                objRememberedValue4 = communalHubKt$ObserveNewWidgetAddedEffect$1$1;
            }
            EffectsKt.LaunchedEffect(list, (Function2) objRememberedValue4, composerStartRestartGroup, i3 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda29 communalHubKt$$ExternalSyntheticLambda29 = new CommunalHubKt$$ExternalSyntheticLambda29(i4);
            communalHubKt$$ExternalSyntheticLambda29.f$0 = list;
            communalHubKt$$ExternalSyntheticLambda29.f$1 = lazyGridState;
            communalHubKt$$ExternalSyntheticLambda29.f$2 = baseCommunalViewModel;
            communalHubKt$$ExternalSyntheticLambda29.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda29);
        }
    }

    public static final void ObserveScrollEffect(LazyGridState lazyGridState, BaseCommunalViewModel baseCommunalViewModel, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1825347584);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(lazyGridState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(baseCommunalViewModel) ? 32 : 16;
        }
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1825347584, i2, -1, "com.android.systemui.communal.ui.compose.ObserveScrollEffect (CommunalHub.kt:647)");
            }
            int i4 = i2 & 14;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(baseCommunalViewModel) | (i4 == 4);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new CommunalHubKt$ObserveScrollEffect$1$1(lazyGridState, baseCommunalViewModel, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(lazyGridState, (Function2) objRememberedValue, composerStartRestartGroup, i4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda15 communalHubKt$$ExternalSyntheticLambda15 = new CommunalHubKt$$ExternalSyntheticLambda15(i3);
            communalHubKt$$ExternalSyntheticLambda15.f$1 = lazyGridState;
            communalHubKt$$ExternalSyntheticLambda15.f$0 = baseCommunalViewModel;
            communalHubKt$$ExternalSyntheticLambda15.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda15);
        }
    }

    public static final void PendingWidgetPlaceholder(CommunalContentModel.WidgetContent.PendingWidget pendingWidget, Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        Icon iconCreateWithResource;
        Composer composerStartRestartGroup = composer.startRestartGroup(127270360);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(pendingWidget) ? 4 : 2) | i;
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
                ComposerKt.traceEventStart(127270360, i3, -1, "com.android.systemui.communal.ui.compose.PendingWidgetPlaceholder (CommunalHub.kt:1919)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            if (pendingWidget.getIcon() != null) {
                iconCreateWithResource = Icon.createWithBitmap(pendingWidget.getIcon());
                iconCreateWithResource.getClass();
            } else {
                iconCreateWithResource = Icon.createWithResource(context, android.R.drawable.sym_def_app_icon);
                iconCreateWithResource.getClass();
            }
            Modifier modifierM138backgroundbw27NRU = BackgroundKt.m138backgroundbw27NRU(modifier, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1198getSurfaceVariant0d7_KjU(), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(PrimitiveResources_androidKt.dimensionResource(android.R.dimen.system_app_widget_background_radius, composerStartRestartGroup, 6)));
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getCenter(), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM138backgroundbw27NRU);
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
            ImageKt.Image(DrawablePainterKt.rememberDrawablePainter(iconCreateWithResource.loadDrawable(context), composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R.string.icon_description_for_pending_widget, composerStartRestartGroup, 0), SizeKt.m504size3ABfNKs(Modifier.Companion, Dimensions.Companion.m5630getIconSizeD9Ej5fM()), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 392, 120);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda14 communalHubKt$$ExternalSyntheticLambda14 = new CommunalHubKt$$ExternalSyntheticLambda14();
            communalHubKt$$ExternalSyntheticLambda14.f$0 = pendingWidget;
            communalHubKt$$ExternalSyntheticLambda14.f$1 = modifier;
            communalHubKt$$ExternalSyntheticLambda14.f$2 = i;
            communalHubKt$$ExternalSyntheticLambda14.f$3 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda14);
        }
    }

    /* renamed from: ResizableItemFrameWrapper-iBr3E7A, reason: not valid java name */
    public static final void m5604ResizableItemFrameWrapperiBr3E7A(String str, long j, LazyGridState lazyGridState, PaddingValues paddingValues, Arrangement.Vertical vertical, boolean z, int i, int i2, Modifier modifier, Function0 function0, ResizeableItemFrameViewModel resizeableItemFrameViewModel, Function1 function1, Function3 function3, Composer composer, int i3) {
        String str2;
        long j2;
        LazyGridState lazyGridState2;
        Composer composer2;
        Function0 function02 = function0;
        ResizeableItemFrameViewModel resizeableItemFrameViewModel2 = resizeableItemFrameViewModel;
        Function1 function12 = function1;
        Composer composerStartRestartGroup = composer.startRestartGroup(1573358422);
        int i4 = i3 | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changed(j) ? 32 : 16) | (composerStartRestartGroup.changed(lazyGridState) ? 256 : 128) | (composerStartRestartGroup.changed(paddingValues) ? 2048 : 1024) | (composerStartRestartGroup.changed(vertical) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192) | (composerStartRestartGroup.changed(z) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) | (composerStartRestartGroup.changed(i) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) | (composerStartRestartGroup.changed(i2) ? 8388608 : 4194304) | (composerStartRestartGroup.changed(modifier) ? 67108864 : 33554432) | (composerStartRestartGroup.changedInstance(function02) ? 536870912 : 268435456);
        int i5 = 384 | (composerStartRestartGroup.changedInstance(resizeableItemFrameViewModel2) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function12) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute(((i4 & 306783379) == 306783378 && (i5 & 147) == 146) ? false : true, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1573358422, i4, i5, "com.android.systemui.communal.ui.compose.ResizableItemFrameWrapper (CommunalHub.kt:758)");
            }
            if (resizeableItemFrameViewModel2 == null) {
                composerStartRestartGroup.startReplaceGroup(943202123);
                function3.invoke(modifier, composerStartRestartGroup, Integer.valueOf(((i4 >> 24) & 14) | 48));
                composerStartRestartGroup.endReplaceGroup();
                str2 = str;
                j2 = j;
                lazyGridState2 = lazyGridState;
                composer2 = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(943262480);
                CommunalHubKt$$ExternalSyntheticLambda37 communalHubKt$$ExternalSyntheticLambda37 = new CommunalHubKt$$ExternalSyntheticLambda37(2);
                communalHubKt$$ExternalSyntheticLambda37.f$0 = function3;
                VarHandle.storeStoreFence();
                int i6 = i4 >> 12;
                int i7 = i5 << 18;
                int i8 = (i6 & 458752) | (i6 & 896) | 100663296 | (i6 & 7168) | (i7 & 3670016) | (i7 & 29360128);
                composer2 = composerStartRestartGroup;
                str2 = str;
                j2 = j;
                lazyGridState2 = lazyGridState;
                ResizeableItemFrameKt.m5655ResizableItemFramekAcpLy0(str2, j2, lazyGridState2, paddingValues, vertical, modifier, z, 0.0f, 0.0f, 0L, 0.0f, 0.0f, i, i2, 1, function0, resizeableItemFrameViewModel, function1, ComposableLambdaKt.rememberComposableLambda(415176631, true, communalHubKt$$ExternalSyntheticLambda37, composerStartRestartGroup, 54), composer2, (65534 & i4) | ((i4 >> 9) & 458752) | ((i4 << 3) & 3670016), i8, 3968);
                function02 = function0;
                resizeableItemFrameViewModel2 = resizeableItemFrameViewModel;
                function12 = function1;
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            str2 = str;
            j2 = j;
            lazyGridState2 = lazyGridState;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda62 communalHubKt$$ExternalSyntheticLambda62 = new CommunalHubKt$$ExternalSyntheticLambda62();
            communalHubKt$$ExternalSyntheticLambda62.f$0 = str2;
            communalHubKt$$ExternalSyntheticLambda62.f$1 = j2;
            communalHubKt$$ExternalSyntheticLambda62.f$2 = lazyGridState2;
            communalHubKt$$ExternalSyntheticLambda62.f$3 = paddingValues;
            communalHubKt$$ExternalSyntheticLambda62.f$4 = vertical;
            communalHubKt$$ExternalSyntheticLambda62.f$5 = z;
            communalHubKt$$ExternalSyntheticLambda62.f$6 = i;
            communalHubKt$$ExternalSyntheticLambda62.f$7 = i2;
            communalHubKt$$ExternalSyntheticLambda62.f$8 = modifier;
            communalHubKt$$ExternalSyntheticLambda62.f$9 = function02;
            communalHubKt$$ExternalSyntheticLambda62.f$10 = resizeableItemFrameViewModel2;
            communalHubKt$$ExternalSyntheticLambda62.f$11 = function12;
            communalHubKt$$ExternalSyntheticLambda62.f$12 = function3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda62);
        }
    }

    public static final void ScrollOnUpdatedLiveContentEffect(List list, LazyGridState lazyGridState, Composer composer, int i) {
        List list2;
        LazyGridState lazyGridState2;
        Composer composerStartRestartGroup = composer.startRestartGroup(483517442);
        int i2 = i | (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | (composerStartRestartGroup.changed(lazyGridState) ? 32 : 16);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(483517442, i2, -1, "com.android.systemui.communal.ui.compose.ScrollOnUpdatedLiveContentEffect (CommunalHub.kt:665)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new ArrayList();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            List list3 = (List) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.mutableStateOf(Boolean.TRUE, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState = (MutableState) objRememberedValue2;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(list3) | ((i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                list2 = list;
                lazyGridState2 = lazyGridState;
                CommunalHubKt$ScrollOnUpdatedLiveContentEffect$1$1 communalHubKt$ScrollOnUpdatedLiveContentEffect$1$1 = new CommunalHubKt$ScrollOnUpdatedLiveContentEffect$1$1(list2, list3, lazyGridState2, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(communalHubKt$ScrollOnUpdatedLiveContentEffect$1$1);
                objRememberedValue3 = communalHubKt$ScrollOnUpdatedLiveContentEffect$1$1;
            } else {
                list2 = list;
                lazyGridState2 = lazyGridState;
            }
            EffectsKt.LaunchedEffect(list2, (Function2) objRememberedValue3, composerStartRestartGroup, i2 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            list2 = list;
            lazyGridState2 = lazyGridState;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda28 communalHubKt$$ExternalSyntheticLambda28 = new CommunalHubKt$$ExternalSyntheticLambda28(i3);
            communalHubKt$$ExternalSyntheticLambda28.f$0 = list2;
            communalHubKt$$ExternalSyntheticLambda28.f$1 = lazyGridState2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda28);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SmartspaceContent(android.widget.RemoteViews.InteractionHandler r10, com.android.systemui.communal.domain.model.CommunalContentModel.Smartspace r11, androidx.compose.ui.Modifier r12, androidx.compose.runtime.Composer r13, int r14) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.SmartspaceContent(android.widget.RemoteViews$InteractionHandler, com.android.systemui.communal.domain.model.CommunalContentModel$Smartspace, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void Toolbar(boolean z, Function0 function0, Function1 function1, Function1 function12, Function0 function02, Function0 function03, boolean z2, Function1 function13, Composer composer, int i) {
        Composer composer2;
        boolean z3;
        boolean z4;
        Function0 function04 = function03;
        Composer composerStartRestartGroup = composer.startRestartGroup(568875970);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function0) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function02) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192) | (composerStartRestartGroup.changedInstance(function04) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) | (composerStartRestartGroup.changed(z2) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        if (composerStartRestartGroup.shouldExecute((4793363 & i2) != 4793362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(568875970, i2, -1, "com.android.systemui.communal.ui.compose.Toolbar (CommunalHub.kt:1287)");
            }
            if (!z) {
                function12.invoke(null);
            }
            if (!z2) {
                function13.invoke(null);
            }
            State stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(z ? 1.0f : 0.5f, null, 0.0f, "RemoveButtonAlphaAnimation", null, composerStartRestartGroup, 3072, 22);
            PaddingValues paddingValues = toolbarPadding(composerStartRestartGroup);
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), paddingValues);
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPadding);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            String strStringResource = StringResources_androidKt.stringResource(R.string.hub_mode_add_widget_button_text, composerStartRestartGroup, 0);
            if (z || z2) {
                composerStartRestartGroup.startReplaceGroup(-1153544358);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1094292012);
                Modifier modifierAlign = boxScopeInstance.align(companion, companion2.getCenterStart());
                CommunalHubKt$$ExternalSyntheticLambda30 communalHubKt$$ExternalSyntheticLambda30 = new CommunalHubKt$$ExternalSyntheticLambda30(0);
                communalHubKt$$ExternalSyntheticLambda30.f$0 = strStringResource;
                VarHandle.storeStoreFence();
                ToolbarButton(((i2 >> 9) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 3072, composerStartRestartGroup, modifierAlign, function02, ComposableLambdaKt.rememberComposableLambda(-898067590, true, communalHubKt$$ExternalSyntheticLambda30, composerStartRestartGroup, 54), !z);
                composerStartRestartGroup = composerStartRestartGroup;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierAlign2 = boxScopeInstance.align(companion, companion2.getCenterStart());
            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            CommunalHubKt$$ExternalSyntheticLambda31 communalHubKt$$ExternalSyntheticLambda31 = new CommunalHubKt$$ExternalSyntheticLambda31();
            communalHubKt$$ExternalSyntheticLambda31.f$0 = stateAnimateFloatAsState;
            communalHubKt$$ExternalSyntheticLambda31.f$1 = z;
            communalHubKt$$ExternalSyntheticLambda31.f$2 = function12;
            communalHubKt$$ExternalSyntheticLambda31.f$3 = function0;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(z, modifierAlign2, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(-445256544, true, communalHubKt$$ExternalSyntheticLambda31, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 200064, 16);
            composerStartRestartGroup.startReplaceGroup(-1092042466);
            Modifier modifierAlign3 = boxScopeInstance.align(companion, companion2.getCenter());
            EnterTransition enterTransitionFadeIn$default2 = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransition exitTransitionFadeOut$default2 = EnterExitTransitionKt.fadeOut$default(null, 3);
            CommunalHubKt$$ExternalSyntheticLambda32 communalHubKt$$ExternalSyntheticLambda32 = new CommunalHubKt$$ExternalSyntheticLambda32();
            communalHubKt$$ExternalSyntheticLambda32.f$0 = z2;
            communalHubKt$$ExternalSyntheticLambda32.f$1 = function13;
            VarHandle.storeStoreFence();
            z4 = z;
            AnimatedVisibilityKt.AnimatedVisibility(z2, modifierAlign3, enterTransitionFadeIn$default2, exitTransitionFadeOut$default2, (String) null, ComposableLambdaKt.rememberComposableLambda(2123476210, true, communalHubKt$$ExternalSyntheticLambda32, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 18) & 14) | 200064, 16);
            composer2 = composerStartRestartGroup;
            z3 = z2;
            composer2.endReplaceGroup();
            if (z3) {
                function04 = function03;
                composer2.startReplaceGroup(-1153544358);
            } else {
                composer2.startReplaceGroup(-1090484127);
                ToolbarButton(((i2 >> 12) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 3072, composer2, boxScopeInstance.align(companion, companion2.getCenterEnd()), function03, ComposableSingletons$CommunalHubKt.INSTANCE.m5611x6a51f33b(), !z4);
                function04 = function03;
            }
            composer2.endReplaceGroup();
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            z3 = z2;
            z4 = z;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda33 communalHubKt$$ExternalSyntheticLambda33 = new CommunalHubKt$$ExternalSyntheticLambda33();
            communalHubKt$$ExternalSyntheticLambda33.f$0 = z4;
            communalHubKt$$ExternalSyntheticLambda33.f$1 = function0;
            communalHubKt$$ExternalSyntheticLambda33.f$2 = function1;
            communalHubKt$$ExternalSyntheticLambda33.f$3 = function12;
            communalHubKt$$ExternalSyntheticLambda33.f$4 = function02;
            communalHubKt$$ExternalSyntheticLambda33.f$5 = function04;
            communalHubKt$$ExternalSyntheticLambda33.f$6 = z3;
            communalHubKt$$ExternalSyntheticLambda33.f$7 = function13;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda33);
        }
    }

    public static final void ToolbarButton(int i, Composer composer, Modifier modifier, Function0 function0, Function3 function3, boolean z) {
        int i2;
        boolean z2;
        Modifier modifier2 = modifier;
        Composer composerStartRestartGroup = composer.startRestartGroup(517616038);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
        }
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(517616038, i2, -1, "com.android.systemui.communal.ui.compose.ToolbarButton (CommunalHub.kt:1431)");
            }
            ColorScheme colorScheme = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0);
            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            int i5 = i2;
            ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            CommunalHubKt$$ExternalSyntheticLambda34 communalHubKt$$ExternalSyntheticLambda34 = new CommunalHubKt$$ExternalSyntheticLambda34(i3);
            communalHubKt$$ExternalSyntheticLambda34.f$0 = function0;
            communalHubKt$$ExternalSyntheticLambda34.f$1 = function3;
            VarHandle.storeStoreFence();
            int i6 = (i5 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
            AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(2005554126, true, communalHubKt$$ExternalSyntheticLambda34, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 14) | 200064 | i6, 16);
            EnterTransition enterTransitionFadeIn$default2 = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransition exitTransitionFadeOut$default2 = EnterExitTransitionKt.fadeOut$default(null, 3);
            CommunalHubKt$$ExternalSyntheticLambda9 communalHubKt$$ExternalSyntheticLambda9 = new CommunalHubKt$$ExternalSyntheticLambda9(i4);
            communalHubKt$$ExternalSyntheticLambda9.f$0 = colorScheme;
            communalHubKt$$ExternalSyntheticLambda9.f$1 = function0;
            communalHubKt$$ExternalSyntheticLambda9.f$2 = function3;
            VarHandle.storeStoreFence();
            modifier2 = modifier;
            z2 = z;
            AnimatedVisibilityKt.AnimatedVisibility(!z, modifier2, enterTransitionFadeIn$default2, exitTransitionFadeOut$default2, (String) null, ComposableLambdaKt.rememberComposableLambda(749082231, true, communalHubKt$$ExternalSyntheticLambda9, composerStartRestartGroup, 54), composerStartRestartGroup, i6 | 200064, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            z2 = z;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda47 communalHubKt$$ExternalSyntheticLambda47 = new CommunalHubKt$$ExternalSyntheticLambda47();
            communalHubKt$$ExternalSyntheticLambda47.f$0 = z2;
            communalHubKt$$ExternalSyntheticLambda47.f$1 = function0;
            communalHubKt$$ExternalSyntheticLambda47.f$2 = modifier2;
            communalHubKt$$ExternalSyntheticLambda47.f$3 = function3;
            communalHubKt$$ExternalSyntheticLambda47.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda47);
        }
    }

    public static final void ToolbarButtonText(Composer composer, int i, String str) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(804140571);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(804140571, i2, -1, "com.android.systemui.communal.ui.compose.ToolbarButtonText (CommunalHub.kt:1414)");
            }
            composerStartRestartGroup.startReplaceGroup(-1175746600);
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 0).getTitleMedium(), composer2, i2 & 14, 0, 131070);
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda37 communalHubKt$$ExternalSyntheticLambda37 = new CommunalHubKt$$ExternalSyntheticLambda37(1);
            communalHubKt$$ExternalSyntheticLambda37.f$0 = str;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda37);
        }
    }

    public static final void TutorialContent(Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(412326112);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(412326112, i2, -1, "com.android.systemui.communal.ui.compose.TutorialContent (CommunalHub.kt:1965)");
            }
            modifier2 = modifier;
            CardKt.Card(modifier2, null, null, null, null, ComposableSingletons$CommunalHubKt.INSTANCE.m5614x1c5b96c1(), composerStartRestartGroup, (i2 & 14) | 196608, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda70 communalHubKt$$ExternalSyntheticLambda70 = new CommunalHubKt$$ExternalSyntheticLambda70();
            communalHubKt$$ExternalSyntheticLambda70.f$0 = modifier2;
            communalHubKt$$ExternalSyntheticLambda70.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda70);
        }
    }

    public static final void Umo(BaseCommunalViewModel baseCommunalViewModel, ContentScope contentScope, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifierThen;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1921529810);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(baseCommunalViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 131) != 130, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1921529810, i2, -1, "com.android.systemui.communal.ui.compose.Umo (CommunalHub.kt:1974)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.accessibility_action_label_umo_show_next, composerStartRestartGroup, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.accessibility_action_label_umo_show_previous, composerStartRestartGroup, 0);
            if (baseCommunalViewModel.isEditMode()) {
                modifierThen = modifier;
            } else {
                Modifier.Companion companion = Modifier.Companion;
                CommunalHubKt$Umo$1$1 communalHubKt$Umo$1$1 = new CommunalHubKt$Umo$1$1();
                communalHubKt$Umo$1$1.$showNextActionLabel = strStringResource;
                communalHubKt$Umo$1$1.$showPreviousActionLabel = strStringResource2;
                communalHubKt$Umo$1$1.$viewModel = baseCommunalViewModel;
                VarHandle.storeStoreFence();
                modifierThen = modifier.then(SemanticsModifierKt.semantics(companion, false, communalHubKt$Umo$1$1));
            }
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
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
            composerStartRestartGroup.startReplaceGroup(-15312328);
            UmoLegacy(baseCommunalViewModel, modifier, composerStartRestartGroup, (i2 & 14) | ((i2 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT));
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
            CommunalHubKt$$ExternalSyntheticLambda29 communalHubKt$$ExternalSyntheticLambda29 = new CommunalHubKt$$ExternalSyntheticLambda29(i3);
            communalHubKt$$ExternalSyntheticLambda29.f$2 = baseCommunalViewModel;
            communalHubKt$$ExternalSyntheticLambda29.f$0 = contentScope;
            communalHubKt$$ExternalSyntheticLambda29.f$1 = modifier;
            communalHubKt$$ExternalSyntheticLambda29.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda29);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void UmoLegacy(com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r10, androidx.compose.ui.Modifier r11, androidx.compose.runtime.Composer r12, int r13) {
        /*
            r0 = 1911438308(0x71ee3be4, float:2.3593547E30)
            androidx.compose.runtime.Composer r6 = r12.startRestartGroup(r0)
            r12 = r13 & 6
            if (r12 != 0) goto L16
            boolean r12 = r6.changedInstance(r10)
            if (r12 == 0) goto L13
            r12 = 4
            goto L14
        L13:
            r12 = 2
        L14:
            r12 = r12 | r13
            goto L17
        L16:
            r12 = r13
        L17:
            r1 = r13 & 48
            if (r1 != 0) goto L27
            boolean r1 = r6.changed(r11)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r12 = r12 | r1
        L27:
            r1 = r12 & 19
            r2 = 18
            r9 = 0
            if (r1 == r2) goto L30
            r1 = 1
            goto L31
        L30:
            r1 = r9
        L31:
            r2 = r12 & 1
            boolean r1 = r6.shouldExecute(r1, r2)
            if (r1 == 0) goto Ld5
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L45
            r1 = -1
            java.lang.String r2 = "com.android.systemui.communal.ui.compose.UmoLegacy (CommunalHub.kt:2017)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r12, r1, r2)
        L45:
            r12 = 2131170643(0x7f071553, float:1.795565E38)
            float r12 = androidx.compose.ui.res.PrimitiveResources_androidKt.dimensionResource(r12, r6, r9)
            androidx.compose.foundation.shape.RoundedCornerShape r12 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(r12)
            androidx.compose.ui.Modifier r12 = androidx.compose.ui.draw.ClipKt.clip(r11, r12)
            androidx.compose.material3.MaterialTheme r0 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r0 = r0.getColorScheme(r6, r9)
            long r0 = r0.m1180getPrimary0d7_KjU()
            androidx.compose.ui.Modifier r12 = androidx.compose.foundation.BackgroundKt.m139backgroundbw27NRU$default(r12, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            boolean r1 = r6.changedInstance(r10)
            java.lang.Object r2 = r6.rememberedValue()
            if (r1 != 0) goto L76
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L83
        L76:
            com.android.systemui.communal.ui.compose.CommunalHubKt$UmoLegacy$1$1 r2 = new com.android.systemui.communal.ui.compose.CommunalHubKt$UmoLegacy$1$1
            r2.<init>(r9)
            r2.$viewModel = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r2)
        L83:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r2 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r2
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r12, r0, r2)
            boolean r12 = r6.changedInstance(r10)
            java.lang.Object r0 = r6.rememberedValue()
            if (r12 != 0) goto L9b
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r0 != r12) goto La8
        L9b:
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda0 r0 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda0
            r0.<init>(r9)
            r0.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r0)
        La8:
            r1 = r0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r12 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r12 != r0) goto Lbf
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda1 r12 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda1
            r12.<init>(r9)
            r6.updateRememberedValue(r12)
        Lbf:
            r3 = r12
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r7 = 384(0x180, float:5.38E-43)
            r8 = 24
            r4 = 0
            r5 = 0
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto Ld8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Ld8
        Ld5:
            r6.skipToGroupEnd()
        Ld8:
            androidx.compose.runtime.ScopeUpdateScope r12 = r6.endRestartGroup()
            if (r12 == 0) goto Lef
            com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda2 r0 = new com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda2
            r0.<init>(r9)
            r0.f$0 = r10
            r0.f$1 = r11
            r0.f$2 = r13
            java.lang.invoke.VarHandle.storeStoreFence()
            r12.updateScope(r0)
        Lef:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.UmoLegacy(com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void WidgetConfigureButton(boolean r16, com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent.Widget r17, androidx.compose.ui.Modifier r18, com.android.systemui.communal.widgets.WidgetConfigurator r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.WidgetConfigureButton(boolean, com.android.systemui.communal.domain.model.CommunalContentModel$WidgetContent$Widget, androidx.compose.ui.Modifier, com.android.systemui.communal.widgets.WidgetConfigurator, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x040a  */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void WidgetContent(com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r34, com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent.Widget r35, android.util.SizeF r36, boolean r37, com.android.systemui.communal.widgets.WidgetConfigurator r38, androidx.compose.ui.Modifier r39, int r40, com.android.systemui.communal.ui.compose.ContentListState r41, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection r42, com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel r43, boolean r44, androidx.compose.runtime.Composer r45, int r46, int r47) {
        /*
            Method dump skipped, instructions count: 1235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.WidgetContent(com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel, com.android.systemui.communal.domain.model.CommunalContentModel$WidgetContent$Widget, android.util.SizeF, boolean, com.android.systemui.communal.widgets.WidgetConfigurator, androidx.compose.ui.Modifier, int, com.android.systemui.communal.ui.compose.ContentListState, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection, com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final String access$keyAtIndexIfEditable(int i, List list) {
        if (i < 0 || i >= list.size()) {
            return null;
        }
        CommunalContentModel communalContentModel = (CommunalContentModel) list.get(i);
        communalContentModel.getClass();
        if (communalContentModel instanceof CommunalContentModel.WidgetContent) {
            return ((CommunalContentModel) list.get(i)).getKey();
        }
        return null;
    }

    /* renamed from: calculateWidgetSize-kn5FJPw, reason: not valid java name */
    public static final WidgetSizeInfo m5605calculateWidgetSizekn5FJPw(Dp dp, Dp dp2, CommunalContentModel communalContentModel, boolean z, Composer composer, int i) {
        WidgetSizeInfo widgetSizeInfo;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1510715994, i, -1, "com.android.systemui.communal.ui.compose.calculateWidgetSize (CommunalHub.kt:793)");
        }
        Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        float fDp = dp != null ? dp.value : dp(CommunalContentSize.FixedSize.HALF);
        float fDp2 = dp2 != null ? dp2.value : dp(CommunalContentSize.FixedSize.FULL);
        if (z && (communalContentModel instanceof CommunalContentModel.WidgetContent.Widget)) {
            CommunalContentModel.WidgetContent.Widget widget = (CommunalContentModel.WidgetContent.Widget) communalContentModel;
            int iMin = Math.min(widget.getProviderInfo().minResizeHeight, widget.getProviderInfo().minHeight);
            int iMo233roundToPx0680j_4 = density.mo233roundToPx0680j_4(fDp);
            if (iMin < iMo233roundToPx0680j_4) {
                iMin = iMo233roundToPx0680j_4;
            }
            widgetSizeInfo = new WidgetSizeInfo(iMin, RangesKt___RangesKt.coerceIn(widget.getProviderInfo().maxResizeHeight > 0 ? Math.max(widget.getProviderInfo().maxResizeHeight, widget.getProviderInfo().minHeight) : Integer.MAX_VALUE, iMin, density.mo233roundToPx0680j_4(fDp2)));
        } else {
            widgetSizeInfo = new WidgetSizeInfo(0, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return widgetSizeInfo;
    }

    public static final float dp(CommunalContentSize.FixedSize fixedSize) {
        int iOrdinal = fixedSize.ordinal();
        if (iOrdinal == 0) {
            return Dimensions.Companion.m5626getCardHeightFullD9Ej5fM();
        }
        if (iOrdinal == 1) {
            return Dimensions.Companion.m5627getCardHeightHalfD9Ej5fM();
        }
        if (iOrdinal == 2) {
            return Dimensions.Companion.m5628getCardHeightThirdD9Ej5fM();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    public static final ButtonColors filledButtonColors(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-878954106, 0, -1, "com.android.systemui.communal.ui.compose.filledButtonColors (CommunalHub.kt:1480)");
        }
        ColorScheme colorScheme = MaterialTheme.INSTANCE.getColorScheme(composer, 0);
        ButtonColors buttonColorsM1092buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m1092buttonColorsro_MJ88(colorScheme.m1180getPrimary0d7_KjU(), colorScheme.m1164getOnPrimary0d7_KjU(), 0L, 0L, composer, 0, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonColorsM1092buttonColorsro_MJ88;
    }

    public static final Dimensions getHubDimensions(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1423256976, i, -1, "com.android.systemui.communal.ui.compose.<get-hubDimensions> (CommunalHub.kt:599)");
        }
        Dimensions dimensions = new Dimensions((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext()), (Configuration) composer.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration()));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return dimensions;
    }

    public static final boolean isCompactWindow(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-268967441, i, -1, "com.android.systemui.communal.ui.compose.isCompactWindow (CommunalHub.kt:2211)");
        }
        boolean zChanged = composer.changed((WindowSizeClass) composer.consume(WindowSizeClassKt.getLocalWindowSizeClass()));
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = Boolean.valueOf(!r4.isAtLeastBreakpoint(600, ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP));
            composer.updateRememberedValue(objRememberedValue);
        }
        boolean zBooleanValue = ((Boolean) objRememberedValue).booleanValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return zBooleanValue;
    }

    public static final boolean isMediumWindow(Composer composer) {
        boolean z = false;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1609720817, 0, -1, "com.android.systemui.communal.ui.compose.isMediumWindow (CommunalHub.kt:2223)");
        }
        WindowSizeClass windowSizeClass = (WindowSizeClass) composer.consume(WindowSizeClassKt.getLocalWindowSizeClass());
        boolean zChanged = composer.changed(windowSizeClass);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            int i = windowSizeClass.minWidthDp;
            if ((i >= 600 && i < 840) || (windowSizeClass.isHeightAtLeastBreakpoint(ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP) && !windowSizeClass.isHeightAtLeastBreakpoint(900))) {
                z = true;
            }
            objRememberedValue = Boolean.valueOf(z);
            composer.updateRememberedValue(objRememberedValue);
        }
        boolean zBooleanValue = ((Boolean) objRememberedValue).booleanValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return zBooleanValue;
    }

    /* renamed from: nonScalableTextSize-8Feqmps, reason: not valid java name */
    public static final long m5606nonScalableTextSize8Feqmps(float f, Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-647122957, 6, -1, "com.android.systemui.communal.ui.compose.nonScalableTextSize (CommunalHub.kt:2105)");
        }
        long jMo241toSp0xMU5do = ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo241toSp0xMU5do(f);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jMo241toSp0xMU5do;
    }

    public static final PaddingValues toolbarPadding(Composer composer) {
        composer.startReplaceGroup(376913517);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(376913517, 0, -1, "com.android.systemui.communal.ui.compose.toolbarPadding (CommunalHub.kt:2248)");
        }
        float fMo431calculateTopPaddingD9Ej5fM = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getDisplayCutout(WindowInsets.Companion, composer, 6), composer, 0).mo431calculateTopPaddingD9Ej5fM();
        float fM5637getToolbarPaddingTopD9Ej5fM = Dimensions.Companion.m5637getToolbarPaddingTopD9Ej5fM();
        if (fMo431calculateTopPaddingD9Ej5fM < fM5637getToolbarPaddingTopD9Ej5fM) {
            fMo431calculateTopPaddingD9Ej5fM = fM5637getToolbarPaddingTopD9Ej5fM;
        }
        float fM4514constructorimpl = Dp.m4514constructorimpl(fMo431calculateTopPaddingD9Ej5fM);
        float fM5622getToolbarHorizontalPaddingD9Ej5fM = getHubDimensions(composer, 0).m5622getToolbarHorizontalPaddingD9Ej5fM();
        float fM5621getToolbarBottomPaddingD9Ej5fM = getHubDimensions(composer, 0).m5621getToolbarBottomPaddingD9Ej5fM();
        boolean zChanged = composer.changed(fM4514constructorimpl) | composer.changed(fM5622getToolbarHorizontalPaddingD9Ej5fM) | composer.changed(fM5621getToolbarBottomPaddingD9Ej5fM);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = PaddingKt.m461PaddingValuesa9UjIt4(fM5622getToolbarHorizontalPaddingD9Ej5fM, fM4514constructorimpl, fM5622getToolbarHorizontalPaddingD9Ej5fM, fM5621getToolbarBottomPaddingD9Ej5fM);
            composer.updateRememberedValue(objRememberedValue);
        }
        PaddingValues paddingValues = (PaddingValues) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return paddingValues;
    }
}
