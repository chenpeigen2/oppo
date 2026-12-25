package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.text.input.TextFieldState;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeywordChoiceScreenKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ SelectionHandler f$0;
    public /* synthetic */ TextFieldState f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            com.android.systemui.notifications.intelligence.rules.ui.composable.SelectionHandler r0 = r5.f$0
            androidx.compose.foundation.text.input.TextFieldState r5 = r5.f$1
            androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r1 = r7 & 3
            r2 = 2
            r3 = 0
            if (r1 == r2) goto L14
            r1 = 1
            goto L15
        L14:
            r1 = r3
        L15:
            r2 = r7 & 1
            boolean r1 = r6.shouldExecute(r1, r2)
            if (r1 == 0) goto L61
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2c
            r1 = -1
            java.lang.String r2 = "com.android.systemui.notifications.intelligence.rules.ui.composable.KeywordInputField.<anonymous> (KeywordChoiceScreen.kt:62)"
            r4 = 156505028(0x95413c4, float:2.5527866E-33)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r7, r1, r2)
        L2c:
            boolean r7 = r6.changedInstance(r0)
            boolean r1 = r6.changed(r5)
            r7 = r7 | r1
            java.lang.Object r1 = r6.rememberedValue()
            if (r7 != 0) goto L43
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r1 != r7) goto L52
        L43:
            com.android.systemui.notifications.intelligence.rules.ui.composable.KeywordChoiceScreenKt$$ExternalSyntheticLambda4 r1 = new com.android.systemui.notifications.intelligence.rules.ui.composable.KeywordChoiceScreenKt$$ExternalSyntheticLambda4
            r1.<init>()
            r1.f$0 = r0
            r1.f$1 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r1)
        L52:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            com.android.systemui.notifications.intelligence.rules.ui.composable.KeywordChoiceScreenKt.AddKeywordButton(r1, r6, r3)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L64
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L64
        L61:
            r6.skipToGroupEnd()
        L64:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.KeywordChoiceScreenKt$$ExternalSyntheticLambda2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
