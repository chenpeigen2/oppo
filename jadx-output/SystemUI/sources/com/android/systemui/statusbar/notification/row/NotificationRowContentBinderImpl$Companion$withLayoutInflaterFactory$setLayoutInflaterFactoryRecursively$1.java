package com.android.systemui.statusbar.notification.row;

import android.widget.RemoteViews;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationRowContentBinderImpl$Companion$withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively$1 implements Consumer {
    public /* synthetic */ NotifLayoutInflaterFactory $layoutInflaterFactory;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((RemoteViews) obj).setLayoutInflaterFactory(this.$layoutInflaterFactory);
    }
}
