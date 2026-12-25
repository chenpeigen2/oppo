package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.SizeTransform;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.LazyWindowInfo;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;
import com.android.compose.gesture.effect.OffsetOverscrollEffectKt;
import com.android.systemui.R;
import com.android.systemui.animation.view.AlphaOptimizedFrameLayout;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.systemui.plugins.scenario.ScenarioAssistantNavigation;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.res.SepQSResPool;
import com.oplus.systemui.qs.base.res.drawable.TileDrawableWrapper;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilder;
import com.oplus.systemui.qs.base.res.model.QSDrawableBuilderKt;
import com.oplus.systemui.qs.base.spotlight.SharedSpotLightEffect;
import com.oplus.systemui.qs.base.spotlight.SpotLightFrameLayout;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.scenario.host.impl.domain.viewmodel.PrivacyScenarioDialogViewModel;
import com.oplus.systemui.scenario.host.impl.ui.composable.DensityExKt;
import com.oplus.systemui.scenario.host.impl.ui.composable.LocalViewsMapKt;
import com.oplusos.systemui.common.outline.CornerOutlineProvider;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusQsSmoothRoundUtil;
import com.oplusos.systemui.common.util.OplusRoundParams;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigation;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogNavigationKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.SharedFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioDialogViewBinder {
    private static final String KEY_PRIVACY_HEADER = "PrivacyHeader";
    private static final String KEY_SCENARIO_HEADER = "ScenarioHeader";
    private static final String KEY_SECURITY_HEADER = "SecurityHeader";
    private static final String TAG = "ScenarioDialogViewBinder";
    private static final TextStyle categoryTextStyle;
    private static final ContentTransform pageTransition;
    private static final ContentTransform tipTransition;
    public static final ScenarioDialogViewBinder INSTANCE = new ScenarioDialogViewBinder();
    private static final ProvidableCompositionLocal<PrivacyScenarioDialogViewModel> LocalViewModel = CompositionLocalKt.staticCompositionLocalOf(new ScenarioDialogViewBinder$$ExternalSyntheticLambda0());

    static {
        SizeTransform sizeTransform = null;
        pageTransition = new ContentTransform(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(220, 90, null, 4), 2), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(90, 0, null, 6), 2), sizeTransform, 12);
        tipTransition = new ContentTransform(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(300, 100, null, 4), 2), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(200, 0, null, 6), 2), sizeTransform, 4);
        int iM4279getNormal_LCdwA = FontStyle.Companion.m4279getNormal_LCdwA();
        long j = 0;
        categoryTextStyle = new TextStyle(j, TextUnitKt.getSp(12), FontWeight.Companion.getMedium(), FontStyle.m4274boximpl(iM4279getNormal_LCdwA), FontFamily.Companion.getSansSerif(), 0L, 0L, 0, 0, 0L, null, null, 16777169);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void DetailPageLayout(com.oplusos.systemui.common.viewdialog.model.DialogPage r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.DetailPageLayout(com.oplusos.systemui.common.viewdialog.model.DialogPage, androidx.compose.runtime.Composer, int):void");
    }

    public final void DialogContent(View view, View view2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-936510414);
        int i2 = i | (composerStartRestartGroup.changedInstance(view) ? 4 : 2) | (composerStartRestartGroup.changedInstance(view2) ? 32 : 16);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-936510414, i2, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.DialogContent (ScenarioDialogViewBinder.kt:266)");
            }
            WindowInfo windowInfo = (WindowInfo) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalWindowInfo());
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(((ViewDialogNavigation) composerStartRestartGroup.consume(ViewDialogNavigationKt.getLocalViewDialogNavigation())).getPageStack(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_dialog_total_margin_vertical, composerStartRestartGroup, 0);
            float fDimensionResource2 = PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_dialog_total_margin_horizontal, composerStartRestartGroup, 0);
            float fDimensionResource3 = PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_dialog_max_width, composerStartRestartGroup, 0);
            float fDimensionResource4 = PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_dialog_max_height, composerStartRestartGroup, 0);
            LazyWindowInfo lazyWindowInfo = (LazyWindowInfo) windowInfo;
            float f = ((Dp) ComparisonsKt___ComparisonsJvmKt.minOf(Dp.m4512boximpl(Dp.m4514constructorimpl(DpSize.m4542getWidthD9Ej5fM(lazyWindowInfo.mo4044getContainerDpSizeMYxV2XQ()) - fDimensionResource2)), Dp.m4512boximpl(fDimensionResource3))).value;
            float f2 = ((Dp) ComparisonsKt___ComparisonsJvmKt.minOf(Dp.m4512boximpl(Dp.m4514constructorimpl(DpSize.m4540getHeightD9Ej5fM(lazyWindowInfo.mo4044getContainerDpSizeMYxV2XQ()) - fDimensionResource)), Dp.m4512boximpl(fDimensionResource4))).value;
            Alignment.Companion companion = Alignment.Companion;
            Alignment center = companion.getCenter();
            Modifier modifierM493heightInVpY3zN4$default = SizeKt.m493heightInVpY3zN4$default(SizeKt.m509width3ABfNKs(Modifier.Companion, f), 0.0f, f2, 1, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM493heightInVpY3zN4$default);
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
            Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) stateCollectAsStateWithLifecycle.getValue());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ScenarioDialogViewBinder$$ExternalSyntheticLambda5(i3);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Alignment center2 = companion.getCenter();
            ScenarioDialogViewBinder$$ExternalSyntheticLambda6 scenarioDialogViewBinder$$ExternalSyntheticLambda6 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda6(i3);
            scenarioDialogViewBinder$$ExternalSyntheticLambda6.f$0 = view;
            scenarioDialogViewBinder$$ExternalSyntheticLambda6.f$1 = view2;
            scenarioDialogViewBinder$$ExternalSyntheticLambda6.f$2 = f2;
            VarHandle.storeStoreFence();
            AnimatedContentKt.AnimatedContent(objLastOrNull, null, (Function1) objRememberedValue, center2, null, null, ComposableLambdaKt.rememberComposableLambda(-1213542820, true, scenarioDialogViewBinder$$ExternalSyntheticLambda6, composerStartRestartGroup, 54), composerStartRestartGroup, 1576320, 50);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScenarioDialogViewBinder$$ExternalSyntheticLambda7 scenarioDialogViewBinder$$ExternalSyntheticLambda7 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda7(i3);
            scenarioDialogViewBinder$$ExternalSyntheticLambda7.f$0 = this;
            scenarioDialogViewBinder$$ExternalSyntheticLambda7.f$1 = view;
            scenarioDialogViewBinder$$ExternalSyntheticLambda7.f$2 = view2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioDialogViewBinder$$ExternalSyntheticLambda7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void DialogHeader(java.lang.String r17, java.lang.Integer r18, java.lang.String r19, androidx.compose.ui.Modifier r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.DialogHeader(java.lang.String, java.lang.Integer, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public final void DialogTheme(ViewDialogNavigation viewDialogNavigation, PrivacyScenarioDialogViewModel privacyScenarioDialogViewModel, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1667941152);
        int i2 = i | (composerStartRestartGroup.changedInstance(viewDialogNavigation) ? 4 : 2) | (composerStartRestartGroup.changed(privacyScenarioDialogViewModel) ? 32 : 16) | (composerStartRestartGroup.changedInstance(this) ? 2048 : 1024);
        int i3 = 0;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1667941152, i2, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.DialogTheme (ScenarioDialogViewBinder.kt:245)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean zChanged = composerStartRestartGroup.changed((Configuration) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())) | composerStartRestartGroup.changed(context);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = QsColorUtil.createDarkColorContext(context, QsColorUtil.isNeedDarkThemeColor(context, false));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Context context2 = (Context) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new ConcurrentHashMap();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ProvidedValue[] providedValueArr = {ViewDialogNavigationKt.getLocalViewDialogNavigation().provides(viewDialogNavigation), LocalViewModel.provides(privacyScenarioDialogViewModel), AndroidCompositionLocals_androidKt.getLocalContext().provides(context2), LocalViewsMapKt.getLocalViewsMap().provides((ConcurrentHashMap) objRememberedValue2)};
            ScenarioDialogViewBinder$$ExternalSyntheticLambda3 scenarioDialogViewBinder$$ExternalSyntheticLambda3 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda3(i3);
            scenarioDialogViewBinder$$ExternalSyntheticLambda3.f$0 = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(634181216, true, scenarioDialogViewBinder$$ExternalSyntheticLambda3, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScenarioDialogViewBinder$$ExternalSyntheticLambda1 scenarioDialogViewBinder$$ExternalSyntheticLambda1 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda1(i4);
            scenarioDialogViewBinder$$ExternalSyntheticLambda1.f$0 = this;
            scenarioDialogViewBinder$$ExternalSyntheticLambda1.f$2 = viewDialogNavigation;
            scenarioDialogViewBinder$$ExternalSyntheticLambda1.f$1 = privacyScenarioDialogViewModel;
            scenarioDialogViewBinder$$ExternalSyntheticLambda1.f$3 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioDialogViewBinder$$ExternalSyntheticLambda1);
        }
    }

    public final void HomeDialogHeaderView(View view, View view2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-558020370);
        int i2 = i | (composerStartRestartGroup.changedInstance(view) ? 4 : 2) | (composerStartRestartGroup.changedInstance(view2) ? 32 : 16) | (composerStartRestartGroup.changedInstance(this) ? 256 : 128);
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-558020370, i2, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomeDialogHeaderView (ScenarioDialogViewBinder.kt:331)");
            }
            boolean showSecurity = ((PrivacyScenarioDialogViewModel) composerStartRestartGroup.consume(LocalViewModel)).getShowSecurity();
            if (view != null) {
                composerStartRestartGroup.startReplaceGroup(613343042);
                HomeScenarioHeader(composerStartRestartGroup, ((i2 >> 6) & 14) | 8);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (view2 != null || showSecurity) {
                    composerStartRestartGroup.startReplaceGroup(613345345);
                    HomePrivacyHeader(composerStartRestartGroup, ((i2 >> 6) & 14) | 8);
                } else {
                    composerStartRestartGroup.startReplaceGroup(1818904340);
                }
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
            ScenarioDialogViewBinder$$ExternalSyntheticLambda7 scenarioDialogViewBinder$$ExternalSyntheticLambda7 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda7(i3);
            scenarioDialogViewBinder$$ExternalSyntheticLambda7.f$0 = this;
            scenarioDialogViewBinder$$ExternalSyntheticLambda7.f$1 = view;
            scenarioDialogViewBinder$$ExternalSyntheticLambda7.f$2 = view2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioDialogViewBinder$$ExternalSyntheticLambda7);
        }
    }

    /* renamed from: HomePageLayout-TDGSqEk, reason: not valid java name */
    public final void m10457HomePageLayoutTDGSqEk(View view, View view2, float f, Composer composer, int i) {
        int i2;
        Object obj;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1157949909);
        int i3 = i | (composerStartRestartGroup.changedInstance(view) ? 4 : 2) | (composerStartRestartGroup.changedInstance(view2) ? 32 : 16) | (composerStartRestartGroup.changed(f) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1157949909, i3, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomePageLayout (ScenarioDialogViewBinder.kt:308)");
            }
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableIntState mutableIntState = (MutableIntState) objRememberedValue;
            boolean zChanged = ((i3 & 896) == 256) | composerStartRestartGroup.changed(density);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                ScenarioDialogViewBinder$$ExternalSyntheticLambda12 scenarioDialogViewBinder$$ExternalSyntheticLambda12 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda12();
                scenarioDialogViewBinder$$ExternalSyntheticLambda12.f$0 = f;
                scenarioDialogViewBinder$$ExternalSyntheticLambda12.f$1 = density;
                scenarioDialogViewBinder$$ExternalSyntheticLambda12.f$2 = mutableIntState;
                VarHandle.storeStoreFence();
                objRememberedValue2 = SnapshotStateKt.derivedStateOf(scenarioDialogViewBinder$$ExternalSyntheticLambda12);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            State state = (State) objRememberedValue2;
            Modifier.Companion companion2 = Modifier.Companion;
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), null, false, 3, null);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion3 = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentHeight$default);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                i2 = 0;
                ScenarioDialogViewBinder$$ExternalSyntheticLambda13 scenarioDialogViewBinder$$ExternalSyntheticLambda13 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda13(i2);
                scenarioDialogViewBinder$$ExternalSyntheticLambda13.f$0 = mutableIntState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(scenarioDialogViewBinder$$ExternalSyntheticLambda13);
                obj = scenarioDialogViewBinder$$ExternalSyntheticLambda13;
            } else {
                i2 = 0;
                obj = objRememberedValue3;
            }
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(companion2, (Function1) obj);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composerStartRestartGroup, i2);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, i2));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl2, measurePolicyColumnMeasurePolicy2, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            ScenarioDialogViewBinder scenarioDialogViewBinder = INSTANCE;
            int i4 = i3 & 126;
            scenarioDialogViewBinder.HomeDialogHeaderView(view, view2, composerStartRestartGroup, i4 | 512);
            composerStartRestartGroup.endNode();
            scenarioDialogViewBinder.m10458HomeScrollContentViewTDGSqEk(view, view2, ((Dp) state.getValue()).value, composerStartRestartGroup, i4 | 4096);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScenarioDialogViewBinder$$ExternalSyntheticLambda14 scenarioDialogViewBinder$$ExternalSyntheticLambda14 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda14(0);
            scenarioDialogViewBinder$$ExternalSyntheticLambda14.f$0 = this;
            scenarioDialogViewBinder$$ExternalSyntheticLambda14.f$1 = view;
            scenarioDialogViewBinder$$ExternalSyntheticLambda14.f$2 = view2;
            scenarioDialogViewBinder$$ExternalSyntheticLambda14.f$3 = f;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioDialogViewBinder$$ExternalSyntheticLambda14);
        }
    }

    public final void HomePrivacyCategory(int i, Composer composer, int i2) {
        Composer composerStartRestartGroup = composer.startRestartGroup(926414041);
        int i3 = i2 | (composerStartRestartGroup.changed(i) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(926414041, i3, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomePrivacyCategory (ScenarioDialogViewBinder.kt:709)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_dialog_padding_horizontal, composerStartRestartGroup, 0);
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(SizeKt.m491height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_dialog_category_height, composerStartRestartGroup, 0)), fDimensionResource, 0.0f, 0.0f, 0.0f, 14, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getCenterStart(), false);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(i, composerStartRestartGroup, i3 & 14), null, ColorKt.Color(COUIContextUtil.getAttrColor(context, R.attr.couiColorSecondNeutral)), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, categoryTextStyle, composerStartRestartGroup, 0, 0, 131066);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endNode();
            DividerKt.m1248HorizontalDivider9IZ8Weo(PaddingKt.m466paddingVpY3zN4$default(companion, fDimensionResource, 0.0f, 2, null), PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_dialog_divider_height, composerStartRestartGroup, 0), ColorKt.Color(COUIContextUtil.getAttrColor(context, R.attr.couiColorDivider)), composerStartRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScenarioDialogViewBinder$$ExternalSyntheticLambda23 scenarioDialogViewBinder$$ExternalSyntheticLambda23 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda23(1);
            scenarioDialogViewBinder$$ExternalSyntheticLambda23.f$0 = this;
            scenarioDialogViewBinder$$ExternalSyntheticLambda23.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioDialogViewBinder$$ExternalSyntheticLambda23);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void HomePrivacyContent(android.view.View r18, boolean r19, androidx.compose.runtime.Composer r20, int r21) {
        /*
            r17 = this;
            r0 = r18
            r1 = r19
            r2 = r21
            r3 = 1699170286(0x654747ee, float:5.8817362E22)
            r4 = r20
            androidx.compose.runtime.Composer r7 = r4.startRestartGroup(r3)
            r4 = r2 & 6
            if (r4 != 0) goto L1e
            boolean r4 = r7.changedInstance(r0)
            if (r4 == 0) goto L1b
            r4 = 4
            goto L1c
        L1b:
            r4 = 2
        L1c:
            r4 = r4 | r2
            goto L1f
        L1e:
            r4 = r2
        L1f:
            r5 = r2 & 48
            if (r5 != 0) goto L2f
            boolean r5 = r7.changed(r1)
            if (r5 == 0) goto L2c
            r5 = 32
            goto L2e
        L2c:
            r5 = 16
        L2e:
            r4 = r4 | r5
        L2f:
            r5 = r4 & 19
            r6 = 18
            r8 = 1
            r9 = 0
            if (r5 == r6) goto L39
            r5 = r8
            goto L3a
        L39:
            r5 = r9
        L3a:
            r6 = r4 & 1
            boolean r5 = r7.shouldExecute(r5, r6)
            if (r5 == 0) goto Lad
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L4e
            r5 = -1
            java.lang.String r6 = "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomePrivacyContent (ScenarioDialogViewBinder.kt:547)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r4, r5, r6)
        L4e:
            r3 = 2131172129(0x7f071b21, float:1.7958664E38)
            float r11 = androidx.compose.ui.res.PrimitiveResources_androidKt.dimensionResource(r3, r7, r9)
            r3 = 2131172119(0x7f071b17, float:1.7958644E38)
            float r3 = androidx.compose.ui.res.PrimitiveResources_androidKt.dimensionResource(r3, r7, r9)
            boolean r4 = r7.changedInstance(r0)
            java.lang.Object r5 = r7.rememberedValue()
            if (r4 != 0) goto L6e
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L7b
        L6e:
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$$ExternalSyntheticLambda13 r5 = new com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$$ExternalSyntheticLambda13
            r5.<init>(r8)
            r5.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r5)
        L7b:
            r4 = r5
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            r6 = 0
            r10 = 0
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r5, r6, r8, r10)
            r8 = 3
            androidx.compose.ui.Modifier r10 = androidx.compose.foundation.layout.SizeKt.wrapContentHeight$default(r5, r10, r9, r8, r10)
            if (r1 == 0) goto L8f
        L8d:
            r14 = r3
            goto L94
        L8f:
            float r3 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r6)
            goto L8d
        L94:
            r15 = 2
            r16 = 0
            r12 = 0
            r13 = r11
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.PaddingKt.m468paddingqDBjuR0$default(r10, r11, r12, r13, r14, r15, r16)
            r8 = 0
            r9 = 4
            r6 = 0
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r4, r5, r6, r7, r8, r9)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Lb0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lb0
        Lad:
            r7.skipToGroupEnd()
        Lb0:
            androidx.compose.runtime.ScopeUpdateScope r3 = r7.endRestartGroup()
            if (r3 == 0) goto Lcb
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$$ExternalSyntheticLambda25 r4 = new com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$$ExternalSyntheticLambda25
            r4.<init>()
            r5 = r17
            r4.f$0 = r5
            r4.f$1 = r0
            r4.f$2 = r1
            r4.f$3 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateScope(r4)
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomePrivacyContent(android.view.View, boolean, androidx.compose.runtime.Composer, int):void");
    }

    public final void HomePrivacyHeader(Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1938390311);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(this) : composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1938390311, i2, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomePrivacyHeader (ScenarioDialogViewBinder.kt:691)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.qs_privacy_dialog_item_padding_horizontal, composerStartRestartGroup, 0);
            DialogHeader(KEY_PRIVACY_HEADER, Integer.valueOf(R.drawable.qs_privacy_dialog_header_icon), StringResources_androidKt.stringResource(((PrivacyScenarioDialogViewModel) composerStartRestartGroup.consume(LocalViewModel)).getPrivacySectionTitleRes(), composerStartRestartGroup, 0), null, composerStartRestartGroup, 32774 | ((i2 << 12) & 57344), 8);
            DividerKt.m1248HorizontalDivider9IZ8Weo(PaddingKt.m466paddingVpY3zN4$default(Modifier.Companion, fDimensionResource, 0.0f, 2, null), PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_dialog_divider_height, composerStartRestartGroup, 0), ColorKt.Color(COUIContextUtil.getAttrColor(context, R.attr.couiColorDivider)), composerStartRestartGroup, 0, 0);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScenarioDialogViewBinder$$ExternalSyntheticLambda23 scenarioDialogViewBinder$$ExternalSyntheticLambda23 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda23(i3);
            scenarioDialogViewBinder$$ExternalSyntheticLambda23.f$0 = this;
            scenarioDialogViewBinder$$ExternalSyntheticLambda23.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioDialogViewBinder$$ExternalSyntheticLambda23);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void HomeScenarioContent(android.view.View r17, androidx.compose.runtime.Composer r18, int r19) {
        /*
            r16 = this;
            r0 = r17
            r1 = -2143045880(0xffffffff8043b708, float:-6.218637E-39)
            r2 = r18
            androidx.compose.runtime.Composer r5 = r2.startRestartGroup(r1)
            boolean r2 = r5.changedInstance(r0)
            r3 = 2
            if (r2 == 0) goto L14
            r2 = 4
            goto L15
        L14:
            r2 = r3
        L15:
            r2 = r19 | r2
            r4 = r2 & 3
            r6 = 0
            r8 = 1
            if (r4 == r3) goto L1f
            r3 = r8
            goto L20
        L1f:
            r3 = r6
        L20:
            r4 = r2 & 1
            boolean r3 = r5.shouldExecute(r3, r4)
            if (r3 == 0) goto L81
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L34
            r3 = -1
            java.lang.String r4 = "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomeScenarioContent (ScenarioDialogViewBinder.kt:535)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r2, r3, r4)
        L34:
            r1 = 2131172403(0x7f071c33, float:1.795922E38)
            float r13 = androidx.compose.ui.res.PrimitiveResources_androidKt.dimensionResource(r1, r5, r6)
            boolean r1 = r5.changedInstance(r0)
            java.lang.Object r2 = r5.rememberedValue()
            if (r1 != 0) goto L4d
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L5a
        L4d:
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$$ExternalSyntheticLambda13 r2 = new com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$$ExternalSyntheticLambda13
            r2.<init>(r8)
            r2.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r2)
        L5a:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r3 = 0
            r4 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r3, r8, r4)
            r3 = 3
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.SizeKt.wrapContentHeight$default(r1, r4, r6, r3, r4)
            r14 = 7
            r15 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.PaddingKt.m468paddingqDBjuR0$default(r9, r10, r11, r12, r13, r14, r15)
            r6 = 0
            r7 = 4
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r2, r3, r4, r5, r6, r7)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L84
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L84
        L81:
            r5.skipToGroupEnd()
        L84:
            androidx.compose.runtime.ScopeUpdateScope r1 = r5.endRestartGroup()
            if (r1 == 0) goto L9b
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$$ExternalSyntheticLambda2 r2 = new com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$$ExternalSyntheticLambda2
            r2.<init>(r8)
            r3 = r16
            r2.f$1 = r3
            r2.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r1.updateScope(r2)
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomeScenarioContent(android.view.View, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void HomeScenarioContentAnimator(androidx.compose.runtime.Composer r24, int r25) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomeScenarioContentAnimator(androidx.compose.runtime.Composer, int):void");
    }

    public final void HomeScenarioDivider(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-899454899);
        int i2 = i & 1;
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-899454899, i, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomeScenarioDivider (ScenarioDialogViewBinder.kt:523)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_dialog_padding_horizontal, composerStartRestartGroup, 0);
            DividerKt.m1248HorizontalDivider9IZ8Weo(PaddingKt.m467paddingqDBjuR0(Modifier.Companion, fDimensionResource, Dp.m4514constructorimpl(16.0f), fDimensionResource, Dp.m4514constructorimpl(24.0f)), Dp.m4514constructorimpl(1.0f), ColorKt.Color(COUIContextUtil.getAttrColor(context, R.attr.couiColorDivider)), composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScenarioDialogViewBinder$$ExternalSyntheticLambda29 scenarioDialogViewBinder$$ExternalSyntheticLambda29 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda29(i3);
            scenarioDialogViewBinder$$ExternalSyntheticLambda29.f$0 = this;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioDialogViewBinder$$ExternalSyntheticLambda29);
        }
    }

    public final void HomeScenarioHeader(Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1826702043);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(this) : composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1826702043, i2, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomeScenarioHeader (ScenarioDialogViewBinder.kt:418)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            PrivacyScenarioDialogViewModel privacyScenarioDialogViewModel = (PrivacyScenarioDialogViewModel) composerStartRestartGroup.consume(LocalViewModel);
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_dialog_padding_horizontal, composerStartRestartGroup, 0);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.mutableStateListOf();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objRememberedValue2;
            SharedFlow headerTips = privacyScenarioDialogViewModel.getHeaderTips();
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(privacyScenarioDialogViewModel);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new ScenarioDialogViewBinder$HomeScenarioHeader$1$1(privacyScenarioDialogViewModel, snapshotStateList, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            EffectsKt.LaunchedEffect(headerTips, (Function2) objRememberedValue3, composerStartRestartGroup, 0);
            Unit unit = Unit.INSTANCE;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new ScenarioDialogViewBinder$HomeScenarioHeader$2$1(snapshotStateList, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue4, composerStartRestartGroup, 6);
            String str = (String) mutableState.getValue();
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda5(i3);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ScenarioDialogViewBinder$$ExternalSyntheticLambda6 scenarioDialogViewBinder$$ExternalSyntheticLambda6 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda6(i4);
            scenarioDialogViewBinder$$ExternalSyntheticLambda6.f$0 = privacyScenarioDialogViewModel;
            scenarioDialogViewBinder$$ExternalSyntheticLambda6.f$1 = context;
            scenarioDialogViewBinder$$ExternalSyntheticLambda6.f$2 = fDimensionResource;
            VarHandle.storeStoreFence();
            AnimatedContentKt.AnimatedContent(str, null, (Function1) objRememberedValue5, null, "HeaderTipsCrossfade", null, ComposableLambdaKt.rememberComposableLambda(572257137, true, scenarioDialogViewBinder$$ExternalSyntheticLambda6, composerStartRestartGroup, 54), composerStartRestartGroup, 1597824, 42);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScenarioDialogViewBinder$$ExternalSyntheticLambda23 scenarioDialogViewBinder$$ExternalSyntheticLambda23 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda23(i3);
            scenarioDialogViewBinder$$ExternalSyntheticLambda23.f$0 = this;
            scenarioDialogViewBinder$$ExternalSyntheticLambda23.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioDialogViewBinder$$ExternalSyntheticLambda23);
        }
    }

    /* renamed from: HomeScrollContentView-TDGSqEk, reason: not valid java name */
    public final void m10458HomeScrollContentViewTDGSqEk(View view, View view2, float f, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1674598839);
        int i3 = i | (composerStartRestartGroup.changedInstance(view) ? 4 : 2) | (composerStartRestartGroup.changedInstance(view2) ? 32 : 16) | (composerStartRestartGroup.changed(f) ? 256 : 128) | (composerStartRestartGroup.changedInstance(this) ? 2048 : 1024);
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1674598839, i3, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomeScrollContentView (ScenarioDialogViewBinder.kt:345)");
            }
            boolean z = view != null;
            boolean z2 = view2 != null;
            boolean showSecurity = ((PrivacyScenarioDialogViewModel) composerStartRestartGroup.consume(LocalViewModel)).getShowSecurity();
            ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                ScenarioDialogViewBinder$$ExternalSyntheticLambda16 scenarioDialogViewBinder$$ExternalSyntheticLambda16 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda16(i4);
                scenarioDialogViewBinder$$ExternalSyntheticLambda16.f$0 = scrollStateRememberScrollState;
                VarHandle.storeStoreFence();
                objRememberedValue = SnapshotStateKt.derivedStateOf(scenarioDialogViewBinder$$ExternalSyntheticLambda16);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            State state = (State) objRememberedValue;
            boolean z3 = z;
            OffsetOverscrollEffect offsetOverscrollEffectM4958rememberOffsetOverscrollEffectrAjV9yQ = OffsetOverscrollEffectKt.m4958rememberOffsetOverscrollEffectrAjV9yQ(null, 0.0f, composerStartRestartGroup, 0, 3);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                i2 = 1;
                objRememberedValue2 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda5(i2);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                i2 = 1;
            }
            Modifier modifierScrollable$default = ScrollableKt.scrollable$default(ScrollKt.verticalScroll$default(ClipKt.clipToBounds(SizeKt.m493heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, i2, null), 0.0f, f, i2, null)), scrollStateRememberScrollState, offsetOverscrollEffectM4958rememberOffsetOverscrollEffectrAjV9yQ, ((Boolean) state.getValue()).booleanValue(), 24), ScrollableStateKt.rememberScrollableState((Function1) objRememberedValue2, composerStartRestartGroup, 6), Orientation.Vertical, offsetOverscrollEffectM4958rememberOffsetOverscrollEffectrAjV9yQ, !((Boolean) state.getValue()).booleanValue(), false, null, null, 240);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierScrollable$default);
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
            if (z3 && z2 && showSecurity) {
                composerStartRestartGroup.startReplaceGroup(-762973093);
                ScenarioDialogViewBinder scenarioDialogViewBinder = INSTANCE;
                scenarioDialogViewBinder.HomeScenarioContentAnimator(composerStartRestartGroup, 8);
                scenarioDialogViewBinder.HomeScenarioDivider(composerStartRestartGroup, 8);
                scenarioDialogViewBinder.HomeScenarioContent(view, composerStartRestartGroup, (i3 & 14) | 64);
                scenarioDialogViewBinder.HomePrivacyCategory(R.string.oplus_qs_vpn_privary_dialog_title, composerStartRestartGroup, 64);
                scenarioDialogViewBinder.HomePrivacyContent(view2, false, composerStartRestartGroup, ((i3 >> 3) & 14) | 560);
                scenarioDialogViewBinder.HomeSecurityContent(true, composerStartRestartGroup, 70);
                composerStartRestartGroup.endReplaceGroup();
            } else if (z3 && z2) {
                composerStartRestartGroup.startReplaceGroup(-762537636);
                ScenarioDialogViewBinder scenarioDialogViewBinder2 = INSTANCE;
                scenarioDialogViewBinder2.HomeScenarioContentAnimator(composerStartRestartGroup, 8);
                scenarioDialogViewBinder2.HomeScenarioDivider(composerStartRestartGroup, 8);
                scenarioDialogViewBinder2.HomeScenarioContent(view, composerStartRestartGroup, (i3 & 14) | 64);
                scenarioDialogViewBinder2.HomePrivacyCategory(R.string.oplus_qs_privary_dialog_title, composerStartRestartGroup, 64);
                scenarioDialogViewBinder2.HomePrivacyContent(view2, true, composerStartRestartGroup, ((i3 >> 3) & 14) | 560);
                composerStartRestartGroup.endReplaceGroup();
            } else if (z3 && showSecurity) {
                composerStartRestartGroup.startReplaceGroup(-762164334);
                ScenarioDialogViewBinder scenarioDialogViewBinder3 = INSTANCE;
                scenarioDialogViewBinder3.HomeScenarioContentAnimator(composerStartRestartGroup, 8);
                scenarioDialogViewBinder3.HomeScenarioDivider(composerStartRestartGroup, 8);
                scenarioDialogViewBinder3.HomeScenarioContent(view, composerStartRestartGroup, (i3 & 14) | 64);
                scenarioDialogViewBinder3.HomePrivacyCategory(R.string.oplus_qs_vpn_dialog_title, composerStartRestartGroup, 64);
                scenarioDialogViewBinder3.HomeSecurityContent(true, composerStartRestartGroup, 70);
                composerStartRestartGroup.endReplaceGroup();
            } else if (z3) {
                composerStartRestartGroup.startReplaceGroup(-761832386);
                ScenarioDialogViewBinder scenarioDialogViewBinder4 = INSTANCE;
                scenarioDialogViewBinder4.HomeScenarioContentAnimator(composerStartRestartGroup, 8);
                scenarioDialogViewBinder4.HomeScenarioDivider(composerStartRestartGroup, 8);
                scenarioDialogViewBinder4.HomeScenarioContent(view, composerStartRestartGroup, (i3 & 14) | 64);
                composerStartRestartGroup.endReplaceGroup();
            } else if (z2 && showSecurity) {
                composerStartRestartGroup.startReplaceGroup(-761620315);
                ScenarioDialogViewBinder scenarioDialogViewBinder5 = INSTANCE;
                scenarioDialogViewBinder5.HomePrivacyContent(view2, false, composerStartRestartGroup, ((i3 >> 3) & 14) | 560);
                scenarioDialogViewBinder5.HomeSecurityContent(true, composerStartRestartGroup, 70);
                composerStartRestartGroup.endReplaceGroup();
            } else if (z2) {
                composerStartRestartGroup.startReplaceGroup(-1825677704);
                INSTANCE.HomePrivacyContent(view2, true, composerStartRestartGroup, ((i3 >> 3) & 14) | 560);
                composerStartRestartGroup.endReplaceGroup();
            } else if (showSecurity) {
                composerStartRestartGroup.startReplaceGroup(-1825674809);
                INSTANCE.HomeSecurityContent(false, composerStartRestartGroup, 70);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1825672397);
                composerStartRestartGroup.endReplaceGroup();
                LogUtil.e$default(LogUtil.TAG_QS, TAG, "HomePageLayout: both scenarioView && privacyView is null!!", null, 8);
            }
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScenarioDialogViewBinder$$ExternalSyntheticLambda14 scenarioDialogViewBinder$$ExternalSyntheticLambda14 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda14(1);
            scenarioDialogViewBinder$$ExternalSyntheticLambda14.f$0 = this;
            scenarioDialogViewBinder$$ExternalSyntheticLambda14.f$1 = view;
            scenarioDialogViewBinder$$ExternalSyntheticLambda14.f$2 = view2;
            scenarioDialogViewBinder$$ExternalSyntheticLambda14.f$3 = f;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioDialogViewBinder$$ExternalSyntheticLambda14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void HomeSecurityContent(boolean r31, androidx.compose.runtime.Composer r32, int r33) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomeSecurityContent(boolean, androidx.compose.runtime.Composer, int):void");
    }

    public final void SecurityDetailLayout(Composer composer, int i) {
        ScenarioDialogViewBinder scenarioDialogViewBinder;
        Composer composer2;
        ScenarioDialogViewBinder$$ExternalSyntheticLambda29 scenarioDialogViewBinder$$ExternalSyntheticLambda29;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1356441690);
        int i2 = i | (composerStartRestartGroup.changedInstance(this) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1356441690, i2, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.SecurityDetailLayout (ScenarioDialogViewBinder.kt:633)");
            }
            PrivacyScenarioDialogViewModel privacyScenarioDialogViewModel = (PrivacyScenarioDialogViewModel) composerStartRestartGroup.consume(LocalViewModel);
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.qs_privacy_dialog_item_padding_horizontal, composerStartRestartGroup, 0);
            TextStyle textStyle = new TextStyle(0L, DensityExKt.lockDpiToSp(R.dimen.scenario_dialog_security_body_size, composerStartRestartGroup, 0), null, null, null, 0L, 0L, 0, 0, 0L, null, null, 16777213);
            String securityTitle = privacyScenarioDialogViewModel.getSecurityTitle();
            String securityBody = privacyScenarioDialogViewModel.getSecurityBody();
            int i3 = 3;
            if (securityTitle == null || StringsKt__StringsKt.isBlank(securityTitle) || securityBody == null || StringsKt__StringsKt.isBlank(securityBody)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scenarioDialogViewBinder$$ExternalSyntheticLambda29 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda29(i3);
                    scenarioDialogViewBinder = this;
                    scenarioDialogViewBinder$$ExternalSyntheticLambda29.f$0 = scenarioDialogViewBinder;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(scenarioDialogViewBinder$$ExternalSyntheticLambda29);
                }
                return;
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null), 0.0f, 0.0f, 0.0f, PrimitiveResources_androidKt.dimensionResource(R.dimen.qs_privacy_dialog_footer_padding_bottom, composerStartRestartGroup, 0), 7, null);
            Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM468paddingqDBjuR0$default);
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
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getCenter(), false);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            INSTANCE.DialogHeader(KEY_SECURITY_HEADER, null, StringResources_androidKt.stringResource(R.string.oplus_qs_security_reminder, composerStartRestartGroup, 0), PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_dialog_divider_height, composerStartRestartGroup, 0), 7, null), composerStartRestartGroup, 32822, 0);
            composerStartRestartGroup.endNode();
            long jColor = ColorKt.Color(COUIContextUtil.getAttrColor(context, R.attr.couiColorLabelPrimary));
            FontWeight.Companion companion4 = FontWeight.Companion;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(securityTitle, PaddingKt.m468paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), fDimensionResource, 0.0f, fDimensionResource, PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_security_title_margin_bottom, composerStartRestartGroup, 0), 2, null), jColor, null, 0L, null, companion4.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, composer2, 1572864, 0, 131000);
            TextKt.m1734TextNvy7gAk(securityBody, PaddingKt.m468paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), fDimensionResource, 0.0f, fDimensionResource, PrimitiveResources_androidKt.dimensionResource(R.dimen.scenario_security_body_margin_bottom, composer2, 0), 2, null), ColorKt.Color(COUIContextUtil.getAttrColor(context, R.attr.couiColorLabelSecondary)), null, 0L, null, companion4.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, composer2, 1572864, 0, 131000);
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            scenarioDialogViewBinder = this;
        } else {
            scenarioDialogViewBinder = this;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scenarioDialogViewBinder$$ExternalSyntheticLambda29 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda29(4);
            scenarioDialogViewBinder$$ExternalSyntheticLambda29.f$0 = scenarioDialogViewBinder;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(scenarioDialogViewBinder$$ExternalSyntheticLambda29);
        }
    }

    public final View bind(final Context context, ScenarioAssistantNavigation scenarioAssistantNavigation, PrivacyScenarioDialogViewModel privacyScenarioDialogViewModel, View view, View view2) {
        SpotLightFrameLayout spotLightFrameLayout = new SpotLightFrameLayout(context) { // from class: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$bind$spotlightHost$1
            public final /* synthetic */ Context $context;
            public Path lastPath;
            public OplusPathAdapter oplusPathAdapter;
            public final RectF tmpRoundRectF;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0, 0, 14, null);
                this.$context = context;
                this.tmpRoundRectF = new RectF();
            }

            private final OplusRoundParams getSpotLightRoundParams() {
                return OplusQsSmoothRoundUtil.getRoundParams(this.$context, this.$context.getResources().getDimensionPixelSize(R.dimen.qs_detail_bg_corner_radius));
            }

            @Override // com.oplus.systemui.qs.base.spotlight.SpotLightFrameLayout, com.android.systemui.plugins.qs.IQSSpotLightConfig
            public int getSpotLightType() {
                return 3;
            }

            @Override // android.view.View
            public final void onSizeChanged(int i, int i2, int i3, int i4) {
                super.onSizeChanged(i, i2, i3, i4);
                SharedSpotLightEffect.updateBounds(this, getWidth(), getHeight());
            }

            @Override // com.oplus.systemui.qs.base.spotlight.SpotLightFrameLayout, com.android.systemui.plugins.qs.IQSSpotLightConfig
            public final void updateSpotLightPath(Path path, Object obj) {
                OplusRoundParams spotLightRoundParams = getSpotLightRoundParams();
                if (spotLightRoundParams != null) {
                    if (obj != null && (obj instanceof OplusPathAdapter)) {
                        this.oplusPathAdapter = (OplusPathAdapter) obj;
                    } else if (this.oplusPathAdapter == null || !Intrinsics.areEqual(this.lastPath, path)) {
                        this.lastPath = path;
                        this.oplusPathAdapter = new OplusPathAdapter(path, 1);
                    }
                    float[] fArr = new float[8];
                    ArraysKt___ArraysJvmKt.fill(fArr, spotLightRoundParams.getRadius(), 0, 8);
                    this.tmpRoundRectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    OplusPathAdapter oplusPathAdapter = this.oplusPathAdapter;
                    if (oplusPathAdapter != null) {
                        oplusPathAdapter.addSmoothRoundRect(this.tmpRoundRectF, fArr, Path.Direction.CW, spotLightRoundParams.getWeight());
                    }
                }
            }
        };
        spotLightFrameLayout.setId(INSTANCE.getContentViewId());
        TileDrawableWrapper tileDrawableWrapper = new TileDrawableWrapper(null);
        tileDrawableWrapper.setDrawable(QSDrawableBuilderKt.dialogBuild((QSDrawableBuilder) SepQSResPool.INSTANCE.getDetailPanelDrawable().getValue(), spotLightFrameLayout, true));
        tileDrawableWrapper.setPathProvider((CornerOutlineProvider) BaseQSResPool.INSTANCE.getDetailPanelOutline().getValue());
        spotLightFrameLayout.setBackground(tileDrawableWrapper);
        spotLightFrameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        ScenarioDialogViewBinder$$ExternalSyntheticLambda1 scenarioDialogViewBinder$$ExternalSyntheticLambda1 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda1(0);
        scenarioDialogViewBinder$$ExternalSyntheticLambda1.f$0 = scenarioAssistantNavigation;
        scenarioDialogViewBinder$$ExternalSyntheticLambda1.f$1 = privacyScenarioDialogViewModel;
        scenarioDialogViewBinder$$ExternalSyntheticLambda1.f$2 = view;
        scenarioDialogViewBinder$$ExternalSyntheticLambda1.f$3 = view2;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1205875872, true, scenarioDialogViewBinder$$ExternalSyntheticLambda1));
        spotLightFrameLayout.addView(composeView);
        AlphaOptimizedFrameLayout alphaOptimizedFrameLayout = new AlphaOptimizedFrameLayout(context, null, 0, 6, null);
        ScenarioDialogViewBinder$bind$1$1 scenarioDialogViewBinder$bind$1$1 = new ScenarioDialogViewBinder$bind$1$1();
        scenarioDialogViewBinder$bind$1$1.$navigation = scenarioAssistantNavigation;
        VarHandle.storeStoreFence();
        alphaOptimizedFrameLayout.setOnClickListener(scenarioDialogViewBinder$bind$1$1);
        alphaOptimizedFrameLayout.addView(spotLightFrameLayout);
        return alphaOptimizedFrameLayout;
    }

    public final int getContentViewId() {
        return R.id.scenario_dialog_view_content;
    }
}
