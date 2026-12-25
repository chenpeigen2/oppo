package com.oplus.systemui.notification.lockscreen.capsule;

import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationCapsuleContainer$touchProperty$2 implements Function {
    public /* synthetic */ NotificationCapsuleContainer this$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Intrinsics.areEqual(this.this$0.getAnimatorHelper().getAmbientState().getTouchView().get(), (CapsuleItemView) obj) ? Float.valueOf(this.this$0.getAnimatorHelper().getAmbientState().getTouchProgress() * 100.0f) : Float.valueOf(0.0f);
    }
}
