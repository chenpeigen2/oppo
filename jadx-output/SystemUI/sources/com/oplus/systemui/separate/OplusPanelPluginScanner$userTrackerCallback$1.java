package com.oplus.systemui.separate;

import android.content.Context;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPanelPluginScanner$userTrackerCallback$1 implements UserTracker.Callback {
    public /* synthetic */ OplusPanelPluginScanner this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
        super.onProfilesChanged(list);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        OplusPanelPluginScanner oplusPanelPluginScanner = this.this$0;
        if (oplusPanelPluginScanner.isSupportMyDevicePlugin$1()) {
            LogUtil.i$default(LogUtil.TAG_DEVICE, "OplusPanelPluginScanner", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "userId change: "), null, 8);
            oplusPanelPluginScanner.removePluginListener();
            oplusPanelPluginScanner.addPluginListener();
        }
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
        super.onUserChanging(i, context);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
        super.onUserChanging(i, context, runnable);
    }
}
