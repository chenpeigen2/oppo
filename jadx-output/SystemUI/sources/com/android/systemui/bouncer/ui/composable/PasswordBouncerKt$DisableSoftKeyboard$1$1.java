package com.android.systemui.bouncer.ui.composable;

import androidx.compose.ui.platform.PlatformTextInputInterceptor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PasswordBouncerKt$DisableSoftKeyboard$1$1 implements PlatformTextInputInterceptor {
    public /* synthetic */ boolean $disabled;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
    
        if (kotlinx.coroutines.DelayKt.awaitCancellation(r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        if (r8.startInputMethod(r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.platform.PlatformTextInputInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object interceptStartInputMethod(androidx.compose.ui.platform.PlatformTextInputMethodRequest r7, androidx.compose.ui.platform.PlatformTextInputSession r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$DisableSoftKeyboard$1$1$interceptStartInputMethod$1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$DisableSoftKeyboard$1$1$interceptStartInputMethod$1 r0 = (com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$DisableSoftKeyboard$1$1$interceptStartInputMethod$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$DisableSoftKeyboard$1$1$interceptStartInputMethod$1 r0 = new com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$DisableSoftKeyboard$1$1$interceptStartInputMethod$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L2f
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L2f:
            java.lang.Object r6 = r0.L$1
            androidx.compose.ui.platform.PlatformTextInputSession r6 = (androidx.compose.ui.platform.PlatformTextInputSession) r6
            java.lang.Object r6 = r0.L$0
            androidx.compose.ui.platform.PlatformTextInputMethodRequest r6 = (androidx.compose.ui.platform.PlatformTextInputMethodRequest) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7c
        L3b:
            java.lang.Object r6 = r0.L$1
            androidx.compose.ui.platform.PlatformTextInputSession r6 = (androidx.compose.ui.platform.PlatformTextInputSession) r6
            java.lang.Object r6 = r0.L$0
            androidx.compose.ui.platform.PlatformTextInputMethodRequest r6 = (androidx.compose.ui.platform.PlatformTextInputMethodRequest) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L63
        L47:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r6 = r6.$disabled
            if (r6 == 0) goto L67
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r6
            r0.label = r5
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            if (r6 != r1) goto L63
            goto L7b
        L63:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        L67:
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r6 = r8.startInputMethod(r7, r0)
            if (r6 != r1) goto L7c
        L7b:
            return r1
        L7c:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$DisableSoftKeyboard$1$1.interceptStartInputMethod(androidx.compose.ui.platform.PlatformTextInputMethodRequest, androidx.compose.ui.platform.PlatformTextInputSession, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
