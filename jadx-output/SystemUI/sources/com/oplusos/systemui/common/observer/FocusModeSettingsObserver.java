package com.oplusos.systemui.common.observer;

import android.content.Context;
import android.net.Uri;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FocusModeSettingsObserver extends AbstractObserver {
    public static volatile FocusModeSettingsObserver sInstance;
    public volatile boolean mIsFocusMode;

    public static FocusModeSettingsObserver getsInstance() {
        if (sInstance == null) {
            synchronized (FocusModeSettingsObserver.class) {
                try {
                    if (sInstance == null) {
                        FocusModeSettingsObserver focusModeSettingsObserver = new FocusModeSettingsObserver();
                        focusModeSettingsObserver.mIsFocusMode = false;
                        sInstance = focusModeSettingsObserver;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return CommonSettingsValueProxy.KEY_FOCUS_MODE_SWITCH;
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
        this.mIsFocusMode = CommonSettingsValueProxy.getFocusModeState(context, CommonSettingsValueProxy.KEY_FOCUS_MODE_SWITCH) == 1;
        super.onChange(z);
    }
}
