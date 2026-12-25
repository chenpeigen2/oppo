package com.oplus.systemui.notification.mediapanel.dagger;

import com.oplus.systemui.notification.mediapanel.aon.IAodMediaAonController;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusAodMediaModule {
    public IAodMediaAonController provideAodMediaAonController(Lazy lazy, Lazy lazy2) {
        NotificationFeatureOption.INSTANCE.getClass();
        return NotificationFeatureOption.isSensorhubAonAodEnable() ? (IAodMediaAonController) lazy2.get() : (IAodMediaAonController) lazy.get();
    }
}
