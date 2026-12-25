package com.oplus.systemui.statusbar.notification.collection;

import android.content.Context;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusGroupEntryEx;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.interruption.KeyguardNotificationVisibilityProvider;
import com.oplus.systemui.statusbar.notification.collection.coordinator.OplusMediaCoordinator;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusGroupEntryExImpl extends OplusListEntryExImpl implements OplusGroupEntryEx {
    private final Context context;
    private final KeyguardNotificationVisibilityProvider keyguardNotificationVisibilityProvider;
    private final OplusMediaCoordinator oplusMediaCoordinator;

    public OplusGroupEntryExImpl(Context context, KeyguardNotificationVisibilityProvider keyguardNotificationVisibilityProvider, OplusMediaCoordinator oplusMediaCoordinator) {
        super(context);
        this.context = context;
        this.keyguardNotificationVisibilityProvider = keyguardNotificationVisibilityProvider;
        this.oplusMediaCoordinator = oplusMediaCoordinator;
    }

    @Override // com.oplus.systemui.statusbar.notification.collection.OplusListEntryExImpl, com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    public String getEncryptionKey() {
        String key;
        GroupEntry groupEntry = (GroupEntry) getBase();
        return (groupEntry == null || (key = groupEntry.getKey()) == null) ? "<root>" : key;
    }

    @Override // com.oplus.systemui.statusbar.notification.collection.OplusListEntryExImpl, com.android.systemui.statusbar.notification.collection.OplusListEntryEx
    public long getUpdateTime() {
        OplusNotificationEntryEx ex;
        GroupEntry groupEntry = (GroupEntry) getBase();
        if (groupEntry == null) {
            return 0L;
        }
        Long lValueOf = null;
        if (groupEntry.getChildren().isEmpty()) {
            NotificationEntry representativeEntry = groupEntry.getRepresentativeEntry();
            if (representativeEntry != null) {
                lValueOf = Long.valueOf(representativeEntry.getCreationTime());
            }
        } else {
            NotificationEntry notificationEntry = groupEntry.getChildren().get(0);
            if (notificationEntry != null && (ex = notificationEntry.getEx()) != null) {
                lValueOf = Long.valueOf(ex.getUpdateTime());
            }
        }
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return 0L;
    }

    public final int keyguardFilterOutCount() {
        List<NotificationEntry> children;
        GroupEntry groupEntry = (GroupEntry) getBase();
        int i = 0;
        if (groupEntry != null && (children = groupEntry.getChildren()) != null) {
            List<NotificationEntry> list = children;
            KeyguardNotificationVisibilityProvider keyguardNotificationVisibilityProvider = this.keyguardNotificationVisibilityProvider;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (keyguardNotificationVisibilityProvider.shouldHideNotification((NotificationEntry) it.next()) && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                        throw null;
                    }
                }
            }
        }
        return i;
    }

    public final int oplusMediaCoordinatorFilterOutCount() {
        List<NotificationEntry> children;
        GroupEntry groupEntry = (GroupEntry) getBase();
        int i = 0;
        if (groupEntry != null && (children = groupEntry.getChildren()) != null) {
            List<NotificationEntry> list = children;
            OplusMediaCoordinator oplusMediaCoordinator = this.oplusMediaCoordinator;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (oplusMediaCoordinator.shouldFilterOutByOplusMediaCoordinator((NotificationEntry) it.next()) && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                        throw null;
                    }
                }
            }
        }
        return i;
    }
}
