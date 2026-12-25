package com.android.systemui.communal.widgets;

import android.os.DeadObjectException;
import android.os.TransactionTooLargeException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ExceptionExtKt {
    public static final boolean isBinderSizeError(Throwable th) {
        Throwable cause;
        return (th instanceof TransactionTooLargeException) || (th instanceof DeadObjectException) || ((cause = th.getCause()) != null && isBinderSizeError(cause));
    }
}
