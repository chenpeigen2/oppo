package com.oplus.pantaconnect.sdk.exception;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MethodInvokeNullPointException extends InnerException {
    public /* synthetic */ MethodInvokeNullPointException(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? SdkError.METHOD_INVOKE_NULL_POINT.getCode() : i, (i2 & 2) != 0 ? SdkError.METHOD_INVOKE_NULL_POINT.getMsg() : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MethodInvokeNullPointException() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public MethodInvokeNullPointException(int i, String str) {
        super(i, str);
    }
}
