package com.oplus.systemui.statusbar.notification.helper;

import android.content.Context;
import com.oplus.systemui.notification.notificationcenter.NotificationServiceCaller;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationCenterConnect extends NotificationServiceCaller {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final NotificationCenterConnect create(Context context, long j) {
            return new NotificationCenterConnectImpl(context, j);
        }
    }

    void onUserChanged(int i, Context context);

    void runAction(Function1 function1);

    @Override // com.oplus.systemui.notification.notificationcenter.NotificationServiceCaller
    /* synthetic */ Object runAndWaitResult(Object obj, Function1 function1);
}
