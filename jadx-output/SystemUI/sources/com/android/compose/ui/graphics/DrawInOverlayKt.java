package com.android.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DrawInOverlayKt {
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FullScreenComposeViewInOverlay(android.view.ViewGroupOverlay r18, kotlin.jvm.functions.Function1 r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.ui.graphics.DrawInOverlayKt.FullScreenComposeViewInOverlay(android.view.ViewGroupOverlay, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.Modifier drawInOverlay(androidx.compose.ui.Modifier r5, androidx.compose.runtime.Composer r6, int r7) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "com.android.compose.ui.graphics.drawInOverlay (DrawInOverlay.kt:42)"
            r2 = -294285675(0xffffffffee758e95, float:-1.899905E28)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r7, r0, r1)
        Lf:
            java.lang.Object r7 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r0.getEmpty()
            if (r7 != r1) goto L23
            com.android.compose.ui.graphics.ContainerState r7 = new com.android.compose.ui.graphics.ContainerState
            r7.<init>()
            r6.updateRememberedValue(r7)
        L23:
            com.android.compose.ui.graphics.ContainerState r7 = (com.android.compose.ui.graphics.ContainerState) r7
            boolean r1 = r6.changedInstance(r7)
            java.lang.Object r2 = r6.rememberedValue()
            if (r1 != 0) goto L35
            java.lang.Object r1 = r0.getEmpty()
            if (r2 != r1) goto L42
        L35:
            com.android.compose.ui.graphics.DrawInOverlayKt$$ExternalSyntheticLambda0 r2 = new com.android.compose.ui.graphics.DrawInOverlayKt$$ExternalSyntheticLambda0
            r2.<init>()
            r2.f$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r2)
        L42:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1 = 0
            r3 = 1
            r4 = 0
            FullScreenComposeViewInOverlay(r4, r2, r6, r1, r3)
            java.lang.Object r1 = r6.rememberedValue()
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L5c
            androidx.compose.material3.EnterAlwaysScrollBehavior$$ExternalSyntheticLambda0 r1 = new androidx.compose.material3.EnterAlwaysScrollBehavior$$ExternalSyntheticLambda0
            r1.<init>()
            r6.updateRememberedValue(r1)
        L5c:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.Modifier r5 = com.android.compose.ui.graphics.DrawInContainerKt.drawInContainer$default(r5, r7, r1)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L6b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.ui.graphics.DrawInOverlayKt.drawInOverlay(androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):androidx.compose.ui.Modifier");
    }
}
