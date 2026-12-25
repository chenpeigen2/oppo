package com.oplus.systemui.navigationbar.gesture.manager;

import com.android.systemui.navigationbar.OplusNavigationBarManagerEx;
import com.android.systemui.statusbar.policy.KeyguardStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusNavigationBarManager extends OplusNavigationBarManagerEx {
    public static final OplusNavigationBarManager S_OPLUS_NAVIGATION_BAR_MANAGER;
    public boolean mDetectToView;
    public KeyguardStateController mKeyguardStateController;

    static {
        OplusNavigationBarManager oplusNavigationBarManager = new OplusNavigationBarManager();
        oplusNavigationBarManager.mDetectToView = false;
        S_OPLUS_NAVIGATION_BAR_MANAGER = oplusNavigationBarManager;
    }

    public static OplusNavigationBarManager getInstance() {
        return S_OPLUS_NAVIGATION_BAR_MANAGER;
    }

    public boolean getSideGestureDetectToView() {
        return this.mDetectToView;
    }

    @Override // com.android.systemui.navigationbar.OplusNavigationBarManagerEx
    public void setKeyguardStateController(KeyguardStateController keyguardStateController) {
        this.mKeyguardStateController = keyguardStateController;
    }

    public void setSideGestureDetectToView(boolean z) {
        this.mDetectToView = z;
    }
}
