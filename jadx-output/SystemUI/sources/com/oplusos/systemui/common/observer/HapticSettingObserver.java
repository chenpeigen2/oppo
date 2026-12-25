package com.oplusos.systemui.common.observer;

import android.content.Context;
import android.net.Uri;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HapticSettingObserver extends AbstractObserver {
    public boolean mSystemHapticEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class ObserverHolder {
        public static final HapticSettingObserver sInstance;

        static {
            HapticSettingObserver hapticSettingObserver = new HapticSettingObserver();
            hapticSettingObserver.mSystemHapticEnabled = false;
            sInstance = hapticSettingObserver;
        }
    }

    public static HapticSettingObserver getInstance() {
        return ObserverHolder.sInstance;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return CommonSettingsValueProxy.KEY_HAPTIC_FEEDBACK;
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
        this.mSystemHapticEnabled = CommonSettingsValueProxy.getHapticFeedbackState(context) == 1;
        super.onChange(z);
    }
}
