package com.oplus.systemui.aod.receiver;

import com.oplusos.systemui.common.receiver.AbstractReceiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodSubFullscreenHideReceiver extends AbstractReceiver {
    public static volatile AodSubFullscreenHideReceiver sInstance;

    public static AodSubFullscreenHideReceiver getInstance() {
        if (sInstance == null) {
            synchronized (AodSubFullscreenHideReceiver.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AodSubFullscreenHideReceiver();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"com.android.systemui.aod.SUB_FULLSCREN_HIDE_TIME"};
    }
}
