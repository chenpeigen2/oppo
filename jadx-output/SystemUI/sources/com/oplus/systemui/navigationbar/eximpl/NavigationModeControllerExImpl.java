package com.oplus.systemui.navigationbar.eximpl;

import android.content.Context;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.NavigationModeControllerEx;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.util.OpUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NavigationModeControllerExImpl extends NavigationModeControllerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NavigationModeControllerExImpl";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public NavigationModeControllerExImpl(Context context) {
        super(context);
        this.context = context;
    }

    public static void updateNavState(int i, Context context) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "updateNavState, state=", "NavigationModeControllerExImpl-->", "SystemUi--NavBar");
        }
        NavBarSettingsValueProxy.Companion.setNavState(context, i);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.navigationbar.NavigationModeControllerEx
    public void updateNavStateFromMode(Context context, int i) {
        NavBarSettingsValueProxy.Companion companion = NavBarSettingsValueProxy.Companion;
        if (companion.getKIDSMode(context, OsBinderCacheUtils.getCurrentUserId()) == 1 || OpUtils.sIsClosedSuperFirewall) {
            int navState = companion.getNavState(context);
            if (i == 0) {
                if (navState != 0) {
                    updateNavState(0, context);
                }
            } else {
                if (i != 2 || navState == 2 || navState == 3) {
                    return;
                }
                updateNavState(3, context);
            }
        }
    }
}
