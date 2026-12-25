package com.oplus.systemui.notification.extbutton.mcs;

import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.InitController;
import com.android.systemui.R;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.notification.extbutton.ExtButtonController;
import com.oplus.systemui.notification.extbutton.ExtButtonRowDataKt;
import com.oplus.systemui.notification.extbutton.debug.ExtButtonDebug;
import com.oplus.systemui.notification.extbutton.model.ExtButtonInfo;
import com.oplus.systemui.notification.extbutton.model.NotificationExtButtonEntry;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu.NotificationPopupMenuOperation;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplus.systemui.util.NotificationUtil;
import com.oplus.systemui.utils.OplusThemeApplyUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.function.Predicate;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationExtButtonMcsBridge implements CoreStartable, McsExtButtonCallback {
    public static final Companion Companion = new Companion();
    private static final String FLUSH_REASON_ENTRY_REMOVED = "entryRemoved";
    private static final String FLUSH_REASON_ENTRY_UPDATED = "entryUpdated";
    private static final String FLUSH_REASON_SAME_CHANNEL_ID = "sameChannelId";
    private static final String GROUP_CALLBACK_LOG_TAG = "ExtButtonGroupCallback";
    private static final String SCENE_CHANNEL_IMPORTANCE = "channel_importance";
    private final McsExtButtonApiClient api;
    private final Handler backgroundHandler;
    private final NotificationExtButtonMcsBridge$collectionListener$1 collectionListener;
    private final ConfigurationController configurationController;
    private final Context context;
    private final ExtButtonController controller;
    private final InitController initController;
    private final NotificationExtButtonMcsBridge$localeListener$1 localeListener;
    private final Handler mainHandler;
    private final CommonNotifCollection notifCollection;
    private final NotificationPopupMenuOperation popupMenuOperation;
    private AlertDialog silentDialog;
    private final LinkedHashMap<String, NotificationEntry> groupExtButtons = new LinkedHashMap<>(20);
    private volatile Map<String, Pair<String, String>> groupNamesSnapshot = MapsKt__MapsKt.emptyMap();
    private final LinkedHashMap<String, PendingGroupFlush> pendingGroupFlushes = new LinkedHashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PendingGroupFlush {
        public final boolean isAdd;
        private final WeakReference<ExpandableNotificationRow> row;
        private final WeakReference<ExpandableNotificationRow> summaryRow;
        private final String triggerKey;

        public PendingGroupFlush(boolean z, String str, WeakReference<ExpandableNotificationRow> weakReference, WeakReference<ExpandableNotificationRow> weakReference2) {
            this.isAdd = z;
            this.triggerKey = str;
            this.row = weakReference;
            this.summaryRow = weakReference2;
        }

        public final String component2() {
            return this.triggerKey;
        }

        public final WeakReference<ExpandableNotificationRow> component3() {
            return this.row;
        }

        public final WeakReference<ExpandableNotificationRow> component4() {
            return this.summaryRow;
        }

        public final PendingGroupFlush copy(boolean z, String str, WeakReference<ExpandableNotificationRow> weakReference, WeakReference<ExpandableNotificationRow> weakReference2) {
            return new PendingGroupFlush(z, str, weakReference, weakReference2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PendingGroupFlush)) {
                return false;
            }
            PendingGroupFlush pendingGroupFlush = (PendingGroupFlush) obj;
            return this.isAdd == pendingGroupFlush.isAdd && Intrinsics.areEqual(this.triggerKey, pendingGroupFlush.triggerKey) && Intrinsics.areEqual(this.row, pendingGroupFlush.row) && Intrinsics.areEqual(this.summaryRow, pendingGroupFlush.summaryRow);
        }

        public final WeakReference<ExpandableNotificationRow> getRow() {
            return this.row;
        }

        public final WeakReference<ExpandableNotificationRow> getSummaryRow() {
            return this.summaryRow;
        }

        public final String getTriggerKey() {
            return this.triggerKey;
        }

        public final int hashCode() {
            int iHashCode = (this.row.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isAdd) * 31, 31, this.triggerKey)) * 31;
            WeakReference<ExpandableNotificationRow> weakReference = this.summaryRow;
            return iHashCode + (weakReference == null ? 0 : weakReference.hashCode());
        }

        public String toString() {
            String str = this.triggerKey;
            WeakReference<ExpandableNotificationRow> weakReference = this.row;
            WeakReference<ExpandableNotificationRow> weakReference2 = this.summaryRow;
            StringBuilder sbM = AuthenticationResultModel$$ExternalSyntheticOutline0.m("PendingGroupFlush(isAdd=", ", triggerKey=", str, this.isAdd, ", row=");
            sbM.append(weakReference);
            sbM.append(", summaryRow=");
            sbM.append(weakReference2);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.extbutton.mcs.NotificationExtButtonMcsBridge$onGroupButtonAdd$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ExtButtonInfo $firstButton;
        public /* synthetic */ String $groupExtButtonKey;
        public /* synthetic */ ExtButtonInfo $secondButton;
        public /* synthetic */ String $title;
        public /* synthetic */ NotificationExtButtonMcsBridge this$0;

        @Override // java.lang.Runnable
        public final void run() {
            NotificationEntry notificationEntryFindGroupSummary;
            ExpandableNotificationRow row;
            String str = this.$title;
            ExtButtonInfo extButtonInfo = this.$firstButton;
            ExtButtonInfo extButtonInfo2 = this.$secondButton;
            NotificationExtButtonEntry notificationExtButtonEntry = (StringsKt__StringsKt.isBlank(str) || StringsKt__StringsKt.isBlank(extButtonInfo.getName()) || StringsKt__StringsKt.isBlank(extButtonInfo2.getName())) ? null : new NotificationExtButtonEntry(str, CollectionsKt__CollectionsKt.listOf((Object[]) new ExtButtonInfo[]{extButtonInfo, extButtonInfo2}));
            if (notificationExtButtonEntry == null || (notificationEntryFindGroupSummary = this.this$0.findGroupSummary(this.$groupExtButtonKey)) == null || (row = notificationEntryFindGroupSummary.getRow()) == null) {
                return;
            }
            OplusNotificationEntryEx ex = notificationEntryFindGroupSummary.getEx();
            OplusNotificationEntryExImpl oplusNotificationEntryExImpl = ex instanceof OplusNotificationEntryExImpl ? (OplusNotificationEntryExImpl) ex : null;
            if (oplusNotificationEntryExImpl == null) {
                return;
            }
            NotificationExtButtonEntry notificationExtButtonEntry2 = oplusNotificationEntryExImpl.getNotificationExtButtonEntry();
            if (notificationExtButtonEntry2 == null) {
                if (ExtButtonRowDataKt.getAttachedNotificationExtButtonView(row) != null) {
                    return;
                }
                oplusNotificationEntryExImpl.setNotificationExtButtonEntry(notificationExtButtonEntry);
                this.this$0.groupExtButtons.put(this.$groupExtButtonKey, notificationEntryFindGroupSummary);
                this.this$0.controller.onExtButtonAdded(row);
                return;
            }
            this.this$0.controller.cancelPendingHide(row);
            if (Intrinsics.areEqual(notificationExtButtonEntry2.getPrompt(), notificationExtButtonEntry.getPrompt())) {
                return;
            }
            oplusNotificationEntryExImpl.setNotificationExtButtonEntry(notificationExtButtonEntry);
            this.this$0.groupExtButtons.put(this.$groupExtButtonKey, notificationEntryFindGroupSummary);
            this.this$0.controller.updateExtButtonEntry(row, notificationExtButtonEntry);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.extbutton.mcs.NotificationExtButtonMcsBridge$onGroupButtonRemove$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC21101 implements Runnable {
        public /* synthetic */ Object $groupExtButtonKey;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NotificationExtButtonMcsBridge this$0;

        public /* synthetic */ RunnableC21101(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ExpandableNotificationRow row;
            switch (this.$r8$classId) {
                case 0:
                    NotificationEntry notificationEntryFindGroupSummary = this.this$0.findGroupSummary((String) this.$groupExtButtonKey);
                    if (notificationEntryFindGroupSummary != null && (row = notificationEntryFindGroupSummary.getRow()) != null) {
                        this.this$0.controller.onExtButtonRemoved(row);
                        break;
                    }
                    break;
                default:
                    Map map = (Map) this.$groupExtButtonKey;
                    NotificationExtButtonMcsBridge notificationExtButtonMcsBridge = this.this$0;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                    for (Map.Entry entry : map.entrySet()) {
                        linkedHashMap.put(entry.getKey(), NotificationExtButtonMcsBridge.access$resolveLocalizedAppName(notificationExtButtonMcsBridge, (StatusBarNotification) entry.getValue()));
                    }
                    Handler handler = this.this$0.mainHandler;
                    Map map2 = (Map) this.$groupExtButtonKey;
                    NotificationExtButtonMcsBridge notificationExtButtonMcsBridge2 = this.this$0;
                    NotificationExtButtonMcsBridge$requestLocaleNameRefresh$1$1$1 notificationExtButtonMcsBridge$requestLocaleNameRefresh$1$1$1 = new NotificationExtButtonMcsBridge$requestLocaleNameRefresh$1$1$1();
                    notificationExtButtonMcsBridge$requestLocaleNameRefresh$1$1$1.$requests = map2;
                    notificationExtButtonMcsBridge$requestLocaleNameRefresh$1$1$1.this$0 = notificationExtButtonMcsBridge2;
                    notificationExtButtonMcsBridge$requestLocaleNameRefresh$1$1$1.$appNames = linkedHashMap;
                    VarHandle.storeStoreFence();
                    handler.post(notificationExtButtonMcsBridge$requestLocaleNameRefresh$1$1$1);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.extbutton.mcs.NotificationExtButtonMcsBridge$onSilentDialogShow$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ String $content;
        public /* synthetic */ String $groupExtButtonKey;
        public /* synthetic */ String $title;
        public /* synthetic */ NotificationExtButtonMcsBridge this$0;

        @Override // java.lang.Runnable
        public final void run() {
            NotificationEntry notificationEntryFindGroupSummary = this.this$0.findGroupSummary(this.$groupExtButtonKey);
            ExpandableNotificationRow row = notificationEntryFindGroupSummary != null ? notificationEntryFindGroupSummary.getRow() : null;
            if (row == null) {
                return;
            }
            NotificationExtButtonMcsBridge.access$showAarSilentDialog(this.this$0, row, this.$title, this.$content);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.extbutton.mcs.NotificationExtButtonMcsBridge$removeListedGroupExtButton$1, reason: invalid class name and case insensitive filesystem */
    public final class C21111 implements Predicate {
        public /* synthetic */ String $entryKey;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return Intrinsics.areEqual(((NotificationEntry) ((Map.Entry) obj).getValue()).getKey(), this.$entryKey);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.extbutton.mcs.NotificationExtButtonMcsBridge$start$2, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC21122 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NotificationExtButtonMcsBridge this$0;

        public /* synthetic */ RunnableC21122(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            StatusBarNotification sbn;
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.api.init();
                    this.this$0.api.bindMcsCallBack(this.this$0);
                    break;
                default:
                    LinkedHashMap linkedHashMap = this.this$0.groupExtButtons;
                    NotificationExtButtonMcsBridge notificationExtButtonMcsBridge = this.this$0;
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        String str = (String) entry.getKey();
                        NotificationEntry entry2 = notificationExtButtonMcsBridge.notifCollection.getEntry(((NotificationEntry) entry.getValue()).getKey());
                        Pair pair = null;
                        if (entry2 != null && (sbn = entry2.getSbn()) != null && NotificationExtButtonMcsBridge.matchesGroupExtButtonKey(str, sbn)) {
                            pair = TuplesKt.to(str, sbn);
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    Map map = MapsKt__MapsKt.toMap(arrayList);
                    boolean zIsEmpty = map.isEmpty();
                    NotificationExtButtonMcsBridge notificationExtButtonMcsBridge2 = this.this$0;
                    if (zIsEmpty) {
                        notificationExtButtonMcsBridge2.groupNamesSnapshot = MapsKt__MapsKt.emptyMap();
                        this.this$0.api.onLocaleChange();
                        break;
                    } else {
                        Handler handler = notificationExtButtonMcsBridge2.backgroundHandler;
                        NotificationExtButtonMcsBridge notificationExtButtonMcsBridge3 = this.this$0;
                        RunnableC21101 runnableC21101 = new RunnableC21101(1);
                        runnableC21101.$groupExtButtonKey = map;
                        runnableC21101.this$0 = notificationExtButtonMcsBridge3;
                        VarHandle.storeStoreFence();
                        handler.post(runnableC21101);
                        break;
                    }
                    break;
            }
        }
    }

    public NotificationExtButtonMcsBridge(InitController initController, Context context, CommonNotifCollection commonNotifCollection, McsExtButtonApiClient mcsExtButtonApiClient, ExtButtonController extButtonController, NotificationPopupMenuOperation notificationPopupMenuOperation, ConfigurationController configurationController, Handler handler, Handler handler2) {
        this.initController = initController;
        this.context = context;
        this.notifCollection = commonNotifCollection;
        this.api = mcsExtButtonApiClient;
        this.controller = extButtonController;
        this.popupMenuOperation = notificationPopupMenuOperation;
        this.configurationController = configurationController;
        this.mainHandler = handler;
        this.backgroundHandler = handler2;
        NotificationExtButtonMcsBridge$collectionListener$1 notificationExtButtonMcsBridge$collectionListener$1 = new NotificationExtButtonMcsBridge$collectionListener$1();
        notificationExtButtonMcsBridge$collectionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.collectionListener = notificationExtButtonMcsBridge$collectionListener$1;
        NotificationExtButtonMcsBridge$localeListener$1 notificationExtButtonMcsBridge$localeListener$1 = new NotificationExtButtonMcsBridge$localeListener$1();
        notificationExtButtonMcsBridge$localeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.localeListener = notificationExtButtonMcsBridge$localeListener$1;
    }

    public static final void access$flushPendingGroupsForTrigger(NotificationExtButtonMcsBridge notificationExtButtonMcsBridge, String str, String str2) {
        Object next;
        String str3;
        Iterator<T> it = notificationExtButtonMcsBridge.pendingGroupFlushes.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((PendingGroupFlush) ((Map.Entry) next).getValue()).getTriggerKey(), str)) {
                    break;
                }
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null || (str3 = (String) entry.getKey()) == null) {
            return;
        }
        notificationExtButtonMcsBridge.flushPendingGroup(str3, str2);
    }

    public static final void access$onRankingImportanceApplied(NotificationExtButtonMcsBridge notificationExtButtonMcsBridge) {
        if (notificationExtButtonMcsBridge.groupExtButtons.isEmpty()) {
            return;
        }
        ExtButtonDebug.INSTANCE.logMcsBridge(new NotificationExtButtonMcsBridge$$ExternalSyntheticLambda3(1));
        Iterator it = CollectionsKt___CollectionsKt.toList(notificationExtButtonMcsBridge.groupExtButtons.values()).iterator();
        while (it.hasNext()) {
            NotificationEntry entry = notificationExtButtonMcsBridge.notifCollection.getEntry(((NotificationEntry) it.next()).getKey());
            if (entry != null && entry.getImportance() <= 2) {
                StatusBarNotification sbn = entry.getSbn();
                String packageName = entry.getSbn().getPackageName();
                if (packageName == null) {
                    return;
                }
                String groupExtButtonKey = toGroupExtButtonKey(sbn.getUid(), packageName, sbn.getGroupKey());
                ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
                NotificationExtButtonMcsBridge$$ExternalSyntheticLambda6 notificationExtButtonMcsBridge$$ExternalSyntheticLambda6 = new NotificationExtButtonMcsBridge$$ExternalSyntheticLambda6();
                notificationExtButtonMcsBridge$$ExternalSyntheticLambda6.f$0 = packageName;
                notificationExtButtonMcsBridge$$ExternalSyntheticLambda6.f$1 = groupExtButtonKey;
                VarHandle.storeStoreFence();
                extButtonDebug.logMcsBridge(notificationExtButtonMcsBridge$$ExternalSyntheticLambda6);
                notificationExtButtonMcsBridge.api.onSilentGroupDone(packageName, groupExtButtonKey, SCENE_CHANNEL_IMPORTANCE);
            }
        }
    }

    public static final void access$requestLocaleNameRefresh(NotificationExtButtonMcsBridge notificationExtButtonMcsBridge) {
        Handler handler = notificationExtButtonMcsBridge.mainHandler;
        RunnableC21122 runnableC21122 = new RunnableC21122(1);
        runnableC21122.this$0 = notificationExtButtonMcsBridge;
        VarHandle.storeStoreFence();
        handler.post(runnableC21122);
    }

    public static final String access$resolveLocalizedAppName(NotificationExtButtonMcsBridge notificationExtButtonMcsBridge, StatusBarNotification statusBarNotification) {
        Object objM10817constructorimpl;
        String packageName = statusBarNotification.getPackageName();
        String str = null;
        try {
            PackageManager packageManagerForUser = statusBarNotification.getPackageManagerForUser(notificationExtButtonMcsBridge.context);
            objM10817constructorimpl = Result.m10817constructorimpl(packageManagerForUser == null ? null : NotificationUtil.loadHeaderAppName(statusBarNotification, packageManagerForUser, packageManagerForUser.getApplicationInfo(packageName, 795136)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
            NotificationExtButtonMcsBridge$$ExternalSyntheticLambda0 notificationExtButtonMcsBridge$$ExternalSyntheticLambda0 = new NotificationExtButtonMcsBridge$$ExternalSyntheticLambda0(2);
            notificationExtButtonMcsBridge$$ExternalSyntheticLambda0.f$1 = statusBarNotification;
            notificationExtButtonMcsBridge$$ExternalSyntheticLambda0.f$0 = packageName;
            notificationExtButtonMcsBridge$$ExternalSyntheticLambda0.f$2 = thM10818exceptionOrNullimpl;
            VarHandle.storeStoreFence();
            extButtonDebug.logMcsBridge(notificationExtButtonMcsBridge$$ExternalSyntheticLambda0);
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        String str2 = (String) objM10817constructorimpl;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            str = str2;
        }
        if (str != null) {
            return str;
        }
        packageName.getClass();
        return packageName;
    }

    public static final void access$showAarSilentDialog(NotificationExtButtonMcsBridge notificationExtButtonMcsBridge, ExpandableNotificationRow expandableNotificationRow, String str, String str2) {
        AlertDialog alertDialog = notificationExtButtonMcsBridge.silentDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(OplusThemeApplyUtil.toAppContextTheme(expandableNotificationRow.getContext()), R.style.COUIAlertDialog_Bottom);
        cOUIAlertDialogBuilder.setTitle((CharSequence) str);
        cOUIAlertDialogBuilder.setMessage((CharSequence) str2);
        cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
        NotificationExtButtonMcsBridge$showAarSilentDialog$1$1 notificationExtButtonMcsBridge$showAarSilentDialog$1$1 = new NotificationExtButtonMcsBridge$showAarSilentDialog$1$1();
        notificationExtButtonMcsBridge$showAarSilentDialog$1$1.$row = expandableNotificationRow;
        notificationExtButtonMcsBridge$showAarSilentDialog$1$1.this$0 = notificationExtButtonMcsBridge;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.setPositiveButton$1(R.string.notification_popup_menu_ensure_silent, notificationExtButtonMcsBridge$showAarSilentDialog$1$1);
        NotificationExtButtonMcsBridge$showAarSilentDialog$1$2 notificationExtButtonMcsBridge$showAarSilentDialog$1$2 = new NotificationExtButtonMcsBridge$showAarSilentDialog$1$2();
        notificationExtButtonMcsBridge$showAarSilentDialog$1$2.$row = expandableNotificationRow;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.m8897setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) notificationExtButtonMcsBridge$showAarSilentDialog$1$2);
        cOUIAlertDialogBuilder.setWindowType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        notificationExtButtonMcsBridge.silentDialog = cOUIAlertDialogBuilder.show();
    }

    public static boolean matchesGroupExtButtonKey(String str, StatusBarNotification statusBarNotification) {
        String groupKey;
        String packageName;
        if (statusBarNotification == null || (groupKey = statusBarNotification.getGroupKey()) == null || (packageName = statusBarNotification.getPackageName()) == null) {
            return false;
        }
        return toGroupExtButtonKey(statusBarNotification.getUid(), packageName, groupKey).equals(str);
    }

    public static String toGroupExtButtonKey(int i, String str, String str2) {
        return PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(i, str, str2);
    }

    public final NotificationEntry findGroupSummary(String str) {
        Notification notification;
        Notification notification2;
        Object obj = null;
        if (!StringsKt__StringsKt.isBlank(str)) {
            NotificationEntry notificationEntry = this.groupExtButtons.get(str);
            if (notificationEntry != null) {
                NotificationEntry entry = this.notifCollection.getEntry(notificationEntry.getKey());
                if (entry != null) {
                    StatusBarNotification sbn = entry.getSbn();
                    if (sbn != null && (notification2 = sbn.getNotification()) != null && notification2.isGroupSummary() && matchesGroupExtButtonKey(str, entry.getSbn())) {
                        return entry;
                    }
                }
            }
            Iterator<T> it = this.notifCollection.getAllNotifs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                NotificationEntry notificationEntry2 = (NotificationEntry) next;
                StatusBarNotification sbn2 = notificationEntry2.getSbn();
                if (sbn2 != null && (notification = sbn2.getNotification()) != null && notification.isGroupSummary() && matchesGroupExtButtonKey(str, notificationEntry2.getSbn())) {
                    obj = next;
                    break;
                }
            }
            return (NotificationEntry) obj;
        }
        return null;
    }

    public final void flushPendingGroup(String str, String str2) {
        ExpandableNotificationRow expandableNotificationRow;
        ExpandableNotificationRow row;
        List<? extends StatusBarNotification> listEmptyList;
        NotificationEntry entry;
        StatusBarNotification sbn;
        CharSequence name;
        List<ExpandableNotificationRow> attachedChildren;
        PendingGroupFlush pendingGroupFlushRemove = this.pendingGroupFlushes.remove(str);
        if (pendingGroupFlushRemove == null || (expandableNotificationRow = pendingGroupFlushRemove.getRow().get()) == null) {
            return;
        }
        WeakReference<ExpandableNotificationRow> summaryRow = pendingGroupFlushRemove.getSummaryRow();
        String packageName = null;
        if (summaryRow == null || (row = summaryRow.get()) == null) {
            NotificationEntry notificationEntryFindGroupSummary = findGroupSummary(str);
            row = notificationEntryFindGroupSummary != null ? notificationEntryFindGroupSummary.getRow() : null;
        }
        if (row == null || (attachedChildren = row.getAttachedChildren()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = new ArrayList<>();
            Iterator<T> it = attachedChildren.iterator();
            while (it.hasNext()) {
                StatusBarNotification sbn2 = ((ExpandableNotificationRow) it.next()).getEntry().getSbn();
                if (sbn2 != null) {
                    listEmptyList.add(sbn2);
                }
            }
        }
        NotificationEntry entry2 = expandableNotificationRow.getEntry();
        if (entry2 == null) {
            return;
        }
        NotificationChannel channel = entry2.getChannel();
        String string = (channel == null || (name = channel.getName()) == null) ? null : name.toString();
        boolean z = entry2.getImportance() < 3;
        String appName = expandableNotificationRow.getAppName();
        if (appName == null) {
            return;
        }
        String packageName2 = entry2.getSbn().getPackageName();
        if (packageName2 == null) {
            if (row != null && (entry = row.getEntry()) != null && (sbn = entry.getSbn()) != null) {
                packageName = sbn.getPackageName();
            }
            if (packageName == null) {
                return;
            } else {
                packageName2 = packageName;
            }
        }
        ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
        NotificationExtButtonMcsBridge$$ExternalSyntheticLambda4 notificationExtButtonMcsBridge$$ExternalSyntheticLambda4 = new NotificationExtButtonMcsBridge$$ExternalSyntheticLambda4();
        notificationExtButtonMcsBridge$$ExternalSyntheticLambda4.f$0 = str2;
        notificationExtButtonMcsBridge$$ExternalSyntheticLambda4.f$1 = pendingGroupFlushRemove;
        notificationExtButtonMcsBridge$$ExternalSyntheticLambda4.f$2 = str;
        notificationExtButtonMcsBridge$$ExternalSyntheticLambda4.f$3 = listEmptyList;
        notificationExtButtonMcsBridge$$ExternalSyntheticLambda4.f$4 = string;
        notificationExtButtonMcsBridge$$ExternalSyntheticLambda4.f$5 = z;
        VarHandle.storeStoreFence();
        extButtonDebug.logMcsBridge(notificationExtButtonMcsBridge$$ExternalSyntheticLambda4);
        McsExtButtonApiClient mcsExtButtonApiClient = this.api;
        if (string == null) {
            string = "";
        }
        mcsExtButtonApiClient.updateNotificationGroupMcs(appName, string, z, listEmptyList, packageName2, str, pendingGroupFlushRemove.isAdd);
    }

    @Override // com.oplus.systemui.notification.extbutton.mcs.McsExtButtonCallback
    public Pair<String, String> getGroupAppAndChannelName(String str) {
        return this.groupNamesSnapshot.get(str);
    }

    public final void onChildrenContainerMembershipChanged(ExpandableNotificationRow expandableNotificationRow, boolean z, ExpandableNotificationRow expandableNotificationRow2) {
        NotificationEntry entry;
        String groupKey;
        String packageName;
        String id;
        Notification notification;
        String channelId;
        if (expandableNotificationRow == null || (entry = expandableNotificationRow.getEntry()) == null) {
            return;
        }
        StatusBarNotification sbn = entry.getSbn();
        if (!sbn.isGroup() || (groupKey = sbn.getGroupKey()) == null || (packageName = sbn.getPackageName()) == null) {
            return;
        }
        String groupExtButtonKey = toGroupExtButtonKey(sbn.getUid(), packageName, groupKey);
        NotificationChannel channel = entry.getChannel();
        boolean zEquals = (channel == null || (id = channel.getId()) == null || (notification = entry.getSbn().getNotification()) == null || (channelId = notification.getChannelId()) == null) ? false : id.equals(channelId);
        this.pendingGroupFlushes.put(groupExtButtonKey, new PendingGroupFlush(z, sbn.getKey(), new WeakReference(expandableNotificationRow), expandableNotificationRow2 != null ? new WeakReference(expandableNotificationRow2) : null));
        if (zEquals) {
            flushPendingGroup(groupExtButtonKey, FLUSH_REASON_SAME_CHANNEL_ID);
        } else {
            ExtButtonDebug.INSTANCE.logMcsBridge(new NotificationExtButtonMcsBridge$$ExternalSyntheticLambda3(0));
        }
    }

    @Override // com.oplus.systemui.notification.extbutton.mcs.McsExtButtonCallback
    public void onGroupButtonAdd(String str, ExtButtonInfo extButtonInfo, ExtButtonInfo extButtonInfo2, String str2) {
        Handler handler = this.mainHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$title = str2;
        anonymousClass1.$firstButton = extButtonInfo;
        anonymousClass1.$secondButton = extButtonInfo2;
        anonymousClass1.$groupExtButtonKey = str;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String name = extButtonInfo.getName();
            String name2 = extButtonInfo2.getName();
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("onGroupButtonAdd groupExtButtonKey=", str, " title=", str2, " btn1=");
            sbM.append(name);
            sbM.append(" btn2=");
            sbM.append(name2);
            Log.d("SystemUi--Notification", "ExtButtonGroupCallback-->".concat(sbM.toString()));
        }
    }

    @Override // com.oplus.systemui.notification.extbutton.mcs.McsExtButtonCallback
    public void onGroupButtonRemove(String str) {
        Handler handler = this.mainHandler;
        RunnableC21101 runnableC21101 = new RunnableC21101(0);
        runnableC21101.this$0 = this;
        runnableC21101.$groupExtButtonKey = str;
        VarHandle.storeStoreFence();
        handler.post(runnableC21101);
        ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
        NotificationExtButtonMcsBridge$$ExternalSyntheticLambda1 notificationExtButtonMcsBridge$$ExternalSyntheticLambda1 = new NotificationExtButtonMcsBridge$$ExternalSyntheticLambda1();
        notificationExtButtonMcsBridge$$ExternalSyntheticLambda1.f$0 = str;
        VarHandle.storeStoreFence();
        extButtonDebug.logMcsBridge(notificationExtButtonMcsBridge$$ExternalSyntheticLambda1);
    }

    @Override // com.oplus.systemui.notification.extbutton.mcs.McsExtButtonCallback
    public void onMcsDataReport(String str, String str2, Map<String, String> map) {
        ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
        NotificationExtButtonMcsBridge$$ExternalSyntheticLambda0 notificationExtButtonMcsBridge$$ExternalSyntheticLambda0 = new NotificationExtButtonMcsBridge$$ExternalSyntheticLambda0(1);
        notificationExtButtonMcsBridge$$ExternalSyntheticLambda0.f$0 = str;
        notificationExtButtonMcsBridge$$ExternalSyntheticLambda0.f$1 = str2;
        notificationExtButtonMcsBridge$$ExternalSyntheticLambda0.f$2 = map;
        VarHandle.storeStoreFence();
        extButtonDebug.logMcsBridge(notificationExtButtonMcsBridge$$ExternalSyntheticLambda0);
        if (map == null || map.isEmpty()) {
            return;
        }
        Context context = this.context;
        Lock lock = NotificationStatisticUtil.NOTIFICATION_LOCK;
        if (context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        OplusTrackProxyUtil.onCommon(context, str, str2, map);
    }

    @Override // com.oplus.systemui.notification.extbutton.mcs.McsExtButtonCallback
    public void onMcsLog(int i, String str, String str2) {
        if (i != 3) {
            if (i == 5) {
                LogUtil.w$default(LogUtil.TAG_NOTIFICATION, str, str2, null, 8);
                return;
            } else {
                if (i != 6) {
                    return;
                }
                LogUtil.e$default(LogUtil.TAG_NOTIFICATION, str, str2, null, 8);
                return;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", str + LogUtil.SEPARATOR + str2);
        }
    }

    @Override // com.oplus.systemui.notification.extbutton.mcs.McsExtButtonCallback
    public void onSilentDialogShow(String str, String str2, String str3) {
        ExtButtonDebug extButtonDebug = ExtButtonDebug.INSTANCE;
        NotificationExtButtonMcsBridge$$ExternalSyntheticLambda0 notificationExtButtonMcsBridge$$ExternalSyntheticLambda0 = new NotificationExtButtonMcsBridge$$ExternalSyntheticLambda0(0);
        notificationExtButtonMcsBridge$$ExternalSyntheticLambda0.f$0 = str;
        notificationExtButtonMcsBridge$$ExternalSyntheticLambda0.f$1 = str2;
        notificationExtButtonMcsBridge$$ExternalSyntheticLambda0.f$2 = str3;
        VarHandle.storeStoreFence();
        extButtonDebug.logMcsBridge(notificationExtButtonMcsBridge$$ExternalSyntheticLambda0);
        Handler handler = this.mainHandler;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$groupExtButtonKey = str;
        anonymousClass2.$title = str2;
        anonymousClass2.$content = str3;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass2);
    }

    public final void removeListedGroupExtButton(String str) {
        LinkedHashMap<String, NotificationEntry> linkedHashMap = this.groupExtButtons;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, NotificationEntry> entry : linkedHashMap.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue().getKey(), str)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap2.keySet();
        Set<Map.Entry<String, NotificationEntry>> setEntrySet = this.groupExtButtons.entrySet();
        C21111 c21111 = new C21111();
        c21111.$entryKey = str;
        VarHandle.storeStoreFence();
        setEntrySet.removeIf(c21111);
        if (setKeySet.isEmpty()) {
            return;
        }
        Set set = setKeySet;
        this.groupNamesSnapshot = MapsKt__MapsKt.minus((Map) this.groupNamesSnapshot, (Iterable) set);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            this.pendingGroupFlushes.remove((String) it.next());
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ExtButtonDebug.INSTANCE.logMcsBridge(new NotificationExtButtonMcsBridge$$ExternalSyntheticLambda3(2));
        InitController initController = this.initController;
        RunnableC21122 runnableC21122 = new RunnableC21122(0);
        runnableC21122.this$0 = this;
        VarHandle.storeStoreFence();
        initController.addPostInitTask(runnableC21122);
        this.notifCollection.addCollectionListener(this.collectionListener);
        this.configurationController.addCallback(this.localeListener);
    }
}
