package androidx.compose.material3;

import androidx.compose.ui.platform.PlatformTextInputInterceptor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SearchBarKt$DisableSoftKeyboard$1$1 implements PlatformTextInputInterceptor {
    public static final SearchBarKt$DisableSoftKeyboard$1$1 INSTANCE = new SearchBarKt$DisableSoftKeyboard$1$1();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.platform.PlatformTextInputInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object interceptStartInputMethod(androidx.compose.ui.platform.PlatformTextInputMethodRequest r3, androidx.compose.ui.platform.PlatformTextInputSession r4, kotlin.coroutines.Continuation r5) {
        /*
            r2 = this;
            boolean r3 = r5 instanceof androidx.compose.material3.SearchBarKt$DisableSoftKeyboard$1$1$interceptStartInputMethod$1
            if (r3 == 0) goto L13
            r3 = r5
            androidx.compose.material3.SearchBarKt$DisableSoftKeyboard$1$1$interceptStartInputMethod$1 r3 = (androidx.compose.material3.SearchBarKt$DisableSoftKeyboard$1$1$interceptStartInputMethod$1) r3
            int r4 = r3.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r4 & r0
            if (r1 == 0) goto L13
            int r4 = r4 - r0
            r3.label = r4
            goto L18
        L13:
            androidx.compose.material3.SearchBarKt$DisableSoftKeyboard$1$1$interceptStartInputMethod$1 r3 = new androidx.compose.material3.SearchBarKt$DisableSoftKeyboard$1$1$interceptStartInputMethod$1
            r3.<init>(r2, r5)
        L18:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r0 = 0
            r1 = 1
            if (r5 == 0) goto L30
            if (r5 == r1) goto L2c
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r2)
            return r0
        L2c:
            kotlin.ResultKt.throwOnFailure(r2)
            goto L3c
        L30:
            kotlin.ResultKt.throwOnFailure(r2)
            r3.label = r1
            java.lang.Object r2 = kotlinx.coroutines.DelayKt.awaitCancellation(r3)
            if (r2 != r4) goto L3c
            return r4
        L3c:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBarKt$DisableSoftKeyboard$1$1.interceptStartInputMethod(androidx.compose.ui.platform.PlatformTextInputMethodRequest, androidx.compose.ui.platform.PlatformTextInputSession, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
