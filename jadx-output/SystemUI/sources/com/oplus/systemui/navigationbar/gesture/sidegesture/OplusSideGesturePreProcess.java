package com.oplus.systemui.navigationbar.gesture.sidegesture;

import android.content.Context;
import android.util.Log;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.navigationbar.appsettings.OplusDisableGesturesAppSettingsHandler;
import com.oplus.systemui.navigationbar.gesture.NavBarOpenPlatformCustomize;
import com.oplus.systemui.navigationbar.gesture.manager.OplusNavigationBarManager;
import com.oplus.systemui.navigationbar.observer.NavStateObserver;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSideGesturePreProcess {
    public static final OplusSideGesturePreProcess INSTANCE = new OplusSideGesturePreProcess();

    public static final boolean checkSideGesture(Context context, int i, boolean z) {
        OplusNavigationBarManager.getInstance().setSideGestureDetectToView(false);
        OplusDisableGesturesAppSettingsHandler oplusDisableGesturesAppSettingsHandler = (OplusDisableGesturesAppSettingsHandler) DependencyEx.sDependency.getDependency(OplusDisableGesturesAppSettingsHandler.class);
        if ((oplusDisableGesturesAppSettingsHandler.getCurrentFlag() & 16) != 0 || (oplusDisableGesturesAppSettingsHandler.getCurrentFlag() & 2) != 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "NoBackGesture-->disable side gesture because disable flag");
            }
            OplusNavigationBarManager.getInstance().setSideGestureDetectToView(true);
            return false;
        }
        if (NavBarOpenPlatformCustomize.Companion.getInstance(context).isNavigationBarDisabled) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "NoBackGesture-->NavigationBar is disabled by customized API");
            }
            OplusNavigationBarManager.getInstance().setSideGestureDetectToView(true);
            return false;
        }
        if (NavStateObserver.INSTANCE.getNavState() != 2) {
            if (i >= 0) {
                return true;
            }
            OplusNavigationBarManager.getInstance().setSideGestureDetectToView(true);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "NoBackGesture-->disable side gesture because point is not side gesture range");
            }
        }
        return false;
    }
}
