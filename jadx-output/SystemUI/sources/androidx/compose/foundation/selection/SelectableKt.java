package androidx.compose.foundation.selection;

import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.semantics.Role;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SelectableKt {
    /* renamed from: selectable-O2vRcR0, reason: not valid java name */
    public static final Modifier m621selectableO2vRcR0(Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, Indication indication, boolean z2, Role role, Function0 function0) {
        Modifier modifierComposed;
        if (indication instanceof IndicationNodeFactory) {
            modifierComposed = new SelectableElement(z, mutableInteractionSource, (IndicationNodeFactory) indication, false, z2, role, function0);
        } else if (indication == null) {
            modifierComposed = new SelectableElement(z, mutableInteractionSource, null, false, z2, role, function0);
        } else if (mutableInteractionSource != null) {
            modifierComposed = IndicationKt.indication(Modifier.Companion, mutableInteractionSource, indication).then(new SelectableElement(z, mutableInteractionSource, null, false, z2, role, function0));
        } else {
            Modifier.Companion companion = Modifier.Companion;
            SelectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 selectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 = new SelectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1();
            selectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$indication = indication;
            selectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$selected$inlined = z;
            selectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$enabled$inlined = z2;
            selectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$role$inlined = role;
            selectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$onClick$inlined = function0;
            VarHandle.storeStoreFence();
            modifierComposed = ComposedModifierKt.composed(companion, InspectableValueKt.getNoInspectorInfo(), selectableKt$selectableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1);
        }
        return modifier.then(modifierComposed);
    }

    /* renamed from: selectable-O2vRcR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m622selectableO2vRcR0$default(Modifier modifier, boolean z, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z2, Function0 function0, int i) {
        if ((i & 8) != 0) {
            z2 = true;
        }
        return m621selectableO2vRcR0(modifier, z, mutableInteractionSource, indicationNodeFactory, z2, null, function0);
    }

    /* renamed from: selectable-oSLSa3U, reason: not valid java name */
    public static final Modifier m623selectableoSLSa3U(Modifier modifier, boolean z, boolean z2, Role role, MutableInteractionSource mutableInteractionSource, Function0 function0) {
        return modifier.then(new SelectableElement(z, mutableInteractionSource, null, true, z2, role, function0));
    }
}
