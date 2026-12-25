package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldPressGestureFilterKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ MutableInteractionSource f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            r5 = this;
            kotlin.jvm.functions.Function1 r0 = r5.f$0
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = r5.f$1
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            androidx.compose.runtime.Composer r7 = (androidx.compose.runtime.Composer) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r6 = r8.intValue()
            r8 = -102778667(0xfffffffff9dfb8d5, float:-1.4520388E35)
            r7.startReplaceGroup(r8)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L20
            r1 = -1
            java.lang.String r2 = "androidx.compose.foundation.text.tapPressTextFieldModifier.<anonymous> (TextFieldPressGestureFilter.kt:40)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r8, r6, r1, r2)
        L20:
            java.lang.Object r6 = r7.rememberedValue()
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r8.getEmpty()
            if (r6 != r1) goto L35
            kotlin.coroutines.EmptyCoroutineContext r6 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlinx.coroutines.CoroutineScope r6 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r6, r7)
            r7.updateRememberedValue(r6)
        L35:
            kotlinx.coroutines.CoroutineScope r6 = (kotlinx.coroutines.CoroutineScope) r6
            java.lang.Object r1 = r7.rememberedValue()
            java.lang.Object r2 = r8.getEmpty()
            if (r1 != r2) goto L49
            r1 = 0
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1)
            r7.updateRememberedValue(r1)
        L49:
            androidx.compose.runtime.MutableState r1 = (androidx.compose.runtime.MutableState) r1
            r2 = 0
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r0, r7, r2)
            boolean r3 = r7.changed(r5)
            java.lang.Object r4 = r7.rememberedValue()
            if (r3 != 0) goto L60
            java.lang.Object r3 = r8.getEmpty()
            if (r4 != r3) goto L6f
        L60:
            androidx.compose.foundation.text.TextFieldPressGestureFilterKt$$ExternalSyntheticLambda1 r4 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt$$ExternalSyntheticLambda1
            r4.<init>()
            r4.f$0 = r1
            r4.f$1 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r4)
        L6f:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.runtime.EffectsKt.DisposableEffect(r5, r4, r7, r2)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            boolean r3 = r7.changedInstance(r6)
            boolean r4 = r7.changed(r5)
            r3 = r3 | r4
            boolean r4 = r7.changed(r0)
            r3 = r3 | r4
            java.lang.Object r4 = r7.rememberedValue()
            if (r3 != 0) goto L90
            java.lang.Object r8 = r8.getEmpty()
            if (r4 != r8) goto La3
        L90:
            androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 r4 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1
            r4.<init>()
            r4.$scope = r6
            r4.$pressedInteraction = r1
            r4.$interactionSource = r5
            r4.$onTapState = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r4)
        La3:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r4 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r4
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r2, r5, r4)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto Lb2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb2:
            r7.endReplaceGroup()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
