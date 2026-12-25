package com.oplus.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.HybridNotificationView;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationChildrenContainerOverlayExImpl$updateOverlayPadding$$inlined$filterIsInstance$1 implements Function1 {
    public static final OplusNotificationChildrenContainerOverlayExImpl$updateOverlayPadding$$inlined$filterIsInstance$1 INSTANCE = new OplusNotificationChildrenContainerOverlayExImpl$updateOverlayPadding$$inlined$filterIsInstance$1();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(obj instanceof HybridNotificationView);
    }
}
