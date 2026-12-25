package androidx.compose.material3;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SnackbarKt$$ExternalSyntheticLambda7 implements Function2 {
    public /* synthetic */ SnackbarData f$0;
    public /* synthetic */ String f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13) {
        /*
            r11 = this;
            androidx.compose.material3.SnackbarData r0 = r11.f$0
            java.lang.String r11 = r11.f$1
            r8 = r12
            androidx.compose.runtime.Composer r8 = (androidx.compose.runtime.Composer) r8
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r12 = r13.intValue()
            r13 = r12 & 3
            r1 = 2
            r2 = 1
            if (r13 == r1) goto L15
            r13 = r2
            goto L16
        L15:
            r13 = 0
        L16:
            r1 = r12 & 1
            boolean r13 = r8.shouldExecute(r13, r1)
            if (r13 == 0) goto L78
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L2d
            r13 = -1
            java.lang.String r1 = "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:257)"
            r3 = 1926608556(0x72d5b6ac, float:8.4660664E30)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r12, r13, r1)
        L2d:
            boolean r12 = r8.changed(r0)
            java.lang.Object r13 = r8.rememberedValue()
            if (r12 != 0) goto L3f
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r13 != r12) goto L4c
        L3f:
            androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda8 r13 = new androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda8
            r13.<init>(r2)
            r13.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r13)
        L4c:
            r1 = r13
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda13 r12 = new androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda13
            r12.<init>(r2)
            r12.f$0 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r11 = 54
            r13 = 1306131274(0x4dd9fb4a, float:4.5714054E8)
            androidx.compose.runtime.internal.ComposableLambda r7 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r13, r2, r12, r8, r11)
            r9 = 1572864(0x180000, float:2.204052E-39)
            r10 = 62
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            androidx.compose.material3.IconButtonKt.IconButton(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L7b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L7b
        L78:
            r8.skipToGroupEnd()
        L7b:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnackbarKt$$ExternalSyntheticLambda7.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
