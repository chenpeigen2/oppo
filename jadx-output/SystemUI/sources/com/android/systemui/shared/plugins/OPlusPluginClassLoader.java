package com.android.systemui.shared.plugins;

import android.os.SystemProperties;
import android.util.Log;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import dalvik.system.PathClassLoader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OPlusPluginClassLoader extends PathClassLoader {
    public static final boolean DEBUG = SystemProperties.getBoolean("persist.debug.sysui_plugin", false);
    public ClassLoader mBase;
    public String[] mPackages;

    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z) {
        Class clsLoadClass;
        for (String str2 : this.mPackages) {
            if (str.startsWith(str2)) {
                if (DEBUG) {
                    Log.d("PluginClassLoader", "base loader load ".concat(str));
                }
                return this.mBase.loadClass(str);
            }
        }
        try {
            clsLoadClass = super.loadClass(str, z);
        } catch (ClassNotFoundException unused) {
            clsLoadClass = null;
        }
        if (clsLoadClass != null) {
            if (DEBUG) {
                Fragment$5$$ExternalSyntheticOutline0.m("plugin loader load ", str, "PluginClassLoader");
            }
            return clsLoadClass;
        }
        if (DEBUG) {
            Fragment$5$$ExternalSyntheticOutline0.m("plugin retry base loader ", str, "PluginClassLoader");
        }
        return this.mBase.loadClass(str);
    }
}
