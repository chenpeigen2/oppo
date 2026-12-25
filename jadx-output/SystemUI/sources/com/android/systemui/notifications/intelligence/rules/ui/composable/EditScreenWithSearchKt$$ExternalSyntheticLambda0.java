package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.material3.SearchBarState;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditScreenWithSearchKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ TextFieldState f$0;
    public /* synthetic */ SearchBarState f$1;
    public /* synthetic */ CoroutineScope f$2;

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r27, java.lang.Object r28) {
        /*
            r26 = this;
            r0 = r26
            androidx.compose.foundation.text.input.TextFieldState r1 = r0.f$0
            androidx.compose.material3.SearchBarState r2 = r0.f$1
            kotlinx.coroutines.CoroutineScope r0 = r0.f$2
            r3 = r27
            androidx.compose.runtime.Composer r3 = (androidx.compose.runtime.Composer) r3
            r4 = r28
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r5 = r4 & 3
            r6 = 2
            if (r5 == r6) goto L1b
            r5 = 1
            goto L1c
        L1b:
            r5 = 0
        L1c:
            r6 = r4 & 1
            boolean r5 = r3.shouldExecute(r5, r6)
            if (r5 == 0) goto L92
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L33
            r5 = -1
            java.lang.String r6 = "com.android.systemui.notifications.intelligence.rules.ui.composable.EditScreenWithSearch.<anonymous> (EditScreenWithSearch.kt:84)"
            r7 = 1858831174(0x6ecb8346, float:3.1492078E28)
            androidx.compose.runtime.ComposerKt.traceEventStart(r7, r4, r5, r6)
        L33:
            androidx.compose.material3.SearchBarDefaults r4 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            boolean r5 = r3.changedInstance(r0)
            boolean r6 = r3.changed(r2)
            r5 = r5 | r6
            java.lang.Object r6 = r3.rememberedValue()
            if (r5 != 0) goto L4c
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L5b
        L4c:
            com.android.systemui.notifications.intelligence.rules.ui.composable.EditScreenWithSearchKt$$ExternalSyntheticLambda4 r6 = new com.android.systemui.notifications.intelligence.rules.ui.composable.EditScreenWithSearchKt$$ExternalSyntheticLambda4
            r6.<init>()
            r6.f$0 = r0
            r6.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateRememberedValue(r6)
        L5b:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            com.android.systemui.notifications.intelligence.rules.ui.composable.ComposableSingletons$EditScreenWithSearchKt r0 = com.android.systemui.notifications.intelligence.rules.ui.composable.ComposableSingletons$EditScreenWithSearchKt.INSTANCE
            kotlin.jvm.functions.Function2 r8 = r0.getLambda$587626794$vendor__oplus__packages__apps__systemui__pods__notifications__intelligence__rules__ui__android_common__com_android_systemui_notifications_intelligence_rules_ui_main()
            r24 = 0
            r25 = 1048440(0xfff78, float:1.469177E-39)
            r0 = r4
            r4 = 0
            r5 = 0
            r21 = r3
            r3 = r6
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 12582912(0xc00000, float:1.7632415E-38)
            r23 = 0
            r0.InputField(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L97
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L97
        L92:
            r21 = r3
            r21.skipToGroupEnd()
        L97:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.EditScreenWithSearchKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
