package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MutableSelectionStateKt {
    public static final MutableSelectionState rememberSelectionState(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1397861040, i, -1, "com.android.systemui.qs.panels.ui.compose.selection.rememberSelectionState (MutableSelectionState.kt:36)");
        }
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new MutableSelectionState();
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableSelectionState mutableSelectionState = (MutableSelectionState) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return mutableSelectionState;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.Modifier selectableTile(androidx.compose.ui.Modifier r8, com.android.systemui.qs.pipeline.shared.TileSpec r9, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "com.android.systemui.qs.panels.ui.compose.selection.selectableTile (MutableSelectionState.kt:175)"
            r2 = 859640867(0x333d1423, float:4.4023306E-8)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r12, r0, r1)
        Lf:
            java.lang.Object r0 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r1.getEmpty()
            if (r0 != r2) goto L22
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r11.updateRememberedValue(r0)
        L22:
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = (androidx.compose.foundation.interaction.MutableInteractionSource) r0
            r2 = 1
            androidx.compose.ui.Modifier r8 = androidx.compose.foundation.HoverableKt.hoverable(r8, r0, r2)
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.foundation.IndicationKt.getLocalIndication()
            java.lang.Object r3 = r11.consume(r3)
            androidx.compose.foundation.Indication r3 = (androidx.compose.foundation.Indication) r3
            androidx.compose.ui.Modifier r8 = androidx.compose.foundation.IndicationKt.indication(r8, r0, r3)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r4 = r12 & 896(0x380, float:1.256E-42)
            r4 = r4 ^ 384(0x180, float:5.38E-43)
            r5 = 256(0x100, float:3.59E-43)
            r6 = 0
            if (r4 <= r5) goto L48
            boolean r4 = r11.changed(r10)
            if (r4 != 0) goto L4c
        L48:
            r4 = r12 & 384(0x180, float:5.38E-43)
            if (r4 != r5) goto L4e
        L4c:
            r4 = r2
            goto L4f
        L4e:
            r4 = r6
        L4f:
            r5 = r12 & 112(0x70, float:1.57E-43)
            r5 = r5 ^ 48
            r7 = 32
            if (r5 <= r7) goto L5d
            boolean r5 = r11.changed(r9)
            if (r5 != 0) goto L63
        L5d:
            r12 = r12 & 48
            if (r12 != r7) goto L62
            goto L63
        L62:
            r2 = r6
        L63:
            r12 = r4 | r2
            java.lang.Object r2 = r11.rememberedValue()
            if (r12 != 0) goto L71
            java.lang.Object r12 = r1.getEmpty()
            if (r2 != r12) goto L82
        L71:
            com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionStateKt$selectableTile$1$1 r2 = new com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionStateKt$selectableTile$1$1
            r2.<init>()
            r2.$interactionSource = r0
            r2.$selectionState = r10
            r2.$tileSpec = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r2)
        L82:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r2 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r2
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r8, r3, r2)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L91
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L91:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionStateKt.selectableTile(androidx.compose.ui.Modifier, com.android.systemui.qs.pipeline.shared.TileSpec, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState, androidx.compose.runtime.Composer, int):androidx.compose.ui.Modifier");
    }
}
