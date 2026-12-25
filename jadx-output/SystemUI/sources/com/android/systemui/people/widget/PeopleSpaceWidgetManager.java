package com.android.systemui.people.widget;

import android.annotation.NonNull;
import android.app.INotificationManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Person;
import android.app.backup.BackupManager;
import android.app.job.JobScheduler;
import android.app.people.ConversationChannel;
import android.app.people.IPeopleManager;
import android.app.people.PeopleManager;
import android.app.people.PeopleSpaceTile;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.Trace;
import android.os.UserHandle;
import android.os.UserManager;
import android.preference.PreferenceManager;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.widget.RemoteViews;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.internal.util.ArrayUtils;
import com.android.internal.widget.MessagingMessage;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.people.NotificationHelper;
import com.android.systemui.people.NotificationHelper$$ExternalSyntheticLambda0;
import com.android.systemui.people.PeopleSpaceUtils;
import com.android.systemui.people.PeopleSpaceUtils$$ExternalSyntheticLambda0;
import com.android.systemui.people.PeopleSpaceUtils$$ExternalSyntheticLambda1;
import com.android.systemui.people.PeopleSpaceUtils$$ExternalSyntheticLambda2;
import com.android.systemui.people.PeopleTileViewHelper;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.NotificationListener;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.wm.shell.bubbles.Bubbles;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class PeopleSpaceWidgetManager implements Dumpable {
    public static final Map mListeners = new HashMap();
    public static final Map mTiles = new HashMap();
    public final Optional mAppWidgetManagerOptional;
    public final BackupManager mBackupManager;
    public final AnonymousClass3 mBaseBroadcastReceiver;
    public final Executor mBgExecutor;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final Optional mBubblesOptional;
    public final Context mContext;
    public final INotificationManager mINotificationManager;
    public final IPeopleManager mIPeopleManager;

    @NonNull
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public final LauncherApps mLauncherApps;
    public final AnonymousClass2 mListener;
    public final Object mLock;
    public final PeopleSpaceWidgetManager mManager;
    public final CommonNotifCollection mNotifCollection;
    public final Map mNotificationKeyToWidgetIdsMatchedByUri;
    public final NotificationManager mNotificationManager;
    public final PackageManager mPackageManager;
    public final PeopleManager mPeopleManager;
    public boolean mRegisteredReceivers;
    public final SharedPreferences mSharedPrefs;
    public final UiEventLogger mUiEventLogger;
    public final SparseBooleanArray mUpdatedPreviews;
    public final UserManager mUserManager;
    public final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.people.widget.PeopleSpaceWidgetManager$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public AnonymousClass1() {
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserUnlocked() {
            PeopleSpaceWidgetManager$1$$ExternalSyntheticLambda0 peopleSpaceWidgetManager$1$$ExternalSyntheticLambda0 = new PeopleSpaceWidgetManager$1$$ExternalSyntheticLambda0();
            peopleSpaceWidgetManager$1$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((OplusPeopleSpaceWidgetManagerEx) DependencyEx.sDependency.getDependency(OplusPeopleSpaceWidgetManagerEx.class)).onUserUnlocked(PeopleSpaceWidgetManager.this.mBgExecutor, peopleSpaceWidgetManager$1$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.people.widget.PeopleSpaceWidgetManager$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 extends BroadcastReceiver {
        public AnonymousClass3() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Executor executor = PeopleSpaceWidgetManager.this.mBgExecutor;
            PeopleSpaceWidgetManager$$ExternalSyntheticLambda10 peopleSpaceWidgetManager$$ExternalSyntheticLambda10 = new PeopleSpaceWidgetManager$$ExternalSyntheticLambda10(2);
            peopleSpaceWidgetManager$$ExternalSyntheticLambda10.f$0 = this;
            peopleSpaceWidgetManager$$ExternalSyntheticLambda10.f$1 = intent;
            VarHandle.storeStoreFence();
            executor.execute(peopleSpaceWidgetManager$$ExternalSyntheticLambda10);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class TileConversationListener implements PeopleManager.ConversationListener {
        public /* synthetic */ PeopleSpaceWidgetManager this$0;

        public final void onConversationUpdate(ConversationChannel conversationChannel) {
            Executor executor = this.this$0.mBgExecutor;
            PeopleSpaceWidgetManager$$ExternalSyntheticLambda10 peopleSpaceWidgetManager$$ExternalSyntheticLambda10 = new PeopleSpaceWidgetManager$$ExternalSyntheticLambda10(3);
            peopleSpaceWidgetManager$$ExternalSyntheticLambda10.f$0 = this;
            peopleSpaceWidgetManager$$ExternalSyntheticLambda10.f$1 = conversationChannel;
            VarHandle.storeStoreFence();
            executor.execute(peopleSpaceWidgetManager$$ExternalSyntheticLambda10);
        }
    }

    public PeopleSpaceWidgetManager(Context context, Optional<AppWidgetManager> optional, LauncherApps launcherApps, CommonNotifCollection commonNotifCollection, PackageManager packageManager, Optional<Bubbles> optional2, UserManager userManager, NotificationManager notificationManager, BroadcastDispatcher broadcastDispatcher, Executor executor, DumpManager dumpManager, @NonNull UserTracker userTracker, @NonNull KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.mLock = new Object();
        this.mUiEventLogger = new UiEventLoggerImpl();
        this.mNotificationKeyToWidgetIdsMatchedByUri = new HashMap();
        this.mUpdatedPreviews = new SparseBooleanArray();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        this.mKeyguardUpdateMonitorCallback = anonymousClass1;
        this.mListener = new AnonymousClass2();
        this.mBaseBroadcastReceiver = new AnonymousClass3();
        this.mContext = context;
        this.mAppWidgetManagerOptional = optional;
        this.mIPeopleManager = IPeopleManager.Stub.asInterface(ServiceManager.getService("people"));
        this.mLauncherApps = launcherApps;
        this.mSharedPrefs = PreferenceManager.getDefaultSharedPreferences(context);
        this.mPeopleManager = (PeopleManager) context.getSystemService(PeopleManager.class);
        this.mNotifCollection = commonNotifCollection;
        this.mPackageManager = packageManager;
        this.mINotificationManager = INotificationManager.Stub.asInterface(ServiceManager.getService("notification"));
        this.mBubblesOptional = optional2;
        this.mUserManager = userManager;
        this.mBackupManager = new BackupManager(context);
        this.mNotificationManager = notificationManager;
        this.mManager = this;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mBgExecutor = executor;
        dumpManager.registerNormalDumpable("PeopleSpaceWidgetMgr", this);
        this.mUserTracker = userTracker;
        keyguardUpdateMonitor.registerCallback(anonymousClass1);
    }

    public static Set getNewWidgets(Set set, Map map) {
        Stream stream = set.stream();
        PeopleSpaceWidgetManager$$ExternalSyntheticLambda8 peopleSpaceWidgetManager$$ExternalSyntheticLambda8 = new PeopleSpaceWidgetManager$$ExternalSyntheticLambda8();
        peopleSpaceWidgetManager$$ExternalSyntheticLambda8.f$0 = map;
        VarHandle.storeStoreFence();
        return (Set) stream.map(peopleSpaceWidgetManager$$ExternalSyntheticLambda8).filter(new PeopleSpaceWidgetManager$$ExternalSyntheticLambda0(2)).collect(Collectors.toSet());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getNotificationPolicyState() {
        /*
            r4 = this;
            android.app.NotificationManager r0 = r4.mNotificationManager
            android.app.NotificationManager$Policy r0 = r0.getNotificationPolicy()
            int r1 = r0.suppressedVisualEffects
            boolean r1 = android.app.NotificationManager.Policy.areAllVisualEffectsSuppressed(r1)
            r2 = 1
            if (r1 != 0) goto L10
            return r2
        L10:
            android.app.NotificationManager r4 = r4.mNotificationManager
            int r4 = r4.getCurrentInterruptionFilter()
            if (r4 == r2) goto L45
            r1 = 2
            if (r4 == r1) goto L1c
            goto L44
        L1c:
            boolean r4 = r0.allowConversations()
            if (r4 == 0) goto L2b
            int r4 = r0.priorityConversationSenders
            if (r4 != r2) goto L27
            return r2
        L27:
            if (r4 != r1) goto L2b
            r4 = 4
            goto L2c
        L2b:
            r4 = 0
        L2c:
            boolean r3 = r0.allowMessages()
            if (r3 == 0) goto L41
            int r0 = r0.allowMessagesFrom()
            if (r0 == r2) goto L3e
            if (r0 == r1) goto L3b
            return r2
        L3b:
            r4 = r4 | 8
            return r4
        L3e:
            r4 = r4 | 16
            return r4
        L41:
            if (r4 == 0) goto L44
            return r4
        L44:
            return r1
        L45:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.people.widget.PeopleSpaceWidgetManager.getNotificationPolicyState():int");
    }

    public final void addNewWidget(int i, PeopleTileKey peopleTileKey) {
        PeopleTileKey keyFromStorageByWidgetId;
        try {
            PeopleSpaceTile tileFromPersistentStorage = getTileFromPersistentStorage(peopleTileKey, i, false);
            if (tileFromPersistentStorage == null) {
                return;
            }
            PeopleSpaceTile peopleSpaceTileAugmentTileFromNotificationEntryManager = augmentTileFromNotificationEntryManager(tileFromPersistentStorage, Optional.of(Integer.valueOf(i)));
            synchronized (this.mLock) {
                keyFromStorageByWidgetId = getKeyFromStorageByWidgetId(i);
            }
            if (PeopleTileKey.isValid(keyFromStorageByWidgetId)) {
                deleteWidgets(new int[]{i});
            } else {
                this.mUiEventLogger.log(PeopleSpaceUtils.PeopleSpaceWidgetEvent.PEOPLE_SPACE_WIDGET_ADDED);
            }
            synchronized (this.mLock) {
                PeopleSpaceUtils.setSharedPreferencesStorageForTile(this.mContext, peopleTileKey, i, peopleSpaceTileAugmentTileFromNotificationEntryManager.getContactUri(), this.mBackupManager);
            }
            registerConversationListenerIfNeeded(i, peopleTileKey);
            try {
                this.mLauncherApps.cacheShortcuts(peopleSpaceTileAugmentTileFromNotificationEntryManager.getPackageName(), Collections.singletonList(peopleSpaceTileAugmentTileFromNotificationEntryManager.getId()), peopleSpaceTileAugmentTileFromNotificationEntryManager.getUserHandle(), 2);
            } catch (Exception e) {
                Log.w("PeopleSpaceWidgetMgr", "failed to cache shortcut for widget " + i, e);
            }
            Executor executor = this.mBgExecutor;
            PeopleSpaceWidgetManager$$ExternalSyntheticLambda11 peopleSpaceWidgetManager$$ExternalSyntheticLambda11 = new PeopleSpaceWidgetManager$$ExternalSyntheticLambda11();
            peopleSpaceWidgetManager$$ExternalSyntheticLambda11.f$0 = this;
            peopleSpaceWidgetManager$$ExternalSyntheticLambda11.f$1 = i;
            peopleSpaceWidgetManager$$ExternalSyntheticLambda11.f$2 = peopleSpaceTileAugmentTileFromNotificationEntryManager;
            VarHandle.storeStoreFence();
            executor.execute(peopleSpaceWidgetManager$$ExternalSyntheticLambda11);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("PeopleSpaceWidgetMgr", "Cannot add widget " + i + " since app was uninstalled");
        }
    }

    public final PeopleSpaceTile augmentTileFromNotificationEntryManager(PeopleSpaceTile peopleSpaceTile, Optional optional) {
        return augmentTileFromNotifications(peopleSpaceTile, new PeopleTileKey(peopleSpaceTile), peopleSpaceTile.getContactUri() != null ? peopleSpaceTile.getContactUri().toString() : null, groupConversationNotifications(this.mNotifCollection.getAllNotifs()), optional);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.util.List] */
    public final PeopleSpaceTile augmentTileFromNotifications(PeopleSpaceTile peopleSpaceTile, PeopleTileKey peopleTileKey, String str, Map map, Optional optional) {
        Person senderPerson;
        List<Notification.MessagingStyle.Message> messagingStyleMessages;
        ArrayList arrayList;
        boolean z = this.mPackageManager.checkPermission("android.permission.READ_CONTACTS", peopleSpaceTile.getPackageName()) == 0;
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            PackageManager packageManager = this.mPackageManager;
            PeopleTileKey peopleTileKey2 = PeopleSpaceUtils.EMPTY_KEY;
            if (TextUtils.isEmpty(str)) {
                arrayList = new ArrayList();
            } else {
                Stream streamFlatMap = map.entrySet().stream().flatMap(new PeopleSpaceUtils$$ExternalSyntheticLambda0());
                PeopleSpaceUtils$$ExternalSyntheticLambda1 peopleSpaceUtils$$ExternalSyntheticLambda1 = new PeopleSpaceUtils$$ExternalSyntheticLambda1();
                peopleSpaceUtils$$ExternalSyntheticLambda1.f$0 = packageManager;
                peopleSpaceUtils$$ExternalSyntheticLambda1.f$1 = str;
                VarHandle.storeStoreFence();
                arrayList = (List) streamFlatMap.filter(peopleSpaceUtils$$ExternalSyntheticLambda1).collect(Collectors.toList());
            }
            arrayList2 = arrayList;
            arrayList2.isEmpty();
        }
        Set hashSet = (Set) map.get(peopleTileKey);
        if (hashSet == null) {
            hashSet = new HashSet();
        }
        if (hashSet.isEmpty() && arrayList2.isEmpty()) {
            return PeopleSpaceUtils.removeNotificationFields(peopleSpaceTile);
        }
        hashSet.addAll(arrayList2);
        PeopleTileKey peopleTileKey3 = PeopleSpaceUtils.EMPTY_KEY;
        Iterator it = hashSet.iterator();
        int size = 0;
        while (it.hasNext()) {
            Notification notification = ((NotificationEntry) it.next()).getSbn().getNotification();
            if (!NotificationHelper.isMissedCall(notification) && (messagingStyleMessages = NotificationHelper.getMessagingStyleMessages(notification)) != null) {
                size = messagingStyleMessages.size() + size;
            }
        }
        NotificationHelper.AnonymousClass1 anonymousClass1 = NotificationHelper.notificationEntryComparator;
        CharSequence name = null;
        NotificationEntry notificationEntry = hashSet.isEmpty() ? null : (NotificationEntry) hashSet.stream().filter(new NotificationHelper$$ExternalSyntheticLambda0()).sorted(NotificationHelper.notificationEntryComparator).findFirst().orElse(null);
        Context context = this.mContext;
        BackupManager backupManager = this.mBackupManager;
        if (notificationEntry == null || notificationEntry.getSbn().getNotification() == null) {
            return PeopleSpaceUtils.removeNotificationFields(peopleSpaceTile);
        }
        StatusBarNotification sbn = notificationEntry.getSbn();
        Notification notification2 = sbn.getNotification();
        PeopleSpaceTile.Builder builder = peopleSpaceTile.toBuilder();
        String contactUri = NotificationHelper.getContactUri(sbn);
        if (optional.isPresent() && peopleSpaceTile.getContactUri() == null && !TextUtils.isEmpty(contactUri)) {
            Uri uri = Uri.parse(contactUri);
            PeopleSpaceUtils.setSharedPreferencesStorageForTile(context, new PeopleTileKey(peopleSpaceTile), ((Integer) optional.get()).intValue(), uri, backupManager);
            builder.setContactUri(uri);
        }
        boolean zIsMissedCall = NotificationHelper.isMissedCall(notification2);
        List<Notification.MessagingStyle.Message> messagingStyleMessages2 = NotificationHelper.getMessagingStyleMessages(notification2);
        if (!zIsMissedCall && ArrayUtils.isEmpty(messagingStyleMessages2)) {
            return PeopleSpaceUtils.removeNotificationFields(builder.build());
        }
        Notification.MessagingStyle.Message message = messagingStyleMessages2 != null ? messagingStyleMessages2.get(0) : null;
        CharSequence text = (!zIsMissedCall || ((message == null || TextUtils.isEmpty(message.getText())) ? false : true)) ? message.getText() : context.getString(R.string.missed_call);
        Uri dataUri = (message == null || !MessagingMessage.hasImage(message)) ? null : message.getDataUri();
        if (notification2.extras.getBoolean("android.isGroupConversation", false) && (senderPerson = message.getSenderPerson()) != null) {
            name = senderPerson.getName();
        }
        return builder.setLastInteractionTimestamp(sbn.getPostTime()).setNotificationKey(sbn.getKey()).setNotificationCategory(notification2.category).setNotificationContent(text).setNotificationSender(name).setNotificationDataUri(dataUri).setMessagesCount(size).build();
    }

    public final void deleteWidgets(int[] iArr) {
        PeopleTileKey peopleTileKey;
        HashSet hashSet;
        String string;
        for (int i : iArr) {
            this.mUiEventLogger.log(PeopleSpaceUtils.PeopleSpaceWidgetEvent.PEOPLE_SPACE_WIDGET_DELETED);
            synchronized (this.mLock) {
                try {
                    SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(String.valueOf(i), 0);
                    peopleTileKey = new PeopleTileKey(sharedPreferences.getString("shortcut_id", null), sharedPreferences.getInt("user_id", -1), sharedPreferences.getString("package_name", null));
                    if (!PeopleTileKey.isValid(peopleTileKey)) {
                        Log.e("PeopleSpaceWidgetMgr", "Invalid tile key trying to remove widget " + i);
                        return;
                    }
                    hashSet = new HashSet(this.mSharedPrefs.getStringSet(peopleTileKey.toString(), new HashSet()));
                    string = this.mSharedPrefs.getString(String.valueOf(i), null);
                } finally {
                }
            }
            synchronized (this.mLock) {
                PeopleSpaceUtils.removeSharedPreferencesStorageForTile(this.mContext, peopleTileKey, i, string);
            }
            if (hashSet.contains(String.valueOf(i)) && hashSet.size() == 1) {
                Map map = mListeners;
                synchronized (map) {
                    try {
                        TileConversationListener tileConversationListener = (TileConversationListener) map.get(peopleTileKey);
                        if (tileConversationListener != null) {
                            map.remove(peopleTileKey);
                            this.mPeopleManager.unregisterConversationListener(tileConversationListener);
                        }
                    } finally {
                    }
                }
                try {
                    this.mLauncherApps.uncacheShortcuts(peopleTileKey.getPackageName(), Collections.singletonList(peopleTileKey.getShortcutId()), UserHandle.of(peopleTileKey.getUserId()), 2);
                } catch (Exception e) {
                    Log.d("PeopleSpaceWidgetMgr", "failed to uncache shortcut", e);
                }
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        Trace.traceBegin(4096L, "PeopleSpaceWidgetMgr.dump");
        Map<String, ?> all = PreferenceManager.getDefaultSharedPreferences(this.mContext).getAll();
        printWriter.println("People widget list:");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            int iOrdinal = PeopleBackupHelper.getEntryType(entry).ordinal();
            if (iOrdinal == 1) {
                SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(key, 0);
                printWriter.print("People widget (valid) [");
                printWriter.print(key);
                printWriter.print("] shortcut id: \"");
                printWriter.print(sharedPreferences.getString("shortcut_id", ""));
                printWriter.print("\", user id: ");
                printWriter.print(sharedPreferences.getInt("user_id", -1));
                printWriter.print(", package: ");
                printWriter.println(sharedPreferences.getString("package_name", ""));
            } else if (iOrdinal == 2 || iOrdinal == 3) {
                printWriter.print("Extra data [");
                printWriter.print(key);
                printWriter.print(" : ");
                printWriter.print((Set) entry.getValue());
                printWriter.println("]");
            }
        }
        Trace.traceEnd(4096L);
    }

    public final PeopleTileKey getKeyFromStorageByWidgetId(int i) {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(String.valueOf(i), 0);
        return new PeopleTileKey(sharedPreferences.getString("shortcut_id", ""), sharedPreferences.getInt("user_id", -1), sharedPreferences.getString("package_name", ""));
    }

    public final Set getMatchingKeyWidgetIds(PeopleTileKey peopleTileKey) {
        return !PeopleTileKey.isValid(peopleTileKey) ? new HashSet() : new HashSet(this.mSharedPrefs.getStringSet(peopleTileKey.toString(), new HashSet()));
    }

    public final Set getMatchingUriWidgetIds(StatusBarNotification statusBarNotification, PeopleSpaceUtils.NotificationAction notificationAction) {
        String contactUri;
        if (notificationAction.equals(PeopleSpaceUtils.NotificationAction.POSTED)) {
            NotificationHelper.AnonymousClass1 anonymousClass1 = NotificationHelper.notificationEntryComparator;
            Notification notification = statusBarNotification.getNotification();
            HashSet hashSet = null;
            if ((notification == null ? false : NotificationHelper.isMissedCall(notification)) && (contactUri = NotificationHelper.getContactUri(statusBarNotification)) != null) {
                HashSet hashSet2 = new HashSet(this.mSharedPrefs.getStringSet(contactUri, new HashSet()));
                if (!hashSet2.isEmpty()) {
                    hashSet = hashSet2;
                }
            }
            if (hashSet != null && !hashSet.isEmpty()) {
                this.mNotificationKeyToWidgetIdsMatchedByUri.put(statusBarNotification.getKey(), hashSet);
                return hashSet;
            }
        } else {
            Set set = (Set) this.mNotificationKeyToWidgetIdsMatchedByUri.remove(statusBarNotification.getKey());
            if (set != null && !set.isEmpty()) {
                return set;
            }
        }
        return new HashSet();
    }

    public final boolean getPackageSuspended(PeopleSpaceTile peopleSpaceTile) {
        boolean z = !TextUtils.isEmpty(peopleSpaceTile.getPackageName()) && this.mPackageManager.isPackageSuspended(peopleSpaceTile.getPackageName());
        PackageManager packageManager = this.mPackageManager;
        String packageName = peopleSpaceTile.getPackageName();
        PeopleTileKey peopleTileKey = PeopleSpaceUtils.EMPTY_KEY;
        packageManager.getApplicationInfoAsUser(packageName, 128, peopleSpaceTile.getUserHandle().getIdentifier());
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.widget.RemoteViews getPreview(java.lang.String r4, android.os.UserHandle r5, java.lang.String r6, android.os.Bundle r7) {
        /*
            r3 = this;
            r0 = 0
            android.app.people.IPeopleManager r1 = r3.mIPeopleManager     // Catch: java.lang.Exception -> L52
            int r5 = r5.getIdentifier()     // Catch: java.lang.Exception -> L52
            android.app.people.ConversationChannel r4 = r1.getConversation(r6, r5, r4)     // Catch: java.lang.Exception -> L52
            android.content.pm.LauncherApps r5 = r3.mLauncherApps     // Catch: java.lang.Exception -> L52
            com.android.systemui.people.widget.PeopleTileKey r6 = com.android.systemui.people.PeopleSpaceUtils.EMPTY_KEY     // Catch: java.lang.Exception -> L52
            java.lang.String r6 = "PeopleSpaceUtils"
            r1 = 0
            if (r4 != 0) goto L1b
            java.lang.String r4 = "ConversationChannel is null"
            android.util.Log.i(r6, r4)     // Catch: java.lang.Exception -> L52
        L19:
            r4 = r0
            goto L3b
        L1b:
            android.app.people.PeopleSpaceTile$Builder r2 = new android.app.people.PeopleSpaceTile$Builder     // Catch: java.lang.Exception -> L52
            r2.<init>(r4, r5)     // Catch: java.lang.Exception -> L52
            android.app.people.PeopleSpaceTile r4 = r2.build()     // Catch: java.lang.Exception -> L52
            if (r4 == 0) goto L32
            java.lang.CharSequence r5 = r4.getUserName()     // Catch: java.lang.Exception -> L52
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L52
            if (r5 != 0) goto L32
            r5 = 1
            goto L33
        L32:
            r5 = r1
        L33:
            if (r5 != 0) goto L3b
            java.lang.String r4 = "PeopleSpaceTile is not valid"
            android.util.Log.i(r6, r4)     // Catch: java.lang.Exception -> L52
            goto L19
        L3b:
            if (r4 != 0) goto L3e
            return r0
        L3e:
            java.util.Optional r5 = java.util.Optional.empty()
            android.app.people.PeopleSpaceTile r4 = r3.augmentTileFromNotificationEntryManager(r4, r5)
            android.content.Context r3 = r3.mContext
            com.android.systemui.people.widget.PeopleTileKey r5 = new com.android.systemui.people.widget.PeopleTileKey
            r5.<init>(r4)
            android.widget.RemoteViews r3 = com.android.systemui.people.PeopleTileViewHelper.createRemoteViews(r3, r4, r1, r7, r5)
            return r3
        L52:
            r3 = move-exception
            java.lang.String r4 = "PeopleSpaceWidgetMgr"
            java.lang.String r5 = "failed to get conversation or tile"
            android.util.Log.w(r4, r5, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.people.widget.PeopleSpaceWidgetManager.getPreview(java.lang.String, android.os.UserHandle, java.lang.String, android.os.Bundle):android.widget.RemoteViews");
    }

    @NonNull
    public List<PeopleSpaceTile> getPriorityTiles() {
        return PeopleSpaceUtils.getSortedTiles(this.mIPeopleManager, this.mLauncherApps, this.mUserManager, this.mINotificationManager.getConversations(true).getList().stream().filter(new PeopleSpaceWidgetManager$$ExternalSyntheticLambda0(0)).map(new PeopleSpaceWidgetManager$$ExternalSyntheticLambda1(0)));
    }

    @NonNull
    public List<PeopleSpaceTile> getRecentTiles() {
        return PeopleSpaceUtils.getSortedTiles(this.mIPeopleManager, this.mLauncherApps, this.mUserManager, Stream.concat(this.mINotificationManager.getConversations(false).getList().stream().filter(new PeopleSpaceWidgetManager$$ExternalSyntheticLambda0(1)).map(new PeopleSpaceWidgetManager$$ExternalSyntheticLambda1(2)), this.mIPeopleManager.getRecentConversations().getList().stream().map(new PeopleSpaceWidgetManager$$ExternalSyntheticLambda1(3))));
    }

    public final PeopleSpaceTile getTileForExistingWidget(int i) {
        try {
            return getTileForExistingWidgetThrowing(i);
        } catch (Exception e) {
            Log.e("PeopleSpaceWidgetMgr", "failed to retrieve tile for existing widget " + i, e);
            return null;
        }
    }

    public final PeopleSpaceTile getTileForExistingWidgetThrowing(int i) {
        PeopleSpaceTile peopleSpaceTile;
        Map map = mTiles;
        synchronized (map) {
            peopleSpaceTile = (PeopleSpaceTile) map.get(Integer.valueOf(i));
        }
        if (peopleSpaceTile != null) {
            return peopleSpaceTile;
        }
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(String.valueOf(i), 0);
        return getTileFromPersistentStorage(new PeopleTileKey(sharedPreferences.getString("shortcut_id", ""), sharedPreferences.getInt("user_id", -1), sharedPreferences.getString("package_name", "")), i, true);
    }

    public final PeopleSpaceTile getTileFromPersistentStorage(PeopleTileKey peopleTileKey, int i, boolean z) {
        if (!PeopleTileKey.isValid(peopleTileKey)) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Invalid tile key finding tile for existing widget ", "PeopleSpaceWidgetMgr");
            return null;
        }
        IPeopleManager iPeopleManager = this.mIPeopleManager;
        if (iPeopleManager == null || this.mLauncherApps == null) {
            Log.d("PeopleSpaceWidgetMgr", "System services are null");
            return null;
        }
        try {
            ConversationChannel conversation = iPeopleManager.getConversation(peopleTileKey.getPackageName(), peopleTileKey.getUserId(), peopleTileKey.getShortcutId());
            if (conversation == null) {
                return null;
            }
            PeopleSpaceTile.Builder builder = new PeopleSpaceTile.Builder(conversation, this.mLauncherApps);
            String string = this.mSharedPrefs.getString(String.valueOf(i), null);
            if (z && string != null && builder.build().getContactUri() == null) {
                builder.setContactUri(Uri.parse(string));
            }
            return getTileWithCurrentState(builder.build(), "android.intent.action.BOOT_COMPLETED");
        } catch (RemoteException e) {
            Log.e("PeopleSpaceWidgetMgr", "getTileFromPersistentStorage failing for widget " + i, e);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.app.people.PeopleSpaceTile getTileWithCurrentState(android.app.people.PeopleSpaceTile r5, java.lang.String r6) {
        /*
            r4 = this;
            android.app.people.PeopleSpaceTile$Builder r0 = r5.toBuilder()
            int r1 = r6.hashCode()
            r2 = 0
            r3 = 1
            switch(r1) {
                case -1238404651: goto L5b;
                case -1001645458: goto L4b;
                case -864107122: goto L42;
                case -19011148: goto L39;
                case 798292259: goto L32;
                case 833559602: goto L29;
                case 1290767157: goto L20;
                case 2106958107: goto Lf;
                default: goto Ld;
            }
        Ld:
            goto L7a
        Lf:
            java.lang.String r1 = "android.app.action.INTERRUPTION_FILTER_CHANGED"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L7a
            int r4 = r4.getNotificationPolicyState()
            r0.setNotificationPolicyState(r4)
            goto La0
        L20:
            java.lang.String r1 = "android.intent.action.PACKAGES_UNSUSPENDED"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L7a
            goto L53
        L29:
            java.lang.String r1 = "android.intent.action.USER_UNLOCKED"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L7a
            goto L63
        L32:
            java.lang.String r1 = "android.intent.action.BOOT_COMPLETED"
            boolean r6 = r6.equals(r1)
            goto L7a
        L39:
            java.lang.String r1 = "android.intent.action.LOCALE_CHANGED"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L7a
            goto La0
        L42:
            java.lang.String r1 = "android.intent.action.MANAGED_PROFILE_AVAILABLE"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L7a
            goto L63
        L4b:
            java.lang.String r1 = "android.intent.action.PACKAGES_SUSPENDED"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L7a
        L53:
            boolean r4 = r4.getPackageSuspended(r5)
            r0.setIsPackageSuspended(r4)
            goto La0
        L5b:
            java.lang.String r1 = "android.intent.action.MANAGED_PROFILE_UNAVAILABLE"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L7a
        L63:
            android.os.UserHandle r6 = r5.getUserHandle()
            if (r6 == 0) goto L76
            android.os.UserManager r4 = r4.mUserManager
            android.os.UserHandle r5 = r5.getUserHandle()
            boolean r4 = r4.isQuietModeEnabled(r5)
            if (r4 == 0) goto L76
            r2 = r3
        L76:
            r0.setIsUserQuieted(r2)
            goto La0
        L7a:
            android.os.UserHandle r6 = r5.getUserHandle()
            if (r6 == 0) goto L8d
            android.os.UserManager r6 = r4.mUserManager
            android.os.UserHandle r1 = r5.getUserHandle()
            boolean r6 = r6.isQuietModeEnabled(r1)
            if (r6 == 0) goto L8d
            r2 = r3
        L8d:
            android.app.people.PeopleSpaceTile$Builder r6 = r0.setIsUserQuieted(r2)
            boolean r5 = r4.getPackageSuspended(r5)
            android.app.people.PeopleSpaceTile$Builder r5 = r6.setIsPackageSuspended(r5)
            int r4 = r4.getNotificationPolicyState()
            r5.setNotificationPolicyState(r4)
        La0:
            android.app.people.PeopleSpaceTile r4 = r0.build()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.people.widget.PeopleSpaceWidgetManager.getTileWithCurrentState(android.app.people.PeopleSpaceTile, java.lang.String):android.app.people.PeopleSpaceTile");
    }

    public final Map groupConversationNotifications(Collection collection) {
        Stream stream = collection.stream();
        PeopleSpaceWidgetManager$$ExternalSyntheticLambda5 peopleSpaceWidgetManager$$ExternalSyntheticLambda5 = new PeopleSpaceWidgetManager$$ExternalSyntheticLambda5(0);
        peopleSpaceWidgetManager$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        return (Map) stream.filter(peopleSpaceWidgetManager$$ExternalSyntheticLambda5).collect(Collectors.groupingBy(new PeopleSpaceWidgetManager$$ExternalSyntheticLambda1(4), Collectors.mapping(Function.identity(), Collectors.toSet())));
    }

    public final void registerConversationListenerIfNeeded(int i, PeopleTileKey peopleTileKey) {
        if (!PeopleTileKey.isValid(peopleTileKey)) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Invalid tile key registering listener for widget ", "PeopleSpaceWidgetMgr");
            return;
        }
        TileConversationListener tileConversationListener = new TileConversationListener();
        tileConversationListener.this$0 = this;
        VarHandle.storeStoreFence();
        Map map = mListeners;
        synchronized (map) {
            try {
                if (map.containsKey(peopleTileKey)) {
                    return;
                }
                map.put(peopleTileKey, tileConversationListener);
                this.mPeopleManager.registerConversationListener(peopleTileKey.getPackageName(), peopleTileKey.getUserId(), peopleTileKey.getShortcutId(), tileConversationListener, this.mContext.getMainExecutor());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void updateAppWidgetOptionsAndView(int i, PeopleSpaceTile peopleSpaceTile) {
        if (this.mAppWidgetManagerOptional.isEmpty()) {
            return;
        }
        if (peopleSpaceTile == null) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Storing null tile for widget ", "PeopleSpaceWidgetMgr");
        }
        Map map = mTiles;
        synchronized (map) {
            map.put(Integer.valueOf(i), peopleSpaceTile);
        }
        Bundle appWidgetOptions = ((AppWidgetManager) this.mAppWidgetManagerOptional.get()).getAppWidgetOptions(i);
        if (this.mAppWidgetManagerOptional.isEmpty()) {
            return;
        }
        PeopleTileKey keyFromStorageByWidgetId = getKeyFromStorageByWidgetId(i);
        if (!PeopleTileKey.isValid(keyFromStorageByWidgetId)) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Invalid tile key updating widget ", "PeopleSpaceWidgetMgr");
        } else {
            ((AppWidgetManager) this.mAppWidgetManagerOptional.get()).updateAppWidget(i, PeopleTileViewHelper.createRemoteViews(this.mContext, peopleSpaceTile, i, appWidgetOptions, keyFromStorageByWidgetId));
        }
    }

    @VisibleForTesting
    public void updateGeneratedPreviewForUser(UserHandle userHandle) {
        if (this.mUpdatedPreviews.get(userHandle.getIdentifier()) || !this.mUserManager.isUserUnlocked(userHandle) || this.mAppWidgetManagerOptional.isEmpty()) {
            return;
        }
        ComponentName componentName = new ComponentName(this.mContext, (Class<?>) PeopleSpaceWidgetProvider.class);
        Stream<AppWidgetProviderInfo> stream = ((AppWidgetManager) this.mAppWidgetManagerOptional.get()).getInstalledProvidersForPackage(this.mContext.getPackageName(), userHandle).stream();
        PeopleSpaceWidgetManager$$ExternalSyntheticLambda5 peopleSpaceWidgetManager$$ExternalSyntheticLambda5 = new PeopleSpaceWidgetManager$$ExternalSyntheticLambda5(1);
        peopleSpaceWidgetManager$$ExternalSyntheticLambda5.f$0 = componentName;
        VarHandle.storeStoreFence();
        if (stream.noneMatch(peopleSpaceWidgetManager$$ExternalSyntheticLambda5)) {
            return;
        }
        this.mUpdatedPreviews.put(userHandle.getIdentifier(), ((AppWidgetManager) this.mAppWidgetManagerOptional.get()).setWidgetPreview(componentName, 3, new RemoteViews(this.mContext.getPackageName(), R.layout.people_space_placeholder_layout)));
    }

    public final void updateSingleConversationWidgets(int[] iArr) {
        HashMap map = new HashMap();
        for (int i : iArr) {
            PeopleSpaceTile tileForExistingWidget = getTileForExistingWidget(i);
            if (tileForExistingWidget == null) {
                WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Matching conversation not found for widget ", "PeopleSpaceWidgetMgr");
            }
            updateAppWidgetOptionsAndView(i, tileForExistingWidget);
            map.put(Integer.valueOf(i), tileForExistingWidget);
            if (tileForExistingWidget != null) {
                registerConversationListenerIfNeeded(i, new PeopleTileKey(tileForExistingWidget));
            }
        }
        Context context = this.mContext;
        PeopleTileKey peopleTileKey = PeopleSpaceUtils.EMPTY_KEY;
        PeopleSpaceUtils$$ExternalSyntheticLambda2 peopleSpaceUtils$$ExternalSyntheticLambda2 = new PeopleSpaceUtils$$ExternalSyntheticLambda2();
        peopleSpaceUtils$$ExternalSyntheticLambda2.f$0 = context;
        peopleSpaceUtils$$ExternalSyntheticLambda2.f$1 = this.mManager;
        peopleSpaceUtils$$ExternalSyntheticLambda2.f$2 = map;
        peopleSpaceUtils$$ExternalSyntheticLambda2.f$3 = iArr;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(peopleSpaceUtils$$ExternalSyntheticLambda2);
    }

    public final void updateStorageAndViewWithConversationData(ConversationChannel conversationChannel, int i) {
        PeopleSpaceTile tileForExistingWidget = getTileForExistingWidget(i);
        if (tileForExistingWidget == null) {
            return;
        }
        PeopleSpaceTile.Builder builder = tileForExistingWidget.toBuilder();
        ShortcutInfo shortcutInfo = conversationChannel.getShortcutInfo();
        Uri uri = null;
        if (shortcutInfo.getPersons() != null && shortcutInfo.getPersons().length > 0) {
            Person person = shortcutInfo.getPersons()[0];
            if (person.getUri() != null) {
                uri = Uri.parse(person.getUri());
            }
        }
        CharSequence label = shortcutInfo.getLabel();
        if (label != null) {
            builder.setUserName(label);
        }
        Icon iconConvertDrawableToIcon = PeopleSpaceTile.convertDrawableToIcon(this.mLauncherApps.getShortcutIconDrawable(shortcutInfo, 0));
        if (iconConvertDrawableToIcon != null) {
            builder.setUserIcon(iconConvertDrawableToIcon);
        }
        NotificationChannel notificationChannel = conversationChannel.getNotificationChannel();
        if (notificationChannel != null) {
            builder.setIsImportantConversation(notificationChannel.isImportantConversation());
        }
        builder.setContactUri(uri).setStatuses(conversationChannel.getStatuses()).setLastInteractionTimestamp(conversationChannel.getLastEventTimestamp());
        updateAppWidgetOptionsAndView(i, builder.build());
    }

    public final void updateWidgetIdsBasedOnNotifications(Set set, Collection collection) {
        if (set.isEmpty()) {
            return;
        }
        try {
            Map mapGroupConversationNotifications = groupConversationNotifications(collection);
            Stream map = set.stream().map(new PeopleSpaceWidgetManager$$ExternalSyntheticLambda1(1));
            Function functionIdentity = Function.identity();
            PeopleSpaceWidgetManager$$ExternalSyntheticLambda14 peopleSpaceWidgetManager$$ExternalSyntheticLambda14 = new PeopleSpaceWidgetManager$$ExternalSyntheticLambda14();
            peopleSpaceWidgetManager$$ExternalSyntheticLambda14.f$0 = this;
            peopleSpaceWidgetManager$$ExternalSyntheticLambda14.f$1 = mapGroupConversationNotifications;
            VarHandle.storeStoreFence();
            Map map2 = (Map) map.collect(Collectors.toMap(functionIdentity, peopleSpaceWidgetManager$$ExternalSyntheticLambda14));
            PeopleSpaceWidgetManager$$ExternalSyntheticLambda15 peopleSpaceWidgetManager$$ExternalSyntheticLambda15 = new PeopleSpaceWidgetManager$$ExternalSyntheticLambda15();
            peopleSpaceWidgetManager$$ExternalSyntheticLambda15.f$0 = this;
            VarHandle.storeStoreFence();
            map2.forEach(peopleSpaceWidgetManager$$ExternalSyntheticLambda15);
        } catch (Exception e) {
            Log.e("PeopleSpaceWidgetMgr", "updateWidgetIdsBasedOnNotifications failing", e);
        }
    }

    public final void updateWidgets(int[] iArr) {
        Executor executor = this.mBgExecutor;
        PeopleSpaceWidgetManager$$ExternalSyntheticLambda10 peopleSpaceWidgetManager$$ExternalSyntheticLambda10 = new PeopleSpaceWidgetManager$$ExternalSyntheticLambda10(0);
        peopleSpaceWidgetManager$$ExternalSyntheticLambda10.f$0 = this;
        peopleSpaceWidgetManager$$ExternalSyntheticLambda10.f$1 = iArr;
        VarHandle.storeStoreFence();
        executor.execute(peopleSpaceWidgetManager$$ExternalSyntheticLambda10);
    }

    @VisibleForTesting
    public void updateWidgetsFromBroadcastInBackground(String str) {
        int[] appWidgetIds;
        if (this.mAppWidgetManagerOptional.isEmpty() || (appWidgetIds = ((AppWidgetManager) this.mAppWidgetManagerOptional.get()).getAppWidgetIds(new ComponentName(this.mContext, (Class<?>) PeopleSpaceWidgetProvider.class))) == null) {
            return;
        }
        for (int i : appWidgetIds) {
            try {
                synchronized (this.mLock) {
                    try {
                        PeopleSpaceTile tileForExistingWidgetThrowing = getTileForExistingWidgetThrowing(i);
                        if (tileForExistingWidgetThrowing == null) {
                            Log.e("PeopleSpaceWidgetMgr", "Matching conversation not found for widget " + i);
                        } else {
                            updateAppWidgetOptionsAndView(i, getTileWithCurrentState(tileForExistingWidgetThrowing, str));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("PeopleSpaceWidgetMgr", "Package no longer found for widget " + i, e);
                JobScheduler jobScheduler = (JobScheduler) this.mContext.getSystemService(JobScheduler.class);
                if (jobScheduler == null || jobScheduler.getPendingJob(74823873) == null) {
                    synchronized (this.mLock) {
                        updateAppWidgetOptionsAndView(i, null);
                        deleteWidgets(new int[]{i});
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public final void updateWidgetsWithNotificationChanged(StatusBarNotification statusBarNotification, PeopleSpaceUtils.NotificationAction notificationAction) {
        Collection<NotificationEntry> allNotifs = this.mNotifCollection.getAllNotifs();
        Executor executor = this.mBgExecutor;
        PeopleSpaceWidgetManager$$ExternalSyntheticLambda12 peopleSpaceWidgetManager$$ExternalSyntheticLambda12 = new PeopleSpaceWidgetManager$$ExternalSyntheticLambda12();
        peopleSpaceWidgetManager$$ExternalSyntheticLambda12.f$0 = this;
        peopleSpaceWidgetManager$$ExternalSyntheticLambda12.f$1 = statusBarNotification;
        peopleSpaceWidgetManager$$ExternalSyntheticLambda12.f$2 = notificationAction;
        peopleSpaceWidgetManager$$ExternalSyntheticLambda12.f$3 = allNotifs;
        VarHandle.storeStoreFence();
        executor.execute(peopleSpaceWidgetManager$$ExternalSyntheticLambda12);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.people.widget.PeopleSpaceWidgetManager$2, reason: invalid class name */
    public final class AnonymousClass2 implements NotificationListener.NotificationHandler {
        public AnonymousClass2() {
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
            PeopleSpaceWidgetManager peopleSpaceWidgetManager = PeopleSpaceWidgetManager.this;
            if (!peopleSpaceWidgetManager.mAppWidgetManagerOptional.isEmpty() && notificationChannel.isConversation()) {
                Executor executor = peopleSpaceWidgetManager.mBgExecutor;
                PeopleSpaceWidgetManager$$ExternalSyntheticLambda10 peopleSpaceWidgetManager$$ExternalSyntheticLambda10 = new PeopleSpaceWidgetManager$$ExternalSyntheticLambda10(1);
                peopleSpaceWidgetManager$$ExternalSyntheticLambda10.f$0 = this;
                peopleSpaceWidgetManager$$ExternalSyntheticLambda10.f$1 = userHandle;
                VarHandle.storeStoreFence();
                executor.execute(peopleSpaceWidgetManager$$ExternalSyntheticLambda10);
            }
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationPosted(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
            PeopleSpaceWidgetManager.this.updateWidgetsWithNotificationChanged(statusBarNotification, PeopleSpaceUtils.NotificationAction.POSTED);
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationRankingUpdate(NotificationListenerService.RankingMap rankingMap) {
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationRemoved(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
            PeopleSpaceWidgetManager.this.updateWidgetsWithNotificationChanged(statusBarNotification, PeopleSpaceUtils.NotificationAction.REMOVED);
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationsInitialized() {
        }

        @Override // com.android.systemui.statusbar.NotificationListener.NotificationHandler
        public final void onNotificationRemoved(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, int i) {
            PeopleSpaceWidgetManager.this.updateWidgetsWithNotificationChanged(statusBarNotification, PeopleSpaceUtils.NotificationAction.REMOVED);
        }
    }

    @VisibleForTesting
    public PeopleSpaceWidgetManager(Context context, Optional<AppWidgetManager> optional, IPeopleManager iPeopleManager, PeopleManager peopleManager, LauncherApps launcherApps, CommonNotifCollection commonNotifCollection, PackageManager packageManager, Optional<Bubbles> optional2, UserManager userManager, BackupManager backupManager, INotificationManager iNotificationManager, NotificationManager notificationManager, Executor executor, UserTracker userTracker) {
        this.mLock = new Object();
        this.mUiEventLogger = new UiEventLoggerImpl();
        this.mNotificationKeyToWidgetIdsMatchedByUri = new HashMap();
        this.mUpdatedPreviews = new SparseBooleanArray();
        this.mKeyguardUpdateMonitorCallback = new AnonymousClass1();
        this.mListener = new AnonymousClass2();
        this.mBaseBroadcastReceiver = new AnonymousClass3();
        this.mContext = context;
        this.mAppWidgetManagerOptional = optional;
        this.mIPeopleManager = iPeopleManager;
        this.mPeopleManager = peopleManager;
        this.mLauncherApps = launcherApps;
        this.mNotifCollection = commonNotifCollection;
        this.mPackageManager = packageManager;
        this.mBubblesOptional = optional2;
        this.mUserManager = userManager;
        this.mBackupManager = backupManager;
        this.mINotificationManager = iNotificationManager;
        this.mNotificationManager = notificationManager;
        this.mManager = this;
        this.mSharedPrefs = PreferenceManager.getDefaultSharedPreferences(context);
        this.mBgExecutor = executor;
        this.mUserTracker = userTracker;
    }
}
