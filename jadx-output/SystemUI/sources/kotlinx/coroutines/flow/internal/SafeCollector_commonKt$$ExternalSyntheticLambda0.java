package kotlinx.coroutines.flow.internal;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SafeCollector_commonKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SafeCollector f$0;

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
        /*
            r2 = this;
            kotlinx.coroutines.flow.internal.SafeCollector r2 = r2.f$0
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            kotlin.coroutines.CoroutineContext$Element r4 = (kotlin.coroutines.CoroutineContext.Element) r4
            kotlin.coroutines.CoroutineContext$Key r0 = r4.getKey()
            kotlin.coroutines.CoroutineContext r2 = r2.collectContext
            kotlin.coroutines.CoroutineContext$Element r2 = r2.get(r0)
            kotlinx.coroutines.Job$Key r1 = kotlinx.coroutines.Job.Key
            if (r0 == r1) goto L20
            if (r4 == r2) goto L1d
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L2c
        L1d:
            int r3 = r3 + 1
            goto L2c
        L20:
            kotlinx.coroutines.Job r2 = (kotlinx.coroutines.Job) r2
            kotlinx.coroutines.Job r4 = (kotlinx.coroutines.Job) r4
            kotlinx.coroutines.Job r4 = kotlinx.coroutines.flow.internal.SafeCollector_commonKt.transitiveCoroutineParent(r4, r2)
            if (r4 != r2) goto L31
            if (r2 != 0) goto L1d
        L2c:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            return r2
        L31:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = ", expected child of "
            r0.append(r4)
            r0.append(r2)
            java.lang.String r2 = ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.SafeCollector_commonKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
