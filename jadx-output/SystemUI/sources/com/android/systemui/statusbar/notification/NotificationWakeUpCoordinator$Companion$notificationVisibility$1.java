package com.android.systemui.statusbar.notification;

import android.util.FloatProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationWakeUpCoordinator$Companion$notificationVisibility$1 extends FloatProperty {
    @Override // android.util.Property
    public final Float get(Object obj) {
        return Float.valueOf(((NotificationWakeUpCoordinator) obj).linearVisibilityAmount);
    }

    @Override // android.util.FloatProperty
    public final void setValue(Object obj, float f) {
        ((NotificationWakeUpCoordinator) obj).setVisibilityAmount(f);
    }
}
