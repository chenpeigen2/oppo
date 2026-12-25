package com.oplus.systemui.statusbar.notification.collection;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.util.LruCache;
import com.oplus.systemui.notification.row.oplusgroup.AppIconGroupColorManager;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationResolverExImpl$mPackageChangeReceiver$1 implements IReceiverListener {
    public /* synthetic */ NotificationResolverExImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.collection.NotificationResolverExImpl$mPackageChangeReceiver$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Intent $intent;
        public /* synthetic */ NotificationResolverExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            String encodedSchemeSpecificPart;
            AppIconGroupColorManager appIconGroupColorManager = this.this$0.appIconGroupColorManager;
            int userId = this.this$0.getUserTracker().getUserId();
            Uri data = this.$intent.getData();
            if (data == null || (encodedSchemeSpecificPart = data.getEncodedSchemeSpecificPart()) == null) {
                encodedSchemeSpecificPart = "";
            }
            appIconGroupColorManager.clear(userId, encodedSchemeSpecificPart);
        }
    }

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        String encodedSchemeSpecificPart;
        NotificationResolverExImpl notificationResolverExImpl = this.this$0;
        String action = intent.getAction();
        if (action != null && action.hashCode() == 525384130 && action.equals("android.intent.action.PACKAGE_REMOVED")) {
            LruCache lruCache = notificationResolverExImpl.packages;
            int userId = notificationResolverExImpl.getUserTracker().getUserId();
            Uri data = intent.getData();
            if (data == null || (encodedSchemeSpecificPart = data.getEncodedSchemeSpecificPart()) == null) {
                encodedSchemeSpecificPart = "";
            }
            lruCache.remove(userId + encodedSchemeSpecificPart);
            Handler handler = notificationResolverExImpl.mainHandler;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = notificationResolverExImpl;
            anonymousClass1.$intent = intent;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
        }
    }
}
