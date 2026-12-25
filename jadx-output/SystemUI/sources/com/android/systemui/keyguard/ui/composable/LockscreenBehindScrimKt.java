package com.android.systemui.keyguard.ui.composable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class LockscreenBehindScrimKt {
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LockscreenBehindScrim(com.android.systemui.keyguard.ui.viewmodel.LockscreenBehindScrimViewModel r11, androidx.compose.ui.Modifier r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
        /*
            r0 = -1566070132(0xffffffffa2a7aa8c, float:-4.5446014E-18)
            androidx.compose.runtime.Composer r6 = r13.startRestartGroup(r0)
            r13 = r14 & 6
            if (r13 != 0) goto L16
            boolean r13 = r6.changed(r11)
            if (r13 == 0) goto L13
            r13 = 4
            goto L14
        L13:
            r13 = 2
        L14:
            r13 = r13 | r14
            goto L17
        L16:
            r13 = r14
        L17:
            r1 = r15 & 2
            if (r1 == 0) goto L1e
            r13 = r13 | 48
            goto L2e
        L1e:
            r2 = r14 & 48
            if (r2 != 0) goto L2e
            boolean r2 = r6.changed(r12)
            if (r2 == 0) goto L2b
            r2 = 32
            goto L2d
        L2b:
            r2 = 16
        L2d:
            r13 = r13 | r2
        L2e:
            r2 = r13 & 19
            r3 = 18
            r9 = 0
            r10 = 1
            if (r2 == r3) goto L38
            r2 = r10
            goto L39
        L38:
            r2 = r9
        L39:
            r3 = r13 & 1
            boolean r2 = r6.shouldExecute(r2, r3)
            if (r2 == 0) goto Lcb
            if (r1 == 0) goto L45
            androidx.compose.ui.Modifier$Companion r12 = androidx.compose.ui.Modifier.Companion
        L45:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L51
            r1 = -1
            java.lang.String r2 = "com.android.systemui.keyguard.ui.composable.LockscreenBehindScrim (LockscreenBehindScrim.kt:34)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r13, r1, r2)
        L51:
            boolean r13 = r11.isVisible()
            if (r13 != 0) goto L7a
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L60
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L60:
            androidx.compose.runtime.ScopeUpdateScope r13 = r6.endRestartGroup()
            if (r13 == 0) goto Lda
            com.android.systemui.keyguard.ui.composable.LockscreenBehindScrimKt$$ExternalSyntheticLambda0 r0 = new com.android.systemui.keyguard.ui.composable.LockscreenBehindScrimKt$$ExternalSyntheticLambda0
            r0.<init>(r9)
        L6b:
            r0.f$0 = r11
            r0.f$1 = r12
            r0.f$2 = r14
            r0.f$3 = r15
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateScope(r0)
            return
        L7a:
            float r1 = r11.getAlpha()
            r7 = 0
            r8 = 30
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            androidx.compose.runtime.State r13 = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 0
            r1 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r12, r0, r10, r1)
            boolean r1 = r6.changed(r13)
            java.lang.Object r2 = r6.rememberedValue()
            if (r1 != 0) goto La1
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto Lae
        La1:
            com.android.systemui.keyguard.ui.composable.LockscreenBehindScrimKt$$ExternalSyntheticLambda1 r2 = new com.android.systemui.keyguard.ui.composable.LockscreenBehindScrimKt$$ExternalSyntheticLambda1
            r2.<init>()
            r2.f$0 = r13
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r2)
        Lae:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier r13 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r0, r2)
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3018getBlack0d7_KjU()
            androidx.compose.ui.Modifier r13 = androidx.compose.foundation.BackgroundKt.m139backgroundbw27NRU$default(r13, r0)
            androidx.compose.foundation.layout.BoxKt.Box(r13, r6, r9)
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto Lce
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lce
        Lcb:
            r6.skipToGroupEnd()
        Lce:
            androidx.compose.runtime.ScopeUpdateScope r13 = r6.endRestartGroup()
            if (r13 == 0) goto Lda
            com.android.systemui.keyguard.ui.composable.LockscreenBehindScrimKt$$ExternalSyntheticLambda0 r0 = new com.android.systemui.keyguard.ui.composable.LockscreenBehindScrimKt$$ExternalSyntheticLambda0
            r0.<init>(r10)
            goto L6b
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.LockscreenBehindScrimKt.LockscreenBehindScrim(com.android.systemui.keyguard.ui.viewmodel.LockscreenBehindScrimViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }
}
