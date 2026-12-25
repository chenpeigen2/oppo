package com.oplus.systemui.statusbar.phone.workfile;

import android.app.usage.UsageStats;
import android.content.Intent;
import android.database.Cursor;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OPWLBHelperImpl$refreshMutedPackages$2$2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OPWLBHelperImpl this$0;

    public /* synthetic */ OPWLBHelperImpl$refreshMutedPackages$2$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.mPackageMutedMap = new HashMap();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "Wlb cursor-->refreshMutedStarted");
                }
                Cursor cursorQuery = null;
                try {
                    try {
                        cursorQuery = this.this$0.context.getContentResolver().query(OPWLBHelperImpl.APPLICATIONS_CONTENT_URI, null, null, null, null);
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            Log.d("SystemUi--Common", "WLb Cursor-->".concat(cursorQuery != null ? "cursor not null" : "cursor null"));
                        }
                        if (cursorQuery != null) {
                            while (cursorQuery.moveToNext()) {
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                                    Log.d(LogUtil.TAG + LogUtil.TAG_COMMON, "WLb Cursor" + LogUtil.SEPARATOR + "cursor move to next called");
                                }
                                String string = cursorQuery.getString(cursorQuery.getColumnIndex("package_name"));
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                                    String str = LogUtil.TAG + LogUtil.TAG_COMMON;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("WLb Cursor");
                                    sb.append(LogUtil.SEPARATOR);
                                    sb.append("packageName ::: " + ((Object) string));
                                    Log.d(str, sb.toString());
                                }
                                int i = cursorQuery.getInt(cursorQuery.getColumnIndex("active_for"));
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                                    String str2 = LogUtil.TAG + LogUtil.TAG_COMMON;
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("WLb Cursor");
                                    sb2.append(LogUtil.SEPARATOR);
                                    sb2.append("mode ::::" + i);
                                    Log.d(str2, sb2.toString());
                                }
                                HashMap map = this.this$0.mPackageMutedMap;
                                if (map != null) {
                                    map.put(string, Integer.valueOf(i));
                                }
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                                    String str3 = LogUtil.TAG + LogUtil.TAG_COMMON;
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("OPSystemUIWLBHelper");
                                    sb3.append(LogUtil.SEPARATOR);
                                    sb3.append("WLB AppMuteInfo: pkgName: " + ((Object) string) + " , mode: " + i);
                                    Log.d(str3, sb3.toString());
                                }
                            }
                        }
                        if (cursorQuery == null) {
                            return;
                        }
                    } catch (Exception e) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                            Log.d(LogUtil.TAG + LogUtil.TAG_COMMON, "WLb Cursor" + LogUtil.SEPARATOR + String.valueOf(e.getMessage()));
                        }
                        e.printStackTrace();
                        if (cursorQuery == null) {
                            return;
                        }
                    }
                    cursorQuery.close();
                    return;
                } finally {
                }
            default:
                List<UsageStats> usageStatistics = this.this$0.getUsageStatistics();
                ArrayList<String> arrayList = new ArrayList<>();
                for (UsageStats usageStats : usageStatistics) {
                    if (usageStats.getLastTimeUsed() > 0) {
                        arrayList.add(usageStats.getPackageName() + "," + usageStats.getLastTimeUsed());
                    }
                }
                Intent intent = new Intent("com.oneplus.intent.RECENT_APP_STATS");
                intent.setPackage(OPWLBHelperImpl.WLB_PACKAGE_NAME);
                intent.putStringArrayListExtra("stats", arrayList);
                this.this$0.context.sendBroadcast(intent);
                return;
        }
    }
}
