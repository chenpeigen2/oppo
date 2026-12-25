package com.oplus.systemui.notification.lockscreen.stack;

import com.oplus.systemui.notification.lockscreen.config.CapsuleConfig;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class LockscreenNotificationDragHelperExImpl$$ExternalSyntheticLambda2 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Float.valueOf(CapsuleConfig.INSTANCE.getDisplacementNotifyThresholdPx());
    }
}
