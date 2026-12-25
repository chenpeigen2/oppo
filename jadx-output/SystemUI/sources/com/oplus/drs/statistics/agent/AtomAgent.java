package com.oplus.drs.statistics.agent;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.oplus.drs.statistics.data.CommonBean;
import com.oplus.drs.statistics.util.ApkInfoUtil;
import com.oplus.drs.statistics.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AtomAgent {
    public static final Uri ATOM_DELEGATE = Uri.parse("content://com.oplus.atom.db_sys/atom_delegate");

    public static void recordAtomCommon(Context context, String str, CommonBean commonBean) {
        if (commonBean == null || context == null) {
            LogUtil.d("AtomAgent", "AtomAgent add Task error -- bean or context is null--" + commonBean + "," + context);
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("appId", str);
        contentValues.put("appPackage", ApkInfoUtil.getPackageName(context));
        contentValues.put("logTag", commonBean.getLogTag());
        contentValues.put("eventID", commonBean.getEventID());
        contentValues.put("logMap", commonBean.getLogMap());
        try {
            context.getContentResolver().insert(ATOM_DELEGATE, contentValues);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
