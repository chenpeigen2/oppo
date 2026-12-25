package com.oplus.backup.sdk.common.load;

import com.oplus.backup.sdk.common.plugin.BRPluginConfig;
import com.oplus.backup.sdk.common.utils.BRLog;
import java.util.HashMap;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BRPluginLoader {
    public HashMap mPluginMap;

    public static Class findClass(BRPluginConfig bRPluginConfig, ClassLoader classLoader, int i) throws ClassNotFoundException {
        Class<?> clsLoadClass = null;
        try {
            String[] pluginClass = bRPluginConfig.getPluginClass();
            if (pluginClass != null && pluginClass.length > i) {
                clsLoadClass = classLoader.loadClass(pluginClass[i]);
            }
        } catch (ClassNotFoundException e) {
            BRLog.e("BRPluginLoader", "findClass, e =" + e.getMessage());
        }
        if (clsLoadClass != null) {
            BRLog.d("BRPluginLoader", "findClass success:");
        } else {
            BRLog.d("BRPluginLoader", "findClass failed:");
        }
        return clsLoadClass;
    }

    public BRPluginConfig[] getLoadedPlugins() {
        Set setKeySet = this.mPluginMap.keySet();
        if (setKeySet == null || setKeySet.size() <= 0) {
            return null;
        }
        return (BRPluginConfig[]) setKeySet.toArray(new BRPluginConfig[0]);
    }

    public void getLocalPlugin() {
    }
}
