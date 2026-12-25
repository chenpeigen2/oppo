package com.oplus.systemui.navigationbar.gesture;

import android.os.oplusdevicepolicy.OplusDevicepolicyManager;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NavBarOpenPlatformCustomize$isNavBarDisabledObserver$1 implements OplusDevicepolicyManager.OplusDevicePolicyObserver {
    public /* synthetic */ NavBarOpenPlatformCustomize this$0;

    public final void onOplusDevicePolicyUpdate(String str, String str2) {
        this.this$0.isNavigationBarDisabled = Boolean.parseBoolean(str2);
    }

    public final void onOplusDevicePolicyUpdate(String str, List list) {
    }
}
