package com.android.compose.layout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ContainerizeKt {
    /* JADX WARN: Removed duplicated region for block: B:35:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.Modifier containerize(androidx.compose.ui.Modifier r4, com.android.compose.layout.ContainerConfig r5, com.android.compose.layout.ContainerLayout r6, androidx.compose.foundation.layout.WindowInsets r7, androidx.compose.runtime.Composer r8, int r9, int r10) {
        /*
            r10 = r10 & 4
            if (r10 == 0) goto L8
            androidx.compose.foundation.layout.WindowInsets r7 = androidx.compose.foundation.layout.WindowInsetsKt.WindowInsets()
        L8:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L17
            r10 = -1
            java.lang.String r0 = "com.android.compose.layout.containerize (Containerize.kt:73)"
            r1 = -169996764(0xfffffffff5de0e24, float:-5.629769E32)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r10, r0)
        L17:
            r10 = r9 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 ^ 3072(0xc00, float:4.305E-42)
            r0 = 2048(0x800, float:2.87E-42)
            r1 = 0
            r2 = 1
            if (r10 <= r0) goto L27
            boolean r10 = r8.changed(r7)
            if (r10 != 0) goto L2b
        L27:
            r10 = r9 & 3072(0xc00, float:4.305E-42)
            if (r10 != r0) goto L2d
        L2b:
            r10 = r2
            goto L2e
        L2d:
            r10 = r1
        L2e:
            r0 = r9 & 112(0x70, float:1.57E-43)
            r0 = r0 ^ 48
            r3 = 32
            if (r0 <= r3) goto L3c
            boolean r0 = r8.changed(r5)
            if (r0 != 0) goto L40
        L3c:
            r0 = r9 & 48
            if (r0 != r3) goto L42
        L40:
            r0 = r2
            goto L43
        L42:
            r0 = r1
        L43:
            r10 = r10 | r0
            r0 = r9 & 896(0x380, float:1.256E-42)
            r0 = r0 ^ 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r0 <= r3) goto L56
            int r0 = r6.ordinal()
            boolean r0 = r8.changed(r0)
            if (r0 != 0) goto L5a
        L56:
            r9 = r9 & 384(0x180, float:5.38E-43)
            if (r9 != r3) goto L5b
        L5a:
            r1 = r2
        L5b:
            r9 = r10 | r1
            java.lang.Object r10 = r8.rememberedValue()
            if (r9 != 0) goto L6b
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L7c
        L6b:
            com.android.compose.layout.ContainerizeKt$$ExternalSyntheticLambda0 r10 = new com.android.compose.layout.ContainerizeKt$$ExternalSyntheticLambda0
            r10.<init>()
            r10.f$0 = r7
            r10.f$1 = r5
            r10.f$2 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r10)
        L7c:
            kotlin.jvm.functions.Function3 r10 = (kotlin.jvm.functions.Function3) r10
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.layout.LayoutModifierKt.layout(r4, r10)
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.layout.WindowInsetsPaddingKt.consumeWindowInsets(r4, r7)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L8f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.layout.ContainerizeKt.containerize(androidx.compose.ui.Modifier, com.android.compose.layout.ContainerConfig, com.android.compose.layout.ContainerLayout, androidx.compose.foundation.layout.WindowInsets, androidx.compose.runtime.Composer, int, int):androidx.compose.ui.Modifier");
    }
}
