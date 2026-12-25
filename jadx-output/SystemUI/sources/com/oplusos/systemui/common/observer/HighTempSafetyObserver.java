package com.oplusos.systemui.common.observer;

import android.content.Context;
import android.net.Uri;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class HighTempSafetyObserver extends AbstractObserver {
    public static volatile HighTempSafetyObserver sInstance;
    public volatile boolean mHighTempSafetyState;

    public static HighTempSafetyObserver getInstance() {
        if (sInstance == null) {
            synchronized (HighTempSafetyObserver.class) {
                try {
                    if (sInstance == null) {
                        HighTempSafetyObserver highTempSafetyObserver = new HighTempSafetyObserver();
                        highTempSafetyObserver.mHighTempSafetyState = false;
                        sInstance = highTempSafetyObserver;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return CommonSettingsValueProxy.KEY_HIGH_TEMP_SAFETY_STATE;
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
        this.mHighTempSafetyState = CommonSettingsValueProxy.getHighTempSafetyState(context) == 1;
        super.onChange(z);
    }
}
