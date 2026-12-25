package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.scene.ElementContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.systemui.R;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ClockRegionElementProvider implements LockscreenElementProvider {
    private final Context context;
    private final Lazy elements$delegate;
    private final KeyguardClockViewModel keyguardClockViewModel;

    public ClockRegionElementProvider(Context context, KeyguardClockViewModel keyguardClockViewModel) {
        this.context = context;
        this.keyguardClockViewModel = keyguardClockViewModel;
        ClockRegionElementProvider$$ExternalSyntheticLambda0 clockRegionElementProvider$$ExternalSyntheticLambda0 = new ClockRegionElementProvider$$ExternalSyntheticLambda0();
        clockRegionElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(clockRegionElementProvider$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<LockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LargeClockRegionElement implements LockscreenElement {
        private final Context context;
        private final ElementKey key = LockscreenElementKeys.Region.Clock.INSTANCE.getLarge();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public LargeClockRegionElement() {
            this.context = ClockRegionElementProvider.this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public void LockscreenElement(LockscreenScope<? extends ElementContentScope> lockscreenScope, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(-71241018);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-71241018, i2, -1, "com.android.systemui.keyguard.ui.composable.elements.ClockRegionElementProvider.LargeClockRegionElement.LockscreenElement (ClockRegionElementProvider.kt:124)");
                }
                ClockRegionElementProvider clockRegionElementProvider = ClockRegionElementProvider.this;
                State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(clockRegionElementProvider.keyguardClockViewModel.getShouldDateWeatherBeBelowLargeClock(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(clockRegionElementProvider.keyguardClockViewModel.getClockEventController().getLargeClockBounds(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                Alignment.Companion companion = Alignment.Companion;
                Alignment.Horizontal start = companion.getStart();
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.Vertical top = arrangement.getTop();
                Modifier.Companion companion2 = Modifier.Companion;
                Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(SizeKt.fillMaxSize$default(companion2, 0.0f, 1, null), 0.0f, PrimitiveResources_androidKt.dimensionResource(R.dimen.keyguard_clock_top_margin, composerStartRestartGroup, 0), 0.0f, 0.0f, 13, null);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, start, composerStartRestartGroup, 54);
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
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                Alignment.Horizontal start2 = companion.getStart();
                Arrangement.Vertical top2 = arrangement.getTop();
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(top2, start2, composerStartRestartGroup, 54);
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
                ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, measurePolicyColumnMeasurePolicy2, composerM2598constructorimpl2, currentCompositionLocalMap2);
                Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                if (((Boolean) stateCollectAsStateWithLifecycle.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(-1355883224);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1349137562);
                    LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Smartspace.DWA.LargeClock.INSTANCE.getAbove(), composerStartRestartGroup, (i2 & 14) | 384);
                }
                composerStartRestartGroup.endReplaceGroup();
                int i3 = (i2 << 6) & 896;
                lockscreenScope.LockscreenElement(LockscreenElementKeys.Smartspace.INSTANCE.getCards(), SizeKt.m493heightInVpY3zN4$default(companion2, PrimitiveResources_androidKt.dimensionResource(R$dimen.enhanced_smartspace_height, composerStartRestartGroup, 0), 0.0f, 2, null), composerStartRestartGroup, i3);
                composerStartRestartGroup.endNode();
                Alignment.Horizontal centerHorizontally = companion.getCenterHorizontally();
                Arrangement.Vertical verticalM386spacedByD5KLDUw = arrangement.m386spacedByD5KLDUw(PrimitiveResources_androidKt.dimensionResource(R.dimen.smartspace_padding_vertical, composerStartRestartGroup, 0), companion.getCenterVertically());
                Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), 1.0f, false, 2, null);
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(verticalM386spacedByD5KLDUw, centerHorizontally, composerStartRestartGroup, 48);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
                Function0 constructor3 = companion3.getConstructor();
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
                ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl3, measurePolicyColumnMeasurePolicy3, composerM2598constructorimpl3, currentCompositionLocalMap3);
                Updater.m2602setimpl(composerM2598constructorimpl3, modifierMaterializeModifier3, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl3, Integer.valueOf(iHashCode3), composerM2598constructorimpl3));
                composerStartRestartGroup.startReplaceGroup(520803644);
                Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                lockscreenScope.LockscreenElement(LockscreenElementKeys.Clock.INSTANCE.getLarge(), SizeKt.m493heightInVpY3zN4$default(SizeKt.m511widthInVpY3zN4$default(companion2, density.mo235toDpu2uoSUM(VRectF.m6361getWidthimpl(((VRectF) stateCollectAsStateWithLifecycle2.getValue()).m6367unboximpl())), 0.0f, 2), density.mo235toDpu2uoSUM(VRectF.m6356getHeightimpl(((VRectF) stateCollectAsStateWithLifecycle2.getValue()).m6367unboximpl())), 0.0f, 2, null), composerStartRestartGroup, i3);
                composerStartRestartGroup.endReplaceGroup();
                if (((Boolean) stateCollectAsStateWithLifecycle.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(-1034591875);
                    LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Smartspace.DWA.LargeClock.INSTANCE.getBelow(), composerStartRestartGroup, (i2 & 14) | 384);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1042764033);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                ClockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0 clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0 = new ClockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0(0);
                clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0.f$0 = this;
                clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public BaseLockscreenElement.ElementSource getSource() {
            return this.source;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public ElementKey getKey() {
            return this.key;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SmallClockRegionElement implements LockscreenElement {
        private final Context context;
        private final ElementKey key = LockscreenElementKeys.Region.Clock.INSTANCE.getSmall();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public SmallClockRegionElement() {
            this.context = ClockRegionElementProvider.this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public void LockscreenElement(LockscreenScope<? extends ElementContentScope> lockscreenScope, Composer composer, int i) {
            int i2;
            Composer composerStartRestartGroup = composer.startRestartGroup(1992918906);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1992918906, i2, -1, "com.android.systemui.keyguard.ui.composable.elements.ClockRegionElementProvider.SmallClockRegionElement.LockscreenElement (ClockRegionElementProvider.kt:69)");
                }
                ClockRegionElementProvider clockRegionElementProvider = ClockRegionElementProvider.this;
                State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(clockRegionElementProvider.keyguardClockViewModel.getShouldDateWeatherBeBelowSmallClock(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(clockRegionElementProvider.keyguardClockViewModel.getClockEventController().getSmallClockBounds(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R$dimen.small_clock_horizontal_padding, composerStartRestartGroup, 0);
                float fDimensionResource2 = PrimitiveResources_androidKt.dimensionResource(R.dimen.smartspace_padding_horizontal, composerStartRestartGroup, 0);
                float fDimensionResource3 = PrimitiveResources_androidKt.dimensionResource(R.dimen.keyguard_clock_top_margin, composerStartRestartGroup, 0);
                Modifier.Companion companion = Modifier.Companion;
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.Vertical top = arrangement.getTop();
                Alignment.Companion companion2 = Alignment.Companion;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                Alignment.Vertical centerVertically = companion2.getCenterVertically();
                Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, fDimensionResource3, 0.0f, 0.0f, 13, null);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), centerVertically, composerStartRestartGroup, 48);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM468paddingqDBjuR0$default);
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
                ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, measurePolicyRowMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
                Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                composerStartRestartGroup.startReplaceGroup(-186026300);
                Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
                MovableElementKey small = LockscreenElementKeys.Clock.INSTANCE.getSmall();
                Modifier modifierM492heightInVpY3zN4 = SizeKt.m492heightInVpY3zN4(SizeKt.m511widthInVpY3zN4$default(PaddingKt.m466paddingVpY3zN4$default(companion, fDimensionResource, 0.0f, 2, null), density.mo235toDpu2uoSUM(VRectF.m6361getWidthimpl(((VRectF) stateCollectAsStateWithLifecycle2.getValue()).m6367unboximpl())), 0.0f, 2), density.mo235toDpu2uoSUM(VRectF.m6356getHeightimpl(((VRectF) stateCollectAsStateWithLifecycle2.getValue()).m6367unboximpl())), PrimitiveResources_androidKt.dimensionResource(R$dimen.small_clock_height, composerStartRestartGroup, 0));
                int i3 = (i2 << 6) & 896;
                lockscreenScope.LockscreenElement(small, modifierM492heightInVpY3zN4, composerStartRestartGroup, i3);
                composerStartRestartGroup.endReplaceGroup();
                if (((Boolean) stateCollectAsStateWithLifecycle.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(-1476104798);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1471251655);
                    lockscreenScope.LockscreenElement(LockscreenElementKeys.Smartspace.DWA.SmallClock.INSTANCE.getColumn(), PaddingKt.m466paddingVpY3zN4$default(companion, fDimensionResource2, 0.0f, 2, null), composerStartRestartGroup, i3);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endNode();
                if (((Boolean) stateCollectAsStateWithLifecycle.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(-610566964);
                    lockscreenScope.LockscreenElement(LockscreenElementKeys.Smartspace.DWA.SmallClock.INSTANCE.getRow(), PaddingKt.m466paddingVpY3zN4$default(companion, fDimensionResource2, 0.0f, 2, null), composerStartRestartGroup, i3);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-615725922);
                }
                composerStartRestartGroup.endReplaceGroup();
                LockscreenScope.Companion.LockscreenElement(lockscreenScope, LockscreenElementKeys.Smartspace.INSTANCE.getCards(), composerStartRestartGroup, (i2 & 14) | 384);
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                ClockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0 clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0 = new ClockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0(1);
                clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0.f$0 = this;
                clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(clockRegionElementProvider$LargeClockRegionElement$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public BaseLockscreenElement.ElementSource getSource() {
            return this.source;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public ElementKey getKey() {
            return this.key;
        }
    }
}
