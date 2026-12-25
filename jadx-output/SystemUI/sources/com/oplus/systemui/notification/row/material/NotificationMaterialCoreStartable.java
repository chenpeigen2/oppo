package com.oplus.systemui.notification.row.material;

import com.android.systemui.CoreStartable;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationMaterialCoreStartable implements CoreStartable {
    private final Lazy materialColorModeController;
    private final Lazy materialUiModeController;

    public NotificationMaterialCoreStartable(Lazy lazy, Lazy lazy2) {
        this.materialColorModeController = lazy;
        this.materialUiModeController = lazy2;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        NotificationMaterialColorConfig.INSTANCE.loadConfig("initConfig");
        ((NotificationMaterialColorModeController) this.materialColorModeController.get()).start();
        ((NotificationMaterialUiModeController) this.materialUiModeController.get()).start();
    }
}
