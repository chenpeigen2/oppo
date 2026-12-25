package com.oplus.drs.statistics.storage;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class PreferenceHandler {
    public static final MemoryPreference sMemoryPref;

    static {
        MemoryPreference memoryPreference = new MemoryPreference();
        memoryPreference.mMemoryPref = new HashMap();
        sMemoryPref = memoryPreference;
    }

    public static void setEventStart(long j, String str, String str2, String str3) {
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("event.start", str2, "_", str3, "_");
        sbM.append(str);
        sMemoryPref.mMemoryPref.put(sbM.toString(), String.valueOf(j));
    }

    public static void setKVEventStart(String str, String str2, String str3, String str4) {
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("kv.start", str2, "_", str4, "_");
        sbM.append(str);
        sMemoryPref.setString(sbM.toString(), str3);
    }

    public static void setSsoID(Context context) {
        sMemoryPref.setString("ssoid", "0");
    }
}
