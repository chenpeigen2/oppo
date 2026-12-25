package com.oplus.systemui.statusbar.policy;

import android.content.Context;
import com.android.systemui.statusbar.policy.RemoteInputQuickSettingsDisablerEx;
import com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver;
import com.oplusos.systemui.common.utils.DeviceUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RemoteInputQuickSettingsDisablerExImpl extends RemoteInputQuickSettingsDisablerEx {
    private final Context context;

    public RemoteInputQuickSettingsDisablerExImpl(Context context) {
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputQuickSettingsDisablerEx
    public final boolean isFoldOpenAndLarge() {
        return SystemFoldModeObserver.Companion.getInstance().isFoldOpen() && DeviceUtil.shouldUseLargeFoldConfig(this.context.getResources());
    }
}
