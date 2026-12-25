package com.coe.expr.internal;

import com.coe.expr.ExpressionException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ScannerKt {
    public static final void access$invalidToken(char c) {
        throw new ExpressionException("Invalid token '" + c + '\'');
    }
}
