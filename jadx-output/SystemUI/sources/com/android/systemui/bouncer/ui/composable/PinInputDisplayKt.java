package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.res.AnimatedVectorPainterResources_androidKt;
import androidx.compose.animation.graphics.res.AnimatedVectorResources_androidKt;
import androidx.compose.animation.graphics.vector.AnimatedImageVector;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.bouncer.ui.composable.LoadableAnimation;
import com.android.systemui.bouncer.ui.viewmodel.EntryToken;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import com.android.systemui.bouncer.ui.viewmodel.PinInputViewModel;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PinInputDisplayKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v1, types: [java.lang.Throwable] */
    public static final void HintingPinInputDisplay(PinBouncerViewModel pinBouncerViewModel, ShapeAnimations shapeAnimations, int i, Modifier modifier, Composer composer, int i2) {
        int i3;
        EntryToken.ClearAll clearAll;
        SnapshotStateList snapshotStateList;
        Continuation continuation;
        Composer composerStartRestartGroup = composer.startRestartGroup(528324392);
        int i4 = i2 | (composerStartRestartGroup.changedInstance(pinBouncerViewModel) ? 4 : 2) | (composerStartRestartGroup.changedInstance(shapeAnimations) ? 32 : 16) | (composerStartRestartGroup.changed(i) ? 256 : 128) | (composerStartRestartGroup.changed(modifier) ? 2048 : 1024);
        if (composerStartRestartGroup.shouldExecute((i4 & 1171) != 1170, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(528324392, i4, -1, "com.android.systemui.bouncer.ui.composable.HintingPinInputDisplay (PinInputDisplay.kt:166)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(pinBouncerViewModel.getPinInput(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf(((PinInputViewModel) stateCollectAsStateWithLifecycle.getValue()).mostRecentClearAll(), SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            int size = ((PinInputViewModel) stateCollectAsStateWithLifecycle.getValue()).getDigits((EntryToken.ClearAll) mutableState.getValue()).size();
            boolean zChanged = composerStartRestartGroup.changed(size);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                for (int i5 = 0; i5 < size; i5++) {
                    listCreateListBuilder.add(shapeAnimations.getShapeToDot(i5));
                }
                int i6 = i - size;
                for (int i7 = 0; i7 < i6; i7++) {
                    listCreateListBuilder.add(shapeAnimations.getDotToCircle());
                }
                objRememberedValue2 = SnapshotStateKt.toMutableStateList(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) objRememberedValue2;
            EntryToken.ClearAll clearAllMostRecentClearAll = ((PinInputViewModel) stateCollectAsStateWithLifecycle.getValue()).mostRecentClearAll();
            boolean zChanged2 = ((i4 & 896) == 256) | composerStartRestartGroup.changed(clearAllMostRecentClearAll) | composerStartRestartGroup.changedInstance(shapeAnimations) | composerStartRestartGroup.changed(snapshotStateList2);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                i3 = 0;
                clearAll = clearAllMostRecentClearAll;
                snapshotStateList = snapshotStateList2;
                PinInputDisplayKt$HintingPinInputDisplay$1$1 pinInputDisplayKt$HintingPinInputDisplay$1$1 = new PinInputDisplayKt$HintingPinInputDisplay$1$1(clearAll, i, shapeAnimations, snapshotStateList, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(pinInputDisplayKt$HintingPinInputDisplay$1$1);
                objRememberedValue3 = pinInputDisplayKt$HintingPinInputDisplay$1$1;
            } else {
                i3 = 0;
                clearAll = clearAllMostRecentClearAll;
                snapshotStateList = snapshotStateList2;
            }
            EffectsKt.LaunchedEffect(clearAll, (Function2) objRememberedValue3, composerStartRestartGroup, i3);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.Companion;
            if (objRememberedValue4 == companion2.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue4;
            Unit unit = Unit.INSTANCE;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            Continuation continuation2 = null;
            if (objRememberedValue5 == companion2.getEmpty()) {
                objRememberedValue5 = new PinInputDisplayKt$HintingPinInputDisplay$2$1(mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue5, composerStartRestartGroup, 6);
            long jM1172getOnSurface0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, i3).m1172getOnSurface0d7_KjU();
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Modifier modifierM491height3ABfNKs = SizeKt.m491height3ABfNKs(modifier, shapeAnimations.m5510getShapeSizeD9Ej5fM());
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, i3));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM491height3ABfNKs);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            composerStartRestartGroup.startReplaceGroup(1079598500);
            int i8 = 0;
            for (Object obj : snapshotStateList) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    ?? r22 = continuation2;
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw r22;
                }
                LoadableAnimation loadableAnimation = (LoadableAnimation) obj;
                composerStartRestartGroup.startMovableGroup(-236662610, composerStartRestartGroup.joinKey(Integer.valueOf(i8), loadableAnimation));
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                Composer.Companion companion4 = Composer.Companion;
                if (objRememberedValue6 == companion4.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt.mutableStateOf(Boolean.valueOf(!((Boolean) mutableState2.getValue()).booleanValue()), SnapshotStateKt.structuralEqualityPolicy());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                MutableState mutableState3 = (MutableState) objRememberedValue6;
                Unit unit2 = Unit.INSTANCE;
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == companion4.getEmpty()) {
                    objRememberedValue7 = new PinInputDisplayKt$HintingPinInputDisplay$3$1$1$1(mutableState3, continuation2);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                EffectsKt.LaunchedEffect(unit2, (Function2) objRememberedValue7, composerStartRestartGroup, 6);
                if (loadableAnimation instanceof LoadableAnimation.Loaded) {
                    composerStartRestartGroup.startReplaceGroup(1253880539);
                    continuation = continuation2;
                    Composer composer2 = composerStartRestartGroup;
                    ImageKt.Image(AnimatedVectorPainterResources_androidKt.rememberAnimatedVectorPainter(((LoadableAnimation.Loaded) loadableAnimation).getAnimation(), ((Boolean) mutableState3.getValue()).booleanValue(), composerStartRestartGroup, 0), (String) null, (Modifier) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, ColorFilter.Companion.m3036tintxETnrds(jM1172getOnSurface0d7_KjU, BlendMode.Companion.m2964getSrcIn0nO6VwU()), composer2, 24632, 44);
                    composerStartRestartGroup = composer2;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    continuation = continuation2;
                    composerStartRestartGroup.startReplaceGroup(1254219710);
                    BoxKt.Box(SizeKt.m504size3ABfNKs(Modifier.Companion, shapeAnimations.m5510getShapeSizeD9Ej5fM()), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endMovableGroup();
                i8 = i9;
                continuation2 = continuation;
            }
            if (ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PinInputDisplayKt$$ExternalSyntheticLambda3 pinInputDisplayKt$$ExternalSyntheticLambda3 = new PinInputDisplayKt$$ExternalSyntheticLambda3();
            pinInputDisplayKt$$ExternalSyntheticLambda3.f$0 = pinBouncerViewModel;
            pinInputDisplayKt$$ExternalSyntheticLambda3.f$1 = shapeAnimations;
            pinInputDisplayKt$$ExternalSyntheticLambda3.f$2 = i;
            pinInputDisplayKt$$ExternalSyntheticLambda3.f$3 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(pinInputDisplayKt$$ExternalSyntheticLambda3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PinInputDisplay(com.android.compose.animation.scene.ContentScope r18, com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel r19, androidx.compose.ui.Modifier r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PinInputDisplayKt.PinInputDisplay(com.android.compose.animation.scene.ContentScope, com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void RegularPinInputDisplay(PinBouncerViewModel pinBouncerViewModel, ShapeAnimations shapeAnimations, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-13814644);
        int i2 = i | (composerStartRestartGroup.changedInstance(pinBouncerViewModel) ? 4 : 2) | (composerStartRestartGroup.changedInstance(shapeAnimations) ? 32 : 16) | (composerStartRestartGroup.changed(modifier) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-13814644, i2, -1, "com.android.systemui.bouncer.ui.composable.RegularPinInputDisplay (PinInputDisplay.kt:261)");
            }
            if (pinBouncerViewModel.isSimAreaVisible) {
                composerStartRestartGroup.startReplaceGroup(764997864);
                SimArea(pinBouncerViewModel, composerStartRestartGroup, i2 & 14);
            } else {
                composerStartRestartGroup.startReplaceGroup(752674806);
            }
            composerStartRestartGroup.endReplaceGroup();
            boolean zChanged = composerStartRestartGroup.changed(shapeAnimations);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new PinInputRow(shapeAnimations);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            PinInputRow pinInputRow = (PinInputRow) objRememberedValue;
            StateFlow pinInput = pinBouncerViewModel.getPinInput();
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(pinBouncerViewModel) | composerStartRestartGroup.changedInstance(pinInputRow);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new PinInputDisplayKt$RegularPinInputDisplay$1$1(pinBouncerViewModel, pinInputRow, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(pinInput, pinInputRow, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(pinInputRow);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                objRememberedValue3 = new PinInputDisplayKt$RegularPinInputDisplay$2$1(pinInputRow, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            EffectsKt.LaunchedEffect(pinInputRow, (Function2) objRememberedValue3, composerStartRestartGroup, 0);
            pinInputRow.Content(modifier, composerStartRestartGroup, (i2 >> 6) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PinInputDisplayKt$$ExternalSyntheticLambda4 pinInputDisplayKt$$ExternalSyntheticLambda4 = new PinInputDisplayKt$$ExternalSyntheticLambda4();
            pinInputDisplayKt$$ExternalSyntheticLambda4.f$0 = pinBouncerViewModel;
            pinInputDisplayKt$$ExternalSyntheticLambda4.f$1 = shapeAnimations;
            pinInputDisplayKt$$ExternalSyntheticLambda4.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(pinInputDisplayKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SimArea(com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PinInputDisplayKt.SimArea(com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel, androidx.compose.runtime.Composer, int):void");
    }

    public static final LoadableAnimation rememberShapeAnimation(ContentScope contentScope, int i, Composer composer, int i2) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1339351095, i2, -1, "com.android.systemui.bouncer.ui.composable.rememberShapeAnimation (PinInputDisplay.kt:631)");
        }
        int i3 = i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        boolean z = ((i3 ^ 48) > 32 && composer.changed(i)) || (i2 & 48) == 32;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.mutableStateOf(LoadableAnimation.NotLoaded.INSTANCE, SnapshotStateKt.structuralEqualityPolicy());
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        if ((((LoadableAnimation) mutableState.getValue()) instanceof LoadableAnimation.NotLoaded) && contentScope.getLayoutState().isIdle(null)) {
            composer.startReplaceGroup(-361970887);
            mutableState.setValue(new LoadableAnimation.Loaded(AnimatedVectorResources_androidKt.animatedVectorResource(AnimatedImageVector.Companion, i, composer, i3 | 6)));
        } else {
            composer.startReplaceGroup(-389417543);
        }
        composer.endReplaceGroup();
        LoadableAnimation loadableAnimation = (LoadableAnimation) mutableState.getValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return loadableAnimation;
    }
}
