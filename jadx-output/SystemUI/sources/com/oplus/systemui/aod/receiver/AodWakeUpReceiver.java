package com.oplus.systemui.aod.receiver;

import com.oplusos.systemui.common.receiver.AbstractReceiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodWakeUpReceiver extends AbstractReceiver {
    public static volatile AodWakeUpReceiver sInstance;

    public static AodWakeUpReceiver getInstance() {
        if (sInstance == null) {
            synchronized (AodWakeUpReceiver.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AodWakeUpReceiver();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"com.android.systemui.aod.WAKEUP_TIME"};
    }
}
