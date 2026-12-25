package androidx.compose.foundation.lazy.grid;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazySemanticsKt {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState rememberLazyGridSemanticState(androidx.compose.foundation.lazy.grid.LazyGridState r5, boolean r6, androidx.compose.runtime.Composer r7, int r8) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "androidx.compose.foundation.lazy.grid.rememberLazyGridSemanticState (LazySemantics.kt:31)"
            r2 = -1247008005(0xffffffffb5ac2afb, float:-1.2827508E-6)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r8, r0, r1)
        Lf:
            r0 = r8 & 14
            r0 = r0 ^ 6
            r1 = 0
            r2 = 1
            r3 = 4
            if (r0 <= r3) goto L1e
            boolean r0 = r7.changed(r5)
            if (r0 != 0) goto L22
        L1e:
            r0 = r8 & 6
            if (r0 != r3) goto L24
        L22:
            r0 = r2
            goto L25
        L24:
            r0 = r1
        L25:
            r3 = r8 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r4 = 32
            if (r3 <= r4) goto L33
            boolean r6 = r7.changed(r6)
            if (r6 != 0) goto L37
        L33:
            r6 = r8 & 48
            if (r6 != r4) goto L38
        L37:
            r1 = r2
        L38:
            r6 = r0 | r1
            java.lang.Object r8 = r7.rememberedValue()
            if (r6 != 0) goto L48
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r8 != r6) goto L55
        L48:
            androidx.compose.foundation.lazy.grid.LazySemanticsKt$rememberLazyGridSemanticState$1$1 r8 = new androidx.compose.foundation.lazy.grid.LazySemanticsKt$rememberLazyGridSemanticState$1$1
            r8.<init>()
            r8.$state = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r8)
        L55:
            androidx.compose.foundation.lazy.grid.LazySemanticsKt$rememberLazyGridSemanticState$1$1 r8 = (androidx.compose.foundation.lazy.grid.LazySemanticsKt$rememberLazyGridSemanticState$1$1) r8
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L60
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L60:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(androidx.compose.foundation.lazy.grid.LazyGridState, boolean, androidx.compose.runtime.Composer, int):androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState");
    }
}
