package com.android.compose.modifiers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ClickableWithoutFocusKt {
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.Modifier clickableWithoutFocus(androidx.compose.ui.Modifier r6, androidx.compose.foundation.interaction.MutableInteractionSource r7, androidx.compose.foundation.Indication r8, kotlin.jvm.functions.Function0 r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            r0 = r12 & 1
            if (r0 == 0) goto L5
            r7 = 0
        L5:
            r12 = r12 & 2
            if (r12 == 0) goto L13
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.compose.foundation.IndicationKt.getLocalIndication()
            java.lang.Object r8 = r10.consume(r8)
            androidx.compose.foundation.Indication r8 = (androidx.compose.foundation.Indication) r8
        L13:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L22
            r12 = -1
            java.lang.String r0 = "com.android.compose.modifiers.clickableWithoutFocus (ClickableWithoutFocus.kt:54)"
            r1 = -983856291(0xffffffffc55b8b5d, float:-3512.7102)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r12, r0)
        L22:
            if (r7 != 0) goto L43
            r7 = -1205682114(0xffffffffb822c03e, float:-3.880285E-5)
            r10.startReplaceGroup(r7)
            java.lang.Object r7 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r7 != r12) goto L3d
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r10.updateRememberedValue(r7)
        L3d:
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = (androidx.compose.foundation.interaction.MutableInteractionSource) r7
        L3f:
            r10.endReplaceGroup()
            goto L4a
        L43:
            r12 = -593082951(0xffffffffdca645b9, float:-3.7441206E17)
            r10.startReplaceGroup(r12)
            goto L3f
        L4a:
            java.lang.Object r12 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r0.getEmpty()
            if (r12 != r1) goto L5f
            kotlin.coroutines.EmptyCoroutineContext r12 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlinx.coroutines.CoroutineScope r12 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r12, r10)
            r10.updateRememberedValue(r12)
        L5f:
            kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12
            r1 = 1
            androidx.compose.ui.Modifier r6 = androidx.compose.foundation.HoverableKt.hoverable(r6, r7, r1)
            androidx.compose.ui.Modifier r6 = androidx.compose.foundation.IndicationKt.indication(r6, r7, r8)
            boolean r8 = r10.changedInstance(r12)
            boolean r2 = r10.changed(r7)
            r8 = r8 | r2
            r2 = r11 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 ^ 3072(0xc00, float:4.305E-42)
            r3 = 2048(0x800, float:2.87E-42)
            r4 = 0
            if (r2 <= r3) goto L82
            boolean r5 = r10.changed(r9)
            if (r5 != 0) goto L86
        L82:
            r5 = r11 & 3072(0xc00, float:4.305E-42)
            if (r5 != r3) goto L88
        L86:
            r5 = r1
            goto L89
        L88:
            r5 = r4
        L89:
            r8 = r8 | r5
            java.lang.Object r5 = r10.rememberedValue()
            if (r8 != 0) goto L96
            java.lang.Object r8 = r0.getEmpty()
            if (r5 != r8) goto La7
        L96:
            com.android.compose.modifiers.ClickableWithoutFocusKt$clickableWithoutFocus$1$1 r5 = new com.android.compose.modifiers.ClickableWithoutFocusKt$clickableWithoutFocus$1$1
            r5.<init>()
            r5.$scope = r12
            r5.$internalInteractionSource = r7
            r5.$onClick = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r5)
        La7:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r5 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r5
            androidx.compose.ui.Modifier r6 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r6, r9, r5)
            if (r2 <= r3) goto Lb5
            boolean r7 = r10.changed(r9)
            if (r7 != 0) goto Lbb
        Lb5:
            r7 = r11 & 3072(0xc00, float:4.305E-42)
            if (r7 != r3) goto Lba
            goto Lbb
        Lba:
            r1 = r4
        Lbb:
            java.lang.Object r7 = r10.rememberedValue()
            if (r1 != 0) goto Lc7
            java.lang.Object r8 = r0.getEmpty()
            if (r7 != r8) goto Ld4
        Lc7:
            com.android.compose.modifiers.ClickableWithoutFocusKt$$ExternalSyntheticLambda0 r7 = new com.android.compose.modifiers.ClickableWithoutFocusKt$$ExternalSyntheticLambda0
            r7.<init>(r4)
            r7.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r7)
        Ld4:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.ui.Modifier r6 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r6, r4, r7)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Le3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Le3:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.modifiers.ClickableWithoutFocusKt.clickableWithoutFocus(androidx.compose.ui.Modifier, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.foundation.Indication, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):androidx.compose.ui.Modifier");
    }
}
