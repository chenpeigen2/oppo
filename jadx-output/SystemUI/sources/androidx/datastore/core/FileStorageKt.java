package androidx.datastore.core;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FileStorageKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$runFileDiagnosticsIfNotCorruption(java.io.File r4, kotlin.jvm.functions.Function1 r5, kotlin.coroutines.Continuation r6) throws java.io.IOException {
        /*
            boolean r0 = r6 instanceof androidx.datastore.core.FileStorageKt$runFileDiagnosticsIfNotCorruption$1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.datastore.core.FileStorageKt$runFileDiagnosticsIfNotCorruption$1 r0 = (androidx.datastore.core.FileStorageKt$runFileDiagnosticsIfNotCorruption$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.FileStorageKt$runFileDiagnosticsIfNotCorruption$1 r0 = new androidx.datastore.core.FileStorageKt$runFileDiagnosticsIfNotCorruption$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.L$1
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.Object r4 = r0.L$0
            java.io.File r4 = (java.io.File) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.io.IOException -> L31
            return r6
        L31:
            r5 = move-exception
            goto L4f
        L33:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r4     // Catch: java.io.IOException -> L31
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.io.IOException -> L31
            r0.L$1 = r6     // Catch: java.io.IOException -> L31
            r0.label = r3     // Catch: java.io.IOException -> L31
            java.lang.Object r4 = r5.invoke(r0)     // Catch: java.io.IOException -> L31
            if (r4 != r1) goto L4e
            return r1
        L4e:
            return r4
        L4f:
            boolean r6 = r5 instanceof androidx.datastore.core.CorruptionException
            if (r6 == 0) goto L54
            throw r5
        L54:
            androidx.datastore.core.FileDiagnostics r6 = androidx.datastore.core.FileDiagnostics.INSTANCE
            java.io.IOException r4 = r6.attachFileDebugInfo(r4, r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.FileStorageKt.access$runFileDiagnosticsIfNotCorruption(java.io.File, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
