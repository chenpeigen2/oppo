package com.oplus.posteffect.contract;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BaseContractKt {
    public static final String getIndexedDataKey(String str, int i) {
        if (i == 0) {
            return str;
        }
        return str + '[' + i + ']';
    }
}
