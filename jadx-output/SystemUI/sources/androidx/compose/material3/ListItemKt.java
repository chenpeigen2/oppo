package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.ColorVectorConverterKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ListItemType;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.material3.tokens.ListTokens;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ListItemKt {
    public static final float InteractiveListBottomPadding;
    public static final float InteractiveListEndPadding;
    public static final float InteractiveListInternalSpacing;
    public static final float InteractiveListStartPadding;
    public static final float InteractiveListTopPadding;
    public static final float InteractiveListVerticalAlignmentBreakpoint;
    public static final float ListItemVerticalPadding = Dp.m4514constructorimpl(8.0f);
    public static final float ListItemThreeLineVerticalPadding = Dp.m4514constructorimpl(12.0f);
    public static final float ListItemStartPadding = Dp.m4514constructorimpl(16.0f);
    public static final float ListItemEndPadding = Dp.m4514constructorimpl(16.0f);
    public static final float LeadingContentEndPadding = Dp.m4514constructorimpl(16.0f);
    public static final float TrailingContentStartPadding = Dp.m4514constructorimpl(16.0f);

    static {
        ListTokens listTokens = ListTokens.INSTANCE;
        InteractiveListStartPadding = listTokens.m2251getItemLeadingSpaceD9Ej5fM();
        InteractiveListEndPadding = listTokens.m2260getItemTrailingSpaceD9Ej5fM();
        float fM2257getItemTopSpaceD9Ej5fM = listTokens.m2257getItemTopSpaceD9Ej5fM();
        InteractiveListTopPadding = fM2257getItemTopSpaceD9Ej5fM;
        float fM2241getItemBottomSpaceD9Ej5fM = listTokens.m2241getItemBottomSpaceD9Ej5fM();
        InteractiveListBottomPadding = fM2241getItemBottomSpaceD9Ej5fM;
        InteractiveListInternalSpacing = listTokens.m2240getItemBetweenSpaceD9Ej5fM();
        InteractiveListVerticalAlignmentBreakpoint = Dp.m4514constructorimpl(Dp.m4514constructorimpl(Dp.m4514constructorimpl(Dp.m4514constructorimpl(listTokens.m2261getItemTwoLineContainerHeightD9Ej5fM() + listTokens.m2256getItemThreeLineContainerHeightD9Ej5fM()) / 2.0f) - fM2257getItemTopSpaceD9Ej5fM) - fM2241getItemBottomSpaceD9Ej5fM);
    }

    public static final void CollectInteractionsAsState(InteractionSource interactionSource, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(844822063);
        int i2 = 2;
        int i3 = i | (composerStartRestartGroup.changed(interactionSource) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(844822063, i3, -1, "androidx.compose.material3.CollectInteractionsAsState (ListItem.kt:1256)");
            }
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ListItemKt$CollectInteractionsAsState$1$1(mutableState, mutableState2, mutableState3, mutableState4, interactionSource, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(interactionSource, (Function2) objRememberedValue, composerStartRestartGroup, i4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ListItemKt$$ExternalSyntheticLambda15 listItemKt$$ExternalSyntheticLambda15 = new ListItemKt$$ExternalSyntheticLambda15(i2);
            listItemKt$$ExternalSyntheticLambda15.f$0 = interactionSource;
            listItemKt$$ExternalSyntheticLambda15.f$1 = mutableState;
            listItemKt$$ExternalSyntheticLambda15.f$2 = mutableState2;
            listItemKt$$ExternalSyntheticLambda15.f$3 = mutableState3;
            listItemKt$$ExternalSyntheticLambda15.f$4 = mutableState4;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(listItemKt$$ExternalSyntheticLambda15);
        }
    }

    /* renamed from: ContentDecorator-3J-VO9M, reason: not valid java name */
    public static final void m1447ContentDecorator3JVO9M(long j, TypographyKeyTokens typographyKeyTokens, Function2 function2, Composer composer, int i) {
        long j2;
        Function2 function22;
        Composer composerStartRestartGroup = composer.startRestartGroup(747020814);
        int i2 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i | (composerStartRestartGroup.changedInstance(function2) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(747020814, i2, -1, "androidx.compose.material3.ContentDecorator (ListItem.kt:1234)");
            }
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            j2 = j;
            function22 = function2;
            ProvideContentColorTextStyleKt.m1934ProvideContentColorTextStyle3JVO9M(j2, TypographyKt.getValue(typographyKeyTokens, composerStartRestartGroup, 6), function22, composerStartRestartGroup, i2 & 910);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            j2 = j;
            function22 = function2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ListItemKt$$ExternalSyntheticLambda25 listItemKt$$ExternalSyntheticLambda25 = new ListItemKt$$ExternalSyntheticLambda25(1);
            listItemKt$$ExternalSyntheticLambda25.f$0 = j2;
            listItemKt$$ExternalSyntheticLambda25.f$1 = typographyKeyTokens;
            listItemKt$$ExternalSyntheticLambda25.f$2 = function22;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(listItemKt$$ExternalSyntheticLambda25);
        }
    }

    public static final void InteractiveListItem(Modifier modifier, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Alignment.Vertical vertical, boolean z, boolean z2, Function1 function1, Function0 function0, Function0 function02, String str, MutableInteractionSource mutableInteractionSource, ListItemColors listItemColors, ListItemShapes listItemShapes, ListItemElevation listItemElevation, PaddingValues paddingValues, Composer composer, int i, int i2) {
        int i3;
        int i4;
        Function2 function26;
        Function2 function27;
        Function1 function12;
        Function0 function03;
        Function2 function28;
        Composer composer2;
        Function2 function29;
        MutableInteractionSource mutableInteractionSource2;
        Object objM;
        Object objM2;
        State state;
        Object objM3;
        State state2;
        Object objM4;
        State state3;
        Object objM5;
        State state4;
        Object objM6;
        Snapshot.Companion companion;
        Snapshot currentThreadSnapshot;
        Function1 readObserver;
        Snapshot snapshotMakeCurrentNonObservable;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1408227475);
        if ((i & 6) == 0) {
            i3 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function22) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function23) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function24) ? 16384 : 8192;
        }
        int i5 = i & 196608;
        int i6 = OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        if (i5 == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function25) ? 131072 : 65536;
        }
        int i7 = i & 1572864;
        int i8 = OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        if (i7 == 0) {
            i3 |= composerStartRestartGroup.changed(vertical) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 536870912 : 268435456;
        }
        int i9 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(mutableInteractionSource) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(listItemColors) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            if (composerStartRestartGroup.changed(listItemShapes)) {
                i6 = 131072;
            }
            i4 |= i6;
        }
        if ((i2 & 1572864) == 0) {
            if (composerStartRestartGroup.changed(listItemElevation)) {
                i8 = 1048576;
            }
            i4 |= i8;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= composerStartRestartGroup.changed(paddingValues) ? 8388608 : 4194304;
        }
        int i10 = i4;
        if (composerStartRestartGroup.shouldExecute(((i9 & 306783379) == 306783378 && (4793491 & i10) == 4793490) ? false : true, i9 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1408227475, i9, i10, "androidx.compose.material3.InteractiveListItem (ListItem.kt:1324)");
            }
            if (mutableInteractionSource == null) {
                composerStartRestartGroup.startReplaceGroup(736607630);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
            } else {
                composerStartRestartGroup.startReplaceGroup(-391881111);
                composerStartRestartGroup.endReplaceGroup();
                mutableInteractionSource2 = mutableInteractionSource;
            }
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.Companion;
            if (objRememberedValue2 == companion2.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState = (MutableState) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion2.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue3;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion2.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue4;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == companion2.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue5;
            CollectInteractionsAsState(mutableInteractionSource2, mutableState, mutableState2, mutableState3, mutableState4, composerStartRestartGroup, 28080);
            FiniteAnimationSpec finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composerStartRestartGroup, 6);
            MotionSchemeKeyTokens motionSchemeKeyTokens = MotionSchemeKeyTokens.FastSpatial;
            FiniteAnimationSpec finiteAnimationSpecValue2 = MotionSchemeKt.value(motionSchemeKeyTokens, composerStartRestartGroup, 6);
            FiniteAnimationSpec finiteAnimationSpecValue3 = MotionSchemeKt.value(motionSchemeKeyTokens, composerStartRestartGroup, 6);
            MutableInteractionSource mutableInteractionSource3 = mutableInteractionSource2;
            Shape shapeShapeForInteraction = ListItemDefaultsKt.shapeForInteraction(listItemShapes, z2, ((Boolean) mutableState.getValue()).booleanValue(), ((Boolean) mutableState2.getValue()).booleanValue(), ((Boolean) mutableState3.getValue()).booleanValue(), ((Boolean) mutableState4.getValue()).booleanValue(), finiteAnimationSpecValue2, composerStartRestartGroup, ((i10 >> 15) & 14) | ((i9 >> 21) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT));
            Transition transitionUpdateTransition = TransitionKt.updateTransition(new InteractiveListColorState(z, z2, ((Boolean) mutableState4.getValue()).booleanValue()), "ListColor", composerStartRestartGroup, 48, 0);
            InteractiveListColorState interactiveListColorState = (InteractiveListColorState) transitionUpdateTransition.getTargetState();
            composerStartRestartGroup.startReplaceGroup(519559029);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(519559029, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1360)");
            }
            long jM1397containerColorXeAY9LY = listItemColors.m1397containerColorXeAY9LY(interactiveListColorState.getEnabled(), interactiveListColorState.getSelected(), interactiveListColorState.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            ColorSpace colorSpaceM3000getColorSpaceimpl = Color.m3000getColorSpaceimpl(jM1397containerColorXeAY9LY);
            boolean zChanged = composerStartRestartGroup.changed(colorSpaceM3000getColorSpaceimpl);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue6 == companion2.getEmpty()) {
                objRememberedValue6 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(colorSpaceM3000getColorSpaceimpl);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            TwoWayConverter twoWayConverter = (TwoWayConverter) objRememberedValue6;
            if (transitionUpdateTransition.isSeeking()) {
                objM = ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup, 1666827533, transitionUpdateTransition);
            } else {
                composerStartRestartGroup.startReplaceGroup(1666573488);
                boolean zChanged2 = composerStartRestartGroup.changed(transitionUpdateTransition);
                objM = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objM == companion2.getEmpty()) {
                    companion = Snapshot.Companion;
                    currentThreadSnapshot = companion.getCurrentThreadSnapshot();
                    readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                    snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
                    try {
                        Object currentState = transitionUpdateTransition.getCurrentState();
                        companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                        composerStartRestartGroup.updateRememberedValue(currentState);
                        objM = currentState;
                    } finally {
                    }
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            InteractiveListColorState interactiveListColorState2 = (InteractiveListColorState) objM;
            composerStartRestartGroup.startReplaceGroup(519559029);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(519559029, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1360)");
            }
            long jM1397containerColorXeAY9LY2 = listItemColors.m1397containerColorXeAY9LY(interactiveListColorState2.getEnabled(), interactiveListColorState2.getSelected(), interactiveListColorState2.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl = Color.m2994boximpl(jM1397containerColorXeAY9LY2);
            boolean zChanged3 = composerStartRestartGroup.changed(transitionUpdateTransition);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue7 == companion2.getEmpty()) {
                ListItemKt$InteractiveListItem$$inlined$animateColor$1 listItemKt$InteractiveListItem$$inlined$animateColor$1 = new ListItemKt$InteractiveListItem$$inlined$animateColor$1(0);
                listItemKt$InteractiveListItem$$inlined$animateColor$1.$this_animateValue = transitionUpdateTransition;
                VarHandle.storeStoreFence();
                objRememberedValue7 = SnapshotStateKt.derivedStateOf(listItemKt$InteractiveListItem$$inlined$animateColor$1);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            InteractiveListColorState interactiveListColorState3 = (InteractiveListColorState) ((State) objRememberedValue7).getValue();
            composerStartRestartGroup.startReplaceGroup(519559029);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(519559029, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1360)");
            }
            long jM1397containerColorXeAY9LY3 = listItemColors.m1397containerColorXeAY9LY(interactiveListColorState3.getEnabled(), interactiveListColorState3.getSelected(), interactiveListColorState3.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl2 = Color.m2994boximpl(jM1397containerColorXeAY9LY3);
            boolean zChanged4 = composerStartRestartGroup.changed(transitionUpdateTransition);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue8 == companion2.getEmpty()) {
                ListItemKt$InteractiveListItem$$inlined$animateColor$1 listItemKt$InteractiveListItem$$inlined$animateColor$12 = new ListItemKt$InteractiveListItem$$inlined$animateColor$1(4);
                listItemKt$InteractiveListItem$$inlined$animateColor$12.$this_animateValue = transitionUpdateTransition;
                VarHandle.storeStoreFence();
                objRememberedValue8 = SnapshotStateKt.derivedStateOf(listItemKt$InteractiveListItem$$inlined$animateColor$12);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.startReplaceGroup(1215615335);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1215615335, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1359)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCreateTransitionAnimation = TransitionKt.createTransitionAnimation(transitionUpdateTransition, colorM2994boximpl, colorM2994boximpl2, finiteAnimationSpecValue, twoWayConverter, "ColorAnimation", composerStartRestartGroup, 0);
            InteractiveListColorState interactiveListColorState4 = (InteractiveListColorState) transitionUpdateTransition.getTargetState();
            composerStartRestartGroup.startReplaceGroup(-154619267);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-154619267, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1368)");
            }
            long jM1398contentColorXeAY9LY = listItemColors.m1398contentColorXeAY9LY(interactiveListColorState4.getEnabled(), interactiveListColorState4.getSelected(), interactiveListColorState4.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            ColorSpace colorSpaceM3000getColorSpaceimpl2 = Color.m3000getColorSpaceimpl(jM1398contentColorXeAY9LY);
            boolean zChanged5 = composerStartRestartGroup.changed(colorSpaceM3000getColorSpaceimpl2);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue9 == companion2.getEmpty()) {
                objRememberedValue9 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(colorSpaceM3000getColorSpaceimpl2);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            TwoWayConverter twoWayConverter2 = (TwoWayConverter) objRememberedValue9;
            if (transitionUpdateTransition.isSeeking()) {
                objM2 = ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup, 1666827533, transitionUpdateTransition);
            } else {
                composerStartRestartGroup.startReplaceGroup(1666573488);
                boolean zChanged6 = composerStartRestartGroup.changed(transitionUpdateTransition);
                objM2 = composerStartRestartGroup.rememberedValue();
                if (zChanged6 || objM2 == companion2.getEmpty()) {
                    companion = Snapshot.Companion;
                    currentThreadSnapshot = companion.getCurrentThreadSnapshot();
                    readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                    snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
                    try {
                        Object currentState2 = transitionUpdateTransition.getCurrentState();
                        companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                        composerStartRestartGroup.updateRememberedValue(currentState2);
                        objM2 = currentState2;
                    } finally {
                    }
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            InteractiveListColorState interactiveListColorState5 = (InteractiveListColorState) objM2;
            composerStartRestartGroup.startReplaceGroup(-154619267);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-154619267, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1368)");
            }
            long jM1398contentColorXeAY9LY2 = listItemColors.m1398contentColorXeAY9LY(interactiveListColorState5.getEnabled(), interactiveListColorState5.getSelected(), interactiveListColorState5.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl3 = Color.m2994boximpl(jM1398contentColorXeAY9LY2);
            boolean zChanged7 = composerStartRestartGroup.changed(transitionUpdateTransition);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChanged7 || objRememberedValue10 == companion2.getEmpty()) {
                ListItemKt$InteractiveListItem$$inlined$animateColor$1 listItemKt$InteractiveListItem$$inlined$animateColor$13 = new ListItemKt$InteractiveListItem$$inlined$animateColor$1(5);
                listItemKt$InteractiveListItem$$inlined$animateColor$13.$this_animateValue = transitionUpdateTransition;
                VarHandle.storeStoreFence();
                objRememberedValue10 = SnapshotStateKt.derivedStateOf(listItemKt$InteractiveListItem$$inlined$animateColor$13);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            InteractiveListColorState interactiveListColorState6 = (InteractiveListColorState) ((State) objRememberedValue10).getValue();
            composerStartRestartGroup.startReplaceGroup(-154619267);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-154619267, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1368)");
            }
            long jM1398contentColorXeAY9LY3 = listItemColors.m1398contentColorXeAY9LY(interactiveListColorState6.getEnabled(), interactiveListColorState6.getSelected(), interactiveListColorState6.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl4 = Color.m2994boximpl(jM1398contentColorXeAY9LY3);
            boolean zChanged8 = composerStartRestartGroup.changed(transitionUpdateTransition);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChanged8 || objRememberedValue11 == companion2.getEmpty()) {
                ListItemKt$InteractiveListItem$$inlined$animateColor$1 listItemKt$InteractiveListItem$$inlined$animateColor$14 = new ListItemKt$InteractiveListItem$$inlined$animateColor$1(6);
                listItemKt$InteractiveListItem$$inlined$animateColor$14.$this_animateValue = transitionUpdateTransition;
                VarHandle.storeStoreFence();
                objRememberedValue11 = SnapshotStateKt.derivedStateOf(listItemKt$InteractiveListItem$$inlined$animateColor$14);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            composerStartRestartGroup.startReplaceGroup(1119846639);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1119846639, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1367)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCreateTransitionAnimation2 = TransitionKt.createTransitionAnimation(transitionUpdateTransition, colorM2994boximpl3, colorM2994boximpl4, finiteAnimationSpecValue, twoWayConverter2, "ColorAnimation", composerStartRestartGroup, 0);
            InteractiveListColorState interactiveListColorState7 = (InteractiveListColorState) transitionUpdateTransition.getTargetState();
            composerStartRestartGroup.startReplaceGroup(-836285680);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-836285680, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1376)");
            }
            long jM1433leadingContentColorXeAY9LY = listItemColors.m1433leadingContentColorXeAY9LY(interactiveListColorState7.getEnabled(), interactiveListColorState7.getSelected(), interactiveListColorState7.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            ColorSpace colorSpaceM3000getColorSpaceimpl3 = Color.m3000getColorSpaceimpl(jM1433leadingContentColorXeAY9LY);
            boolean zChanged9 = composerStartRestartGroup.changed(colorSpaceM3000getColorSpaceimpl3);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (zChanged9 || objRememberedValue12 == companion2.getEmpty()) {
                objRememberedValue12 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(colorSpaceM3000getColorSpaceimpl3);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            TwoWayConverter twoWayConverter3 = (TwoWayConverter) objRememberedValue12;
            if (transitionUpdateTransition.isSeeking()) {
                state = stateCreateTransitionAnimation2;
                objM3 = ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup, 1666827533, transitionUpdateTransition);
            } else {
                composerStartRestartGroup.startReplaceGroup(1666573488);
                boolean zChanged10 = composerStartRestartGroup.changed(transitionUpdateTransition);
                objM3 = composerStartRestartGroup.rememberedValue();
                if (zChanged10 || objM3 == companion2.getEmpty()) {
                    companion = Snapshot.Companion;
                    currentThreadSnapshot = companion.getCurrentThreadSnapshot();
                    readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                    snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
                    state = stateCreateTransitionAnimation2;
                    try {
                        Object currentState3 = transitionUpdateTransition.getCurrentState();
                        companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                        composerStartRestartGroup.updateRememberedValue(currentState3);
                        objM3 = currentState3;
                    } finally {
                    }
                } else {
                    state = stateCreateTransitionAnimation2;
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            InteractiveListColorState interactiveListColorState8 = (InteractiveListColorState) objM3;
            composerStartRestartGroup.startReplaceGroup(-836285680);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-836285680, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1376)");
            }
            long jM1433leadingContentColorXeAY9LY2 = listItemColors.m1433leadingContentColorXeAY9LY(interactiveListColorState8.getEnabled(), interactiveListColorState8.getSelected(), interactiveListColorState8.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl5 = Color.m2994boximpl(jM1433leadingContentColorXeAY9LY2);
            boolean zChanged11 = composerStartRestartGroup.changed(transitionUpdateTransition);
            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (zChanged11 || objRememberedValue13 == companion2.getEmpty()) {
                ListItemKt$InteractiveListItem$$inlined$animateColor$1 listItemKt$InteractiveListItem$$inlined$animateColor$15 = new ListItemKt$InteractiveListItem$$inlined$animateColor$1(7);
                listItemKt$InteractiveListItem$$inlined$animateColor$15.$this_animateValue = transitionUpdateTransition;
                VarHandle.storeStoreFence();
                objRememberedValue13 = SnapshotStateKt.derivedStateOf(listItemKt$InteractiveListItem$$inlined$animateColor$15);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            }
            InteractiveListColorState interactiveListColorState9 = (InteractiveListColorState) ((State) objRememberedValue13).getValue();
            composerStartRestartGroup.startReplaceGroup(-836285680);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-836285680, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1376)");
            }
            long jM1433leadingContentColorXeAY9LY3 = listItemColors.m1433leadingContentColorXeAY9LY(interactiveListColorState9.getEnabled(), interactiveListColorState9.getSelected(), interactiveListColorState9.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl6 = Color.m2994boximpl(jM1433leadingContentColorXeAY9LY3);
            boolean zChanged12 = composerStartRestartGroup.changed(transitionUpdateTransition);
            Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (zChanged12 || objRememberedValue14 == companion2.getEmpty()) {
                ListItemKt$InteractiveListItem$$inlined$animateColor$1 listItemKt$InteractiveListItem$$inlined$animateColor$16 = new ListItemKt$InteractiveListItem$$inlined$animateColor$1(8);
                listItemKt$InteractiveListItem$$inlined$animateColor$16.$this_animateValue = transitionUpdateTransition;
                VarHandle.storeStoreFence();
                objRememberedValue14 = SnapshotStateKt.derivedStateOf(listItemKt$InteractiveListItem$$inlined$animateColor$16);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            composerStartRestartGroup.startReplaceGroup(438180226);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(438180226, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1375)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCreateTransitionAnimation3 = TransitionKt.createTransitionAnimation(transitionUpdateTransition, colorM2994boximpl5, colorM2994boximpl6, finiteAnimationSpecValue, twoWayConverter3, "ColorAnimation", composerStartRestartGroup, 0);
            InteractiveListColorState interactiveListColorState10 = (InteractiveListColorState) transitionUpdateTransition.getTargetState();
            composerStartRestartGroup.startReplaceGroup(-1629003078);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1629003078, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1384)");
            }
            long jM1436trailingContentColorXeAY9LY = listItemColors.m1436trailingContentColorXeAY9LY(interactiveListColorState10.getEnabled(), interactiveListColorState10.getSelected(), interactiveListColorState10.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            ColorSpace colorSpaceM3000getColorSpaceimpl4 = Color.m3000getColorSpaceimpl(jM1436trailingContentColorXeAY9LY);
            boolean zChanged13 = composerStartRestartGroup.changed(colorSpaceM3000getColorSpaceimpl4);
            Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
            if (zChanged13 || objRememberedValue15 == companion2.getEmpty()) {
                objRememberedValue15 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(colorSpaceM3000getColorSpaceimpl4);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
            }
            TwoWayConverter twoWayConverter4 = (TwoWayConverter) objRememberedValue15;
            if (transitionUpdateTransition.isSeeking()) {
                state2 = stateCreateTransitionAnimation3;
                objM4 = ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup, 1666827533, transitionUpdateTransition);
            } else {
                composerStartRestartGroup.startReplaceGroup(1666573488);
                boolean zChanged14 = composerStartRestartGroup.changed(transitionUpdateTransition);
                objM4 = composerStartRestartGroup.rememberedValue();
                if (zChanged14 || objM4 == companion2.getEmpty()) {
                    companion = Snapshot.Companion;
                    currentThreadSnapshot = companion.getCurrentThreadSnapshot();
                    readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                    snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
                    state2 = stateCreateTransitionAnimation3;
                    try {
                        Object currentState4 = transitionUpdateTransition.getCurrentState();
                        companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                        composerStartRestartGroup.updateRememberedValue(currentState4);
                        objM4 = currentState4;
                    } finally {
                    }
                } else {
                    state2 = stateCreateTransitionAnimation3;
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            InteractiveListColorState interactiveListColorState11 = (InteractiveListColorState) objM4;
            composerStartRestartGroup.startReplaceGroup(-1629003078);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1629003078, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1384)");
            }
            long jM1436trailingContentColorXeAY9LY2 = listItemColors.m1436trailingContentColorXeAY9LY(interactiveListColorState11.getEnabled(), interactiveListColorState11.getSelected(), interactiveListColorState11.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl7 = Color.m2994boximpl(jM1436trailingContentColorXeAY9LY2);
            boolean zChanged15 = composerStartRestartGroup.changed(transitionUpdateTransition);
            Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
            if (zChanged15 || objRememberedValue16 == companion2.getEmpty()) {
                ListItemKt$InteractiveListItem$$inlined$animateColor$1 listItemKt$InteractiveListItem$$inlined$animateColor$17 = new ListItemKt$InteractiveListItem$$inlined$animateColor$1(9);
                listItemKt$InteractiveListItem$$inlined$animateColor$17.$this_animateValue = transitionUpdateTransition;
                VarHandle.storeStoreFence();
                objRememberedValue16 = SnapshotStateKt.derivedStateOf(listItemKt$InteractiveListItem$$inlined$animateColor$17);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
            }
            InteractiveListColorState interactiveListColorState12 = (InteractiveListColorState) ((State) objRememberedValue16).getValue();
            composerStartRestartGroup.startReplaceGroup(-1629003078);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1629003078, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1384)");
            }
            long jM1436trailingContentColorXeAY9LY3 = listItemColors.m1436trailingContentColorXeAY9LY(interactiveListColorState12.getEnabled(), interactiveListColorState12.getSelected(), interactiveListColorState12.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl8 = Color.m2994boximpl(jM1436trailingContentColorXeAY9LY3);
            boolean zChanged16 = composerStartRestartGroup.changed(transitionUpdateTransition);
            Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (zChanged16 || objRememberedValue17 == companion2.getEmpty()) {
                ListItemKt$InteractiveListItem$$inlined$animateColor$1 listItemKt$InteractiveListItem$$inlined$animateColor$18 = new ListItemKt$InteractiveListItem$$inlined$animateColor$1(10);
                listItemKt$InteractiveListItem$$inlined$animateColor$18.$this_animateValue = transitionUpdateTransition;
                VarHandle.storeStoreFence();
                objRememberedValue17 = SnapshotStateKt.derivedStateOf(listItemKt$InteractiveListItem$$inlined$animateColor$18);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
            }
            composerStartRestartGroup.startReplaceGroup(-775265656);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-775265656, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1383)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCreateTransitionAnimation4 = TransitionKt.createTransitionAnimation(transitionUpdateTransition, colorM2994boximpl7, colorM2994boximpl8, finiteAnimationSpecValue, twoWayConverter4, "ColorAnimation", composerStartRestartGroup, 0);
            InteractiveListColorState interactiveListColorState13 = (InteractiveListColorState) transitionUpdateTransition.getTargetState();
            composerStartRestartGroup.startReplaceGroup(984715150);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(984715150, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1392)");
            }
            long jM1434overlineContentColorXeAY9LY = listItemColors.m1434overlineContentColorXeAY9LY(interactiveListColorState13.getEnabled(), interactiveListColorState13.getSelected(), interactiveListColorState13.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            ColorSpace colorSpaceM3000getColorSpaceimpl5 = Color.m3000getColorSpaceimpl(jM1434overlineContentColorXeAY9LY);
            boolean zChanged17 = composerStartRestartGroup.changed(colorSpaceM3000getColorSpaceimpl5);
            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (zChanged17 || objRememberedValue18 == companion2.getEmpty()) {
                objRememberedValue18 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(colorSpaceM3000getColorSpaceimpl5);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            }
            TwoWayConverter twoWayConverter5 = (TwoWayConverter) objRememberedValue18;
            if (transitionUpdateTransition.isSeeking()) {
                state3 = stateCreateTransitionAnimation4;
                objM5 = ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup, 1666827533, transitionUpdateTransition);
            } else {
                composerStartRestartGroup.startReplaceGroup(1666573488);
                boolean zChanged18 = composerStartRestartGroup.changed(transitionUpdateTransition);
                objM5 = composerStartRestartGroup.rememberedValue();
                if (zChanged18 || objM5 == companion2.getEmpty()) {
                    companion = Snapshot.Companion;
                    currentThreadSnapshot = companion.getCurrentThreadSnapshot();
                    readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                    snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
                    state3 = stateCreateTransitionAnimation4;
                    try {
                        Object currentState5 = transitionUpdateTransition.getCurrentState();
                        companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                        composerStartRestartGroup.updateRememberedValue(currentState5);
                        objM5 = currentState5;
                    } finally {
                    }
                } else {
                    state3 = stateCreateTransitionAnimation4;
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            InteractiveListColorState interactiveListColorState14 = (InteractiveListColorState) objM5;
            composerStartRestartGroup.startReplaceGroup(984715150);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(984715150, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1392)");
            }
            long jM1434overlineContentColorXeAY9LY2 = listItemColors.m1434overlineContentColorXeAY9LY(interactiveListColorState14.getEnabled(), interactiveListColorState14.getSelected(), interactiveListColorState14.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl9 = Color.m2994boximpl(jM1434overlineContentColorXeAY9LY2);
            boolean zChanged19 = composerStartRestartGroup.changed(transitionUpdateTransition);
            Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
            if (zChanged19 || objRememberedValue19 == companion2.getEmpty()) {
                ListItemKt$InteractiveListItem$$inlined$animateColor$1 listItemKt$InteractiveListItem$$inlined$animateColor$19 = new ListItemKt$InteractiveListItem$$inlined$animateColor$1(11);
                listItemKt$InteractiveListItem$$inlined$animateColor$19.$this_animateValue = transitionUpdateTransition;
                VarHandle.storeStoreFence();
                objRememberedValue19 = SnapshotStateKt.derivedStateOf(listItemKt$InteractiveListItem$$inlined$animateColor$19);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
            }
            InteractiveListColorState interactiveListColorState15 = (InteractiveListColorState) ((State) objRememberedValue19).getValue();
            composerStartRestartGroup.startReplaceGroup(984715150);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(984715150, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1392)");
            }
            long jM1434overlineContentColorXeAY9LY3 = listItemColors.m1434overlineContentColorXeAY9LY(interactiveListColorState15.getEnabled(), interactiveListColorState15.getSelected(), interactiveListColorState15.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl10 = Color.m2994boximpl(jM1434overlineContentColorXeAY9LY3);
            boolean zChanged20 = composerStartRestartGroup.changed(transitionUpdateTransition);
            Object objRememberedValue20 = composerStartRestartGroup.rememberedValue();
            if (zChanged20 || objRememberedValue20 == companion2.getEmpty()) {
                ListItemKt$InteractiveListItem$$inlined$animateColor$1 listItemKt$InteractiveListItem$$inlined$animateColor$110 = new ListItemKt$InteractiveListItem$$inlined$animateColor$1(1);
                listItemKt$InteractiveListItem$$inlined$animateColor$110.$this_animateValue = transitionUpdateTransition;
                VarHandle.storeStoreFence();
                objRememberedValue20 = SnapshotStateKt.derivedStateOf(listItemKt$InteractiveListItem$$inlined$animateColor$110);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
            }
            composerStartRestartGroup.startReplaceGroup(1838452572);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1838452572, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1391)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCreateTransitionAnimation5 = TransitionKt.createTransitionAnimation(transitionUpdateTransition, colorM2994boximpl9, colorM2994boximpl10, finiteAnimationSpecValue, twoWayConverter5, "ColorAnimation", composerStartRestartGroup, 0);
            InteractiveListColorState interactiveListColorState16 = (InteractiveListColorState) transitionUpdateTransition.getTargetState();
            composerStartRestartGroup.startReplaceGroup(-1535703933);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1535703933, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1400)");
            }
            long jM1435supportingContentColorXeAY9LY = listItemColors.m1435supportingContentColorXeAY9LY(interactiveListColorState16.getEnabled(), interactiveListColorState16.getSelected(), interactiveListColorState16.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            ColorSpace colorSpaceM3000getColorSpaceimpl6 = Color.m3000getColorSpaceimpl(jM1435supportingContentColorXeAY9LY);
            boolean zChanged21 = composerStartRestartGroup.changed(colorSpaceM3000getColorSpaceimpl6);
            Object objRememberedValue21 = composerStartRestartGroup.rememberedValue();
            if (zChanged21 || objRememberedValue21 == companion2.getEmpty()) {
                objRememberedValue21 = (TwoWayConverter) ColorVectorConverterKt.getVectorConverter(Color.Companion).invoke(colorSpaceM3000getColorSpaceimpl6);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue21);
            }
            TwoWayConverter twoWayConverter6 = (TwoWayConverter) objRememberedValue21;
            if (transitionUpdateTransition.isSeeking()) {
                state4 = stateCreateTransitionAnimation5;
                objM6 = ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup, 1666827533, transitionUpdateTransition);
            } else {
                composerStartRestartGroup.startReplaceGroup(1666573488);
                boolean zChanged22 = composerStartRestartGroup.changed(transitionUpdateTransition);
                objM6 = composerStartRestartGroup.rememberedValue();
                if (zChanged22 || objM6 == companion2.getEmpty()) {
                    Snapshot.Companion companion3 = Snapshot.Companion;
                    Snapshot currentThreadSnapshot2 = companion3.getCurrentThreadSnapshot();
                    Function1 readObserver2 = currentThreadSnapshot2 != null ? currentThreadSnapshot2.getReadObserver() : null;
                    Snapshot snapshotMakeCurrentNonObservable2 = companion3.makeCurrentNonObservable(currentThreadSnapshot2);
                    state4 = stateCreateTransitionAnimation5;
                    try {
                        Object currentState6 = transitionUpdateTransition.getCurrentState();
                        companion3.restoreNonObservable(currentThreadSnapshot2, snapshotMakeCurrentNonObservable2, readObserver2);
                        composerStartRestartGroup.updateRememberedValue(currentState6);
                        objM6 = currentState6;
                    } catch (Throwable th) {
                        companion3.restoreNonObservable(currentThreadSnapshot2, snapshotMakeCurrentNonObservable2, readObserver2);
                        throw th;
                    }
                } else {
                    state4 = stateCreateTransitionAnimation5;
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            InteractiveListColorState interactiveListColorState17 = (InteractiveListColorState) objM6;
            composerStartRestartGroup.startReplaceGroup(-1535703933);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1535703933, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1400)");
            }
            long jM1435supportingContentColorXeAY9LY2 = listItemColors.m1435supportingContentColorXeAY9LY(interactiveListColorState17.getEnabled(), interactiveListColorState17.getSelected(), interactiveListColorState17.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl11 = Color.m2994boximpl(jM1435supportingContentColorXeAY9LY2);
            boolean zChanged23 = composerStartRestartGroup.changed(transitionUpdateTransition);
            Object objRememberedValue22 = composerStartRestartGroup.rememberedValue();
            if (zChanged23 || objRememberedValue22 == companion2.getEmpty()) {
                ListItemKt$InteractiveListItem$$inlined$animateColor$1 listItemKt$InteractiveListItem$$inlined$animateColor$111 = new ListItemKt$InteractiveListItem$$inlined$animateColor$1(2);
                listItemKt$InteractiveListItem$$inlined$animateColor$111.$this_animateValue = transitionUpdateTransition;
                VarHandle.storeStoreFence();
                objRememberedValue22 = SnapshotStateKt.derivedStateOf(listItemKt$InteractiveListItem$$inlined$animateColor$111);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue22);
            }
            InteractiveListColorState interactiveListColorState18 = (InteractiveListColorState) ((State) objRememberedValue22).getValue();
            composerStartRestartGroup.startReplaceGroup(-1535703933);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1535703933, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1400)");
            }
            long jM1435supportingContentColorXeAY9LY3 = listItemColors.m1435supportingContentColorXeAY9LY(interactiveListColorState18.getEnabled(), interactiveListColorState18.getSelected(), interactiveListColorState18.getDragged());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            Color colorM2994boximpl12 = Color.m2994boximpl(jM1435supportingContentColorXeAY9LY3);
            boolean zChanged24 = composerStartRestartGroup.changed(transitionUpdateTransition);
            Object objRememberedValue23 = composerStartRestartGroup.rememberedValue();
            if (zChanged24 || objRememberedValue23 == companion2.getEmpty()) {
                ListItemKt$InteractiveListItem$$inlined$animateColor$1 listItemKt$InteractiveListItem$$inlined$animateColor$112 = new ListItemKt$InteractiveListItem$$inlined$animateColor$1(3);
                listItemKt$InteractiveListItem$$inlined$animateColor$112.$this_animateValue = transitionUpdateTransition;
                VarHandle.storeStoreFence();
                objRememberedValue23 = SnapshotStateKt.derivedStateOf(listItemKt$InteractiveListItem$$inlined$animateColor$112);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
            }
            composerStartRestartGroup.startReplaceGroup(-1432794927);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1432794927, 0, -1, "androidx.compose.material3.InteractiveListItem.<anonymous> (ListItem.kt:1399)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCreateTransitionAnimation6 = TransitionKt.createTransitionAnimation(transitionUpdateTransition, colorM2994boximpl11, colorM2994boximpl12, finiteAnimationSpecValue, twoWayConverter6, "ColorAnimation", composerStartRestartGroup, 0);
            ListTokens listTokens = ListTokens.INSTANCE;
            TypographyKeyTokens itemLeadingAvatarLabelFont = listTokens.getItemLeadingAvatarLabelFont();
            TypographyKeyTokens itemTrailingSupportingTextFont = listTokens.getItemTrailingSupportingTextFont();
            TypographyKeyTokens itemOverlineFont = listTokens.getItemOverlineFont();
            TypographyKeyTokens itemSupportingTextFont = listTokens.getItemSupportingTextFont();
            TypographyKeyTokens itemLabelTextFont = listTokens.getItemLabelTextFont();
            State stateM91animateDpAsStateAjpBEmI = AnimateAsStateKt.m91animateDpAsStateAjpBEmI(((Boolean) mutableState4.getValue()).booleanValue() ? listItemElevation.m1445getDraggedElevationD9Ej5fM() : listItemElevation.m1446getElevationD9Ej5fM(), finiteAnimationSpecValue3, null, null, composerStartRestartGroup, 0, 12);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            ProvidedValue providedValueProvides = ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(((Color) state.getValue()).value));
            ListItemKt$$ExternalSyntheticLambda23 listItemKt$$ExternalSyntheticLambda23 = new ListItemKt$$ExternalSyntheticLambda23();
            listItemKt$$ExternalSyntheticLambda23.f$0 = modifier;
            function12 = function1;
            listItemKt$$ExternalSyntheticLambda23.f$1 = function12;
            listItemKt$$ExternalSyntheticLambda23.f$2 = stateM91animateDpAsStateAjpBEmI;
            listItemKt$$ExternalSyntheticLambda23.f$3 = density;
            listItemKt$$ExternalSyntheticLambda23.f$4 = shapeShapeForInteraction;
            listItemKt$$ExternalSyntheticLambda23.f$5 = mutableInteractionSource3;
            listItemKt$$ExternalSyntheticLambda23.f$6 = z;
            listItemKt$$ExternalSyntheticLambda23.f$7 = str;
            listItemKt$$ExternalSyntheticLambda23.f$8 = function02;
            function03 = function0;
            listItemKt$$ExternalSyntheticLambda23.f$9 = function03;
            listItemKt$$ExternalSyntheticLambda23.f$10 = paddingValues;
            listItemKt$$ExternalSyntheticLambda23.f$11 = vertical;
            listItemKt$$ExternalSyntheticLambda23.f$12 = stateCreateTransitionAnimation;
            listItemKt$$ExternalSyntheticLambda23.f$13 = layoutDirection;
            listItemKt$$ExternalSyntheticLambda23.f$14 = itemLeadingAvatarLabelFont;
            listItemKt$$ExternalSyntheticLambda23.f$15 = function22;
            listItemKt$$ExternalSyntheticLambda23.f$16 = state2;
            listItemKt$$ExternalSyntheticLambda23.f$17 = itemTrailingSupportingTextFont;
            function29 = function23;
            listItemKt$$ExternalSyntheticLambda23.f$18 = function29;
            listItemKt$$ExternalSyntheticLambda23.f$19 = state3;
            listItemKt$$ExternalSyntheticLambda23.f$20 = itemOverlineFont;
            function28 = function24;
            listItemKt$$ExternalSyntheticLambda23.f$21 = function28;
            listItemKt$$ExternalSyntheticLambda23.f$22 = state4;
            listItemKt$$ExternalSyntheticLambda23.f$23 = itemSupportingTextFont;
            function27 = function25;
            listItemKt$$ExternalSyntheticLambda23.f$24 = function27;
            listItemKt$$ExternalSyntheticLambda23.f$25 = stateCreateTransitionAnimation6;
            listItemKt$$ExternalSyntheticLambda23.f$26 = itemLabelTextFont;
            function26 = function2;
            listItemKt$$ExternalSyntheticLambda23.f$27 = function26;
            listItemKt$$ExternalSyntheticLambda23.f$28 = state;
            VarHandle.storeStoreFence();
            composer2 = composerStartRestartGroup;
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1377981779, true, listItemKt$$ExternalSyntheticLambda23, composer2, 54), composer2, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function26 = function2;
            function27 = function25;
            function12 = function1;
            function03 = function0;
            function28 = function24;
            composer2 = composerStartRestartGroup;
            function29 = function23;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ListItemKt$$ExternalSyntheticLambda24 listItemKt$$ExternalSyntheticLambda24 = new ListItemKt$$ExternalSyntheticLambda24();
            listItemKt$$ExternalSyntheticLambda24.f$0 = modifier;
            listItemKt$$ExternalSyntheticLambda24.f$1 = function26;
            listItemKt$$ExternalSyntheticLambda24.f$2 = function22;
            listItemKt$$ExternalSyntheticLambda24.f$3 = function29;
            listItemKt$$ExternalSyntheticLambda24.f$4 = function28;
            listItemKt$$ExternalSyntheticLambda24.f$5 = function27;
            listItemKt$$ExternalSyntheticLambda24.f$6 = vertical;
            listItemKt$$ExternalSyntheticLambda24.f$7 = z;
            listItemKt$$ExternalSyntheticLambda24.f$8 = z2;
            listItemKt$$ExternalSyntheticLambda24.f$9 = function12;
            listItemKt$$ExternalSyntheticLambda24.f$10 = function03;
            listItemKt$$ExternalSyntheticLambda24.f$11 = function02;
            listItemKt$$ExternalSyntheticLambda24.f$12 = str;
            listItemKt$$ExternalSyntheticLambda24.f$13 = mutableInteractionSource;
            listItemKt$$ExternalSyntheticLambda24.f$14 = listItemColors;
            listItemKt$$ExternalSyntheticLambda24.f$15 = listItemShapes;
            listItemKt$$ExternalSyntheticLambda24.f$16 = listItemElevation;
            listItemKt$$ExternalSyntheticLambda24.f$17 = paddingValues;
            listItemKt$$ExternalSyntheticLambda24.f$18 = i;
            listItemKt$$ExternalSyntheticLambda24.f$19 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(listItemKt$$ExternalSyntheticLambda24);
        }
    }

    public static final void InteractiveListItemLayout(Modifier modifier, Alignment.Vertical vertical, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1118275927);
        int i2 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2) | (composerStartRestartGroup.changed(vertical) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1118275927, i2, -1, "androidx.compose.material3.InteractiveListItemLayout (ListItem.kt:1493)");
            }
            boolean z = (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new InteractiveListItemMeasurePolicy(vertical);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            InteractiveListItemMeasurePolicy interactiveListItemMeasurePolicy = (InteractiveListItemMeasurePolicy) objRememberedValue;
            Function2 function2CombineAsVirtualLayouts = LayoutKt.combineAsVirtualLayouts(CollectionsKt__CollectionsKt.listOf((Object[]) new Function2[]{function2, function22, function23, function24, function25}));
            boolean zChanged = composerStartRestartGroup.changed(interactiveListItemMeasurePolicy);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = MultiContentMeasurePolicyKt.createMeasurePolicy(interactiveListItemMeasurePolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue2;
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function2CombineAsVirtualLayouts, composerStartRestartGroup, 0)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ListItemKt$$ExternalSyntheticLambda41 listItemKt$$ExternalSyntheticLambda41 = new ListItemKt$$ExternalSyntheticLambda41();
            listItemKt$$ExternalSyntheticLambda41.f$0 = modifier;
            listItemKt$$ExternalSyntheticLambda41.f$1 = vertical;
            listItemKt$$ExternalSyntheticLambda41.f$2 = function2;
            listItemKt$$ExternalSyntheticLambda41.f$3 = function22;
            listItemKt$$ExternalSyntheticLambda41.f$4 = function23;
            listItemKt$$ExternalSyntheticLambda41.f$5 = function24;
            listItemKt$$ExternalSyntheticLambda41.f$6 = function25;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(listItemKt$$ExternalSyntheticLambda41);
        }
    }

    /* renamed from: LeadingDecorator-8s8adOk, reason: not valid java name */
    public static final void m1448LeadingDecorator8s8adOk(float f, long j, TypographyKeyTokens typographyKeyTokens, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(748132977);
        int i2 = i | (composerStartRestartGroup.changed(f) ? 4 : 2) | (composerStartRestartGroup.changed(j) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024);
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(748132977, i2, -1, "androidx.compose.material3.LeadingDecorator (ListItem.kt:1151)");
            }
            if (function2 != null) {
                composerStartRestartGroup.startReplaceGroup(1044406198);
                Modifier.Companion companion = Modifier.Companion;
                float f2 = InteractiveListInternalSpacing;
                Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, 0.0f, f2, 0.0f, 11, null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                float fM4514constructorimpl = Dp.m4514constructorimpl(f + f2);
                float fM4514constructorimpl2 = ((Dp) composerStartRestartGroup.consume(InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentSize())).value;
                if (Float.isNaN(fM4514constructorimpl2)) {
                    fM4514constructorimpl2 = Dp.m4514constructorimpl(0.0f);
                }
                ProvideContentColorTextStyleKt.m1935ProvideContentColorTextStyleKTwxG1Y(j, TypographyKt.getValue(typographyKeyTokens, composerStartRestartGroup, 6), new ProvidedValue[]{InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentSize().provides(Dp.m4512boximpl(((Dp) RangesKt___RangesKt.coerceAtLeast(Dp.m4512boximpl(Dp.m4514constructorimpl(fM4514constructorimpl2 - fM4514constructorimpl)), Dp.m4512boximpl(Dp.m4514constructorimpl(0.0f)))).value))}, function2, composerStartRestartGroup, (i2 & 7168) | ((i2 >> 3) & 14) | 512);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1045077937);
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
            ListItemKt$$ExternalSyntheticLambda35 listItemKt$$ExternalSyntheticLambda35 = new ListItemKt$$ExternalSyntheticLambda35(0);
            listItemKt$$ExternalSyntheticLambda35.f$0 = f;
            listItemKt$$ExternalSyntheticLambda35.f$1 = j;
            listItemKt$$ExternalSyntheticLambda35.f$2 = typographyKeyTokens;
            listItemKt$$ExternalSyntheticLambda35.f$3 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(listItemKt$$ExternalSyntheticLambda35);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ListItem(boolean r39, kotlin.jvm.functions.Function1 r40, androidx.compose.ui.Modifier r41, boolean r42, kotlin.jvm.functions.Function2 r43, kotlin.jvm.functions.Function2 r44, kotlin.jvm.functions.Function2 r45, kotlin.jvm.functions.Function2 r46, androidx.compose.ui.Alignment.Vertical r47, kotlin.jvm.functions.Function0 r48, java.lang.String r49, androidx.compose.material3.ListItemShapes r50, androidx.compose.material3.ListItemColors r51, androidx.compose.material3.ListItemElevation r52, androidx.compose.foundation.layout.PaddingValues r53, androidx.compose.foundation.interaction.MutableInteractionSource r54, kotlin.jvm.functions.Function2 r55, androidx.compose.runtime.Composer r56, int r57, int r58, int r59) {
        /*
            Method dump skipped, instructions count: 1113
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ListItemKt.ListItem(boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.Alignment$Vertical, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.material3.ListItemShapes, androidx.compose.material3.ListItemColors, androidx.compose.material3.ListItemElevation, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0118  */
    /* renamed from: ListItem-HXNGIdc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1449ListItemHXNGIdc(kotlin.jvm.functions.Function2 r25, androidx.compose.ui.Modifier r26, kotlin.jvm.functions.Function2 r27, kotlin.jvm.functions.Function2 r28, kotlin.jvm.functions.Function2 r29, kotlin.jvm.functions.Function2 r30, androidx.compose.material3.ListItemColors r31, float r32, float r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ListItemKt.m1449ListItemHXNGIdc(kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.material3.ListItemColors, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void ListItemLayout(Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-61277522);
        int i2 = i | (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function22) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function24) ? 2048 : 1024) | (composerStartRestartGroup.changedInstance(function25) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192);
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-61277522, i2, -1, "androidx.compose.material3.ListItemLayout (ListItem.kt:729)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new ListItemMeasurePolicy();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ListItemMeasurePolicy listItemMeasurePolicy = (ListItemMeasurePolicy) objRememberedValue;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Function2[]{function23, function24 == null ? ComposableSingletons$ListItemKt.INSTANCE.m1228getLambda$489887388$material3() : function24, function25 == null ? ComposableSingletons$ListItemKt.INSTANCE.getLambda$1629163587$material3() : function25, function2 == null ? ComposableSingletons$ListItemKt.INSTANCE.m1229getLambda$546752734$material3() : function2, function22 == null ? ComposableSingletons$ListItemKt.INSTANCE.getLambda$1572298241$material3() : function22});
            Modifier.Companion companion2 = Modifier.Companion;
            Function2 function2CombineAsVirtualLayouts = LayoutKt.combineAsVirtualLayouts(listListOf);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = MultiContentMeasurePolicyKt.createMeasurePolicy(listItemMeasurePolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue2;
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function2CombineAsVirtualLayouts, composerStartRestartGroup, 0)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ListItemKt$$ExternalSyntheticLambda15 listItemKt$$ExternalSyntheticLambda15 = new ListItemKt$$ExternalSyntheticLambda15(i3);
            listItemKt$$ExternalSyntheticLambda15.f$0 = function2;
            listItemKt$$ExternalSyntheticLambda15.f$1 = function22;
            listItemKt$$ExternalSyntheticLambda15.f$2 = function23;
            listItemKt$$ExternalSyntheticLambda15.f$3 = function24;
            listItemKt$$ExternalSyntheticLambda15.f$4 = function25;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(listItemKt$$ExternalSyntheticLambda15);
        }
    }

    /* renamed from: OverlineDecorator-3J-VO9M, reason: not valid java name */
    public static final void m1450OverlineDecorator3JVO9M(long j, TypographyKeyTokens typographyKeyTokens, Function2 function2, Composer composer, int i) {
        long j2;
        Function2 function22;
        Composer composerStartRestartGroup = composer.startRestartGroup(899793657);
        int i2 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i | (composerStartRestartGroup.changedInstance(function2) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(899793657, i2, -1, "androidx.compose.material3.OverlineDecorator (ListItem.kt:1200)");
            }
            if (function2 != null) {
                composerStartRestartGroup.startReplaceGroup(862092540);
                Modifier.Companion companion = Modifier.Companion;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                j2 = j;
                function22 = function2;
                ProvideContentColorTextStyleKt.m1934ProvideContentColorTextStyle3JVO9M(j2, TypographyKt.getValue(typographyKeyTokens, composerStartRestartGroup, 6), function22, composerStartRestartGroup, i2 & 910);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                j2 = j;
                function22 = function2;
                composerStartRestartGroup.startReplaceGroup(862289545);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            j2 = j;
            function22 = function2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ListItemKt$$ExternalSyntheticLambda25 listItemKt$$ExternalSyntheticLambda25 = new ListItemKt$$ExternalSyntheticLambda25(2);
            listItemKt$$ExternalSyntheticLambda25.f$0 = j2;
            listItemKt$$ExternalSyntheticLambda25.f$1 = typographyKeyTokens;
            listItemKt$$ExternalSyntheticLambda25.f$2 = function22;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(listItemKt$$ExternalSyntheticLambda25);
        }
    }

    /* renamed from: ProvideTextStyleFromToken-3J-VO9M, reason: not valid java name */
    public static final void m1451ProvideTextStyleFromToken3JVO9M(long j, TypographyKeyTokens typographyKeyTokens, Function2 function2, Composer composer, int i) {
        long j2;
        Function2 function22;
        Composer composerStartRestartGroup = composer.startRestartGroup(-285397024);
        int i2 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i | (composerStartRestartGroup.changedInstance(function2) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-285397024, i2, -1, "androidx.compose.material3.ProvideTextStyleFromToken (ListItem.kt:1079)");
            }
            j2 = j;
            function22 = function2;
            ProvideContentColorTextStyleKt.m1934ProvideContentColorTextStyle3JVO9M(j2, TypographyKt.getValue(typographyKeyTokens, composerStartRestartGroup, 6), function22, composerStartRestartGroup, i2 & 910);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            j2 = j;
            function22 = function2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ListItemKt$$ExternalSyntheticLambda25 listItemKt$$ExternalSyntheticLambda25 = new ListItemKt$$ExternalSyntheticLambda25(0);
            listItemKt$$ExternalSyntheticLambda25.f$0 = j2;
            listItemKt$$ExternalSyntheticLambda25.f$1 = typographyKeyTokens;
            listItemKt$$ExternalSyntheticLambda25.f$2 = function22;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(listItemKt$$ExternalSyntheticLambda25);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SegmentedListItem(boolean r40, kotlin.jvm.functions.Function1 r41, androidx.compose.material3.ListItemShapes r42, androidx.compose.ui.Modifier r43, boolean r44, kotlin.jvm.functions.Function2 r45, kotlin.jvm.functions.Function2 r46, kotlin.jvm.functions.Function2 r47, kotlin.jvm.functions.Function2 r48, androidx.compose.ui.Alignment.Vertical r49, kotlin.jvm.functions.Function0 r50, java.lang.String r51, androidx.compose.material3.ListItemColors r52, androidx.compose.material3.ListItemElevation r53, androidx.compose.foundation.layout.PaddingValues r54, androidx.compose.foundation.interaction.MutableInteractionSource r55, kotlin.jvm.functions.Function2 r56, androidx.compose.runtime.Composer r57, int r58, int r59, int r60) {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ListItemKt.SegmentedListItem(boolean, kotlin.jvm.functions.Function1, androidx.compose.material3.ListItemShapes, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.Alignment$Vertical, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.material3.ListItemColors, androidx.compose.material3.ListItemElevation, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* renamed from: SupportingDecorator-3J-VO9M, reason: not valid java name */
    public static final void m1452SupportingDecorator3JVO9M(long j, TypographyKeyTokens typographyKeyTokens, Function2 function2, Composer composer, int i) {
        long j2;
        Function2 function22;
        Composer composerStartRestartGroup = composer.startRestartGroup(-3493404);
        int i2 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i | (composerStartRestartGroup.changedInstance(function2) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-3493404, i2, -1, "androidx.compose.material3.SupportingDecorator (ListItem.kt:1217)");
            }
            if (function2 != null) {
                composerStartRestartGroup.startReplaceGroup(-992630287);
                Modifier.Companion companion = Modifier.Companion;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
                j2 = j;
                function22 = function2;
                ProvideContentColorTextStyleKt.m1934ProvideContentColorTextStyle3JVO9M(j2, TypographyKt.getValue(typographyKeyTokens, composerStartRestartGroup, 6), function22, composerStartRestartGroup, i2 & 910);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                j2 = j;
                function22 = function2;
                composerStartRestartGroup.startReplaceGroup(-992433282);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            j2 = j;
            function22 = function2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ListItemKt$$ExternalSyntheticLambda25 listItemKt$$ExternalSyntheticLambda25 = new ListItemKt$$ExternalSyntheticLambda25(3);
            listItemKt$$ExternalSyntheticLambda25.f$0 = j2;
            listItemKt$$ExternalSyntheticLambda25.f$1 = typographyKeyTokens;
            listItemKt$$ExternalSyntheticLambda25.f$2 = function22;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(listItemKt$$ExternalSyntheticLambda25);
        }
    }

    /* renamed from: TrailingDecorator-8s8adOk, reason: not valid java name */
    public static final void m1453TrailingDecorator8s8adOk(float f, long j, TypographyKeyTokens typographyKeyTokens, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2086562817);
        int i2 = i | (composerStartRestartGroup.changed(f) ? 4 : 2) | (composerStartRestartGroup.changed(j) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024);
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2086562817, i2, -1, "androidx.compose.material3.TrailingDecorator (ListItem.kt:1176)");
            }
            if (function2 != null) {
                composerStartRestartGroup.startReplaceGroup(268980104);
                Modifier.Companion companion = Modifier.Companion;
                float f2 = InteractiveListInternalSpacing;
                Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(companion, f2, 0.0f, 0.0f, 0.0f, 14, null);
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                float fM4514constructorimpl = Dp.m4514constructorimpl(f + f2);
                float fM4514constructorimpl2 = ((Dp) composerStartRestartGroup.consume(InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentSize())).value;
                if (Float.isNaN(fM4514constructorimpl2)) {
                    fM4514constructorimpl2 = Dp.m4514constructorimpl(0.0f);
                }
                ProvideContentColorTextStyleKt.m1935ProvideContentColorTextStyleKTwxG1Y(j, TypographyKt.getValue(typographyKeyTokens, composerStartRestartGroup, 6), new ProvidedValue[]{InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentSize().provides(Dp.m4512boximpl(((Dp) RangesKt___RangesKt.coerceAtLeast(Dp.m4512boximpl(Dp.m4514constructorimpl(fM4514constructorimpl2 - fM4514constructorimpl)), Dp.m4512boximpl(Dp.m4514constructorimpl(0.0f)))).value))}, function2, composerStartRestartGroup, (i2 & 7168) | ((i2 >> 3) & 14) | 512);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(269651843);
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
            ListItemKt$$ExternalSyntheticLambda35 listItemKt$$ExternalSyntheticLambda35 = new ListItemKt$$ExternalSyntheticLambda35(1);
            listItemKt$$ExternalSyntheticLambda35.f$0 = f;
            listItemKt$$ExternalSyntheticLambda35.f$1 = j;
            listItemKt$$ExternalSyntheticLambda35.f$2 = typographyKeyTokens;
            listItemKt$$ExternalSyntheticLambda35.f$3 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(listItemKt$$ExternalSyntheticLambda35);
        }
    }

    /* renamed from: access$calculateHeight-N4Jib3Y, reason: not valid java name */
    public static final int m1454access$calculateHeightN4Jib3Y(IntrinsicMeasureScope intrinsicMeasureScope, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j) {
        ListItemType.Companion companion = ListItemType.Companion;
        int iMax = Math.max(Math.max(Constraints.m4499getMinHeightimpl(j), intrinsicMeasureScope.mo233roundToPx0680j_4(i6 == companion.m1458getOneLineAlXitO8() ? ListTokens.INSTANCE.m2253getItemOneLineContainerHeightD9Ej5fM() : i6 == companion.m1460getTwoLineAlXitO8() ? ListTokens.INSTANCE.m2261getItemTwoLineContainerHeightD9Ej5fM() : ListTokens.INSTANCE.m2256getItemThreeLineContainerHeightD9Ej5fM())), Math.max(i, Math.max(i3 + i4 + i5, i2)) + i7);
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        return iMax > iM4497getMaxHeightimpl ? iM4497getMaxHeightimpl : iMax;
    }

    public static final float getInteractiveListBottomPadding() {
        return InteractiveListBottomPadding;
    }

    public static final float getInteractiveListEndPadding() {
        return InteractiveListEndPadding;
    }

    public static final float getInteractiveListInternalSpacing() {
        return InteractiveListInternalSpacing;
    }

    public static final float getInteractiveListStartPadding() {
        return InteractiveListStartPadding;
    }

    public static final float getInteractiveListTopPadding() {
        return InteractiveListTopPadding;
    }

    public static final float getInteractiveListVerticalAlignmentBreakpoint() {
        return InteractiveListVerticalAlignmentBreakpoint;
    }

    public static final float getLeadingContentEndPadding() {
        return LeadingContentEndPadding;
    }

    public static /* synthetic */ void getLeadingContentEndPadding$annotations() {
    }

    public static final float getListItemEndPadding() {
        return ListItemEndPadding;
    }

    public static /* synthetic */ void getListItemEndPadding$annotations() {
    }

    public static final float getListItemStartPadding() {
        return ListItemStartPadding;
    }

    public static /* synthetic */ void getListItemStartPadding$annotations() {
    }

    public static final float getListItemThreeLineVerticalPadding() {
        return ListItemThreeLineVerticalPadding;
    }

    public static /* synthetic */ void getListItemThreeLineVerticalPadding$annotations() {
    }

    public static final float getListItemVerticalPadding() {
        return ListItemVerticalPadding;
    }

    public static /* synthetic */ void getListItemVerticalPadding$annotations() {
    }

    public static final float getTrailingContentStartPadding() {
        return TrailingContentStartPadding;
    }

    public static /* synthetic */ void getTrailingContentStartPadding$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:255:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SegmentedListItem(boolean r40, kotlin.jvm.functions.Function0 r41, androidx.compose.material3.ListItemShapes r42, androidx.compose.ui.Modifier r43, boolean r44, kotlin.jvm.functions.Function2 r45, kotlin.jvm.functions.Function2 r46, kotlin.jvm.functions.Function2 r47, kotlin.jvm.functions.Function2 r48, androidx.compose.ui.Alignment.Vertical r49, kotlin.jvm.functions.Function0 r50, java.lang.String r51, androidx.compose.material3.ListItemColors r52, androidx.compose.material3.ListItemElevation r53, androidx.compose.foundation.layout.PaddingValues r54, androidx.compose.foundation.interaction.MutableInteractionSource r55, kotlin.jvm.functions.Function2 r56, androidx.compose.runtime.Composer r57, int r58, int r59, int r60) {
        /*
            Method dump skipped, instructions count: 1035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ListItemKt.SegmentedListItem(boolean, kotlin.jvm.functions.Function0, androidx.compose.material3.ListItemShapes, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.Alignment$Vertical, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.material3.ListItemColors, androidx.compose.material3.ListItemElevation, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SegmentedListItem(kotlin.jvm.functions.Function0 r36, androidx.compose.material3.ListItemShapes r37, androidx.compose.ui.Modifier r38, boolean r39, kotlin.jvm.functions.Function2 r40, kotlin.jvm.functions.Function2 r41, kotlin.jvm.functions.Function2 r42, kotlin.jvm.functions.Function2 r43, androidx.compose.ui.Alignment.Vertical r44, kotlin.jvm.functions.Function0 r45, java.lang.String r46, androidx.compose.material3.ListItemColors r47, androidx.compose.material3.ListItemElevation r48, androidx.compose.foundation.layout.PaddingValues r49, androidx.compose.foundation.interaction.MutableInteractionSource r50, kotlin.jvm.functions.Function2 r51, androidx.compose.runtime.Composer r52, int r53, int r54, int r55) {
        /*
            Method dump skipped, instructions count: 979
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ListItemKt.SegmentedListItem(kotlin.jvm.functions.Function0, androidx.compose.material3.ListItemShapes, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.Alignment$Vertical, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.material3.ListItemColors, androidx.compose.material3.ListItemElevation, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ListItem(boolean r41, kotlin.jvm.functions.Function0 r42, androidx.compose.ui.Modifier r43, boolean r44, kotlin.jvm.functions.Function2 r45, kotlin.jvm.functions.Function2 r46, kotlin.jvm.functions.Function2 r47, kotlin.jvm.functions.Function2 r48, androidx.compose.ui.Alignment.Vertical r49, kotlin.jvm.functions.Function0 r50, java.lang.String r51, androidx.compose.material3.ListItemShapes r52, androidx.compose.material3.ListItemColors r53, androidx.compose.material3.ListItemElevation r54, androidx.compose.foundation.layout.PaddingValues r55, androidx.compose.foundation.interaction.MutableInteractionSource r56, kotlin.jvm.functions.Function2 r57, androidx.compose.runtime.Composer r58, int r59, int r60, int r61) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ListItemKt.ListItem(boolean, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.Alignment$Vertical, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.material3.ListItemShapes, androidx.compose.material3.ListItemColors, androidx.compose.material3.ListItemElevation, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:255:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ListItem(kotlin.jvm.functions.Function0 r36, androidx.compose.ui.Modifier r37, boolean r38, kotlin.jvm.functions.Function2 r39, kotlin.jvm.functions.Function2 r40, kotlin.jvm.functions.Function2 r41, kotlin.jvm.functions.Function2 r42, androidx.compose.ui.Alignment.Vertical r43, kotlin.jvm.functions.Function0 r44, java.lang.String r45, androidx.compose.material3.ListItemShapes r46, androidx.compose.material3.ListItemColors r47, androidx.compose.material3.ListItemElevation r48, androidx.compose.foundation.layout.PaddingValues r49, androidx.compose.foundation.interaction.MutableInteractionSource r50, kotlin.jvm.functions.Function2 r51, androidx.compose.runtime.Composer r52, int r53, int r54, int r55) {
        /*
            Method dump skipped, instructions count: 1009
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ListItemKt.ListItem(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.Alignment$Vertical, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.material3.ListItemShapes, androidx.compose.material3.ListItemColors, androidx.compose.material3.ListItemElevation, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }
}
