package com.android.launcher3.icons;

import com.android.launcher3.icons.cache.CacheLookupFlag;
import com.android.launcher3.icons.cache.CachingLogic;
import com.android.launcher3.util.ComponentKey;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SourceHint {
    private final String freshnessId;
    private final ComponentKey key;
    private final CachingLogic logic;
    private final CacheLookupFlag lookupFlag;

    public SourceHint(ComponentKey componentKey, CachingLogic cachingLogic, String str, CacheLookupFlag cacheLookupFlag) {
        this.freshnessId = str;
        this.lookupFlag = cacheLookupFlag;
    }

    public final ComponentKey component1() {
        return null;
    }

    public final CachingLogic component2() {
        return null;
    }

    public final String component3() {
        return this.freshnessId;
    }

    public final CacheLookupFlag component4() {
        return this.lookupFlag;
    }

    public final SourceHint copy(ComponentKey componentKey, CachingLogic cachingLogic, String str, CacheLookupFlag cacheLookupFlag) {
        return new SourceHint(componentKey, cachingLogic, str, cacheLookupFlag);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SourceHint)) {
            return false;
        }
        SourceHint sourceHint = (SourceHint) obj;
        return Intrinsics.areEqual(this.freshnessId, sourceHint.freshnessId) && Intrinsics.areEqual(this.lookupFlag, sourceHint.lookupFlag);
    }

    public final String getFreshnessId() {
        return this.freshnessId;
    }

    public final ComponentKey getKey() {
        return null;
    }

    public final CachingLogic getLogic() {
        return null;
    }

    public final CacheLookupFlag getLookupFlag() {
        return this.lookupFlag;
    }

    public final int hashCode() {
        throw null;
    }

    public String toString() {
        return "SourceHint(key=null, logic=null, freshnessId=" + this.freshnessId + ", lookupFlag=" + this.lookupFlag + ")";
    }
}
