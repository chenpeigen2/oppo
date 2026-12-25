package com.android.compose.animation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ExpandableControllerKt {
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* renamed from: rememberExpandableController-ARWlkTg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.compose.animation.ExpandableController m4848rememberExpandableControllerARWlkTg(long r9, androidx.compose.ui.graphics.Shape r11, long r12, androidx.compose.foundation.BorderStroke r14, com.android.systemui.animation.ComposableControllerFactory r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
        /*
            r6 = r16
            r0 = r17
            r1 = r18 & 4
            if (r1 == 0) goto Le
            r12 = r0 & 14
            long r12 = androidx.compose.material3.ColorSchemeKt.m1205contentColorForek8zF_U(r9, r6, r12)
        Le:
            r2 = r12
            r12 = r18 & 8
            r13 = 0
            if (r12 == 0) goto L16
            r4 = r13
            goto L17
        L16:
            r4 = r14
        L17:
            r12 = r18 & 16
            if (r12 == 0) goto L1d
            r5 = r13
            goto L1e
        L1d:
            r5 = r15
        L1e:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L2d
            r12 = -1
            java.lang.String r13 = "com.android.compose.animation.rememberExpandableController (ExpandableController.kt:110)"
            r1 = 88731891(0x549f0f3, float:9.49523E-36)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r0, r12, r13)
        L2d:
            r12 = r0 & 14
            r12 = r12 ^ 6
            r13 = 4
            if (r12 <= r13) goto L3a
            boolean r12 = r6.changed(r9)
            if (r12 != 0) goto L3e
        L3a:
            r12 = r0 & 6
            if (r12 != r13) goto L40
        L3e:
            r12 = 1
            goto L41
        L40:
            r12 = 0
        L41:
            java.lang.Object r13 = r6.rememberedValue()
            if (r12 != 0) goto L4f
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r13 != r12) goto L5c
        L4f:
            com.android.compose.animation.ExpandableControllerKt$rememberExpandableController$1$1 r13 = new com.android.compose.animation.ExpandableControllerKt$rememberExpandableController$1$1
            r13.<init>()
            r13.$color = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r13)
        L5c:
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            r9 = 65520(0xfff0, float:9.1813E-41)
            r7 = r0 & r9
            r8 = 0
            r1 = r11
            r0 = r13
            com.android.compose.animation.ExpandableController r9 = m4849rememberExpandableControllerT042LqI(r0, r1, r2, r4, r5, r6, r7, r8)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L73
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L73:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.ExpandableControllerKt.m4848rememberExpandableControllerARWlkTg(long, androidx.compose.ui.graphics.Shape, long, androidx.compose.foundation.BorderStroke, com.android.systemui.animation.ComposableControllerFactory, androidx.compose.runtime.Composer, int, int):com.android.compose.animation.ExpandableController");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0 A[PHI: r8
  0x00b0: PHI (r8v8 androidx.compose.ui.graphics.Shape) = (r8v6 androidx.compose.ui.graphics.Shape), (r8v9 androidx.compose.ui.graphics.Shape) binds: [B:45:0x00ae, B:41:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0137  */
    /* renamed from: rememberExpandableController-T042LqI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.compose.animation.ExpandableController m4849rememberExpandableControllerT042LqI(kotlin.jvm.functions.Function0 r17, androidx.compose.ui.graphics.Shape r18, long r19, androidx.compose.foundation.BorderStroke r21, com.android.systemui.animation.ComposableControllerFactory r22, androidx.compose.runtime.Composer r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.ExpandableControllerKt.m4849rememberExpandableControllerT042LqI(kotlin.jvm.functions.Function0, androidx.compose.ui.graphics.Shape, long, androidx.compose.foundation.BorderStroke, com.android.systemui.animation.ComposableControllerFactory, androidx.compose.runtime.Composer, int, int):com.android.compose.animation.ExpandableController");
    }
}
