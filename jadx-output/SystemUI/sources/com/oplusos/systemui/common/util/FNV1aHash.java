package com.oplusos.systemui.common.util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FNV1aHash {
    public static final FNV1aHash INSTANCE = new FNV1aHash();

    public final long hash(String str) {
        long jCharAt = -3750763034362895579L;
        for (int i = 0; i < str.length(); i++) {
            jCharAt = (jCharAt ^ str.charAt(i)) * 1099511628211L;
        }
        return jCharAt;
    }
}
