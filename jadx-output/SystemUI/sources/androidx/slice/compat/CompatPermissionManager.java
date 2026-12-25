package androidx.slice.compat;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CompatPermissionManager {
    public Context mContext;
    public String mPrefsName;

    private SharedPreferences getPrefs() {
        return this.mContext.getSharedPreferences(this.mPrefsName, 0);
    }
}
