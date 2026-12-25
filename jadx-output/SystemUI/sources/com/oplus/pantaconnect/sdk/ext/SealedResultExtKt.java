package com.oplus.pantaconnect.sdk.ext;

import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.exception.ServerRemoteException;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SealedResultExtKt {
    public static final /* synthetic */ <T> T getOrThrow(SealedResult sealedResult, Function1 function1) throws ServerRemoteException {
        if (sealedResult.getResultCode() == ResultCode.SUCCESS) {
            return (T) function1.invoke(sealedResult);
        }
        throw new ServerRemoteException(sealedResult.getErrorCode().getNumber(), sealedResult.getMessage());
    }
}
