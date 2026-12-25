package com.android.systemui.dreams.ui.compose;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSetupScreenKt$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ Function1 f$0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            r4 = this;
            kotlin.jvm.functions.Function1 r4 = r4.f$0
            androidx.compose.foundation.layout.ColumnScope r5 = (androidx.compose.foundation.layout.ColumnScope) r5
            androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r5 = r7.intValue()
            r7 = r5 & 17
            r0 = 16
            r1 = 1
            r2 = 0
            if (r7 == r0) goto L16
            r7 = r1
            goto L17
        L16:
            r7 = r2
        L17:
            r0 = r5 & 1
            boolean r7 = r6.shouldExecute(r7, r0)
            if (r7 == 0) goto L5f
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L2e
            r7 = -1
            java.lang.String r0 = "com.android.systemui.dreams.ui.compose.DreamSetupScreen.<anonymous> (DreamSetupScreen.kt:121)"
            r3 = 864032398(0x3380168e, float:5.964567E-8)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r5, r7, r0)
        L2e:
            boolean r5 = r6.changed(r4)
            java.lang.Object r7 = r6.rememberedValue()
            if (r5 != 0) goto L40
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r7 != r5) goto L4d
        L40:
            com.android.systemui.dreams.ui.compose.DreamSetupScreenKt$$ExternalSyntheticLambda6 r7 = new com.android.systemui.dreams.ui.compose.DreamSetupScreenKt$$ExternalSyntheticLambda6
            r7.<init>(r2)
            r7.f$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r7)
        L4d:
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            androidx.activity.compose.BackHandlerKt.BackHandler(r2, r7, r6, r2, r1)
            com.android.systemui.dreams.ui.compose.DreamSetupScreenKt.DreamSetupContent(r4, r6, r2)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L62
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L62
        L5f:
            r6.skipToGroupEnd()
        L62:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dreams.ui.compose.DreamSetupScreenKt$$ExternalSyntheticLambda3.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
