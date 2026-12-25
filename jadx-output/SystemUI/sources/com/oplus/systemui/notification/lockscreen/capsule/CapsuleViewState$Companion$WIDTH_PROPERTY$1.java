package com.oplus.systemui.notification.lockscreen.capsule;

import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleViewState$Companion$WIDTH_PROPERTY$1 implements BiConsumer {
    public static final CapsuleViewState$Companion$WIDTH_PROPERTY$1 INSTANCE = new CapsuleViewState$Companion$WIDTH_PROPERTY$1();

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ((CapsuleItemView) obj).setActualWidth$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic((int) ((Number) obj2).floatValue());
    }
}
