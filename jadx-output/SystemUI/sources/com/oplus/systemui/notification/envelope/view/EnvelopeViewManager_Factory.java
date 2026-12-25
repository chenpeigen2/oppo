package com.oplus.systemui.notification.envelope.view;

import android.content.Context;
import android.os.Handler;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class EnvelopeViewManager_Factory implements Factory {
    public static EnvelopeViewManager newInstance(Context context, Handler handler, NotificationDependOnKeyguard notificationDependOnKeyguard) {
        return new EnvelopeViewManager(context, handler, notificationDependOnKeyguard);
    }
}
