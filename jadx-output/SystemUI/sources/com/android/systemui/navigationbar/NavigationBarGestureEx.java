package com.android.systemui.navigationbar;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Display;
import android.view.ViewConfiguration;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.plugins.FalsingManager;
import com.oplusos.systemui.common.observer.IObserverListener;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class NavigationBarGestureEx {
    public SideGestureConfigurationEx createSideGestureConfiguration(Context context, Rect rect, int i) {
        return new SideGestureConfigurationEx();
    }

    public SideGestureDetectorEx createSideGestureDetector(Context context, Display display, List<ComponentName> list, Executor executor, LauncherProxyService launcherProxyService, FalsingManager falsingManager, Handler handler, ViewConfiguration viewConfiguration, SideGestureConfigurationEx sideGestureConfigurationEx) {
        return new SideGestureDetectorEx();
    }

    public SideGestureViewManagerEx createSideGestureViewManager(Context context, Display display, SideGestureConfigurationEx sideGestureConfigurationEx) {
        return new SideGestureViewManagerEx();
    }

    public Handler getGestureUIHandler() {
        return new Handler();
    }

    public HandlerThread getGestureUiThread() {
        return new HandlerThread("unKnow");
    }

    public Rect getScreenRect(Context context) {
        return new Rect();
    }

    public void initSideGestureManager(Context context) {
    }

    public boolean isTablet(Context context) {
        return false;
    }

    public boolean oplusAllowSystemGestureIgnoringBarVisibility() {
        return false;
    }

    public void refreshNavBarIcons(int i) {
    }

    public void registerGameModeListener(IObserverListener iObserverListener) {
    }

    public void unRegisterGameModeListener(IObserverListener iObserverListener) {
    }

    public void updateOplusFlagAllowBackGestureIgnoreVisibility(int i) {
    }
}
