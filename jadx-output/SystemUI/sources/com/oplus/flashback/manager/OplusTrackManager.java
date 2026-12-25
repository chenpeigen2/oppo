package com.oplus.flashback.manager;

import android.app.AlarmManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.SystemClock;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.dispatch.OCDHandler;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.flashback.base.AlarmTimeout;
import com.oplus.flashback.base.BgHandlerThread;
import com.oplus.flashback.model.bean.RusItemInfo;
import com.oplus.flashback.utils.DumpHelper;
import com.oplus.flashback.utils.IDumper;
import com.oplus.flashback.utils.LogUtils;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusTrackManager implements IDumper {
    public static final String APP_CODE = "20082";
    private static final String EVENT_GROUP = "20126005";
    private static final String EVENT_ID_CLICK = "flash_view_click";
    private static final String EVENT_ID_FOCUS = "flash_view_focus";
    private static final String EVENT_ID_HIDE = "flash_view_hide";
    private static final String EVENT_ID_LIST = "flash_view_list";
    private static final String EVENT_ID_SET = "flash_view_set";
    private static final String EVENT_ID_SHOW = "flash_view_show";
    private static final String EVENT_ID_WHITE_LIST = "flash_view_white_list";
    private static final String INFO_DURATION = "duration";
    private static final String INFO_PKG = "pkg";
    private static final String INFO_STATUS = "status";
    private static final String INFO_TYPE = "type";
    public static final OplusTrackManager INSTANCE = new OplusTrackManager();
    public static final String TAG = "OplusTrackManager";
    private static final String TRACK_APP_ID = "20126";
    public static final String TYPE_CLICK_TOP = "8";
    public static final String TYPE_CLICK_UNTOP = "9";
    public static final String TYPE_CLICK_WINDOW = "7";
    public static final String TYPE_HIDE_APP_DIED = "6";
    public static final String TYPE_HIDE_APP_REQUEST = "2";
    public static final String TYPE_HIDE_ENTER_APP = "3";
    public static final String TYPE_HIDE_FINALIZE = "4";
    public static final String TYPE_HIDE_REPLACE = "5";
    public static final String TYPE_HIDE_USER = "1";
    public static final String TYPE_LIST_COLLAPSE = "2";
    public static final String TYPE_LIST_EXPAND = "1";
    public static final String TYPE_SET_DISABLE = "0";
    public static final String TYPE_SET_ENABLE = "1";
    public static final String TYPE_SHOW_EXIT_APP = "1";
    public static final String TYPE_SHOW_FOCUS = "3";
    public static final String TYPE_SHOW_SCREEN_OFF = "2";
    private static Handler handler = null;
    public static Context mContext = null;
    public static boolean mInitialized = false;
    private static ScheduleTask mScheduleTask = null;
    private static ScheduleTimeTask mScheduleTimeTask = null;
    public static AlarmTimeout mTimeTicker = null;
    public static long mTrackSetTimeout = 86400000;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScheduleTask implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            AlarmTimeout alarmTimeout = OplusTrackManager.mTimeTicker;
            if (alarmTimeout == null) {
                alarmTimeout = null;
            }
            boolean zScheduleAtTime = alarmTimeout.scheduleAtTime(OplusTrackManager.INSTANCE.getNextTrackSetTriggerTime(jElapsedRealtime));
            ConfigurationManager$$ExternalSyntheticOutline0.m("ScheduleTask triggerSuccess : ", OplusTrackManager.TAG, zScheduleAtTime);
            if (zScheduleAtTime || OplusTrackManager.handler == null) {
                return;
            }
            Handler handler = OplusTrackManager.handler;
            handler.getClass();
            handler.postDelayed(this, 5000L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScheduleTimeTask implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            AlarmTimeout alarmTimeout = OplusTrackManager.mTimeTicker;
            if (alarmTimeout == null) {
                alarmTimeout = null;
            }
            boolean zSchedule = alarmTimeout.schedule(OplusTrackManager.mTrackSetTimeout);
            ConfigurationManager$$ExternalSyntheticOutline0.m("ScheduleTimeTask triggerSuccess : ", OplusTrackManager.TAG, zSchedule);
            if (zSchedule || OplusTrackManager.handler == null) {
                return;
            }
            Handler handler = OplusTrackManager.handler;
            handler.getClass();
            handler.postDelayed(this, 3000L);
        }
    }

    public static void $r8$lambda$tcsS8O7edYJdVtV1_jXK5A76dh8(OplusTrackManager oplusTrackManager) {
        if (mInitialized) {
            debugLog("onTrackSetTime timeout=" + mTrackSetTimeout);
            Context context = mContext;
            if (context == null) {
                context = null;
            }
            ArrayList<String> supportInstalledAppList = ConfigurationManager.getSupportInstalledAppList(context);
            int size = supportInstalledAppList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                String str = supportInstalledAppList.get(i);
                i++;
                String str2 = str;
                RusItemInfo infoMayNull = ConfigurationManager.getInfoMayNull(str2);
                if (infoMayNull != null) {
                    OplusTrackManager oplusTrackManager2 = INSTANCE;
                    String str3 = infoMayNull.userEnable ? "1" : "0";
                    oplusTrackManager2.getClass();
                    trackSetEvent(str2, str3);
                }
            }
            trackSetEvent("main", ConfigurationManager.mFeatureEnable ? "1" : "0");
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String currentDate = oplusTrackManager.getCurrentDate();
            Context context2 = mContext;
            SharedPreferences.Editor editorEdit = (context2 != null ? context2 : null).getSharedPreferences(ConfigurationManager.NAME_PREFERENCE_FILE, 0).edit();
            editorEdit.putLong(ConfigurationManager.KEY_UPLOAD_TIME, jElapsedRealtime);
            editorEdit.putString(ConfigurationManager.KEY_UPLOAD_DATE, currentDate);
            editorEdit.apply();
            Handler handler2 = handler;
            if (handler2 != null) {
                handler2.post(mScheduleTimeTask);
            }
        }
    }

    public static void debugLog(String str) {
        if (LogUtils.DEBUG_ALL || LogUtils.DEBUG_TRACK) {
            LogUtils.d(TAG, str);
        }
    }

    private final String getCurrentDate() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
    }

    private final String getLastTrackSetUploadDate() {
        Context context = mContext;
        if (context == null) {
            context = null;
        }
        return context.getSharedPreferences(ConfigurationManager.NAME_PREFERENCE_FILE, 0).getString(ConfigurationManager.KEY_UPLOAD_DATE, "null");
    }

    private final long getLastTrackSetUploadTime() {
        Context context = mContext;
        if (context == null) {
            context = null;
        }
        return context.getSharedPreferences(ConfigurationManager.NAME_PREFERENCE_FILE, 0).getLong(ConfigurationManager.KEY_UPLOAD_TIME, -mTrackSetTimeout);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void trackClickEvent(java.lang.String r7, java.lang.String r8) {
        /*
            boolean r0 = com.oplus.flashback.manager.OplusTrackManager.mInitialized
            if (r0 != 0) goto L5
            return
        L5:
            com.oplus.flashback.manager.OplusTrackManager r0 = com.oplus.flashback.manager.OplusTrackManager.INSTANCE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "trackClick pkg="
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r2 = ", view="
            r1.append(r2)
            r0.getClass()
            int r0 = r8.hashCode()
            switch(r0) {
                case 48: goto L97;
                case 49: goto L8b;
                case 50: goto L7f;
                case 51: goto L73;
                case 52: goto L67;
                case 53: goto L5a;
                case 54: goto L4e;
                case 55: goto L41;
                case 56: goto L32;
                case 57: goto L23;
                default: goto L21;
            }
        L21:
            goto L9f
        L23:
            java.lang.String r0 = "9"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L2d
            goto L9f
        L2d:
            java.lang.String r0 = "untop"
            goto La5
        L32:
            java.lang.String r0 = "8"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L3c
            goto L9f
        L3c:
            java.lang.String r0 = "top"
            goto La5
        L41:
            java.lang.String r0 = "7"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L4a
            goto L9f
        L4a:
            java.lang.String r0 = "window"
            goto La5
        L4e:
            java.lang.String r0 = "6"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L57
            goto L9f
        L57:
            java.lang.String r0 = "content"
            goto La5
        L5a:
            java.lang.String r0 = "5"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L63
            goto L9f
        L63:
            java.lang.String r0 = "title"
            goto La5
        L67:
            java.lang.String r0 = "4"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L70
            goto L9f
        L70:
            java.lang.String r0 = "image large"
            goto La5
        L73:
            java.lang.String r0 = "3"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L7c
            goto L9f
        L7c:
            java.lang.String r0 = "image small"
            goto La5
        L7f:
            java.lang.String r0 = "2"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L88
            goto L9f
        L88:
            java.lang.String r0 = "button right"
            goto La5
        L8b:
            java.lang.String r0 = "1"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L94
            goto L9f
        L94:
            java.lang.String r0 = "button center"
            goto La5
        L97:
            java.lang.String r0 = "0"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto La3
        L9f:
            java.lang.String r0 = "unknown"
            goto La5
        La3:
            java.lang.String r0 = "button left"
        La5:
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            debugLog(r0)
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.String r0 = "pkg"
            r6.put(r0, r7)
            java.lang.String r7 = "type"
            r6.put(r7, r8)
            java.lang.String r7 = "20082"
            com.oplus.drs.statistics.OplusTrack r1 = com.oplus.drs.statistics.OplusTrack.getInstance(r7)
            android.content.Context r7 = com.oplus.flashback.manager.OplusTrackManager.mContext
            if (r7 != 0) goto Lcb
            r7 = 0
        Lcb:
            r2 = r7
            java.lang.String r4 = "20126005"
            java.lang.String r5 = "flash_view_click"
            java.lang.String r3 = "20126"
            r1.onCommon(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.manager.OplusTrackManager.trackClickEvent(java.lang.String, java.lang.String):void");
    }

    public static final void trackListOpsEvent(String str) {
        if (mInitialized) {
            INSTANCE.getClass();
            debugLog("trackListOps type=".concat(Intrinsics.areEqual(str, "1") ? "expand" : Intrinsics.areEqual(str, "2") ? "collapse" : "unknown"));
            HashMap map = new HashMap();
            map.put("type", str);
            OplusTrack oplusTrack = OplusTrack.getInstance("20082");
            Context context = mContext;
            if (context == null) {
                context = null;
            }
            oplusTrack.onCommon(context, TRACK_APP_ID, EVENT_GROUP, EVENT_ID_LIST, map);
        }
    }

    public static void trackSetEvent(String str, String str2) {
        debugLog("trackSet pkg=" + str + ", status=" + str2);
        HashMap map = new HashMap();
        map.put("pkg", str);
        map.put("status", str2);
        OplusTrack oplusTrack = OplusTrack.getInstance("20082");
        Context context = mContext;
        if (context == null) {
            context = null;
        }
        oplusTrack.onCommon(context, TRACK_APP_ID, EVENT_GROUP, EVENT_ID_SET, map);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void trackViewStateChanged(com.oplus.flashback.model.data.ViewState r12) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.manager.OplusTrackManager.trackViewStateChanged(com.oplus.flashback.model.data.ViewState):void");
    }

    public static final void trackWhiteListEvent(String str, String str2) {
        if (mInitialized) {
            INSTANCE.getClass();
            debugLog("trackWhiteListEvent pkg=" + str + ", duration=" + str2);
            HashMap map = new HashMap();
            map.put("pkg", str);
            map.put(INFO_DURATION, str2);
            OplusTrack oplusTrack = OplusTrack.getInstance("20082");
            Context context = mContext;
            if (context == null) {
                context = null;
            }
            oplusTrack.onCommon(context, TRACK_APP_ID, EVENT_GROUP, EVENT_ID_WHITE_LIST, map);
        }
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void dump(PrintWriter printWriter, String... strArr) {
        if (strArr.length == 0 || strArr.length == 1) {
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("OplusTrackManager:", "  mEnable=true, debug=", printWriter), LogUtils.DEBUG_TRACK, printWriter, "  initialized=");
            sbM.append(mInitialized);
            printWriter.println(sbM.toString());
            dumpTrackSet(printWriter);
            return;
        }
        if (strArr.length == 3 && Intrinsics.areEqual(strArr[1], "timeout")) {
            mTrackSetTimeout = Integer.parseInt(strArr[2]) * 60 * 1000;
            dumpTrackSet(printWriter);
            AlarmTimeout alarmTimeout = mTimeTicker;
            if (alarmTimeout == null) {
                alarmTimeout = null;
            }
            alarmTimeout.schedule(mTrackSetTimeout);
        }
    }

    public final void dumpTrackSet(PrintWriter printWriter) {
        StringBuilder sb = new StringBuilder("  track set timeout  =");
        DumpHelper dumpHelper = DumpHelper.INSTANCE;
        sb.append(dumpHelper.toUnitTime(mTrackSetTimeout));
        printWriter.println(sb.toString());
        printWriter.println("  track set time     =" + dumpHelper.toUnitTime(getLastTrackSetUploadTime()));
        printWriter.println("  track set date     =" + getLastTrackSetUploadDate());
        printWriter.println("  next track set time=" + dumpHelper.toUnitTime(getNextTrackSetTriggerTime(SystemClock.elapsedRealtime())));
    }

    public final long getNextTrackSetTriggerTime(long j) {
        long lastTrackSetUploadTime = (getLastTrackSetUploadTime() + mTrackSetTimeout) - j;
        if (lastTrackSetUploadTime > 0) {
            return lastTrackSetUploadTime;
        }
        return 0L;
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void help(PrintWriter printWriter) {
        printWriter.println("1. adb shell dumpsys activity service FlashViewsService track");
        printWriter.println("2. adb shell dumpsys activity service FlashViewsService track timeout 10 // set timeout 10min");
    }

    public final void initTracker(Application application) {
        if (mInitialized) {
            return;
        }
        debugLog("initTracker");
        OplusTrack.getInstance("20082").init(application, true);
        mContext = application;
        mInitialized = true;
        DumpHelper.registerDumper("track", this);
        Context context = mContext;
        if (context == null) {
            context = null;
        }
        if (mInitialized) {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            OCDHandler oCDHandler = new OCDHandler(BgHandlerThread.getInstance().getOcdMessageQueue());
            handler = oCDHandler;
            mScheduleTask = new ScheduleTask();
            mScheduleTimeTask = new ScheduleTimeTask();
            OplusTrackManager$$ExternalSyntheticLambda0 oplusTrackManager$$ExternalSyntheticLambda0 = new OplusTrackManager$$ExternalSyntheticLambda0();
            oplusTrackManager$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            mTimeTicker = new AlarmTimeout(alarmManager, oplusTrackManager$$ExternalSyntheticLambda0, "track_set_event", oCDHandler);
            Handler handler2 = handler;
            if (handler2 != null) {
                handler2.postDelayed(mScheduleTask, 1000L);
            }
        }
    }
}
