package com.oplus.systemui.statusbar.notification.helper;

import android.content.Context;
import com.oplus.systemui.statusbar.notification.dnd.seedling.DndSeedling;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotificationKeyguardHelper_Factory implements Factory {
    public static NotificationKeyguardHelper newInstance(Context context, DndSeedling dndSeedling) {
        return new NotificationKeyguardHelper(context, dndSeedling);
    }
}
