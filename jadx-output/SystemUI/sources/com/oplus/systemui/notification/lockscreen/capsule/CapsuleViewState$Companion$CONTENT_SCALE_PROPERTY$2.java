package com.oplus.systemui.notification.lockscreen.capsule;

import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleViewState$Companion$CONTENT_SCALE_PROPERTY$2 implements Function {
    public static final CapsuleViewState$Companion$CONTENT_SCALE_PROPERTY$2 INSTANCE = new CapsuleViewState$Companion$CONTENT_SCALE_PROPERTY$2();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Float.valueOf(((CapsuleItemView) obj).getContentScale());
    }
}
