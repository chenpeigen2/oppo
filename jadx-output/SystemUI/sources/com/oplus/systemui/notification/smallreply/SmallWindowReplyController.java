package com.oplus.systemui.notification.smallreply;

import android.content.Context;
import android.os.Handler;
import android.os.UserHandle;
import com.android.systemui.statusbar.notification.collection.EntryAdapterFactory;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManager;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SmallWindowReplyController {
    public static final Companion Companion = new Companion();
    private static final String PACKAGE_WX = "com.tencent.mm";
    private static final String[] SMALL_REPLY_LIST = {PACKAGE_WX, "com.tencent.mobileqq"};
    private static final String TAG = "SmallWindowReplyController";
    private final Context context;
    private final EntryAdapterFactory entryAdapterFactory;
    private final GroupMembershipManager groupMembershipManager;
    private final CommonNotifCollection notifCollection;
    private final SmallWindowReplyController$notifListener$1 notifListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SmallWindowReplyController(Context context, CommonNotifCollection commonNotifCollection, GroupMembershipManager groupMembershipManager, EntryAdapterFactory entryAdapterFactory) {
        this.context = context;
        this.notifCollection = commonNotifCollection;
        this.groupMembershipManager = groupMembershipManager;
        this.entryAdapterFactory = entryAdapterFactory;
        SmallWindowReplyController$notifListener$1 smallWindowReplyController$notifListener$1 = new SmallWindowReplyController$notifListener$1();
        smallWindowReplyController$notifListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.notifListener = smallWindowReplyController$notifListener$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNotificationPosted(com.android.systemui.statusbar.notification.collection.NotificationEntry r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.smallreply.SmallWindowReplyController.onNotificationPosted(com.android.systemui.statusbar.notification.collection.NotificationEntry, boolean):void");
    }

    public final void start() {
        this.notifCollection.addCollectionListener(this.notifListener);
        NotificationFeatureOption.INSTANCE.getClass();
        if (NotificationFeatureOption.isSmallReplyEnabled) {
            DefaultFloatReplyStateObserver.Companion.getInstance().registerForUserSwitch(this.context, false);
            SmallReplyObserver.Companion.getInstance().registerForUserSwitch(this.context, false);
        }
        NotificationActionReceiver.getInstance().register(this.context, UserHandle.ALL, (Handler) null);
    }
}
