package com.android.wm.shell.shared.bubbles.logging;

import android.icu.text.SimpleDateFormat;
import android.os.Build;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BubbleEventHistoryLogger implements DebugLogger {
    public static final Companion Companion = new Companion(null);
    public static final String DATE_FORMAT = "MM-dd HH:mm:ss.SSS";
    private static final SimpleDateFormat DATE_FORMATTER = new SimpleDateFormat(DATE_FORMAT, Locale.US);
    public static final int MAX_EVENTS_DEBUG = 200;
    public static final int MAX_EVENTS_RELEASE = 20;
    public static final String TAG = "BubblesHistoryLogger";
    private final int maxLogEvents;
    private final List<BubbleEvent> recentEvents;

    public BubbleEventHistoryLogger(boolean z) {
        this.maxLogEvents = z ? 20 : 200;
        this.recentEvents = new ArrayList();
    }

    public static /* synthetic */ void dump$default(BubbleEventHistoryLogger bubbleEventHistoryLogger, PrintWriter printWriter, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        bubbleEventHistoryLogger.dump(printWriter, str);
    }

    public static /* synthetic */ void getRecentEvents$annotations() {
    }

    public static /* synthetic */ void logEvent$default(BubbleEventHistoryLogger bubbleEventHistoryLogger, String str, Object[] objArr, String str2, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i & 8) != 0) {
            j = System.currentTimeMillis();
        }
        bubbleEventHistoryLogger.logEvent(str, objArr, str3, j);
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void d(String str, Object[] objArr, String str2) {
        if (Log.isLoggable(TAG, 3)) {
            logEvent$default(this, FileProvider$$ExternalSyntheticOutline0.m("d: ", str), Arrays.copyOf(objArr, objArr.length), str2, 0L, 8, null);
        }
    }

    public final void dump(PrintWriter printWriter, String str) {
        ArrayList arrayList;
        String title;
        String str2;
        synchronized (this) {
            arrayList = new ArrayList(this.recentEvents);
        }
        printWriter.println(str + "Bubbles events history:");
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            BubbleEvent bubbleEvent = (BubbleEvent) obj;
            try {
                String str3 = DATE_FORMATTER.format(Long.valueOf(bubbleEvent.getTimestamp()));
                Object[] titleParams = bubbleEvent.getTitleParams();
                if (titleParams == null || titleParams.length == 0) {
                    title = bubbleEvent.getTitle();
                } else {
                    String title2 = bubbleEvent.getTitle();
                    Object[] titleParams2 = bubbleEvent.getTitleParams();
                    title = TextUtils.formatSimple(title2, Arrays.copyOf(titleParams2, titleParams2.length));
                    title.getClass();
                }
                String eventData = bubbleEvent.getEventData();
                if (eventData == null || StringsKt__StringsKt.isBlank(eventData)) {
                    str2 = "";
                } else {
                    str2 = " | " + bubbleEvent.getEventData();
                }
                printWriter.println(str + "  " + str3 + " " + title + str2);
            } catch (Throwable unused) {
                Log.w(TAG, "Caught an exception while logging: " + bubbleEvent);
            }
        }
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void e(String str, Object[] objArr, String str2) {
        logEvent$default(this, FileProvider$$ExternalSyntheticOutline0.m("e: ", str), Arrays.copyOf(objArr, objArr.length), str2, 0L, 8, null);
    }

    public final void flush() {
        this.recentEvents.clear();
    }

    public final List<BubbleEvent> getRecentEvents() {
        return this.recentEvents;
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void i(String str, Object[] objArr, String str2) {
        logEvent$default(this, FileProvider$$ExternalSyntheticOutline0.m("i: ", str), Arrays.copyOf(objArr, objArr.length), str2, 0L, 8, null);
    }

    public final synchronized void logEvent(String str, Object[] objArr, String str2, long j) {
        try {
            if (this.recentEvents.size() >= this.maxLogEvents) {
                this.recentEvents.remove(0);
            }
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object string : objArr) {
                if (string == null) {
                    string = null;
                } else if (!(string instanceof Boolean) && !(string instanceof Integer) && !(string instanceof Long) && !(string instanceof Float) && !(string instanceof Double) && !(string instanceof Character) && !(string instanceof Byte) && !(string instanceof Short) && !(string instanceof String)) {
                    string = string.toString();
                }
                arrayList.add(string);
            }
            this.recentEvents.add(new BubbleEvent(str, arrayList.toArray(new Object[0]), str2, j));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void record(String str, Object[] objArr, String str2) {
        logEvent$default(this, FileProvider$$ExternalSyntheticOutline0.m("r: ", str), Arrays.copyOf(objArr, objArr.length), str2, 0L, 8, null);
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void v(String str, Object[] objArr, String str2) {
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void w(String str, Object[] objArr, String str2) {
        logEvent$default(this, FileProvider$$ExternalSyntheticOutline0.m("w: ", str), Arrays.copyOf(objArr, objArr.length), str2, 0L, 8, null);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getDATE_FORMATTER$annotations() {
        }

        public final SimpleDateFormat getDATE_FORMATTER() {
            return BubbleEventHistoryLogger.DATE_FORMATTER;
        }

        private Companion() {
        }
    }

    public BubbleEventHistoryLogger() {
        this(false, 1, null);
    }

    public /* synthetic */ BubbleEventHistoryLogger(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Build.IS_USER && !Build.IS_DEBUGGABLE : z);
    }
}
