package com.android.systemui.statusbar.phone;

import com.android.systemui.plugins.NotificationListenerController;
import com.android.systemui.statusbar.NotificationListener;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationListenerWithPlugins$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NotificationListener f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((NotificationListenerController) obj).onListenerConnected(this.f$0.getProvider());
    }
}
