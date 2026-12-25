package com.oplus.systemui.edgepanel;

import android.content.Context;
import android.net.Uri;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class EdgePanelToggleObserver extends AbstractObserver {
    public boolean mIsToggleOn;

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "edge_panel_toggle";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.toSecureUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onRegister(Context context) {
        super.onRegister(context);
        int secureIntValue = AbsSettingsValueProxy.getSecureIntValue(context, "edge_panel_toggle", -1);
        this.mIsToggleOn = ((secureIntValue == 0 || secureIntValue == 1) ? secureIntValue : -1) == 1;
    }
}
