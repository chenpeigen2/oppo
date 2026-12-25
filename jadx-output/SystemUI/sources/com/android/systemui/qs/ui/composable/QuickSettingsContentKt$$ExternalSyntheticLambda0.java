package com.android.systemui.qs.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.qs.composefragment.ui.GridAnchorKt;
import com.android.systemui.qs.panels.ui.compose.TileGridKt;
import com.android.systemui.qs.panels.ui.viewmodel.TileGridViewModel;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsContentKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QuickSettingsContainerViewModel f$0;
    public /* synthetic */ ContentScope f$1;

    public /* synthetic */ QuickSettingsContentKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                QuickSettingsContainerViewModel quickSettingsContainerViewModel = this.f$0;
                ContentScope contentScope = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-904141404, iIntValue, -1, "com.android.systemui.qs.ui.composable.QuickSettingsContent.<anonymous> (QuickSettingsContent.kt:60)");
                    }
                    if (quickSettingsContainerViewModel.isBrightnessSliderVisible()) {
                        composer.startReplaceGroup(-1536552503);
                        Object objRememberedValue = composer.rememberedValue();
                        Composer.Companion companion = Composer.Companion;
                        if (objRememberedValue == companion.getEmpty()) {
                            objRememberedValue = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        MutableState mutableState = (MutableState) objRememberedValue;
                        Unit unit = Unit.INSTANCE;
                        boolean zChanged = composer.changed(contentScope);
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                            objRememberedValue2 = new QuickSettingsContentKt$QuickSettingsContent$2$1$1(contentScope, mutableState, null);
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue2, composer, 6);
                        Modifier.Companion companion2 = Modifier.Companion;
                        ElementKey brightnessSlider = QuickSettings$Elements.INSTANCE.getBrightnessSlider();
                        QuickSettingsContentKt$$ExternalSyntheticLambda4 quickSettingsContentKt$$ExternalSyntheticLambda4 = new QuickSettingsContentKt$$ExternalSyntheticLambda4(i);
                        quickSettingsContentKt$$ExternalSyntheticLambda4.f$0 = quickSettingsContainerViewModel;
                        quickSettingsContentKt$$ExternalSyntheticLambda4.f$1 = mutableState;
                        VarHandle.storeStoreFence();
                        contentScope.Element(brightnessSlider, companion2, ComposableLambdaKt.rememberComposableLambda(35033745, true, quickSettingsContentKt$$ExternalSyntheticLambda4, composer, 54), composer, 432);
                    } else {
                        composer.startReplaceGroup(-1539187906);
                    }
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                ContentScope contentScope2 = this.f$1;
                QuickSettingsContainerViewModel quickSettingsContainerViewModel2 = this.f$0;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1338105085, iIntValue2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsContent.<anonymous> (QuickSettingsContent.kt:89)");
                    }
                    Object objRememberedValue3 = composer2.rememberedValue();
                    Composer.Companion companion3 = Composer.Companion;
                    if (objRememberedValue3 == companion3.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
                        composer2.updateRememberedValue(objRememberedValue3);
                    }
                    MutableState mutableState2 = (MutableState) objRememberedValue3;
                    Unit unit2 = Unit.INSTANCE;
                    Object objRememberedValue4 = composer2.rememberedValue();
                    Object obj3 = objRememberedValue4;
                    if (objRememberedValue4 == companion3.getEmpty()) {
                        QuickSettingsContentKt$$ExternalSyntheticLambda6 quickSettingsContentKt$$ExternalSyntheticLambda6 = new QuickSettingsContentKt$$ExternalSyntheticLambda6();
                        quickSettingsContentKt$$ExternalSyntheticLambda6.f$0 = mutableState2;
                        VarHandle.storeStoreFence();
                        composer2.updateRememberedValue(quickSettingsContentKt$$ExternalSyntheticLambda6);
                        obj3 = quickSettingsContentKt$$ExternalSyntheticLambda6;
                    }
                    LifecycleEffectKt.LifecycleStartEffect(unit2, (LifecycleOwner) null, (Function1) obj3, composer2, 390, 2);
                    Modifier.Companion companion4 = Modifier.Companion;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion4);
                    ComposeUiNode.Companion companion5 = ComposeUiNode.Companion;
                    Function0 constructor = companion5.getConstructor();
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer2);
                    ChangeSize$$ExternalSyntheticOutline0.m(companion5, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
                    Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion5, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
                    GridAnchorKt.GridAnchor(contentScope2, null, composer2, 0, 1);
                    TileGridViewModel tileGridViewModel = quickSettingsContainerViewModel2.getTileGridViewModel();
                    Modifier modifierElement = contentScope2.element(companion4, QuickSettings$Elements.INSTANCE.getQuickSettingsTiles());
                    Object objRememberedValue5 = composer2.rememberedValue();
                    Object obj4 = objRememberedValue5;
                    if (objRememberedValue5 == companion3.getEmpty()) {
                        QuickSettingsContentKt$$ExternalSyntheticLambda7 quickSettingsContentKt$$ExternalSyntheticLambda7 = new QuickSettingsContentKt$$ExternalSyntheticLambda7(0);
                        quickSettingsContentKt$$ExternalSyntheticLambda7.f$0 = mutableState2;
                        VarHandle.storeStoreFence();
                        composer2.updateRememberedValue(quickSettingsContentKt$$ExternalSyntheticLambda7);
                        obj4 = quickSettingsContentKt$$ExternalSyntheticLambda7;
                    }
                    TileGridKt.TileGrid(contentScope2, tileGridViewModel, modifierElement, (Function0) obj4, false, composer2, 3072, 8);
                    composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
