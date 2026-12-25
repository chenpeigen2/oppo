package com.oplus.systemui.common.backuprestore.proxy;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArraySet;
import com.oplusos.systemui.common.util.CommonLog;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AbsBackupRestoreProxy {
    public final String TAG = getClass().getSimpleName();

    public boolean getSafeBooleanValue(HashMap<String, String> map, String str) {
        if (map != null) {
            return Boolean.valueOf(map.get(str)).booleanValue();
        }
        return false;
    }

    public int getSafeIntValue(HashMap<String, String> map, String str) {
        String str2;
        if (map == null || (str2 = map.get(str)) == null || TextUtils.isEmpty(str2)) {
            return -1;
        }
        try {
            return Integer.parseInt(str2);
        } catch (NumberFormatException e) {
            CommonLog.Companion.error(this.TAG, "getSafeIntValue", e);
            return -1;
        }
    }

    public String getSafeStringValue(HashMap<String, String> map, String str) {
        String str2;
        return (map == null || (str2 = map.get(str)) == null) ? "" : str2;
    }

    public String getStringValue(HashMap<String, String> map, String str) {
        String str2;
        if (map == null || (str2 = map.get(str)) == null) {
            return null;
        }
        return str2;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public abstract ArraySet<String> loadKeys(Context context);

    public abstract HashMap<String, String> onBackup(Context context);

    public abstract void onRestore(Context context, HashMap<String, String> map);
}
