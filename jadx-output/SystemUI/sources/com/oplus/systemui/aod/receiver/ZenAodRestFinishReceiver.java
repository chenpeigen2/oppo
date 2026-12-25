package com.oplus.systemui.aod.receiver;

import com.oplus.systemui.aod.zenmode.ZenAodConstants;
import com.oplusos.systemui.common.receiver.AbstractReceiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ZenAodRestFinishReceiver extends AbstractReceiver {
    public static final Companion Companion = new Companion();
    private static volatile ZenAodRestFinishReceiver sInstance;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final ZenAodRestFinishReceiver getInstance() {
            if (ZenAodRestFinishReceiver.sInstance == null) {
                synchronized (ZenAodRestFinishReceiver.class) {
                    if (ZenAodRestFinishReceiver.sInstance == null) {
                        ZenAodRestFinishReceiver.sInstance = new ZenAodRestFinishReceiver();
                    }
                }
            }
            return ZenAodRestFinishReceiver.sInstance;
        }
    }

    public static final ZenAodRestFinishReceiver getInstance() {
        return Companion.getInstance();
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{ZenAodConstants.AOD_ZEN_REST_FINISH_ACTION};
    }
}
