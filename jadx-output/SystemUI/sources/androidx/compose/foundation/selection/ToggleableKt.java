package androidx.compose.foundation.selection;

import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.state.ToggleableState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ToggleableKt {
    /* renamed from: toggleable-O2vRcR0, reason: not valid java name */
    public static final Modifier m625toggleableO2vRcR0(Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, Indication indication, boolean z2, Role role, Function1 function1) {
        Modifier modifierComposed;
        if (indication instanceof IndicationNodeFactory) {
            modifierComposed = new ToggleableElement(z, mutableInteractionSource, (IndicationNodeFactory) indication, false, z2, role, function1);
        } else if (indication == null) {
            modifierComposed = new ToggleableElement(z, mutableInteractionSource, null, false, z2, role, function1);
        } else if (mutableInteractionSource != null) {
            modifierComposed = IndicationKt.indication(Modifier.Companion, mutableInteractionSource, indication).then(new ToggleableElement(z, mutableInteractionSource, null, false, z2, role, function1));
        } else {
            Modifier.Companion companion = Modifier.Companion;
            ToggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 = new ToggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1();
            toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$indication = indication;
            toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$value$inlined = z;
            toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$enabled$inlined = z2;
            toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$role$inlined = role;
            toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$onValueChange$inlined = function1;
            VarHandle.storeStoreFence();
            modifierComposed = ComposedModifierKt.composed(companion, InspectableValueKt.getNoInspectorInfo(), toggleableKt$toggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1);
        }
        return modifier.then(modifierComposed);
    }

    /* renamed from: toggleable-oSLSa3U, reason: not valid java name */
    public static final Modifier m626toggleableoSLSa3U(Modifier modifier, boolean z, boolean z2, Role role, MutableInteractionSource mutableInteractionSource, Function1 function1) {
        return modifier.then(new ToggleableElement(z, mutableInteractionSource, null, true, z2, role, function1));
    }

    /* renamed from: triStateToggleable-O2vRcR0, reason: not valid java name */
    public static final Modifier m627triStateToggleableO2vRcR0(Modifier modifier, ToggleableState toggleableState, MutableInteractionSource mutableInteractionSource, Indication indication, boolean z, Role role, Function0 function0) {
        Modifier modifierComposed;
        if (indication instanceof IndicationNodeFactory) {
            modifierComposed = new TriStateToggleableElement(toggleableState, mutableInteractionSource, (IndicationNodeFactory) indication, false, z, role, function0);
        } else if (indication == null) {
            modifierComposed = new TriStateToggleableElement(toggleableState, mutableInteractionSource, null, false, z, role, function0);
        } else if (mutableInteractionSource != null) {
            modifierComposed = IndicationKt.indication(Modifier.Companion, mutableInteractionSource, indication).then(new TriStateToggleableElement(toggleableState, mutableInteractionSource, null, false, z, role, function0));
        } else {
            Modifier.Companion companion = Modifier.Companion;
            ToggleableKt$triStateToggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 toggleableKt$triStateToggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 = new ToggleableKt$triStateToggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1();
            toggleableKt$triStateToggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$indication = indication;
            toggleableKt$triStateToggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$state$inlined = toggleableState;
            toggleableKt$triStateToggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$enabled$inlined = z;
            toggleableKt$triStateToggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$role$inlined = role;
            toggleableKt$triStateToggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$onClick$inlined = function0;
            VarHandle.storeStoreFence();
            modifierComposed = ComposedModifierKt.composed(companion, InspectableValueKt.getNoInspectorInfo(), toggleableKt$triStateToggleableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1);
        }
        return modifier.then(modifierComposed);
    }

    /* renamed from: triStateToggleable-oSLSa3U, reason: not valid java name */
    public static final Modifier m628triStateToggleableoSLSa3U(Modifier modifier, ToggleableState toggleableState, boolean z, Role role, MutableInteractionSource mutableInteractionSource, Function0 function0) {
        return modifier.then(new TriStateToggleableElement(toggleableState, mutableInteractionSource, null, true, z, role, function0));
    }
}
