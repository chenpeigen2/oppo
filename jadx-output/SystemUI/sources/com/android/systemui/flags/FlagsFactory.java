package com.android.systemui.flags;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FlagsFactory {
    public static final FlagsFactory INSTANCE = new FlagsFactory();
    private static final Map<String, Flag> flagMap = new LinkedHashMap();

    public final Map<String, Flag> getKnownFlags() {
        Map<String, Flag> map = flagMap;
        map.containsKey(Flags.NULL_FLAG.getName());
        return map;
    }

    public final ReleasedFlag releasedFlag(String str, String str2) {
        ReleasedFlag releasedFlag = new ReleasedFlag(str, str2, false);
        flagMap.put(str, releasedFlag);
        return releasedFlag;
    }

    public final ResourceBooleanFlag resourceBooleanFlag(int i, String str, String str2) {
        ResourceBooleanFlag resourceBooleanFlag = new ResourceBooleanFlag(str, str2, i);
        flagMap.put(str, resourceBooleanFlag);
        return resourceBooleanFlag;
    }

    public final SysPropBooleanFlag sysPropBooleanFlag(String str, String str2, boolean z) {
        SysPropBooleanFlag sysPropBooleanFlag = new SysPropBooleanFlag(str, str2, z);
        flagMap.put(str, sysPropBooleanFlag);
        return sysPropBooleanFlag;
    }

    public final UnreleasedFlag unreleasedFlag(String str, String str2, boolean z) {
        return new UnreleasedFlag(str, str2, false, false);
    }
}
