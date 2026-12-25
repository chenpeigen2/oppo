package com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic;

import android.content.Context;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.Dependency;
import com.oplus.systemui.keyguard.pluginer.ForeignPackage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PictorialPluginManager {
    public static final Companion Companion = new Companion();
    private static final String PICTORIAL_DYNAMIC_URI_KEY = "uri_lockstyle";
    private static final String TAG = "KeyguardPluginManager";
    private static final String UIENGINE_CTRL_CLASS = "com.oplus.uiengine.ctrl.EngineKeyguardCtrl";
    private static final String UIENGINE_PACKAGE = "com.oplus.uiengine";
    private final Context mContext;
    private ForeignPackage mForeignPackage;
    private Class<?> mKeyguardCtrlClass;
    private KeyguardUpdateMonitorCallback mPlugInCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PictorialPluginManager(Context context) {
        this.mContext = context;
    }

    public final void clearKeyguardPlugIn() {
        if (this.mPlugInCallback != null) {
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).removeCallback(this.mPlugInCallback);
            this.mPlugInCallback = null;
        }
    }

    public final Context getMContext() {
        return this.mContext;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        if (r9.mKeyguardCtrlClass != null) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.keyguard.base.OplusKeyguardCtrl loadKeyguard(com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic.PictorialEngineContainerController r10) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic.PictorialPluginManager.loadKeyguard(com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic.PictorialEngineContainerController):com.android.keyguard.base.OplusKeyguardCtrl");
    }
}
