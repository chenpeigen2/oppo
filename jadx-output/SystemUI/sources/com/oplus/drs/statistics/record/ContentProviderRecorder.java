package com.oplus.drs.statistics.record;

import android.content.ContentProviderClient;
import android.content.ContentValues;
import android.content.Context;
import com.oplus.drs.statistics.data.TrackEvent;
import com.oplus.drs.statistics.util.LogUtil;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ContentProviderRecorder implements IRecorder {
    public static ContentProviderClient sContentProviderClientForTrack;

    /* JADX WARN: Removed duplicated region for block: B:38:0x0082 A[PHI: r5
  0x0082: PHI (r5v2 android.content.ContentProviderClient) = 
  (r5v1 android.content.ContentProviderClient)
  (r5v1 android.content.ContentProviderClient)
  (r5v1 android.content.ContentProviderClient)
  (r5v3 android.content.ContentProviderClient)
 binds: [B:37:0x0080, B:63:0x00e5, B:60:0x00d3, B:51:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean insert(android.content.Context r12, java.lang.String r13, android.content.ContentValues r14) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.drs.statistics.record.ContentProviderRecorder.insert(android.content.Context, java.lang.String, android.content.ContentValues):boolean");
    }

    public static boolean isSupport(Context context) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("", "");
        boolean zInsert = insert(context, "content://com.oplus.statistics.provider/support", contentValues);
        if (!zInsert) {
            LogUtil.w("ContentProviderRecorder", "not support content provider");
        }
        return zInsert;
    }

    @Override // com.oplus.drs.statistics.record.IRecorder
    public void addTrackEvent(Context context, String str, TrackEvent trackEvent) {
        ContentValues contentValues = new ContentValues();
        for (Map.Entry<String, Object> entry : trackEvent.getTrackInfo().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                contentValues.put(key, (String) value);
            } else if (value instanceof Integer) {
                contentValues.put(key, (Integer) value);
            } else if (value instanceof Long) {
                contentValues.put(key, (Long) value);
            } else if (value instanceof Boolean) {
                contentValues.put(key, (Boolean) value);
            }
        }
        insert(context, "content://com.oplus.statistics.provider/track_event", contentValues);
    }
}
