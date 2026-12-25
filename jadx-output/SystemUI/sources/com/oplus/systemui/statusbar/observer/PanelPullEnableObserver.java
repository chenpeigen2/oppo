package com.oplus.systemui.statusbar.observer;

import android.content.Context;
import android.net.Uri;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PanelPullEnableObserver extends AbstractObserver {
    public boolean mDisablePullStatusBar;

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "oplus_customize_status_bar_enable_when_lock";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        update$4(context);
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onRegister(Context context) {
        super.onRegister(context);
        update$4(context);
    }

    public void setDisablePullStatusBar(boolean z) {
        this.mDisablePullStatusBar = z;
        TaskbarDelegate$1$$ExternalSyntheticOutline0.m("setDisablePullStatusBar: disablePullStatusBar=", LogUtil.TAG_COMMON, "PanelPullEnableObserver", z);
    }

    public final void update$4(Context context) {
        this.mDisablePullStatusBar = AbsSettingsValueProxy.getSystemIntValue(context, "oplus_customize_status_bar_enable_when_lock", 1) == 0;
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_COMMON, "PanelPullEnableObserver", new StringBuilder("update: disablePullStatusBar="), this.mDisablePullStatusBar);
    }
}
