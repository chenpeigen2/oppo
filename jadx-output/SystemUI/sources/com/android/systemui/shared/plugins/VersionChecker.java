package com.android.systemui.shared.plugins;

import com.android.systemui.plugins.Plugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface VersionChecker {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Impl implements VersionChecker {
        @Override // com.android.systemui.shared.plugins.VersionChecker
        public <T extends Plugin> boolean checkVersion(Class<T> cls, Class<T> cls2, Plugin plugin) {
            VersionInfo versionInfo = new VersionInfo((Class<?>) cls2);
            VersionInfo versionInfo2 = new VersionInfo((Class<?>) cls);
            if (!versionInfo2.getHasVersionInfo()) {
                return plugin == null || plugin.getVersion() == versionInfo.getDefaultVersion();
            }
            versionInfo.checkVersion(versionInfo2);
            return true;
        }

        @Override // com.android.systemui.shared.plugins.VersionChecker
        public <T extends Plugin> VersionInfo getVersionInfo(Class<T> cls) {
            VersionInfo versionInfo = new VersionInfo((Class<?>) cls);
            if (versionInfo.getHasVersionInfo()) {
                return versionInfo;
            }
            return null;
        }
    }

    <T extends Plugin> boolean checkVersion(Class<T> cls, Class<T> cls2, Plugin plugin);

    <T extends Plugin> VersionInfo getVersionInfo(Class<T> cls);
}
