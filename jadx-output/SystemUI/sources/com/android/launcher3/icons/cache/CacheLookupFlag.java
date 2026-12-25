package com.android.launcher3.icons.cache;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CacheLookupFlag {
    public static final Companion Companion = new Companion();
    public static final CacheLookupFlag DEFAULT_LOOKUP_FLAG;
    private static final CacheLookupFlag[] flagCache;
    public final int flag;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    static {
        CacheLookupFlag[] cacheLookupFlagArr = new CacheLookupFlag[16];
        for (int i = 0; i < 16; i++) {
            cacheLookupFlagArr[i] = new CacheLookupFlag(i);
        }
        flagCache = cacheLookupFlagArr;
        DEFAULT_LOOKUP_FLAG = new CacheLookupFlag(0);
    }

    public CacheLookupFlag(int i) {
        this.flag = i;
    }

    public final CacheLookupFlag copy(int i) {
        return new CacheLookupFlag(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CacheLookupFlag) && this.flag == ((CacheLookupFlag) obj).flag;
    }

    public final boolean hasFlag(int i) {
        return (this.flag & i) != 0;
    }

    public final int hashCode() {
        return Integer.hashCode(this.flag);
    }

    public final boolean isVisuallyLessThan(CacheLookupFlag cacheLookupFlag) {
        if (!hasFlag(1) || cacheLookupFlag.hasFlag(1)) {
            return !hasFlag(8) && cacheLookupFlag.hasFlag(8);
        }
        return true;
    }

    public String toString() {
        return ActionsConstraints$$ExternalSyntheticOutline0.m(this.flag, "CacheLookupFlag(flag=", ")");
    }

    public final CacheLookupFlag updateMask(int i, boolean z) {
        int i2 = this.flag;
        return z ? flagCache[i2 | i] : flagCache[i2 & (~i)];
    }

    public final CacheLookupFlag withSkipAddToMemCache() {
        return withSkipAddToMemCache(true);
    }

    public final CacheLookupFlag withThemeIcon(boolean z) {
        return updateMask(8, z);
    }

    public final CacheLookupFlag withUseLowRes() {
        return withUseLowRes(true);
    }

    public final CacheLookupFlag withUsePackageIcon() {
        return withUsePackageIcon(true);
    }

    public final CacheLookupFlag withSkipAddToMemCache(boolean z) {
        return updateMask(4, z);
    }

    public final CacheLookupFlag withUseLowRes(boolean z) {
        return updateMask(1, z);
    }

    public final CacheLookupFlag withUsePackageIcon(boolean z) {
        return updateMask(2, z);
    }

    public final CacheLookupFlag withThemeIcon() {
        return withThemeIcon(true);
    }
}
