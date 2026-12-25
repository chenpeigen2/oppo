package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CaptureSettingsMenuKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ MutableState f$3;
    public /* synthetic */ State f$4;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r17, java.lang.Object r18) {
        /*
            r16 = this;
            r0 = r16
            java.lang.String r1 = r0.f$0
            java.lang.String r2 = r0.f$1
            java.lang.String r3 = r0.f$2
            androidx.compose.runtime.MutableState r4 = r0.f$3
            androidx.compose.runtime.State r0 = r0.f$4
            r13 = r17
            androidx.compose.runtime.Composer r13 = (androidx.compose.runtime.Composer) r13
            r5 = r18
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r6 = r5 & 3
            r7 = 2
            r8 = 0
            r9 = 1
            if (r6 == r7) goto L21
            r6 = r9
            goto L22
        L21:
            r6 = r8
        L22:
            r7 = r5 & 1
            boolean r6 = r13.shouldExecute(r6, r7)
            if (r6 == 0) goto Lc5
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L39
            r6 = -1
            java.lang.String r7 = "com.android.systemui.screencapture.record.largescreen.ui.compose.CaptureSettingsMenu.<anonymous>.<anonymous> (CaptureSettingsMenu.kt:70)"
            r10 = 1739520745(0x67aefae9, float:1.6526405E24)
            androidx.compose.runtime.ComposerKt.traceEventStart(r10, r5, r6, r7)
        L39:
            java.lang.Object r5 = r4.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            androidx.compose.material3.IconButtonDefaults r6 = androidx.compose.material3.IconButtonDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r11 = r6.getSmallSquareShape(r13, r8)
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            boolean r7 = r13.changed(r1)
            boolean r10 = r13.changed(r2)
            r7 = r7 | r10
            boolean r10 = r13.changed(r3)
            r7 = r7 | r10
            java.lang.Object r10 = r13.rememberedValue()
            if (r7 != 0) goto L67
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r10 != r7) goto L7a
        L67:
            com.android.systemui.screencapture.record.largescreen.ui.compose.CaptureSettingsMenuKt$$ExternalSyntheticLambda4 r10 = new com.android.systemui.screencapture.record.largescreen.ui.compose.CaptureSettingsMenuKt$$ExternalSyntheticLambda4
            r10.<init>()
            r10.f$0 = r1
            r10.f$1 = r2
            r10.f$2 = r3
            r10.f$3 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r10)
        L7a:
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r6, r8, r10)
            java.lang.Object r1 = r13.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L9a
            com.android.systemui.screencapture.record.largescreen.ui.compose.CaptureSettingsMenuKt$$ExternalSyntheticLambda7 r1 = new com.android.systemui.screencapture.record.largescreen.ui.compose.CaptureSettingsMenuKt$$ExternalSyntheticLambda7
            r2 = 4
            r1.<init>(r2)
            r1.f$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r1)
        L9a:
            r6 = r1
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            com.android.systemui.screencapture.record.largescreen.ui.compose.CaptureSettingsMenuKt$$ExternalSyntheticLambda6 r1 = new com.android.systemui.screencapture.record.largescreen.ui.compose.CaptureSettingsMenuKt$$ExternalSyntheticLambda6
            r1.<init>(r8)
            r1.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r0 = 54
            r2 = -1233930564(0xffffffffb673b6bc, float:-3.6316187E-6)
            androidx.compose.runtime.internal.ComposableLambda r12 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r9, r1, r13, r0)
            r14 = 12582960(0xc00030, float:1.7632483E-38)
            r15 = 56
            r8 = 0
            r9 = 0
            r10 = 0
            androidx.compose.material3.IconButtonKt.IconToggleButton(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lc8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lc8
        Lc5:
            r13.skipToGroupEnd()
        Lc8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.compose.CaptureSettingsMenuKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
