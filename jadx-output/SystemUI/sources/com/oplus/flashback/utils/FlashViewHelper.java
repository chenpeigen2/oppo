package com.oplus.flashback.utils;

import android.os.Bundle;
import com.oplus.flashback.manager.ConfigurationManager;
import com.oplus.flashback.manager.ConfigurationManager$$ExternalSyntheticOutline0;
import com.oplus.util.OplusCommonConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FlashViewHelper {
    public static final List KEEP_ALIVE_BLACK_LIST;
    public static final HashMap mAppKeepAliveMap = new HashMap();

    static {
        ArrayList arrayList = new ArrayList();
        KEEP_ALIVE_BLACK_LIST = arrayList;
        arrayList.add(ConfigurationManager.PACKAGENAME_MEITUAN);
        arrayList.add(ConfigurationManager.PACKAGENAME_MINIMAP);
    }

    public static void setAppKeepAlive(String str, boolean z) {
        try {
            HashMap map = mAppKeepAliveMap;
            synchronized (map) {
                try {
                    Integer num = (Integer) map.get(str);
                    LogUtils.d("FlashViewHelper", "setAppKeepAlive packageName: " + str + ", isKeepAlive: " + z + " count : " + num);
                    if (!z) {
                        LogUtils.d("FlashViewHelper", "setAppKeepAlive to disable keep packageName: " + str);
                        map.remove(str);
                        setAppKeepAliveInternal(str, false);
                    } else if (num == null || num.intValue() <= 0) {
                        map.put(str, 1);
                        setAppKeepAliveInternal(str, true);
                    } else {
                        map.put(str, Integer.valueOf(num.intValue() + 1));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("setAppKeepAlive e="), "FlashViewHelper");
        }
    }

    public static void setAppKeepAliveInternal(String str, boolean z) {
        try {
            LogUtils.d("FlashViewHelper", "setAppKeepAliveInternal packageName: " + str + ", isKeepAlive: " + z);
            Bundle bundle = new Bundle();
            bundle.putString("pkgName", str);
            bundle.putBoolean("keepAlive", z);
            OplusCommonConfig.getInstance().putConfigInfo("hans_airview_keep_alive", bundle, 1);
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("setAppKeepAliveInternal e="), "FlashViewHelper");
        }
    }
}
