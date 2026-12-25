package com.oplus.systemui.navigationbar.observer;

import android.content.Context;
import android.net.Uri;
import com.android.systemui.DependencyEx;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NavGestureProcessObserver extends AbstractObserver {
    public static final Companion Companion = new Companion();
    private static volatile NavGestureProcessObserver sInstance;
    private String navGestureGear = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final NavGestureProcessObserver getInstance() {
            if (NavGestureProcessObserver.sInstance == null) {
                synchronized (NavGestureProcessObserver.class) {
                    if (NavGestureProcessObserver.sInstance == null) {
                        NavGestureProcessObserver.sInstance = new NavGestureProcessObserver();
                    }
                }
            }
            NavGestureProcessObserver navGestureProcessObserver = NavGestureProcessObserver.sInstance;
            navGestureProcessObserver.getClass();
            return navGestureProcessObserver;
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return NavBarSettingsValueProxy.KEY_NAV_TYPE_PROGRESS_GESTURE_GEAR_USER_TYPE;
    }

    public final String getNavGestureProgressState() {
        return this.navGestureGear;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Uri getUri(Context context) {
        return MultiUserContentHelper.Companion.getSecureUri(getKey());
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        this.navGestureGear = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getNavBarGestureGearEx().getNavGestureGear();
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        this.navGestureGear = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getNavBarGestureGearEx().getNavGestureGear();
    }
}
