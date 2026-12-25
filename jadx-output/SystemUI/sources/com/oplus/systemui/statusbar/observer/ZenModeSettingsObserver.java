package com.oplus.systemui.statusbar.observer;

import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.qs.OplusNoDisturbListener;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ZenModeSettingsObserver extends AbstractObserver {
    public boolean mZenModeStatusOn = false;

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return OplusNoDisturbListener.ZEN_MODE_SETTING;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.toGlobalUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.mZenModeStatusOn = AbsSettingsValueProxy.getGlobalIntValue(context, OplusNoDisturbListener.ZEN_MODE_SETTING, 0) == 1;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onRegister(Context context) {
        super.onRegister(context);
        this.mZenModeStatusOn = AbsSettingsValueProxy.getGlobalIntValue(context, OplusNoDisturbListener.ZEN_MODE_SETTING, 0) == 1;
    }
}
