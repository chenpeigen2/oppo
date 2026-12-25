package com.oplus.systemui.aod.receiver;

import com.oplusos.systemui.common.receiver.AbstractReceiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BatteryChangeReceiver extends AbstractReceiver {
    public static volatile BatteryChangeReceiver sInstance;

    public static BatteryChangeReceiver getInstance() {
        if (sInstance == null) {
            synchronized (BatteryChangeReceiver.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new BatteryChangeReceiver();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"android.intent.action.BATTERY_CHANGED"};
    }
}
