package com.android.systemui.statusbar.notification;

import android.icu.text.SimpleDateFormat;
import android.util.IndentingPrintWriter;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.util.DumpUtilsKt;
import com.android.wm.shell.shared.bubbles.logging.BubbleEventHistoryLogger;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ColorUpdateLogger implements Dumpable {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Companion Companion = new Companion();
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat(BubbleEventHistoryLogger.DATE_FORMAT, Locale.US);
    private static ColorUpdateLogger instance;
    private final FeatureFlagsClassic featureFlags;
    private final List<Frame> frames = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final ColorUpdateLogger getInstance() {
            return ColorUpdateLogger.instance;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Event {
        private final String extraValue;
        private final String notificationKey;
        public final long time = System.currentTimeMillis();
        private final String type;

        public Event(String str, String str2, String str3) {
            this.type = str;
            this.extraValue = str2;
            this.notificationKey = str3;
        }

        public final void dump(IndentingPrintWriter indentingPrintWriter) {
            ColorUpdateLogger.Companion.getClass();
            indentingPrintWriter.append(ColorUpdateLogger.dateFormat.format(Long.valueOf(this.time))).append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).append((CharSequence) this.type);
            String str = this.extraValue;
            if (str != null) {
                indentingPrintWriter.append(" ").append((CharSequence) str);
            }
            String str2 = this.notificationKey;
            if (str2 != null) {
                indentingPrintWriter.append(" ---- ").append((CharSequence) NotificationUtilsKt.logKey(str2));
            }
            indentingPrintWriter.println();
        }

        public final String getExtraValue() {
            return this.extraValue;
        }

        public final String getNotificationKey() {
            return this.notificationKey;
        }

        public final long getTime() {
            return this.time;
        }

        public final String getType() {
            return this.type;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Frame {
        private final List<Event> events;
        public final long startTime;
        private final SortedSet<String> triggers;
        public int trimmedEvents;

        public Frame(Event event) {
            this.startTime = event.getTime();
            this.events = CollectionsKt__CollectionsKt.mutableListOf(event);
            TreeSet treeSet = new TreeSet();
            treeSet.add(event.getType());
            this.triggers = treeSet;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x00a4, code lost:
        
            r5 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x00ad, code lost:
        
            r5 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00b2, code lost:
        
            throw r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00ba, code lost:
        
            throw r5;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void dump(android.util.IndentingPrintWriter r6) {
            /*
                r5 = this;
                java.lang.String r0 = ": "
                java.lang.String r1 = "startTime: "
                java.lang.String r2 = "Frame"
                r6.println(r2)
                r6.increaseIndent()
                com.android.systemui.statusbar.notification.ColorUpdateLogger$Companion r2 = com.android.systemui.statusbar.notification.ColorUpdateLogger.access$getCompanion$p()     // Catch: java.lang.Throwable -> Lad
                long r3 = r5.startTime     // Catch: java.lang.Throwable -> Lad
                r2.getClass()     // Catch: java.lang.Throwable -> Lad
                android.icu.text.SimpleDateFormat r2 = com.android.systemui.statusbar.notification.ColorUpdateLogger.access$getDateFormat$cp()     // Catch: java.lang.Throwable -> Lad
                java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Lad
                java.lang.String r2 = r2.format(r3)     // Catch: java.lang.Throwable -> Lad
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lad
                r3.<init>(r1)     // Catch: java.lang.Throwable -> Lad
                r3.append(r2)     // Catch: java.lang.Throwable -> Lad
                java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> Lad
                r6.println(r1)     // Catch: java.lang.Throwable -> Lad
                java.lang.String r1 = "triggers"
                java.util.SortedSet<java.lang.String> r2 = r5.triggers     // Catch: java.lang.Throwable -> Lad
                java.io.PrintWriter r1 = r6.append(r1)     // Catch: java.lang.Throwable -> Lad
                java.io.PrintWriter r1 = r1.append(r0)     // Catch: java.lang.Throwable -> Lad
                int r3 = r2.size()     // Catch: java.lang.Throwable -> Lad
                r1.println(r3)     // Catch: java.lang.Throwable -> Lad
                r6.increaseIndent()     // Catch: java.lang.Throwable -> Lad
                java.util.Iterator r1 = r2.iterator()     // Catch: java.lang.Throwable -> L5a
            L4c:
                boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L5a
                if (r2 == 0) goto L5c
                java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L5a
                r6.println(r2)     // Catch: java.lang.Throwable -> L5a
                goto L4c
            L5a:
                r5 = move-exception
                goto Lb3
            L5c:
                r6.decreaseIndent()     // Catch: java.lang.Throwable -> Lad
                int r1 = r5.trimmedEvents     // Catch: java.lang.Throwable -> Lad
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lad
                r2.<init>()     // Catch: java.lang.Throwable -> Lad
                java.lang.String r3 = "trimmedEvents: "
                r2.append(r3)     // Catch: java.lang.Throwable -> Lad
                r2.append(r1)     // Catch: java.lang.Throwable -> Lad
                java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> Lad
                r6.println(r1)     // Catch: java.lang.Throwable -> Lad
                java.lang.String r1 = "events"
                java.util.List<com.android.systemui.statusbar.notification.ColorUpdateLogger$Event> r5 = r5.events     // Catch: java.lang.Throwable -> Lad
                java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.Throwable -> Lad
                java.io.PrintWriter r1 = r6.append(r1)     // Catch: java.lang.Throwable -> Lad
                java.io.PrintWriter r0 = r1.append(r0)     // Catch: java.lang.Throwable -> Lad
                int r1 = r5.size()     // Catch: java.lang.Throwable -> Lad
                r0.println(r1)     // Catch: java.lang.Throwable -> Lad
                r6.increaseIndent()     // Catch: java.lang.Throwable -> Lad
                java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch: java.lang.Throwable -> La4
                java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> La4
            L94:
                boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> La4
                if (r0 == 0) goto La6
                java.lang.Object r0 = r5.next()     // Catch: java.lang.Throwable -> La4
                com.android.systemui.statusbar.notification.ColorUpdateLogger$Event r0 = (com.android.systemui.statusbar.notification.ColorUpdateLogger.Event) r0     // Catch: java.lang.Throwable -> La4
                r0.dump(r6)     // Catch: java.lang.Throwable -> La4
                goto L94
            La4:
                r5 = move-exception
                goto Laf
            La6:
                r6.decreaseIndent()     // Catch: java.lang.Throwable -> Lad
                r6.decreaseIndent()
                return
            Lad:
                r5 = move-exception
                goto Lb7
            Laf:
                r6.decreaseIndent()     // Catch: java.lang.Throwable -> Lad
                throw r5     // Catch: java.lang.Throwable -> Lad
            Lb3:
                r6.decreaseIndent()     // Catch: java.lang.Throwable -> Lad
                throw r5     // Catch: java.lang.Throwable -> Lad
            Lb7:
                r6.decreaseIndent()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.ColorUpdateLogger.Frame.dump(android.util.IndentingPrintWriter):void");
        }

        public final List<Event> getEvents() {
            return this.events;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public final SortedSet<String> getTriggers() {
            return this.triggers;
        }

        public final int getTrimmedEvents() {
            return this.trimmedEvents;
        }

        public final void setTrimmedEvents(int i) {
            this.trimmedEvents = i;
        }

        public final boolean tryAddTrigger(Event event) {
            long time = event.getTime();
            long j = this.startTime;
            if (time < j || event.getTime() - j > 5000 || this.triggers.contains(event.getType())) {
                return false;
            }
            this.triggers.add(event.getType());
            this.events.add(event);
            if (this.events.size() > 250) {
                this.events.remove(0);
                this.trimmedEvents++;
            }
            return true;
        }
    }

    public ColorUpdateLogger(FeatureFlagsClassic featureFlagsClassic, DumpManager dumpManager) {
        this.featureFlags = featureFlagsClassic;
        dumpManager.registerDumpable(this);
    }

    public static final ColorUpdateLogger getInstance() {
        return Companion.getInstance();
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("enabled: false");
        List<Frame> list = this.frames;
        indentingPrintWriterAsIndenting.append("frames").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(list.size());
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((Frame) it.next()).dump(indentingPrintWriterAsIndenting);
            }
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    public final FeatureFlagsClassic getFeatureFlags() {
        return this.featureFlags;
    }

    public final void logEvent(String str) {
        logEvent(str, null);
    }

    public final void logNotificationEvent(String str, String str2) {
        logNotificationEvent(str, str2, null);
    }

    public final void logTriggerEvent(String str) {
        logTriggerEvent(str, null);
    }

    public final void logEvent(String str, String str2) {
    }

    public final void logNotificationEvent(String str, String str2, String str3) {
    }

    public final void logTriggerEvent(String str, String str2) {
    }
}
