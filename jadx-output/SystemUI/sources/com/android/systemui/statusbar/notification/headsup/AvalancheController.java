package com.android.systemui.statusbar.notification.headsup;

import android.app.Notification;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.NextHunPriority;
import com.android.systemui.statusbar.notification.headsup.RemainingDuration;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AvalancheController implements Dumpable {
    private final Handler bgHandler;
    private HeadsUpManagerImpl.HeadsUpEntry headsUpEntryShowing;
    private final HeadsUpManagerLogger headsUpManagerLogger;
    private final UiEventLogger uiEventLogger;
    private final String tag = "AvalancheController";
    private Function0 baseEntryMapStr = new AvalancheController$$ExternalSyntheticLambda2();
    private BiConsumer<HeadsUpManagerImpl.HeadsUpEntry, String> onCleanup = AvalancheController$onCleanup$1.INSTANCE;
    public boolean enableAtRuntime = true;
    private String previousHunKey = "";
    private List<Runnable> headsUpEntryShowingRunnableList = new ArrayList();
    private final List<HeadsUpManagerImpl.HeadsUpEntry> nextList = new ArrayList();
    private Map<HeadsUpManagerImpl.HeadsUpEntry, List<Runnable>> nextMap = new HashMap();
    private final Map<Runnable, String> debugRunnableLabelMap = new HashMap();
    private String lastStateStr = "";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ThrottleEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ThrottleEvent[] $VALUES;
        public static final ThrottleEvent AVALANCHE_THROTTLING_HUN_DROPPED;
        public static final ThrottleEvent AVALANCHE_THROTTLING_HUN_REMOVED;
        public static final ThrottleEvent AVALANCHE_THROTTLING_HUN_SHOWN;
        private final int id;

        static {
            ThrottleEvent throttleEvent = new ThrottleEvent("AVALANCHE_THROTTLING_HUN_SHOWN", 0, 1821);
            AVALANCHE_THROTTLING_HUN_SHOWN = throttleEvent;
            ThrottleEvent throttleEvent2 = new ThrottleEvent("AVALANCHE_THROTTLING_HUN_DROPPED", 1, 1822);
            AVALANCHE_THROTTLING_HUN_DROPPED = throttleEvent2;
            ThrottleEvent throttleEvent3 = new ThrottleEvent("AVALANCHE_THROTTLING_HUN_REMOVED", 2, 1823);
            AVALANCHE_THROTTLING_HUN_REMOVED = throttleEvent3;
            ThrottleEvent[] throttleEventArr = {throttleEvent, throttleEvent2, throttleEvent3};
            $VALUES = throttleEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(throttleEventArr);
        }

        public ThrottleEvent(String str, int i, int i2) {
            this.id = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ThrottleEvent valueOf(String str) {
            return (ThrottleEvent) Enum.valueOf(ThrottleEvent.class, str);
        }

        public static ThrottleEvent[] values() {
            return (ThrottleEvent[]) $VALUES.clone();
        }

        public int getId() {
            return this.id;
        }
    }

    public AvalancheController(DumpManager dumpManager, UiEventLogger uiEventLogger, HeadsUpManagerLogger headsUpManagerLogger, Handler handler) {
        this.uiEventLogger = uiEventLogger;
        this.headsUpManagerLogger = headsUpManagerLogger;
        this.bgHandler = handler;
        dumpManager.registerNormalDumpable("AvalancheController", this);
    }

    public static /* synthetic */ void getHeadsUpEntryShowing$annotations() {
    }

    public static /* synthetic */ void getNextMap$annotations() {
    }

    private final String getNextStr() {
        List<HeadsUpManagerImpl.HeadsUpEntry> list = this.nextList;
        AvalancheController$$ExternalSyntheticLambda0 avalancheController$$ExternalSyntheticLambda0 = new AvalancheController$$ExternalSyntheticLambda0(0);
        avalancheController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, "\n ", null, null, avalancheController$$ExternalSyntheticLambda0, 30);
        if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.toSet(this.nextList), CollectionsKt___CollectionsKt.toSet(this.nextMap.keySet()))) {
            return KeyguardLogger$$ExternalSyntheticOutline0.m("next (", this.nextList.size(), "):\n ", strJoinToString$default);
        }
        Set<HeadsUpManagerImpl.HeadsUpEntry> setKeySet = this.nextMap.keySet();
        AvalancheController$$ExternalSyntheticLambda0 avalancheController$$ExternalSyntheticLambda02 = new AvalancheController$$ExternalSyntheticLambda0(1);
        avalancheController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(setKeySet, "\n ", null, null, avalancheController$$ExternalSyntheticLambda02, 30);
        int size = this.nextList.size();
        int size2 = this.nextMap.size();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(size, "next list (", "):\n ", strJoinToString$default, "\nnext map (");
        sbM.append(size2);
        sbM.append("):\n ");
        sbM.append(strJoinToString$default2);
        return sbM.toString();
    }

    private final String getStateStr() {
        String strCalculateStateStr = calculateStateStr();
        if (strCalculateStateStr.equals(this.lastStateStr)) {
            return "";
        }
        this.lastStateStr = strCalculateStateStr;
        return strCalculateStateStr;
    }

    public final void addToNext(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry, Runnable runnable) {
        this.nextMap.put(headsUpEntry, CollectionsKt__CollectionsKt.arrayListOf(runnable));
        this.nextList.add(headsUpEntry);
        this.headsUpManagerLogger.logAddToNext(headsUpEntry.mEntry);
    }

    public final String calculateStateStr() {
        String key = getKey(this.headsUpEntryShowing);
        String str = this.previousHunKey;
        String nextStr = getNextStr();
        Object objInvoke = this.baseEntryMapStr.invoke();
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("\n[AC state]\nshow: ", key, "\nprevious: ", str, OplusKeyguardSimInputViewController.LINE_BREAKS);
        sbM.append(nextStr);
        sbM.append("\n[HeadsUpManagerImpl.mHeadsUpEntryMap] ");
        sbM.append(objInvoke);
        sbM.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
        return sbM.toString();
    }

    public final String checkReplaceCurrentHun(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry) {
        boolean z;
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2;
        StatusBarNotification sbn;
        Notification notification;
        NotificationEntry notificationEntry = headsUpEntry.mEntry;
        String strM = null;
        boolean z2 = true;
        if (((notificationEntry == null || (sbn = notificationEntry.getSbn()) == null || (notification = sbn.getNotification()) == null) ? null : notification.fullScreenIntent) != null) {
            strM = "next has FSI";
            z = true;
        } else {
            z = false;
        }
        NotificationEntry notificationEntry2 = headsUpEntry.mEntry;
        if (notificationEntry2 != null) {
            Notification notification2 = notificationEntry2.getSbn().getNotification();
            if ((notification2.isStyle(Notification.CallStyle.class) && notification2.extras.getInt("android.callType") == 1) || (notificationEntry2.getSbn().isOngoing() && SystemDialogReceiver.REASON_CALL.equals(notification2.category))) {
                strM = Bundler$$ExternalSyntheticOutline0.m(strM, " next is critical call");
                z = true;
            }
        }
        if (headsUpEntry.getRequestedPinnedStatus() == PinnedStatus.PinnedByUser) {
            strM = Bundler$$ExternalSyntheticOutline0.m(strM, " next is PinnedByUser");
        } else {
            z2 = z;
        }
        if (strM != null && (headsUpEntry2 = this.headsUpEntryShowing) != null) {
            headsUpEntry2.updateEntry(false, false, z2, strM);
        }
        return strM;
    }

    public final void delete(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry, Runnable runnable, String str) {
        String strM;
        boolean z = this.enableAtRuntime;
        String key = getKey(headsUpEntry);
        if (runnable == null) {
            this.headsUpManagerLogger.logAvalancheDelete(str, z, key, FileProvider$$ExternalSyntheticOutline0.m("Runnable NULL, stop. ", getStateStr()));
            return;
        }
        if (!z) {
            runnable.run();
            this.headsUpManagerLogger.logAvalancheDelete(str, false, key, FileProvider$$ExternalSyntheticOutline0.m("NOT ENABLED, run runnable. ", getStateStr()));
            return;
        }
        if (headsUpEntry == null) {
            runnable.run();
            this.headsUpManagerLogger.logAvalancheDelete(str, true, key, FileProvider$$ExternalSyntheticOutline0.m("Entry NULL, run runnable. ", getStateStr()));
            return;
        }
        if (this.nextMap.containsKey(headsUpEntry)) {
            this.onCleanup.accept(headsUpEntry, str);
            if (this.nextMap.containsKey(headsUpEntry)) {
                this.nextMap.remove(headsUpEntry);
            }
            if (this.nextList.contains(headsUpEntry)) {
                this.nextList.remove(headsUpEntry);
            }
            this.uiEventLogger.log(ThrottleEvent.AVALANCHE_THROTTLING_HUN_REMOVED);
            strM = FileProvider$$ExternalSyntheticOutline0.m("remove from next. ", getStateStr());
        } else if (isShowing(headsUpEntry)) {
            this.previousHunKey = getKey(this.headsUpEntryShowing);
            this.headsUpManagerLogger.logAvalancheStage("show next", "");
            this.headsUpEntryShowing = null;
            if (this.nextList.isEmpty()) {
                this.headsUpManagerLogger.logAvalancheStage("no more", "");
                this.previousHunKey = "";
            } else {
                CollectionsKt__MutableCollectionsJVMKt.sort(this.nextList);
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2 = this.nextList.get(0);
                this.headsUpEntryShowing = headsUpEntry2;
                List<Runnable> list = this.nextMap.get(headsUpEntry2);
                list.getClass();
                this.headsUpEntryShowingRunnableList = list;
                List<HeadsUpManagerImpl.HeadsUpEntry> list2 = this.nextList;
                List<HeadsUpManagerImpl.HeadsUpEntry> listSubList = list2.subList(1, list2.size());
                Iterator<HeadsUpManagerImpl.HeadsUpEntry> it = listSubList.iterator();
                while (it.hasNext()) {
                    this.onCleanup.accept(it.next(), str);
                }
                int size = listSubList.size();
                Handler handler = this.bgHandler;
                AvalancheController$logDroppedHunsInBackground$1 avalancheController$logDroppedHunsInBackground$1 = new AvalancheController$logDroppedHunsInBackground$1();
                avalancheController$logDroppedHunsInBackground$1.$numDropped = size;
                avalancheController$logDroppedHunsInBackground$1.this$0 = this;
                VarHandle.storeStoreFence();
                handler.post(avalancheController$logDroppedHunsInBackground$1);
                AvalancheController$$ExternalSyntheticLambda0 avalancheController$$ExternalSyntheticLambda0 = new AvalancheController$$ExternalSyntheticLambda0(2);
                avalancheController$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                this.headsUpManagerLogger.logDroppedHuns(CollectionsKt___CollectionsKt.joinToString$default(listSubList, "\n ", null, null, avalancheController$$ExternalSyntheticLambda0, 30));
                this.nextList.clear();
                this.nextMap.clear();
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry3 = this.headsUpEntryShowing;
                headsUpEntry3.getClass();
                showNow(headsUpEntry3, this.headsUpEntryShowingRunnableList);
            }
            runnable.run();
            strM = FileProvider$$ExternalSyntheticOutline0.m("remove showing. ", getStateStr());
        } else {
            runnable.run();
            strM = FileProvider$$ExternalSyntheticOutline0.m("run runnable for untracked HUN (was dropped or shown when AC was disabled). ", getStateStr());
        }
        this.headsUpManagerLogger.logAvalancheDelete(str, this.enableAtRuntime, getKey(headsUpEntry), strM);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("AvalancheController: ".concat(calculateStateStr()));
    }

    public final Function0 getBaseEntryMapStr() {
        return this.baseEntryMapStr;
    }

    public final RemainingDuration getDuration(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry, int i) {
        NextHunPriority replaceImmediately;
        RemainingDuration.UpdatedDuration updatedDuration = new RemainingDuration.UpdatedDuration(i);
        if (!this.enableAtRuntime || headsUpEntry == null) {
            return updatedDuration;
        }
        ArrayList arrayList = new ArrayList();
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2 = this.headsUpEntryShowing;
        if (headsUpEntry2 != null) {
            arrayList.add(headsUpEntry2);
        }
        CollectionsKt__MutableCollectionsJVMKt.sort(this.nextList);
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) this.nextList);
        String key = getKey(headsUpEntry);
        if (listPlus.isEmpty()) {
            this.headsUpManagerLogger.logAvalancheDuration(key, updatedDuration, "No avalanche HUNs, use default", "");
            return updatedDuration;
        }
        Iterator it = listPlus.iterator();
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = i2 + 1;
            if (Intrinsics.areEqual((HeadsUpManagerImpl.HeadsUpEntry) it.next(), headsUpEntry)) {
                i3 = i2;
            }
            i2 = i4;
        }
        if (i3 == -1) {
            this.headsUpManagerLogger.logAvalancheDuration(key, updatedDuration, "Untracked entry, use default", "");
            return updatedDuration;
        }
        int i5 = i3 + 1;
        if (i5 >= listPlus.size()) {
            this.headsUpManagerLogger.logAvalancheDuration(key, updatedDuration, "Last entry, use default", "");
            return updatedDuration;
        }
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry3 = (HeadsUpManagerImpl.HeadsUpEntry) listPlus.get(i5);
        String key2 = getKey(headsUpEntry3);
        if (headsUpEntry3.getRequestedPinnedStatus() == PinnedStatus.PinnedByUser) {
            RemainingDuration.HideImmediately hideImmediately = RemainingDuration.HideImmediately.INSTANCE;
            this.headsUpManagerLogger.logAvalancheDuration(key, hideImmediately, "next is PinnedByUser", key2);
            return hideImmediately;
        }
        NotificationEntry notificationEntry = headsUpEntry3.mEntry;
        boolean z = HeadsUpManagerImpl.hasFullScreenIntent(headsUpEntry.mEntry) || HeadsUpManagerImpl.m6750$$Nest$smisCriticalCallNotif(headsUpEntry.mEntry);
        boolean zHasFullScreenIntent = HeadsUpManagerImpl.hasFullScreenIntent(notificationEntry);
        boolean zM6750$$Nest$smisCriticalCallNotif = HeadsUpManagerImpl.m6750$$Nest$smisCriticalCallNotif(notificationEntry);
        if (zHasFullScreenIntent || zM6750$$Nest$smisCriticalCallNotif) {
            StringBuilder sb = new StringBuilder("Next is critical for:");
            if (zM6750$$Nest$smisCriticalCallNotif) {
                sb.append(" critical call");
            }
            if (zHasFullScreenIntent) {
                sb.append(" has FSI");
            }
            replaceImmediately = new NextHunPriority.ReplaceImmediately(sb.toString());
        } else if (z) {
            replaceImmediately = NextHunPriority.LowerPriority.INSTANCE;
        } else {
            boolean z2 = headsUpEntry.mRemoteInputActive;
            replaceImmediately = (!z2 || headsUpEntry3.mRemoteInputActive) ? (z2 || !headsUpEntry3.mRemoteInputActive) ? NextHunPriority.SamePriority.INSTANCE : NextHunPriority.HigherPriority.INSTANCE : NextHunPriority.LowerPriority.INSTANCE;
        }
        if (replaceImmediately instanceof NextHunPriority.ReplaceImmediately) {
            RemainingDuration.HideImmediately hideImmediately2 = RemainingDuration.HideImmediately.INSTANCE;
            this.headsUpManagerLogger.logAvalancheDuration(key, hideImmediately2, ((NextHunPriority.ReplaceImmediately) replaceImmediately).getMessage(), key2);
            return hideImmediately2;
        }
        if (replaceImmediately instanceof NextHunPriority.HigherPriority) {
            RemainingDuration.UpdatedDuration updatedDuration2 = new RemainingDuration.UpdatedDuration(500);
            this.headsUpManagerLogger.logAvalancheDuration(key, updatedDuration2, "LOWER priority than next: ", key2);
            return updatedDuration2;
        }
        if (replaceImmediately instanceof NextHunPriority.SamePriority) {
            RemainingDuration.UpdatedDuration updatedDuration3 = new RemainingDuration.UpdatedDuration(1000);
            this.headsUpManagerLogger.logAvalancheDuration(key, updatedDuration3, "SAME priority as next: ", key2);
            return updatedDuration3;
        }
        if (replaceImmediately instanceof NextHunPriority.LowerPriority) {
            this.headsUpManagerLogger.logAvalancheDuration(key, updatedDuration, "HIGHER priority than next: ", key2);
            return updatedDuration;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public final boolean getEnableAtRuntime() {
        return this.enableAtRuntime;
    }

    public final HeadsUpManagerImpl.HeadsUpEntry getHeadsUpEntryShowing() {
        return this.headsUpEntryShowing;
    }

    public final String getKey(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry) {
        if (headsUpEntry == null) {
            return "HeadsUpEntry null";
        }
        NotificationEntry notificationEntry = headsUpEntry.mEntry;
        if (notificationEntry == null) {
            return "HeadsUpEntry.mEntry null";
        }
        notificationEntry.getClass();
        return notificationEntry.getKey();
    }

    public final Map<HeadsUpManagerImpl.HeadsUpEntry, List<Runnable>> getNextMap() {
        return this.nextMap;
    }

    public final BiConsumer<HeadsUpManagerImpl.HeadsUpEntry, String> getOnCleanup() {
        return this.onCleanup;
    }

    public final String getPreviousHunKey() {
        return this.previousHunKey;
    }

    public final String getShowingHunKey() {
        return getKey(this.headsUpEntryShowing);
    }

    public final HeadsUpManagerImpl.HeadsUpEntry getWaitingEntry(String str) {
        if (this.enableAtRuntime) {
            for (HeadsUpManagerImpl.HeadsUpEntry headsUpEntry : this.nextMap.keySet()) {
                NotificationEntry notificationEntry = headsUpEntry.mEntry;
                if (StringsKt__StringsJVMKt.equals(notificationEntry != null ? notificationEntry.getKey() : null, str, false)) {
                    return headsUpEntry;
                }
            }
        }
        return null;
    }

    public final List<HeadsUpManagerImpl.HeadsUpEntry> getWaitingEntryList() {
        return !this.enableAtRuntime ? new ArrayList() : CollectionsKt___CollectionsKt.toList(this.nextMap.keySet());
    }

    public final List<String> getWaitingKeys() {
        if (!this.enableAtRuntime) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<HeadsUpManagerImpl.HeadsUpEntry> it = this.nextMap.keySet().iterator();
        while (it.hasNext()) {
            NotificationEntry notificationEntry = it.next().mEntry;
            if (notificationEntry != null) {
                notificationEntry.getClass();
                arrayList.add(notificationEntry.getKey());
            }
        }
        return arrayList;
    }

    public final boolean isShowing(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry) {
        NotificationEntry notificationEntry;
        if (this.headsUpEntryShowing == null) {
            return false;
        }
        NotificationEntry notificationEntry2 = headsUpEntry.mEntry;
        String key = null;
        String key2 = notificationEntry2 != null ? notificationEntry2.getKey() : null;
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2 = this.headsUpEntryShowing;
        if (headsUpEntry2 != null && (notificationEntry = headsUpEntry2.mEntry) != null) {
            key = notificationEntry.getKey();
        }
        return Intrinsics.areEqual(key2, key);
    }

    public final boolean isWaiting(String str) {
        if (this.enableAtRuntime) {
            Iterator<HeadsUpManagerImpl.HeadsUpEntry> it = this.nextMap.keySet().iterator();
            while (it.hasNext()) {
                NotificationEntry notificationEntry = it.next().mEntry;
                if (StringsKt__StringsJVMKt.equals(notificationEntry != null ? notificationEntry.getKey() : null, str, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void setBaseEntryMapStr(Function0 function0) {
        this.baseEntryMapStr = function0;
    }

    public final void setEnableAtRuntime(boolean z) {
        if (!z) {
            int size = getWaitingKeys().size();
            Handler handler = this.bgHandler;
            AvalancheController$logDroppedHunsInBackground$1 avalancheController$logDroppedHunsInBackground$1 = new AvalancheController$logDroppedHunsInBackground$1();
            avalancheController$logDroppedHunsInBackground$1.$numDropped = size;
            avalancheController$logDroppedHunsInBackground$1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(avalancheController$logDroppedHunsInBackground$1);
            this.nextList.clear();
            this.nextMap.clear();
            this.headsUpEntryShowing = null;
        }
        if (this.enableAtRuntime != z) {
            this.enableAtRuntime = z;
        }
    }

    public final void setHeadsUpEntryShowing(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry) {
        this.headsUpEntryShowing = headsUpEntry;
    }

    public final void setNextMap(Map<HeadsUpManagerImpl.HeadsUpEntry, List<Runnable>> map) {
        this.nextMap = map;
    }

    public final void setOnCleanup(BiConsumer<HeadsUpManagerImpl.HeadsUpEntry, String> biConsumer) {
        this.onCleanup = biConsumer;
    }

    public final void setPreviousHunKey(String str) {
        this.previousHunKey = str;
    }

    public final void showNow(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry, List list) {
        this.headsUpManagerLogger.logAvalancheStage("show", getKey(headsUpEntry));
        this.uiEventLogger.log(ThrottleEvent.AVALANCHE_THROTTLING_HUN_SHOWN);
        this.headsUpEntryShowing = headsUpEntry;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void update(HeadsUpManagerImpl.HeadsUpEntry headsUpEntry, Runnable runnable, String str) {
        String strConcat;
        boolean z = this.enableAtRuntime;
        String key = getKey(headsUpEntry);
        if (runnable == null) {
            this.headsUpManagerLogger.logAvalancheUpdate(str, z, key, FileProvider$$ExternalSyntheticOutline0.m("Runnable NULL, stop. ", getStateStr()));
            return;
        }
        if (!z) {
            this.headsUpManagerLogger.logAvalancheUpdate(str, z, key, FileProvider$$ExternalSyntheticOutline0.m("NOT ENABLED, run runnable. ", getStateStr()));
            runnable.run();
            return;
        }
        if (headsUpEntry == null) {
            this.headsUpManagerLogger.logAvalancheUpdate(str, z, key, FileProvider$$ExternalSyntheticOutline0.m("Entry NULL, stop. ", getStateStr()));
            return;
        }
        if (isShowing(headsUpEntry)) {
            runnable.run();
            strConcat = "update showing";
        } else if (this.nextMap.containsKey(headsUpEntry)) {
            List<Runnable> list = this.nextMap.get(headsUpEntry);
            if (list != null) {
                list.add(runnable);
            }
            String strCheckReplaceCurrentHun = checkReplaceCurrentHun(headsUpEntry);
            strConcat = strCheckReplaceCurrentHun != null ? "update next & ".concat(strCheckReplaceCurrentHun) : "update next";
        } else if (this.headsUpEntryShowing == null) {
            showNow(headsUpEntry, CollectionsKt__CollectionsKt.arrayListOf(runnable));
            strConcat = "show now";
        } else {
            if (this.nextMap.containsKey(headsUpEntry)) {
                this.nextMap.remove(headsUpEntry);
            }
            if (this.nextList.contains(headsUpEntry)) {
                this.nextList.remove(headsUpEntry);
            }
            addToNext(headsUpEntry, runnable);
            String strCheckReplaceCurrentHun2 = checkReplaceCurrentHun(headsUpEntry);
            if (strCheckReplaceCurrentHun2 != null) {
                strConcat = "add next & ".concat(strCheckReplaceCurrentHun2);
            } else {
                if (this.nextList.indexOf(headsUpEntry) == 0 && this.nextList.size() == 1) {
                    HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2 = this.headsUpEntryShowing;
                    headsUpEntry2.getClass();
                    headsUpEntry2.updateEntry(false, false, false, "shorten duration of previously-last HUN");
                }
                strConcat = "add next";
            }
        }
        this.headsUpManagerLogger.logAvalancheUpdate(str, z, key, ((Object) strConcat) + getStateStr());
    }
}
