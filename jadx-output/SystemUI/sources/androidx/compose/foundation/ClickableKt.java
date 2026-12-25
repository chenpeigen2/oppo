package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.foundation.gestures.ScrollableContainerNode;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.semantics.Role;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ClickableKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.ClickableKt$clickableWithIndicationIfNeeded$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function3 {
        public /* synthetic */ Function2 $createClickable;
        public /* synthetic */ Indication $indication;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Composer composer = (Composer) obj2;
            int iIntValue = ((Number) obj3).intValue();
            composer.startReplaceGroup(-1525724089);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1525724089, iIntValue, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:633)");
            }
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            Modifier modifierThen = IndicationKt.indication(Modifier.Companion, mutableInteractionSource, this.$indication).then((Modifier) this.$createClickable.invoke(mutableInteractionSource, null));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return modifierThen;
        }
    }

    /* renamed from: clickable-O2vRcR0, reason: not valid java name */
    public static final Modifier m158clickableO2vRcR0(Modifier modifier, MutableInteractionSource mutableInteractionSource, Indication indication, boolean z, String str, Role role, Function0 function0) {
        Modifier modifierComposed;
        if (indication instanceof IndicationNodeFactory) {
            modifierComposed = new ClickableElement(mutableInteractionSource, (IndicationNodeFactory) indication, false, z, str, role, function0);
        } else if (indication == null) {
            modifierComposed = new ClickableElement(mutableInteractionSource, null, false, z, str, role, function0);
        } else if (mutableInteractionSource != null) {
            modifierComposed = IndicationKt.indication(Modifier.Companion, mutableInteractionSource, indication).then(new ClickableElement(mutableInteractionSource, null, false, z, str, role, function0));
        } else {
            Modifier.Companion companion = Modifier.Companion;
            ClickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 = new ClickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1();
            clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$indication = indication;
            clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$enabled$inlined = z;
            clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$onClickLabel$inlined = str;
            clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$role$inlined = role;
            clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1.$onClick$inlined = function0;
            VarHandle.storeStoreFence();
            modifierComposed = ComposedModifierKt.composed(companion, InspectableValueKt.getNoInspectorInfo(), clickableKt$clickableO2vRcR0$$inlined$clickableWithIndicationIfNeeded$1);
        }
        return modifier.then(modifierComposed);
    }

    /* renamed from: clickable-O2vRcR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m159clickableO2vRcR0$default(Modifier modifier, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z, String str, Role role, Function0 function0, int i) {
        Role role2;
        Modifier modifier2;
        MutableInteractionSource mutableInteractionSource2;
        IndicationNodeFactory indicationNodeFactory2;
        Function0 function02;
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        String str2 = (i & 8) != 0 ? null : str;
        if ((i & 16) != 0) {
            role2 = null;
            mutableInteractionSource2 = mutableInteractionSource;
            indicationNodeFactory2 = indicationNodeFactory;
            function02 = function0;
            modifier2 = modifier;
        } else {
            role2 = role;
            modifier2 = modifier;
            mutableInteractionSource2 = mutableInteractionSource;
            indicationNodeFactory2 = indicationNodeFactory;
            function02 = function0;
        }
        return m158clickableO2vRcR0(modifier2, mutableInteractionSource2, indicationNodeFactory2, z2, str2, role2, function02);
    }

    /* renamed from: clickable-oSLSa3U, reason: not valid java name */
    public static final Modifier m160clickableoSLSa3U(Modifier modifier, boolean z, String str, Role role, MutableInteractionSource mutableInteractionSource, Function0 function0) {
        return modifier.then(new ClickableElement(mutableInteractionSource, null, true, z, str, role, function0));
    }

    /* renamed from: clickable-oSLSa3U$default, reason: not valid java name */
    public static /* synthetic */ Modifier m161clickableoSLSa3U$default(Modifier modifier, boolean z, String str, Role role, Function0 function0, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        return m160clickableoSLSa3U(modifier, z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : role, null, function0);
    }

    public static final Modifier clickableWithIndicationIfNeeded(Modifier modifier, MutableInteractionSource mutableInteractionSource, Indication indication, Function2 function2) {
        Modifier modifierComposed;
        if (indication instanceof IndicationNodeFactory) {
            modifierComposed = (Modifier) function2.invoke(mutableInteractionSource, indication);
        } else if (indication == null) {
            modifierComposed = (Modifier) function2.invoke(mutableInteractionSource, null);
        } else if (mutableInteractionSource != null) {
            modifierComposed = IndicationKt.indication(Modifier.Companion, mutableInteractionSource, indication).then((Modifier) function2.invoke(mutableInteractionSource, null));
        } else {
            Modifier.Companion companion = Modifier.Companion;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$indication = indication;
            anonymousClass1.$createClickable = function2;
            VarHandle.storeStoreFence();
            modifierComposed = ComposedModifierKt.composed(companion, InspectableValueKt.getNoInspectorInfo(), anonymousClass1);
        }
        return modifier.then(modifierComposed);
    }

    /* renamed from: combinedClickable-auXiCPI, reason: not valid java name */
    public static final Modifier m162combinedClickableauXiCPI(Modifier modifier, MutableInteractionSource mutableInteractionSource, Indication indication, boolean z, String str, Role role, String str2, Function0 function0, Function0 function02, boolean z2, Function0 function03) {
        Modifier modifierComposed;
        if (indication instanceof IndicationNodeFactory) {
            modifierComposed = new CombinedClickableElement((IndicationNodeFactory) indication, mutableInteractionSource, role, str, str2, function03, function0, function02, false, z, z2);
        } else if (indication == null) {
            modifierComposed = new CombinedClickableElement(null, mutableInteractionSource, role, str, str2, function03, function0, function02, false, z, z2);
        } else if (mutableInteractionSource != null) {
            modifierComposed = IndicationKt.indication(Modifier.Companion, mutableInteractionSource, indication).then(new CombinedClickableElement(null, mutableInteractionSource, role, str, str2, function03, function0, function02, false, z, z2));
        } else {
            Modifier.Companion companion = Modifier.Companion;
            ClickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1 clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1 = new ClickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1();
            clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1.$indication = indication;
            clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1.$enabled$inlined = z;
            clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1.$onClickLabel$inlined = str;
            clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1.$role$inlined = role;
            clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1.$onClick$inlined = function03;
            clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1.$onLongClickLabel$inlined = str2;
            clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1.$onLongClick$inlined = function0;
            clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1.$onDoubleClick$inlined = function02;
            clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1.$hapticFeedbackEnabled$inlined = z2;
            VarHandle.storeStoreFence();
            modifierComposed = ComposedModifierKt.composed(companion, InspectableValueKt.getNoInspectorInfo(), clickableKt$combinedClickableauXiCPI$$inlined$clickableWithIndicationIfNeeded$1);
        }
        return modifier.then(modifierComposed);
    }

    /* renamed from: combinedClickable-auXiCPI$default, reason: not valid java name */
    public static /* synthetic */ Modifier m163combinedClickableauXiCPI$default(Modifier modifier, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z, String str, Function0 function0, Function0 function02, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        return m162combinedClickableauXiCPI(modifier, mutableInteractionSource, indicationNodeFactory, z, null, null, (i & 32) != 0 ? null : str, (i & 64) != 0 ? null : function0, null, true, function02);
    }

    /* renamed from: combinedClickable-hoGz1lA, reason: not valid java name */
    public static final Modifier m164combinedClickablehoGz1lA(Modifier modifier, boolean z, String str, Role role, String str2, Function0 function0, Function0 function02, boolean z2, MutableInteractionSource mutableInteractionSource, Function0 function03) {
        return modifier.then(new CombinedClickableElement(null, mutableInteractionSource, role, str, str2, function03, function0, function02, true, z, z2));
    }

    public static final boolean hasInterestedParent(DelegatingNode delegatingNode, IndirectPointerInputChange indirectPointerInputChange) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ClickableKt$$ExternalSyntheticLambda0 clickableKt$$ExternalSyntheticLambda0 = new ClickableKt$$ExternalSyntheticLambda0(0);
        clickableKt$$ExternalSyntheticLambda0.f$0 = indirectPointerInputChange;
        clickableKt$$ExternalSyntheticLambda0.f$1 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        GestureNodeKt.traverseAncestorGestureConnections(delegatingNode, clickableKt$$ExternalSyntheticLambda0);
        return ref$BooleanRef.element;
    }

    public static final boolean hasScrollableContainer(TraversableNode traversableNode) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ScrollableContainerNode.TraverseKey traverseKey = ScrollableContainerNode.TraverseKey;
        ClickableKt$$ExternalSyntheticLambda2 clickableKt$$ExternalSyntheticLambda2 = new ClickableKt$$ExternalSyntheticLambda2();
        clickableKt$$ExternalSyntheticLambda2.f$0 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        TraversableNodeKt.traverseAncestors(traversableNode, traverseKey, clickableKt$$ExternalSyntheticLambda2);
        return ref$BooleanRef.element;
    }

    /* renamed from: isEnter-ZmokQxo, reason: not valid java name */
    public static final boolean m166isEnterZmokQxo(KeyEvent keyEvent) {
        long jM3709getKeyZmokQxo = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent);
        Key.Companion companion = Key.Companion;
        return Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3473getDirectionCenterEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3487getEnterEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3584getNumPadEnterEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3635getSpacebarEK5gGoQ());
    }

    public static final boolean hasInterestedParent(DelegatingNode delegatingNode, PointerInputChange pointerInputChange) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ClickableKt$$ExternalSyntheticLambda0 clickableKt$$ExternalSyntheticLambda0 = new ClickableKt$$ExternalSyntheticLambda0(1);
        clickableKt$$ExternalSyntheticLambda0.f$0 = pointerInputChange;
        clickableKt$$ExternalSyntheticLambda0.f$1 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        GestureNodeKt.traverseAncestorGestureConnections(delegatingNode, clickableKt$$ExternalSyntheticLambda0);
        return ref$BooleanRef.element;
    }
}
