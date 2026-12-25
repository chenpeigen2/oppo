package com.oplus.systemui.notification.lockscreen.capsule;

import com.android.systemui.statusbar.notification.row.ExpandableView;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationCapsuleContainerControllerImpl$resetAllTargetShowHeight$$inlined$filterIsInstance$1 implements Function1 {
    public static final NotificationCapsuleContainerControllerImpl$resetAllTargetShowHeight$$inlined$filterIsInstance$1 INSTANCE = new NotificationCapsuleContainerControllerImpl$resetAllTargetShowHeight$$inlined$filterIsInstance$1();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(obj instanceof ExpandableView);
    }
}
