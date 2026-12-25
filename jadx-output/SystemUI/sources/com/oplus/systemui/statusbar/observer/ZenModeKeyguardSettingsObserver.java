package com.oplus.systemui.statusbar.observer;

import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.statusbar.policy.ZenModeControllerExImpl;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ZenModeKeyguardSettingsObserver extends AbstractObserver {
    public boolean mZenModeKeyguardScreenStatus = false;
    public boolean mZenModeKeyguardShowStatus = false;

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return ZenModeControllerExImpl.ZEN_SUPPRESSED_EFFECT_KEY_GARD;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.toSecureUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        int secureIntValue = AbsSettingsValueProxy.getSecureIntValue(context, ZenModeControllerExImpl.ZEN_SUPPRESSED_EFFECT_KEY_GARD, 1);
        this.mZenModeKeyguardScreenStatus = secureIntValue == 0;
        this.mZenModeKeyguardShowStatus = secureIntValue == 2;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onRegister(Context context) {
        super.onRegister(context);
        int secureIntValue = AbsSettingsValueProxy.getSecureIntValue(context, ZenModeControllerExImpl.ZEN_SUPPRESSED_EFFECT_KEY_GARD, 1);
        this.mZenModeKeyguardScreenStatus = secureIntValue == 0;
        this.mZenModeKeyguardShowStatus = secureIntValue == 2;
    }
}
