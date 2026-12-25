package com.oplus.systemui.statusbar.util;

import android.content.Context;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusBatchTrack {
    private static final String EVENT_TIME = "post_event_time";
    private static final String TAG = "OplusBatchTrack";
    public static final OplusBatchTrack INSTANCE = new OplusBatchTrack();
    public static long lastUploadTime = System.currentTimeMillis();
    private static final Map<Pair<String, String>, LogBuffer> cache = new LinkedHashMap();
    private static final Map<String, TrackItem> itemsMap = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LogBuffer {
        public int count;
        private final List<String[]> logs;

        public LogBuffer(int i, List<String[]> list) {
            this.count = i;
            this.logs = list;
        }

        public final List<String[]> component2() {
            return this.logs;
        }

        public final LogBuffer copy(int i, List<String[]> list) {
            return new LogBuffer(i, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LogBuffer)) {
                return false;
            }
            LogBuffer logBuffer = (LogBuffer) obj;
            return this.count == logBuffer.count && Intrinsics.areEqual(this.logs, logBuffer.logs);
        }

        public final int getCount() {
            return this.count;
        }

        public final List<String[]> getLogs() {
            return this.logs;
        }

        public final int hashCode() {
            return this.logs.hashCode() + (Integer.hashCode(this.count) * 31);
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public String toString() {
            return CollectionsKt___CollectionsKt.joinToString$default(this.logs, ";", "[", "]", new OplusBatchTrack$LogBuffer$$ExternalSyntheticLambda0(), 24);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TrackItem {
        private final List<String> keys;

        public TrackItem(String[] strArr) {
            List<String> mutableList = ArraysKt___ArraysKt.toMutableList(strArr);
            mutableList.add(OplusBatchTrack.EVENT_TIME);
            this.keys = mutableList;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r3
  0x002b: PHI (r3v5 java.lang.String) = (r3v4 java.lang.String), (r3v8 java.lang.String) binds: [B:11:0x0033, B:7:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String[] getData(java.util.Map<java.lang.String, java.lang.String> r7) {
            /*
                r6 = this;
                java.util.List<java.lang.String> r0 = r6.keys
                int r0 = r0.size()
                java.lang.String[] r1 = new java.lang.String[r0]
                r2 = 0
            L9:
                if (r2 >= r0) goto L3a
                java.util.List<java.lang.String> r3 = r6.keys
                java.lang.Object r3 = r3.get(r2)
                java.lang.String r3 = (java.lang.String) r3
                java.lang.String r4 = "pkg"
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                java.lang.String r5 = ""
                if (r4 == 0) goto L2d
                java.lang.Object r3 = r7.get(r3)
                java.lang.String r3 = (java.lang.String) r3
                java.lang.String r3 = oplus.util.OplusEncryptionUtils.getPackageNameHash(r3)
                if (r3 != 0) goto L2b
                goto L35
            L2b:
                r5 = r3
                goto L35
            L2d:
                java.lang.Object r3 = r7.get(r3)
                java.lang.String r3 = (java.lang.String) r3
                if (r3 != 0) goto L2b
            L35:
                r1[r2] = r5
                int r2 = r2 + 1
                goto L9
            L3a:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.util.OplusBatchTrack.TrackItem.getData(java.util.Map):java.lang.String[]");
        }

        public final List<String> getKeys() {
            return this.keys;
        }
    }

    public static final void addMap(String str, String... strArr) {
        Map<String, TrackItem> map = itemsMap;
        if (map.containsKey(str)) {
            return;
        }
        map.put(str, new TrackItem(strArr));
    }

    public static final boolean onCommon(Context context, String str, String str2, Map<String, String> map) {
        TrackItem trackItem = itemsMap.get(str2);
        if (trackItem == null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("you must put ", str2, " map to ITME_MAP"));
            return false;
        }
        Map<Pair<String, String>, LogBuffer> map2 = cache;
        LogBuffer logBuffer = map2.get(TuplesKt.to(str, str2));
        if (logBuffer == null) {
            logBuffer = new LogBuffer(0, new LinkedList());
            map2.put(TuplesKt.to(str, str2), logBuffer);
        }
        map.put(EVENT_TIME, String.valueOf(System.currentTimeMillis()));
        logBuffer.getLogs().add(trackItem.getData(map));
        logBuffer.setCount(logBuffer.getCount() + 1);
        INSTANCE.getClass();
        if (logBuffer.getCount() >= 100) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MobileInputLogger$$ExternalSyntheticOutline0.m(logBuffer.getCount(), "OplusBatchTrack-->", "SystemUi--Notification", ExifInterface$$ExternalSyntheticOutline1.m("logTag = ", str, ", eventId = ", str2, ", count = "));
            }
            send(context, str, str2, logBuffer);
            return true;
        }
        if (System.currentTimeMillis() - lastUploadTime > 86400000) {
            lastUploadTime = System.currentTimeMillis();
            Log.d(TAG, "sendAll: ");
            Iterator<T> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((LogBuffer) entry.getValue()).getCount() > 0) {
                    OplusBatchTrack oplusBatchTrack = INSTANCE;
                    String str3 = (String) ((Pair) entry.getKey()).getFirst();
                    String str4 = (String) ((Pair) entry.getKey()).getSecond();
                    LogBuffer logBuffer2 = (LogBuffer) entry.getValue();
                    oplusBatchTrack.getClass();
                    send(context, str3, str4, logBuffer2);
                }
            }
        }
        return true;
    }

    public static final boolean onCommonBatch(Context context, String str, String str2, List<? extends Map<String, String>> list, int i) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            onCommon(context, str, str2, (Map) it.next());
        }
        return true;
    }

    public static void send(Context context, String str, String str2, LogBuffer logBuffer) {
        String strJoinToString$default;
        List<String> keys;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TrackItem trackItem = itemsMap.get(str2);
        if (trackItem == null || (keys = trackItem.getKeys()) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(keys, ",", null, null, null, 62)) == null) {
            strJoinToString$default = LockScreenStatisticUtil.REPORT_ERROR;
        }
        linkedHashMap.put("column_key", strJoinToString$default);
        linkedHashMap.put("row_value", logBuffer.toString());
        linkedHashMap.put("reason", logBuffer.getCount() >= 100 ? "count" : "time");
        OplusTrackProxyUtil.onCommon(context, str, str2, linkedHashMap);
        logBuffer.setCount(0);
        logBuffer.getLogs().clear();
    }
}
