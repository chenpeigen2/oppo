package com.android.systemui.statusbar.notification.collection.inflation;

import android.app.Notification;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.HandlerExecutor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.provider.SectionStyleProvider;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManager;
import com.android.systemui.statusbar.notification.helper.PrivacyHelper;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.settings.SecureSettings;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotifUiAdjustmentProvider {
    private final ListenerSet dirtyListeners = new ListenerSet();
    private final GroupMembershipManager groupMembershipManager;
    private final Handler handler;
    public boolean isSnoozeSettingsEnabled;
    private final NotificationLockscreenUserManager lockscreenUserManager;
    private final NotificationLockscreenUserManager.NotificationStateChangedListener notifStateChangedListener;
    private final NotifUiAdjustmentProviderEx notifUiAdjustmentProviderEx;
    private final Runnable onSensitiveStateChangedListener;
    private final Lazy privacyHelper;
    private final SectionStyleProvider sectionStyleProvider;
    private final SecureSettings secureSettings;
    private final SensitiveNotificationProtectionController sensitiveNotifProtectionController;
    private final NotifUiAdjustmentProvider$settingsObserver$1 settingsObserver;
    private final UserTracker userTracker;
    private final NotifUiAdjustmentProvider$userTrackerCallback$1 userTrackerCallback;

    /* JADX WARN: Type inference failed for: r2v5, types: [com.android.systemui.statusbar.notification.collection.inflation.NotifUiAdjustmentProvider$settingsObserver$1] */
    public NotifUiAdjustmentProvider(final Handler handler, SecureSettings secureSettings, NotificationLockscreenUserManager notificationLockscreenUserManager, SensitiveNotificationProtectionController sensitiveNotificationProtectionController, SectionStyleProvider sectionStyleProvider, UserTracker userTracker, GroupMembershipManager groupMembershipManager, Lazy lazy, NotifUiAdjustmentProviderEx notifUiAdjustmentProviderEx) {
        this.handler = handler;
        this.secureSettings = secureSettings;
        this.lockscreenUserManager = notificationLockscreenUserManager;
        this.sensitiveNotifProtectionController = sensitiveNotificationProtectionController;
        this.sectionStyleProvider = sectionStyleProvider;
        this.userTracker = userTracker;
        this.groupMembershipManager = groupMembershipManager;
        this.privacyHelper = lazy;
        this.notifUiAdjustmentProviderEx = notifUiAdjustmentProviderEx;
        NotifUiAdjustmentProvider$userTrackerCallback$1 notifUiAdjustmentProvider$userTrackerCallback$1 = new NotifUiAdjustmentProvider$userTrackerCallback$1();
        notifUiAdjustmentProvider$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = notifUiAdjustmentProvider$userTrackerCallback$1;
        userTracker.addCallback(notifUiAdjustmentProvider$userTrackerCallback$1, new HandlerExecutor(handler));
        NotifUiAdjustmentProvider$notifStateChangedListener$1 notifUiAdjustmentProvider$notifStateChangedListener$1 = new NotifUiAdjustmentProvider$notifStateChangedListener$1();
        notifUiAdjustmentProvider$notifStateChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.notifStateChangedListener = notifUiAdjustmentProvider$notifStateChangedListener$1;
        NotifUiAdjustmentProvider$onSensitiveStateChangedListener$1 notifUiAdjustmentProvider$onSensitiveStateChangedListener$1 = new NotifUiAdjustmentProvider$onSensitiveStateChangedListener$1();
        notifUiAdjustmentProvider$onSensitiveStateChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onSensitiveStateChangedListener = notifUiAdjustmentProvider$onSensitiveStateChangedListener$1;
        this.settingsObserver = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.notification.collection.inflation.NotifUiAdjustmentProvider$settingsObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                this.this$0.updateSnoozeEnabled();
                Iterator<E> it = this.this$0.dirtyListeners.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        };
    }

    public final void addDirtyListener(Runnable runnable) {
        if (this.dirtyListeners.isEmpty()) {
            NotificationLockscreenUserManager notificationLockscreenUserManager = this.lockscreenUserManager;
            ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).mNotifStateChangedListeners.addIfAbsent(this.notifStateChangedListener);
            ((SensitiveNotificationProtectionControllerImpl) this.sensitiveNotifProtectionController).registerSensitiveStateListener(this.onSensitiveStateChangedListener);
            updateSnoozeEnabled();
            this.secureSettings.registerContentObserverForUserSync("show_notification_snooze", this.settingsObserver, -1);
        }
        this.dirtyListeners.addIfAbsent(runnable);
    }

    public final NotifUiAdjustment calculateAdjustment(NotificationEntry notificationEntry) {
        boolean z;
        String key = notificationEntry.getKey();
        List<Notification.Action> smartActions = notificationEntry.getRanking().getSmartActions();
        List<CharSequence> smartReplies = notificationEntry.getRanking().getSmartReplies();
        boolean zIsConversation = notificationEntry.getRanking().isConversation();
        boolean z2 = false;
        int redactionType = 1;
        if (!this.isSnoozeSettingsEnabled || notificationEntry.isCanceled()) {
            z = false;
        } else {
            z = false;
            z2 = true;
        }
        NotifSection section = notificationEntry.getSection();
        if (section == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Entry must have a section to determine if minimized");
            return null;
        }
        PipelineEntry parent = notificationEntry.getParent();
        if (parent == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Entry must have a parent to determine if minimized");
            return null;
        }
        boolean zIsMinimizedSection = this.sectionStyleProvider.isMinimizedSection(section);
        boolean zEquals = parent.equals(GroupEntry.ROOT_ENTRY);
        GroupEntry groupEntry = parent instanceof GroupEntry ? (GroupEntry) parent : null;
        boolean zAreEqual = Intrinsics.areEqual(groupEntry != null ? groupEntry.getSummary() : null, notificationEntry);
        if (zIsMinimizedSection && (zEquals || zAreEqual)) {
            z = true;
        }
        if (!((PrivacyHelper) this.privacyHelper.get()).needsRedactionOverride(notificationEntry) && !((SensitiveNotificationProtectionControllerImpl) this.sensitiveNotifProtectionController).shouldProtectNotification(notificationEntry)) {
            redactionType = ((NotificationLockscreenUserManagerImpl) this.lockscreenUserManager).getRedactionType(notificationEntry);
        }
        return new NotifUiAdjustment(key, smartActions, smartReplies, zIsConversation, z2, z, redactionType, notificationEntry.mHasEverBeenGroupChild, notificationEntry.mHasEverBeenGroupSummary, notificationEntry.getSummarization(), this.notifUiAdjustmentProviderEx.createAdjustmentEx(notificationEntry.getSbn()), notificationEntry.isBundled());
    }

    public final void removeDirtyListener(Runnable runnable) {
        this.dirtyListeners.remove(runnable);
        if (this.dirtyListeners.isEmpty()) {
            NotificationLockscreenUserManager notificationLockscreenUserManager = this.lockscreenUserManager;
            ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).mNotifStateChangedListeners.remove(this.notifStateChangedListener);
            SensitiveNotificationProtectionController sensitiveNotificationProtectionController = this.sensitiveNotifProtectionController;
            ((SensitiveNotificationProtectionControllerImpl) sensitiveNotificationProtectionController).mListeners.remove(this.onSensitiveStateChangedListener);
            this.secureSettings.unregisterContentObserverSync(this.settingsObserver);
        }
    }

    public final void updateSnoozeEnabled() {
        this.isSnoozeSettingsEnabled = this.secureSettings.getIntForUser("show_notification_snooze", 0, -2) == 1;
    }
}
