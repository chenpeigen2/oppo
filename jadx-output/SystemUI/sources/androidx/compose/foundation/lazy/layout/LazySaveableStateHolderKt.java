package androidx.compose.foundation.lazy.layout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazySaveableStateHolderKt {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LazySaveableStateHolderProvider(kotlin.jvm.functions.Function3 r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            r0 = -709502251(0xffffffffd5b5dad5, float:-2.4993935E13)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            r1 = r10 & 6
            r2 = 2
            if (r1 != 0) goto L17
            boolean r1 = r9.changedInstance(r8)
            if (r1 == 0) goto L14
            r1 = 4
            goto L15
        L14:
            r1 = r2
        L15:
            r1 = r1 | r10
            goto L18
        L17:
            r1 = r10
        L18:
            r3 = r1 & 3
            r4 = 0
            r5 = 1
            if (r3 == r2) goto L20
            r2 = r5
            goto L21
        L20:
            r2 = r4
        L21:
            r3 = r1 & 1
            boolean r2 = r9.shouldExecute(r2, r3)
            if (r2 == 0) goto La7
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L35
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider (LazySaveableStateHolder.kt:39)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L35:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.getLocalSaveableStateRegistry()
            java.lang.Object r0 = r9.consume(r0)
            androidx.compose.runtime.saveable.SaveableStateRegistry r0 = (androidx.compose.runtime.saveable.SaveableStateRegistry) r0
            androidx.compose.runtime.saveable.SaveableStateHolder r1 = androidx.compose.runtime.saveable.SaveableStateHolderKt.rememberSaveableStateHolder(r9, r4)
            java.lang.Object[] r2 = new java.lang.Object[]{r0}
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$Companion r3 = androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.Companion
            androidx.compose.runtime.saveable.Saver r3 = r3.saver(r0, r1)
            boolean r6 = r9.changedInstance(r0)
            boolean r7 = r9.changedInstance(r1)
            r6 = r6 | r7
            java.lang.Object r7 = r9.rememberedValue()
            if (r6 != 0) goto L64
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r7 != r6) goto L73
        L64:
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt$$ExternalSyntheticLambda0 r7 = new androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt$$ExternalSyntheticLambda0
            r7.<init>()
            r7.f$0 = r0
            r7.f$1 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r7)
        L73:
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            java.lang.Object r0 = androidx.compose.runtime.saveable.RememberSaveableKt.m2701rememberSaveable(r2, r3, r7, r9, r4)
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolder r0 = (androidx.compose.foundation.lazy.layout.LazySaveableStateHolder) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.getLocalSaveableStateRegistry()
            androidx.compose.runtime.ProvidedValue r1 = r1.provides(r0)
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt$$ExternalSyntheticLambda1 r2 = new androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt$$ExternalSyntheticLambda1
            r2.<init>()
            r2.f$0 = r8
            r2.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r0 = 54
            r3 = -412824043(0xffffffffe764ce15, float:-1.0805011E24)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r5, r2, r9, r0)
            r2 = 56
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r1, r0, r9, r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Laa
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Laa
        La7:
            r9.skipToGroupEnd()
        Laa:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto Lbf
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt$$ExternalSyntheticLambda2 r0 = new androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt$$ExternalSyntheticLambda2
            r0.<init>()
            r0.f$0 = r8
            r0.f$1 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r0)
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt.LazySaveableStateHolderProvider(kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }
}
