package com.oplusos.systemui.common.viewholder;

import com.oplusos.systemui.common.util.FNV1aHash;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class GridViewHolderKt {
    public static final long toUniqueLong(String str) {
        return FNV1aHash.INSTANCE.hash(str);
    }
}
