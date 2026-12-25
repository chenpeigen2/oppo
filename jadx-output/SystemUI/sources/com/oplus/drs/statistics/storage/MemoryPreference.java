package com.oplus.drs.statistics.storage;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.oplus.drs.statistics.util.LogUtil;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MemoryPreference {
    public Map mMemoryPref;

    public final int getInt(String str, int i) {
        String str2 = (String) this.mMemoryPref.get(str);
        if (TextUtils.isEmpty(str2)) {
            return i;
        }
        try {
            return Integer.parseInt(str2);
        } catch (NumberFormatException e) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("getInt key=", str, ", value=", str2, ", exception=");
            sbM.append(e.toString());
            LogUtil.w("MemoryPreference", sbM.toString());
            return i;
        }
    }

    public final long getLong(String str, long j) {
        String str2 = (String) this.mMemoryPref.get(str);
        if (TextUtils.isEmpty(str2)) {
            return j;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException e) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("getLong key=", str, ", value=", str2, ", exception=");
            sbM.append(e.toString());
            LogUtil.w("MemoryPreference", sbM.toString());
            return j;
        }
    }

    public final String getString(String str, String str2) {
        String str3 = (String) this.mMemoryPref.get(str);
        return TextUtils.isEmpty(str3) ? str2 : str3;
    }

    public final void setString(String str, String str2) {
        this.mMemoryPref.put(str, str2);
    }
}
