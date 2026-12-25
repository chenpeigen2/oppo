package com.oplus.systemui.media.seedling.dagger;

import com.android.systemui.CoreStartable;
import com.oplus.channel.client.data.Action;
import com.oplus.systemui.media.seedling.OplusMediaSeedlingController;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMediaSeedlingStarter implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusMediaSeedlingStarter";
    private final OplusMediaSeedlingController mediaSeedlingController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusMediaSeedlingStarter(OplusMediaSeedlingController oplusMediaSeedlingController) {
        this.mediaSeedlingController = oplusMediaSeedlingController;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        OplusNotificationLogger.logMediaSeedling(TAG, Action.LIFE_CIRCLE_VALUE_START);
        this.mediaSeedlingController.start();
    }
}
