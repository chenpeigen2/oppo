package com.oplus.systemui.aod.receiver;

import android.content.Context;
import com.oplusos.systemui.common.receiver.AbstractReceiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodHideReceiver extends AbstractReceiver {
    public static volatile AodHideReceiver sInstance;

    public static AodHideReceiver getInstance() {
        if (sInstance == null) {
            synchronized (AodHideReceiver.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AodHideReceiver();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"com.android.systemui.aod.HIDE_TIME"};
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public final void unregister(Context context) {
        if (getListeners().isEmpty()) {
            super.unregister(context);
        }
    }
}
