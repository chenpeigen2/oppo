package com.android.systemui.statusbar.notification.collection.notifcollection;

import android.os.Handler;
import android.util.ArrayMap;
import android.util.Log;
import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda4;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class SelfTrackingLifetimeExtender implements NotifLifetimeExtender, Dumpable {
    public final boolean debug;
    public NotifLifetimeExtender.OnEndLifetimeExtensionCallback mCallback;
    public boolean mEnding;
    private final ArrayMap<String, NotificationEntry> mEntriesExtended = new ArrayMap<>();
    private final Handler mainHandler;
    private final String name;
    private final String tag;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FinishReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FinishReason[] $VALUES;
        public static final FinishReason Canceled;
        public static final FinishReason EndRequested;
        public static final FinishReason NotRenewed;

        static {
            FinishReason finishReason = new FinishReason("EndRequested", 0);
            EndRequested = finishReason;
            FinishReason finishReason2 = new FinishReason("Canceled", 1);
            Canceled = finishReason2;
            FinishReason finishReason3 = new FinishReason("NotRenewed", 2);
            NotRenewed = finishReason3;
            FinishReason[] finishReasonArr = {finishReason, finishReason2, finishReason3};
            $VALUES = finishReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(finishReasonArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static FinishReason valueOf(String str) {
            return (FinishReason) Enum.valueOf(FinishReason.class, str);
        }

        public static FinishReason[] values() {
            return (FinishReason[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender$endLifetimeExtensionAfterDelay$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ SelfTrackingLifetimeExtender this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.endLifetimeExtension(this.$key);
        }
    }

    public SelfTrackingLifetimeExtender(String str, String str2, boolean z, Handler handler) {
        this.tag = str;
        this.name = str2;
        this.debug = z;
        this.mainHandler = handler;
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final void cancelLifetimeExtension(NotificationEntry notificationEntry) {
        if (this.debug) {
            Log.d(this.tag, this.name + ".cancelLifetimeExtension(key=" + notificationEntry.getKey() + ") isExtending=" + isExtending(notificationEntry.getKey()));
        }
        warnIfEnding();
        this.mEntriesExtended.remove(notificationEntry.getKey());
        onFinishedLifetimeExtension(notificationEntry, FinishReason.Canceled);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        throw r1;
     */
    @Override // com.android.systemui.Dumpable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dump(java.io.PrintWriter r2, java.lang.String[] r3) {
        /*
            r1 = this;
            android.util.IndentingPrintWriter r2 = com.android.systemui.util.DumpUtilsKt.asIndenting(r2)
            java.lang.String r3 = "LifetimeExtender"
            java.lang.String r0 = r1.name
            com.android.systemui.util.DumpUtilsKt.println(r2, r3, r0)
            r2.increaseIndent()
            java.lang.String r3 = "mEntriesExtended"
            android.util.ArrayMap<java.lang.String, com.android.systemui.statusbar.notification.collection.NotificationEntry> r1 = r1.mEntriesExtended     // Catch: java.lang.Throwable -> L49
            java.util.Set r1 = r1.keySet()     // Catch: java.lang.Throwable -> L49
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L49
            java.io.PrintWriter r3 = r2.append(r3)     // Catch: java.lang.Throwable -> L49
            java.lang.String r0 = ": "
            java.io.PrintWriter r3 = r3.append(r0)     // Catch: java.lang.Throwable -> L49
            int r0 = r1.size()     // Catch: java.lang.Throwable -> L49
            r3.println(r0)     // Catch: java.lang.Throwable -> L49
            r2.increaseIndent()     // Catch: java.lang.Throwable -> L49
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L40
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L40
        L32:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L40
            if (r3 == 0) goto L42
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L40
            r2.println(r3)     // Catch: java.lang.Throwable -> L40
            goto L32
        L40:
            r1 = move-exception
            goto L4b
        L42:
            r2.decreaseIndent()     // Catch: java.lang.Throwable -> L49
            r2.decreaseIndent()
            return
        L49:
            r1 = move-exception
            goto L4f
        L4b:
            r2.decreaseIndent()     // Catch: java.lang.Throwable -> L49
            throw r1     // Catch: java.lang.Throwable -> L49
        L4f:
            r2.decreaseIndent()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender.dump(java.io.PrintWriter, java.lang.String[]):void");
    }

    public final void endAllLifetimeExtensions() {
        List list = CollectionsKt___CollectionsKt.toList(this.mEntriesExtended.values());
        if (this.debug) {
            Log.d(this.tag, this.name + ".endAllLifetimeExtensions() entries=" + list);
        }
        this.mEntriesExtended.clear();
        warnIfEnding();
        this.mEnding = true;
        List<NotificationEntry> list2 = list;
        for (NotificationEntry notificationEntry : list2) {
            NotifLifetimeExtender.OnEndLifetimeExtensionCallback onEndLifetimeExtensionCallback = this.mCallback;
            if (onEndLifetimeExtensionCallback == null) {
                onEndLifetimeExtensionCallback = null;
            }
            ((NotifCollection$$ExternalSyntheticLambda4) onEndLifetimeExtensionCallback).onEndLifetimeExtension(notificationEntry, this);
        }
        this.mEnding = false;
        for (NotificationEntry notificationEntry2 : list2) {
            notificationEntry2.getClass();
            onFinishedLifetimeExtension(notificationEntry2, FinishReason.EndRequested);
        }
    }

    public final void endLifetimeExtension(String str) {
        if (this.debug) {
            Log.d(this.tag, this.name + ".endLifetimeExtension(key=" + str + ") isExtending=" + isExtending(str));
        }
        warnIfEnding();
        this.mEnding = true;
        NotificationEntry notificationEntryRemove = this.mEntriesExtended.remove(str);
        if (notificationEntryRemove != null) {
            NotifLifetimeExtender.OnEndLifetimeExtensionCallback onEndLifetimeExtensionCallback = this.mCallback;
            if (onEndLifetimeExtensionCallback == null) {
                onEndLifetimeExtensionCallback = null;
            }
            ((NotifCollection$$ExternalSyntheticLambda4) onEndLifetimeExtensionCallback).onEndLifetimeExtension(notificationEntryRemove, this);
        }
        this.mEnding = false;
        if (notificationEntryRemove != null) {
            onFinishedLifetimeExtension(notificationEntryRemove, FinishReason.EndRequested);
        }
    }

    public final void endLifetimeExtensionAfterDelay(String str, long j) {
        if (this.debug) {
            Log.d(this.tag, this.name + ".endLifetimeExtensionAfterDelay(key=" + str + ", delayMillis=" + j + ") isExtending=" + isExtending(str));
        }
        if (isExtending(str)) {
            Handler handler = this.mainHandler;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$key = str;
            VarHandle.storeStoreFence();
            handler.postDelayed(anonymousClass1, j);
        }
    }

    public final ArrayMap<String, NotificationEntry> getMEntriesExtended() {
        return this.mEntriesExtended;
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final String getName() {
        return this.name;
    }

    public final boolean isExtending(String str) {
        return this.mEntriesExtended.containsKey(str);
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final boolean maybeExtendLifetime(NotificationEntry notificationEntry, int i) {
        boolean zQueryShouldExtendLifetime = queryShouldExtendLifetime(notificationEntry);
        boolean z = this.debug;
        if (z) {
            Log.d(this.tag, this.name + ".shouldExtendLifetime(key=" + notificationEntry.getKey() + ", reason=" + i + ") isExtending=" + isExtending(notificationEntry.getKey()) + " shouldExtend=" + zQueryShouldExtendLifetime);
        }
        warnIfEnding();
        ArrayMap<String, NotificationEntry> arrayMap = this.mEntriesExtended;
        if (!zQueryShouldExtendLifetime) {
            NotificationEntry notificationEntryRemove = arrayMap.remove(notificationEntry.getKey());
            if (notificationEntryRemove != notificationEntry && z) {
                Log.w(this.tag, this.name + ".maybeExtendLifetime(entry=" + notificationEntry + ", reason=" + i + ") (shouldExtend=" + zQueryShouldExtendLifetime + ") called when lifetime extension already active for a different entry (" + notificationEntryRemove + ") with key: " + notificationEntry.getKey());
            }
            if (notificationEntryRemove != null) {
                onFinishedLifetimeExtension(notificationEntryRemove, FinishReason.NotRenewed);
            }
            return zQueryShouldExtendLifetime;
        }
        NotificationEntry notificationEntryPut = arrayMap.put(notificationEntry.getKey(), notificationEntry);
        if (notificationEntryPut == null) {
            onStartedLifetimeExtension(notificationEntry);
            return zQueryShouldExtendLifetime;
        }
        if (notificationEntryPut == notificationEntry) {
            onContinuedLifetimeExtension(notificationEntry);
            return zQueryShouldExtendLifetime;
        }
        if (z) {
            Log.w(this.tag, this.name + ".maybeExtendLifetime(entry=" + notificationEntry + ", reason=" + i + ") (shouldExtend=" + zQueryShouldExtendLifetime + ") called when lifetime extension already active for a different entry (" + notificationEntryPut + ") with key: " + notificationEntry.getKey());
        }
        onFinishedLifetimeExtension(notificationEntryPut, FinishReason.Canceled);
        onStartedLifetimeExtension(notificationEntry);
        return zQueryShouldExtendLifetime;
    }

    public void onContinuedLifetimeExtension(NotificationEntry notificationEntry) {
    }

    public void onFinishedLifetimeExtension(NotificationEntry notificationEntry, FinishReason finishReason) {
    }

    public void onStartedLifetimeExtension(NotificationEntry notificationEntry) {
    }

    public abstract boolean queryShouldExtendLifetime(NotificationEntry notificationEntry);

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final void setCallback(NotifLifetimeExtender.OnEndLifetimeExtensionCallback onEndLifetimeExtensionCallback) {
        this.mCallback = onEndLifetimeExtensionCallback;
    }

    public final void warnIfEnding() {
        if (this.debug && this.mEnding) {
            Log.w(this.tag, "reentrant code while ending a lifetime extension");
        }
    }
}
