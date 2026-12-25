package com.android.systemui.kairos.internal.util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HashStringKt {
    public static final String getHashString(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }
}
