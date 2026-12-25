package com.oplus.shield.verify;

import android.content.Context;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.oplus.shield.authcode.AuthCache;
import com.oplus.shield.authcode.PermissionTable;
import com.oplus.shield.authcode.info.AuthResult;
import com.oplus.shield.servicemaps.ServiceMap;
import com.oplus.shield.utils.PLog;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class TingleVerifier {
    public final AuthCache mAuthCache;
    public final Context mContext;

    public TingleVerifier(Context context) {
        this.mContext = context;
        this.mAuthCache = new AuthCache(context);
    }

    public static void printTingleVerityResultLog(int i, String str, String str2, boolean z) {
        StringBuilder sb = new StringBuilder("Tingle verity ");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, z ? "SUCCESS" : "FAILED", " Caller : [", str, "] Descriptor : [");
        sb.append(str2);
        sb.append("] Method : [");
        sb.append(ServiceMap.convertTransactCode(i, str2));
        sb.append("]");
        PLog.d(sb.toString());
    }

    public final boolean verifyTinglePermission(String str, String str2) {
        PermissionTable permissionTable;
        AuthResult authResult = (AuthResult) this.mAuthCache.mCache.get(str2);
        if (authResult == null || (permissionTable = (PermissionTable) authResult.mPermissionTables.get("tingle")) == null || ((CopyOnWriteArrayList) permissionTable.mPermission).size() == 0) {
            return false;
        }
        return ((CopyOnWriteArrayList) permissionTable.mPermission).contains(str);
    }
}
