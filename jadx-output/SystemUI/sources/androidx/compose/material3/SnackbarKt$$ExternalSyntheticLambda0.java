package androidx.compose.material3;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SnackbarKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ long f$0;
    public /* synthetic */ SnackbarData f$1;
    public /* synthetic */ String f$2;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r28, java.lang.Object r29) {
        /*
            r27 = this;
            r0 = r27
            long r3 = r0.f$0
            androidx.compose.material3.SnackbarData r12 = r0.f$1
            java.lang.String r13 = r0.f$2
            r9 = r28
            androidx.compose.runtime.Composer r9 = (androidx.compose.runtime.Composer) r9
            r0 = r29
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1 = r0 & 3
            r2 = 2
            r14 = 0
            r15 = 1
            if (r1 == r2) goto L1d
            r1 = r15
            goto L1e
        L1d:
            r1 = r14
        L1e:
            r2 = r0 & 1
            boolean r1 = r9.shouldExecute(r1, r2)
            if (r1 == 0) goto L9a
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L35
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:236)"
            r5 = -1378313599(0xffffffffadd89a81, float:-2.462497E-11)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r0, r1, r2)
        L35:
            androidx.compose.material3.ButtonDefaults r0 = androidx.compose.material3.ButtonDefaults.INSTANCE
            r10 = 24576(0x6000, float:3.4438E-41)
            r11 = 13
            r1 = 0
            r5 = 0
            r7 = 0
            androidx.compose.material3.ButtonColors r18 = r0.m1118textButtonColorsro_MJ88(r1, r3, r5, r7, r9, r10, r11)
            boolean r0 = r9.changed(r12)
            java.lang.Object r1 = r9.rememberedValue()
            if (r0 != 0) goto L57
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L64
        L57:
            androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda8 r1 = new androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda8
            r1.<init>(r14)
            r1.f$0 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r1)
        L64:
            r14 = r1
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda6 r0 = new androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda6
            r0.<init>(r15)
            r0.f$0 = r13
            java.lang.invoke.VarHandle.storeStoreFence()
            r1 = 54
            r2 = 521110564(0x1f0f8424, float:3.0390732E-20)
            androidx.compose.runtime.internal.ComposableLambda r23 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r15, r0, r9, r1)
            r25 = 805306368(0x30000000, float:4.656613E-10)
            r26 = 494(0x1ee, float:6.92E-43)
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = r9
            androidx.compose.material3.ButtonKt.TextButton(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L9d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L9d
        L9a:
            r9.skipToGroupEnd()
        L9d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
