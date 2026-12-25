package com.oplus.drs.statistics.agent;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.drs.statistics.data.PageVisitBean;
import com.oplus.drs.statistics.record.SimplerRouter;
import com.oplus.drs.statistics.storage.MemoryPreference;
import com.oplus.drs.statistics.storage.PreferenceHandler;
import com.oplus.drs.statistics.strategy.WorkThread;
import com.oplus.drs.statistics.util.LogUtil;
import com.oplus.drs.statistics.util.TimeInfoUtil;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class PageVisitAgent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    final class HandlePageVisitRunnable implements Runnable {
        public final String appCode;
        public final String mClassName;
        public final Context mContext;
        public final long mCurrentTimeMills;
        public final int mType;

        public HandlePageVisitRunnable(Context context, String str, String str2, long j, int i) {
            this.mContext = context;
            this.appCode = str;
            this.mClassName = str2;
            this.mCurrentTimeMills = j;
            this.mType = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONArray jSONArray;
            int i = this.mType;
            if (i == 0) {
                Context context = this.mContext;
                String str = this.appCode;
                String str2 = this.mClassName;
                long j = this.mCurrentTimeMills;
                MemoryPreference memoryPreference = PreferenceHandler.sMemoryPref;
                long j2 = memoryPreference.getLong("activity.end.time", -1L);
                long j3 = memoryPreference.getInt("session.timeout", 30) * 1000;
                if (j - memoryPreference.getLong("activity.start.time", -1L) >= j3 && (-1 == j2 || j2 >= j || j - j2 >= j3)) {
                    AppStartAgent.recordAppStart(context, str);
                    PageVisitAgent.recordPageVisit(context, str);
                }
                memoryPreference.mMemoryPref.put("activity.start.time", String.valueOf(j));
                memoryPreference.setString("current.activity", str2);
                return;
            }
            if (i != 1) {
                return;
            }
            Context context2 = this.mContext;
            String str3 = this.appCode;
            String str4 = this.mClassName;
            long j4 = this.mCurrentTimeMills;
            MemoryPreference memoryPreference2 = PreferenceHandler.sMemoryPref;
            long j5 = memoryPreference2.getLong("activity.start.time", -1L);
            int i2 = (int) ((j4 - j5) / 1000);
            if (str4.equals(memoryPreference2.getString("current.activity", "")) && i2 >= 0 && -1 != j5) {
                try {
                    String string = memoryPreference2.getString("pagevisit.routes", "");
                    int i3 = memoryPreference2.getInt("pagevisit.duration", 0);
                    if (TextUtils.isEmpty(string)) {
                        jSONArray = new JSONArray();
                    } else {
                        jSONArray = new JSONArray(string);
                        if (jSONArray.length() >= 10) {
                            PageVisitAgent.recordPageVisit(context2, str3);
                            jSONArray = new JSONArray();
                        }
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put(str4);
                    jSONArray2.put(i2);
                    jSONArray.put(jSONArray2);
                    memoryPreference2.mMemoryPref.put("pagevisit.duration", String.valueOf(i3 + i2));
                    memoryPreference2.setString("pagevisit.routes", jSONArray.toString());
                } catch (JSONException e) {
                    LogUtil.e("PageVisitAgent", e.toString());
                } catch (Exception e2) {
                    LogUtil.e("PageVisitAgent", e2.toString());
                    MemoryPreference memoryPreference3 = PreferenceHandler.sMemoryPref;
                    memoryPreference3.setString("pagevisit.routes", "");
                    memoryPreference3.mMemoryPref.put("pagevisit.duration", String.valueOf(0L));
                }
            }
            PreferenceHandler.sMemoryPref.mMemoryPref.put("activity.end.time", String.valueOf(j4));
        }
    }

    public static void recordPageVisit(Context context, String str) {
        MemoryPreference memoryPreference = PreferenceHandler.sMemoryPref;
        String string = memoryPreference.getString("pagevisit.routes", "");
        int i = memoryPreference.getInt("pagevisit.duration", 0);
        if (!TextUtils.isEmpty(string)) {
            PageVisitBean pageVisitBean = new PageVisitBean(context);
            pageVisitBean.setActivities(string);
            pageVisitBean.setDuration(i);
            pageVisitBean.setTime(TimeInfoUtil.getFormatTime());
            SimplerRouter.getInstance().addTrackEvent(context, str, pageVisitBean);
        }
        memoryPreference.mMemoryPref.put("pagevisit.duration", String.valueOf(0L));
        memoryPreference.setString("pagevisit.routes", "");
    }

    public void onPause(Context context, String str) {
        if (context == null) {
            LogUtil.e("PageVisitAgent", "onPause() called without context.");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String simpleName = context.getClass().getSimpleName();
        LogUtil.i("PageVisitAgent", "onPause: " + simpleName + " appCode:" + str);
        WorkThread.execute(new HandlePageVisitRunnable(context, str, simpleName, jCurrentTimeMillis, 1));
    }

    public void onResume(Context context, String str) {
        if (context == null) {
            LogUtil.e("PageVisitAgent", "onPause() called without context.");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String simpleName = context.getClass().getSimpleName();
        LogUtil.i("PageVisitAgent", "onResume: " + simpleName + " appCode:" + str);
        WorkThread.execute(new HandlePageVisitRunnable(context, str, simpleName, jCurrentTimeMillis, 0));
    }
}
