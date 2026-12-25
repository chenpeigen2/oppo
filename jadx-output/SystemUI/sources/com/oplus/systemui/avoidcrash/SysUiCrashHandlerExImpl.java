package com.oplus.systemui.avoidcrash;

import android.app.ActivityThread;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.OplusSystemUiCrashAvoidDependencyEx;
import com.android.systemui.SysUiCrashHandlerEx;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserFileManager;
import com.oplus.compatui.OplusCompatDcsUtils$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.KeyguardCrashAvoid;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SysUiCrashHandlerExImpl extends SysUiCrashHandlerEx {
    private static final String AVOID_EFFECTIVE = "avoid_effective";
    private static final String AVOID_NAME = "avoid_name";
    private static final String CRASH_AVOID_FINISHED = "crash_avoid_finished";
    private static final String CRASH_AVOID_INDEX = "crash_avoid_index";
    private static final String CRASH_KEY_NAME = "crash_time";
    private static final String CRASH_LAST_AVOID_NAME = "crash_last_avoid_name";
    private static final String CRASH_TIMES = "crash_times";
    private static final String CRASH_TIME_STAMP = "crash_time_stamp";
    public static final Companion Companion = new Companion();
    private static final String EVENT_SYSTEMUI_CRASH_AVOID = "systemui_crash_avoid";
    private static final String SP_FILE_NAME = "systemui_crash";
    private static final String TAG = "SysUiCrashHandler";
    private Context mContext;
    private List<? extends SysUiCrashAvoid> mCrashAvoidList = new ArrayList();
    private List<? extends SysUiCrashAvoid> mEnabledCrashAvoids = new ArrayList();
    private KeyguardCrashAvoid mKeyguardCrashAvoid;
    public boolean mResetFlag;
    private StyleWidgetRemoveCrashAvoid mStyleWidgetRemoveCrashAvoid;
    private StyleWidgetResetCrashAvoid mStyleWidgetResetCrashAvoid;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.android.systemui.SysUiCrashHandlerEx
    public void clear(Context context, long j) {
        if (context != null) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(SP_FILE_NAME, 0).edit();
            editorEdit.putInt(CRASH_KEY_NAME, 0);
            if (j != -1) {
                editorEdit.putLong(CRASH_TIME_STAMP, j);
            }
            editorEdit.putString(CRASH_LAST_AVOID_NAME, "");
            editorEdit.putInt(CRASH_AVOID_INDEX, 0);
            editorEdit.apply();
        }
    }

    @Override // com.android.systemui.SysUiCrashHandlerEx
    public boolean getMResetFlag() {
        return this.mResetFlag;
    }

    @Override // com.android.systemui.SysUiCrashHandlerEx
    public void initialize(Context context) {
        long j;
        Context context2;
        Object next;
        Context context3;
        ArrayList arrayList;
        SysUiCrashAvoid sysUiCrashAvoid;
        Object next2;
        this.mContext = context;
        UserFileManager userFileManager = ((OplusSystemUiCrashAvoidDependencyEx) DependencyEx.sDependency.getDependency(OplusSystemUiCrashAvoidDependencyEx.class)).getUserFileManager();
        this.mStyleWidgetResetCrashAvoid = new StyleWidgetResetCrashAvoid(userFileManager);
        StyleWidgetRemoveCrashAvoid styleWidgetRemoveCrashAvoid = new StyleWidgetRemoveCrashAvoid(userFileManager);
        this.mStyleWidgetRemoveCrashAvoid = styleWidgetRemoveCrashAvoid;
        KeyguardCrashAvoid keyguardCrashAvoid = new KeyguardCrashAvoid();
        this.mKeyguardCrashAvoid = keyguardCrashAvoid;
        this.mCrashAvoidList = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new SysUiCrashAvoid[]{this.mStyleWidgetResetCrashAvoid, styleWidgetRemoveCrashAvoid, keyguardCrashAvoid}), new SysUiCrashHandlerExImpl$initialize$$inlined$sortedBy$1());
        String strCurrentProcessName = ActivityThread.currentProcessName();
        if (Intrinsics.areEqual(strCurrentProcessName, context.getPackageName())) {
            Handler mainThreadHandler = context.getMainThreadHandler();
            SysUiCrashHandlerExImpl$registerShutdownListener$1 sysUiCrashHandlerExImpl$registerShutdownListener$1 = new SysUiCrashHandlerExImpl$registerShutdownListener$1();
            sysUiCrashHandlerExImpl$registerShutdownListener$1.$context = context;
            sysUiCrashHandlerExImpl$registerShutdownListener$1.this$0 = this;
            VarHandle.storeStoreFence();
            mainThreadHandler.postDelayed(sysUiCrashHandlerExImpl$registerShutdownListener$1, 3000L);
        } else {
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, FileProvider$$ExternalSyntheticOutline0.m("skip registerShutdownListener in non-main process: ", strCurrentProcessName), null, 8);
        }
        Context context4 = this.mContext;
        if (context4 != null) {
            SharedPreferences sharedPreferences = context4.getSharedPreferences(SP_FILE_NAME, 0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = jCurrentTimeMillis - sharedPreferences.getLong(CRASH_TIME_STAMP, 0L);
            String string = sharedPreferences.getString(CRASH_LAST_AVOID_NAME, "");
            int i = sharedPreferences.getInt(CRASH_KEY_NAME, 0) + 1;
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "countCrashTimes start lastAvoidName:", string, " crashTime:", " restartInterval:");
            sbM4621m.append(j2);
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, sbM4621m.toString(), null, 8);
            if (j2 < 60000) {
                if (Intrinsics.areEqual(string, CRASH_AVOID_FINISHED)) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putInt(CRASH_KEY_NAME, i);
                    editorEdit.putLong(CRASH_TIME_STAMP, jCurrentTimeMillis);
                    editorEdit.apply();
                    LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "crash avoid finished!!!", null, 8);
                    j = j2;
                } else {
                    j = j2;
                    LogUtil.i$default(LogUtil.TAG_COMMON, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "countCrashTimes crashTime = "), null, 8);
                    SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                    editorEdit2.putInt(CRASH_KEY_NAME, i);
                    editorEdit2.putLong(CRASH_TIME_STAMP, jCurrentTimeMillis);
                    editorEdit2.apply();
                    if (i >= 3 && (context3 = this.mContext) != null) {
                        String string2 = sharedPreferences.getString(CRASH_LAST_AVOID_NAME, "");
                        if (string2 != null && string2.length() != 0) {
                            List<? extends SysUiCrashAvoid> list = this.mCrashAvoidList;
                            if (list != null) {
                                Iterator<T> it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        if (Intrinsics.areEqual(((SysUiCrashAvoid) next2).getName(), string2)) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                SysUiCrashAvoid sysUiCrashAvoid2 = (SysUiCrashAvoid) next2;
                                if (sysUiCrashAvoid2 != null) {
                                    sysUiCrashAvoid2.avoidIneffective(context3, i);
                                }
                            }
                            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, ConstraintSet$$ExternalSyntheticOutline0.m(i, "Found last used avoid method: ", string2, " invalid, crashTimes:", ", will execute next one"), null, 8);
                        }
                        List<? extends SysUiCrashAvoid> list2 = this.mCrashAvoidList;
                        if (list2 != null) {
                            arrayList = new ArrayList();
                            for (Object obj : list2) {
                                if (((SysUiCrashAvoid) obj).getEnable(context3)) {
                                    arrayList.add(obj);
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        this.mEnabledCrashAvoids = arrayList;
                        int i2 = sharedPreferences.getInt(CRASH_AVOID_INDEX, 0);
                        List<? extends SysUiCrashAvoid> list3 = this.mEnabledCrashAvoids;
                        if (i2 >= (list3 != null ? list3.size() : 0)) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                                Log.d("SystemUi--Common", "SysUiCrashHandler-->".concat(ConstraintSet$$ExternalSyntheticOutline0.m(i, "Last crash avoidance method: ", string2, "failed, crashTimes:", ", all attempts exhausted!!!")));
                            }
                            SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                            editorEdit3.putString(CRASH_LAST_AVOID_NAME, CRASH_AVOID_FINISHED);
                            editorEdit3.apply();
                        } else {
                            List<? extends SysUiCrashAvoid> list4 = this.mEnabledCrashAvoids;
                            if (list4 != null && (sysUiCrashAvoid = (SysUiCrashAvoid) CollectionsKt___CollectionsKt.getOrNull(list4, i2)) != null) {
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("execute crash avoidance method: ", sysUiCrashAvoid.getName(), "SysUiCrashHandler-->", "SystemUi--Common");
                                }
                                sysUiCrashAvoid.doAvoid(context3);
                                SharedPreferences.Editor editorEdit4 = sharedPreferences.edit();
                                editorEdit4.putString(CRASH_LAST_AVOID_NAME, sysUiCrashAvoid.getName());
                                editorEdit4.putInt(CRASH_AVOID_INDEX, i2 + 1);
                                editorEdit4.apply();
                            }
                        }
                    }
                }
                context2 = context4;
            } else {
                j = j2;
                if (string == null || string.length() == 0) {
                    context2 = context4;
                } else if (string.equals(CRASH_AVOID_FINISHED)) {
                    HashMap mapM = OplusCompatDcsUtils$$ExternalSyntheticOutline0.m(AVOID_NAME, CRASH_AVOID_FINISHED, AVOID_EFFECTIVE, "true");
                    mapM.put(CRASH_TIMES, String.valueOf(i));
                    context2 = context4;
                    KeyguardStatistic.sendEventData(context2, EVENT_SYSTEMUI_CRASH_AVOID, mapM);
                    LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "report the point of crash avoid finished", null, 8);
                } else {
                    context2 = context4;
                    List<? extends SysUiCrashAvoid> list5 = this.mCrashAvoidList;
                    if (list5 != null) {
                        Iterator<T> it2 = list5.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (Intrinsics.areEqual(((SysUiCrashAvoid) next).getName(), string)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        SysUiCrashAvoid sysUiCrashAvoid3 = (SysUiCrashAvoid) next;
                        if (sysUiCrashAvoid3 != null) {
                            sysUiCrashAvoid3.avoidEffective(context2, i);
                        }
                    }
                    LogUtil.i$default(LogUtil.TAG_COMMON, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("Found last used avoid method: ", string, " valid, crashTimes:", i), null, 8);
                }
                clear(context2, jCurrentTimeMillis);
            }
            List<? extends SysUiCrashAvoid> list6 = this.mCrashAvoidList;
            if (list6 != null) {
                Iterator<T> it3 = list6.iterator();
                while (it3.hasNext()) {
                    ((SysUiCrashAvoid) it3.next()).onSystemUIRestart(context2, j);
                }
            }
        }
    }

    @Override // com.android.systemui.SysUiCrashHandlerEx
    public void setMResetFlag(boolean z) {
        this.mResetFlag = z;
    }
}
