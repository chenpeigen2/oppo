package com.oplus.systemui.notification.lockscreen.capsule;

import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationCapsuleContainer$touchProperty$1 implements BiConsumer {
    public /* synthetic */ NotificationCapsuleContainer this$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj2).floatValue();
        this.this$0.getAnimatorHelper().generateTouchFeedbackProgress((CapsuleItemView) obj, fFloatValue / 100.0f);
    }
}
