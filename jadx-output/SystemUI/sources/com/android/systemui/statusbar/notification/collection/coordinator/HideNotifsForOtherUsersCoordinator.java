package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.SparseArray;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class HideNotifsForOtherUsersCoordinator implements Coordinator {
    public final AnonymousClass1 mFilter = new NotifFilter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.HideNotifsForOtherUsersCoordinator.1
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
        public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j) {
            return !((NotificationLockscreenUserManagerImpl) HideNotifsForOtherUsersCoordinator.this.mLockscreenUserManager).isCurrentProfile(notificationEntry.getSbn().getUser().getIdentifier());
        }
    };
    public final NotificationLockscreenUserManager mLockscreenUserManager;
    public final AnonymousClass2 mUserChangedListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HideNotifsForOtherUsersCoordinator$2, reason: invalid class name */
    public final class AnonymousClass2 implements NotificationLockscreenUserManager.UserChangedListener {
        public /* synthetic */ HideNotifsForOtherUsersCoordinator this$0;

        @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
        public final void onCurrentProfilesChanged(SparseArray sparseArray) {
            StringBuilder sb = new StringBuilder("onCurrentProfilesChanged: user=");
            HideNotifsForOtherUsersCoordinator hideNotifsForOtherUsersCoordinator = this.this$0;
            sb.append(hideNotifsForOtherUsersCoordinator.mLockscreenUserManager.getCurrentUserId());
            sb.append(" profiles={");
            for (int i = 0; i < sparseArray.size(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                sb.append(sparseArray.keyAt(i));
            }
            sb.append("}");
            hideNotifsForOtherUsersCoordinator.mFilter.invalidateList(sb.toString());
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.systemui.statusbar.notification.collection.coordinator.HideNotifsForOtherUsersCoordinator$1] */
    public HideNotifsForOtherUsersCoordinator(NotificationLockscreenUserManager notificationLockscreenUserManager) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedListener = anonymousClass2;
        this.mLockscreenUserManager = notificationLockscreenUserManager;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        notifPipeline.addPreGroupFilter(this.mFilter);
        ((NotificationLockscreenUserManagerImpl) this.mLockscreenUserManager).addUserChangedListener(this.mUserChangedListener);
    }
}
