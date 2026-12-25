package com.oplus.systemui.common.settings.search;

import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SettingsSearchProxyManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SettingsSearchProxyManager";
    private static volatile SettingsSearchProxyManager sInstance;
    private final ArrayList<AbsSettingsSearchProxy> mProxies = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SettingsSearchProxyManager getInstance() {
            if (SettingsSearchProxyManager.sInstance == null) {
                synchronized (SettingsSearchProxyManager.class) {
                    if (SettingsSearchProxyManager.sInstance == null) {
                        SettingsSearchProxyManager.sInstance = new SettingsSearchProxyManager();
                    }
                }
            }
            SettingsSearchProxyManager settingsSearchProxyManager = SettingsSearchProxyManager.sInstance;
            settingsSearchProxyManager.getClass();
            return settingsSearchProxyManager;
        }
    }

    public final int getDataSize() {
        return this.mProxies.size();
    }

    public final List<AbsSettingsSearchProxy> getProxies() {
        return this.mProxies;
    }

    public final AbsSettingsSearchProxy getProxy(int i) {
        if (this.mProxies.get(i) == null) {
            return null;
        }
        Status$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final void init(ArrayList<AbsSettingsSearchProxy> arrayList) {
        this.mProxies.addAll(arrayList);
    }
}
