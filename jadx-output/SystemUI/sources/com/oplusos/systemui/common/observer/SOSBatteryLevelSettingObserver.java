package com.oplusos.systemui.common.observer;

import android.content.Context;
import android.net.Uri;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SOSBatteryLevelSettingObserver extends AbstractObserver {
    public static volatile SOSBatteryLevelSettingObserver sInstance;
    public int mSOSBatteryLowLevel;

    public static SOSBatteryLevelSettingObserver getInstance() {
        if (sInstance == null) {
            synchronized (SOSBatteryLevelSettingObserver.class) {
                try {
                    if (sInstance == null) {
                        SOSBatteryLevelSettingObserver sOSBatteryLevelSettingObserver = new SOSBatteryLevelSettingObserver();
                        sOSBatteryLevelSettingObserver.mSOSBatteryLowLevel = 15;
                        sInstance = sOSBatteryLevelSettingObserver;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "sos_low_battery_notification_level";
    }

    public int getSosLowBatteryLevel() {
        return this.mSOSBatteryLowLevel;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.toGlobalUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        Context context = getContext();
        if (context != null) {
            this.mSOSBatteryLowLevel = MultiUserContentHelper.getGlobalIntValue(context, "sos_low_battery_notification_level", 15);
            if (LogUtil.getNormalDebug()) {
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mSOSBatteryLowLevel, LogUtil.TAG_NOTIFICATION, "SOSBatteryLevelSettingObserver", new StringBuilder("onChange mSOSBatteryLowLevel = "));
            }
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void register(Context context, boolean z) {
        super.register(context, z);
        if (context != null) {
            this.mSOSBatteryLowLevel = MultiUserContentHelper.getGlobalIntValue(context, "sos_low_battery_notification_level", 15);
        }
    }
}
