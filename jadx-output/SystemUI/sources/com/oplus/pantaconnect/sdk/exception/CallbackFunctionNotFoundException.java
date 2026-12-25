package com.oplus.pantaconnect.sdk.exception;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CallbackFunctionNotFoundException extends DiscoveryException {
    public /* synthetic */ CallbackFunctionNotFoundException(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? SdkError.CALLBACK_FUNCTION_NOT_FOUND.getCode() : i, (i2 & 2) != 0 ? SdkError.CALLBACK_FUNCTION_NOT_FOUND.getMsg() : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CallbackFunctionNotFoundException() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public CallbackFunctionNotFoundException(int i, String str) {
        super(i, str);
    }
}
