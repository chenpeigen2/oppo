package androidx.compose.material3.internal;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.material3.TooltipState;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BasicTooltipKt {
    /* JADX WARN: Removed duplicated region for block: B:168:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010c  */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BasicTooltipBox(androidx.compose.ui.window.PopupPositionProvider r25, kotlin.jvm.functions.Function2 r26, androidx.compose.material3.TooltipState r27, androidx.compose.ui.Modifier r28, kotlin.jvm.functions.Function0 r29, boolean r30, boolean r31, boolean r32, kotlin.jvm.functions.Function2 r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.BasicTooltipKt.BasicTooltipBox(androidx.compose.ui.window.PopupPositionProvider, kotlin.jvm.functions.Function2, androidx.compose.material3.TooltipState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, boolean, boolean, boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final TooltipState BasicTooltipState(boolean z, boolean z2, MutatorMutex mutatorMutex) {
        return new BasicTooltipStateImpl(z, z2, mutatorMutex);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TooltipPopup(androidx.compose.ui.window.PopupPositionProvider r18, androidx.compose.material3.TooltipState r19, kotlin.jvm.functions.Function0 r20, kotlinx.coroutines.CoroutineScope r21, boolean r22, androidx.compose.runtime.MutableState r23, kotlin.jvm.functions.Function2 r24, androidx.compose.runtime.Composer r25, int r26) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.BasicTooltipKt.TooltipPopup(androidx.compose.ui.window.PopupPositionProvider, androidx.compose.material3.TooltipState, kotlin.jvm.functions.Function0, kotlinx.coroutines.CoroutineScope, boolean, androidx.compose.runtime.MutableState, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    public static final void WrappedAnchor(boolean z, TooltipState tooltipState, MutableState mutableState, boolean z2, Modifier modifier, Function2 function2, Composer composer, int i) {
        int i2;
        Modifier modifierOnPreviewKeyEvent;
        Composer composerStartRestartGroup = composer.startRestartGroup(1873232064);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(tooltipState) : composerStartRestartGroup.changedInstance(tooltipState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(mutableState) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        int i3 = 1;
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1873232064, i2, -1, "androidx.compose.material3.internal.WrappedAnchor (BasicTooltip.kt:152)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            String strLabel = BasicTooltipStrings.INSTANCE.label(composerStartRestartGroup, 6);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            if (z) {
                BasicTooltipKt$handleGestures$1 basicTooltipKt$handleGestures$1 = new BasicTooltipKt$handleGestures$1(i4);
                basicTooltipKt$handleGestures$1.$state = tooltipState;
                VarHandle.storeStoreFence();
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifier, tooltipState, basicTooltipKt$handleGestures$1);
                BasicTooltipKt$handleGestures$1 basicTooltipKt$handleGestures$12 = new BasicTooltipKt$handleGestures$1(i3);
                basicTooltipKt$handleGestures$12.$state = tooltipState;
                VarHandle.storeStoreFence();
                modifierOnPreviewKeyEvent = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, tooltipState, basicTooltipKt$handleGestures$12);
            } else {
                modifierOnPreviewKeyEvent = modifier;
            }
            if (z) {
                BasicTooltipKt$$ExternalSyntheticLambda6 basicTooltipKt$$ExternalSyntheticLambda6 = new BasicTooltipKt$$ExternalSyntheticLambda6(i3);
                basicTooltipKt$$ExternalSyntheticLambda6.f$1 = strLabel;
                basicTooltipKt$$ExternalSyntheticLambda6.f$0 = coroutineScope;
                basicTooltipKt$$ExternalSyntheticLambda6.f$2 = tooltipState;
                VarHandle.storeStoreFence();
                modifierOnPreviewKeyEvent = ChildParentSemanticsKt.parentSemantics(modifierOnPreviewKeyEvent, basicTooltipKt$$ExternalSyntheticLambda6);
            }
            if (z) {
                BasicTooltipKt$$ExternalSyntheticLambda6 basicTooltipKt$$ExternalSyntheticLambda62 = new BasicTooltipKt$$ExternalSyntheticLambda6(i4);
                basicTooltipKt$$ExternalSyntheticLambda62.f$0 = coroutineScope;
                basicTooltipKt$$ExternalSyntheticLambda62.f$1 = mutableState2;
                basicTooltipKt$$ExternalSyntheticLambda62.f$2 = tooltipState;
                VarHandle.storeStoreFence();
                Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierOnPreviewKeyEvent, basicTooltipKt$$ExternalSyntheticLambda62);
                BasicTooltipKt$keyboardBehavior$2 basicTooltipKt$keyboardBehavior$2 = new BasicTooltipKt$keyboardBehavior$2();
                basicTooltipKt$keyboardBehavior$2.$state = tooltipState;
                basicTooltipKt$keyboardBehavior$2.$forceKeyboardFocusable = mutableState;
                basicTooltipKt$keyboardBehavior$2.$hasAction = z2;
                basicTooltipKt$keyboardBehavior$2.$receivedKeyboardFocus = mutableState2;
                VarHandle.storeStoreFence();
                modifierOnPreviewKeyEvent = KeyInputModifierKt.onPreviewKeyEvent(modifierOnFocusChanged, basicTooltipKt$keyboardBehavior$2);
            } else {
                mutableState.setValue(Boolean.FALSE);
            }
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnPreviewKeyEvent);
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
            if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function2, composerStartRestartGroup, (i2 >> 15) & 14)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BasicTooltipKt$$ExternalSyntheticLambda5 basicTooltipKt$$ExternalSyntheticLambda5 = new BasicTooltipKt$$ExternalSyntheticLambda5();
            basicTooltipKt$$ExternalSyntheticLambda5.f$0 = z;
            basicTooltipKt$$ExternalSyntheticLambda5.f$1 = tooltipState;
            basicTooltipKt$$ExternalSyntheticLambda5.f$2 = mutableState;
            basicTooltipKt$$ExternalSyntheticLambda5.f$3 = z2;
            basicTooltipKt$$ExternalSyntheticLambda5.f$4 = modifier;
            basicTooltipKt$$ExternalSyntheticLambda5.f$5 = function2;
            basicTooltipKt$$ExternalSyntheticLambda5.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(basicTooltipKt$$ExternalSyntheticLambda5);
        }
    }

    public static final TooltipState rememberBasicTooltipState(boolean z, boolean z2, MutatorMutex mutatorMutex, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        if ((i2 & 4) != 0) {
            mutatorMutex = BasicTooltipDefaults.INSTANCE.getGlobalMutatorMutex();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1483057531, i, -1, "androidx.compose.material3.internal.rememberBasicTooltipState (BasicTooltip.kt:367)");
        }
        boolean z3 = ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(z2)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && composer.changed(mutatorMutex)) || (i & 384) == 256);
        Object objRememberedValue = composer.rememberedValue();
        if (z3 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new BasicTooltipStateImpl(z, z2, mutatorMutex);
            composer.updateRememberedValue(objRememberedValue);
        }
        BasicTooltipStateImpl basicTooltipStateImpl = (BasicTooltipStateImpl) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return basicTooltipStateImpl;
    }
}
