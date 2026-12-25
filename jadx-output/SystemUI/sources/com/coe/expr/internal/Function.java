package com.coe.expr.internal;

import java.math.BigDecimal;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class Function {
    public abstract BigDecimal call(List<? extends BigDecimal> list);
}
