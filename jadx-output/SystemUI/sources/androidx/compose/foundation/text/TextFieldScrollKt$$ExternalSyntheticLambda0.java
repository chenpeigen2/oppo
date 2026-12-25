package androidx.compose.foundation.text;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldScrollKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ TextFieldScrollerPosition f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ OverscrollEffect f$2;
    public /* synthetic */ MutableInteractionSource f$3;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13, java.lang.Object r14) {
        /*
            r11 = this;
            androidx.compose.foundation.text.TextFieldScrollerPosition r0 = r11.f$0
            boolean r1 = r11.f$1
            androidx.compose.foundation.OverscrollEffect r5 = r11.f$2
            androidx.compose.foundation.interaction.MutableInteractionSource r9 = r11.f$3
            androidx.compose.ui.Modifier r12 = (androidx.compose.ui.Modifier) r12
            androidx.compose.runtime.Composer r13 = (androidx.compose.runtime.Composer) r13
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r11 = r14.intValue()
            r12 = -2137546592(0xffffffff8097a0a0, float:-1.3924781E-38)
            r13.startReplaceGroup(r12)
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L24
            r14 = -1
            java.lang.String r2 = "androidx.compose.foundation.text.textFieldScrollable.<anonymous> (TextFieldScroll.kt:76)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r11, r14, r2)
        L24:
            androidx.compose.runtime.ProvidableCompositionLocal r11 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            java.lang.Object r11 = r13.consume(r11)
            androidx.compose.ui.unit.LayoutDirection r12 = androidx.compose.ui.unit.LayoutDirection.Rtl
            r14 = 1
            r2 = 0
            if (r11 != r12) goto L34
            r11 = r14
            goto L35
        L34:
            r11 = r2
        L35:
            androidx.compose.foundation.gestures.Orientation r12 = r0.getOrientation()
            androidx.compose.foundation.gestures.Orientation r3 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r12 == r3) goto L42
            if (r11 != 0) goto L40
            goto L42
        L40:
            r7 = r2
            goto L43
        L42:
            r7 = r14
        L43:
            boolean r11 = r13.changed(r0)
            java.lang.Object r12 = r13.rememberedValue()
            if (r11 != 0) goto L55
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L62
        L55:
            androidx.compose.foundation.text.TextFieldScrollKt$$ExternalSyntheticLambda1 r12 = new androidx.compose.foundation.text.TextFieldScrollKt$$ExternalSyntheticLambda1
            r12.<init>()
            r12.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r12)
        L62:
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            androidx.compose.foundation.gestures.ScrollableState r11 = androidx.compose.foundation.gestures.ScrollableStateKt.rememberScrollableState(r12, r13, r2)
            boolean r12 = r13.changed(r11)
            boolean r3 = r13.changed(r0)
            r12 = r12 | r3
            java.lang.Object r3 = r13.rememberedValue()
            if (r12 != 0) goto L7f
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r3 != r12) goto Lac
        L7f:
            androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1 r3 = new androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1
            r3.<init>()
            r3.$$delegate_0 = r11
            androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0 r11 = new androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0
            r11.<init>(r2)
            r11.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            androidx.compose.runtime.State r11 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r11)
            r3.canScrollForward$delegate = r11
            androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0 r11 = new androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0
            r11.<init>(r14)
            r11.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            androidx.compose.runtime.State r11 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r11)
            r3.canScrollBackward$delegate = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r3)
        Lac:
            androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1 r3 = (androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1) r3
            r11 = r2
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.foundation.gestures.Orientation r4 = r0.getOrientation()
            if (r1 == 0) goto Lc3
            float r12 = r0.getMaximum()
            r0 = 0
            int r12 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r12 != 0) goto Lc1
            goto Lc3
        Lc1:
            r6 = r14
            goto Lc4
        Lc3:
            r6 = r11
        Lc4:
            r8 = 0
            r10 = 160(0xa0, float:2.24E-43)
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto Ld4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ld4:
            r13.endReplaceGroup()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldScrollKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
