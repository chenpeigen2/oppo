package com.oplusos.systemui.qs.util;

import android.content.Context;
import android.util.Log;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.splitscreen.OplusAmEncryptionUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FlashlightUsageDailyStatisticHelper {
    private static final String TAG = "FlashlightUsageDailyStatisticHelper";
    private static FlashlightLevelEvent adjustFlashlightLevelEvent;
    private static FlashlightLevelEvent flashlightOnEvent;
    public static final FlashlightUsageDailyStatisticHelper INSTANCE = new FlashlightUsageDailyStatisticHelper();
    private static List<FlashlightLevelEvent> toggleFlashlightLevelEvents = new ArrayList();
    private static final List<List<FlashlightLevelEvent>> dailyAllToggleFlashlightLevelEvents = new ArrayList();

    public static Unit $r8$lambda$YiAv0XciGOxEcjEQ2UU3MwDjeFA(long j, long j2, FlashlightLevelEvent flashlightLevelEvent) {
        if (j - j2 >= 10000) {
            INSTANCE.getClass();
            flashlightLevelEvent.setEndTime(j);
            flashlightLevelEvent.setDuration(j - flashlightLevelEvent.getStartTime());
            toggleFlashlightLevelEvents.add(flashlightLevelEvent);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$gx4EjMicklowZ1ptYX1GEjGNkBw(long j, int i, int i2, FlashlightLevelEvent flashlightLevelEvent) throws NoSuchAlgorithmException {
        INSTANCE.getClass();
        flashlightLevelEvent.setEndTime(j);
        flashlightLevelEvent.setDuration(j - flashlightLevelEvent.getStartTime());
        toggleFlashlightLevelEvents.add(flashlightLevelEvent);
        String packageNameHash = OplusAmEncryptionUtils.getPackageNameHash(AppInfoUtil.getCurrentTopAppPackageName());
        packageNameHash.getClass();
        adjustFlashlightLevelEvent = new FlashlightLevelEvent(j, 0L, 0L, i, i2, packageNameHash);
        return Unit.INSTANCE;
    }

    public static void recordFlashlightOnLevelIfNeed(int i) {
        FlashlightLevelEvent flashlightLevelEvent = flashlightOnEvent;
        if (flashlightLevelEvent == null || flashlightLevelEvent.getLevel() != 0) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "recordFlashlightOnLevelIfNeed: ", "FlashlightUsageDailyStatisticHelper-->", "SystemUi--QuickSettings");
        }
        flashlightLevelEvent.setLevel(i);
    }

    public static void trackAdjustFlashlightLevel(int i, int i2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("trackAdjustFlashlightLevel: newLevel = ", i, i2, ", triggerMethod = ", "FlashlightUsageDailyStatisticHelper-->"));
        }
        FlashlightLevelEvent flashlightLevelEvent = flashlightOnEvent;
        if (flashlightLevelEvent != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (toggleFlashlightLevelEvents.isEmpty()) {
                $r8$lambda$gx4EjMicklowZ1ptYX1GEjGNkBw(jCurrentTimeMillis, i, i2, flashlightLevelEvent);
                return;
            }
            FlashlightLevelEvent flashlightLevelEvent2 = adjustFlashlightLevelEvent;
            if (flashlightLevelEvent2 != null) {
                $r8$lambda$gx4EjMicklowZ1ptYX1GEjGNkBw(jCurrentTimeMillis, i, i2, flashlightLevelEvent2);
            }
        }
    }

    public static void trackFlashlightOff(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("trackFlashlightOff: manualTriggerOff = ", "FlashlightUsageDailyStatisticHelper-->", "SystemUi--QuickSettings", z);
        }
        FlashlightLevelEvent flashlightLevelEvent = flashlightOnEvent;
        if (flashlightLevelEvent != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (toggleFlashlightLevelEvents.isEmpty()) {
                $r8$lambda$YiAv0XciGOxEcjEQ2UU3MwDjeFA(jCurrentTimeMillis, flashlightLevelEvent.getStartTime(), flashlightLevelEvent);
            } else {
                FlashlightLevelEvent flashlightLevelEvent2 = adjustFlashlightLevelEvent;
                if (flashlightLevelEvent2 != null) {
                    $r8$lambda$YiAv0XciGOxEcjEQ2UU3MwDjeFA(jCurrentTimeMillis, ((FlashlightLevelEvent) CollectionsKt___CollectionsKt.first((List) toggleFlashlightLevelEvents)).getStartTime(), flashlightLevelEvent2);
                }
            }
            if (!toggleFlashlightLevelEvents.isEmpty()) {
                ((FlashlightLevelEvent) CollectionsKt___CollectionsKt.first((List) toggleFlashlightLevelEvents)).setLevel(flashlightLevelEvent.getLevel());
                INSTANCE.getClass();
                List<FlashlightLevelEvent> list = toggleFlashlightLevelEvents;
                ArrayList arrayList = new ArrayList();
                for (FlashlightLevelEvent flashlightLevelEvent3 : list) {
                    if (arrayList.isEmpty()) {
                        arrayList.add(flashlightLevelEvent3.copy(flashlightLevelEvent3.startTime, flashlightLevelEvent3.endTime, flashlightLevelEvent3.duration, flashlightLevelEvent3.level, flashlightLevelEvent3.triggerMethod, flashlightLevelEvent3.foregroundApp));
                    } else {
                        FlashlightLevelEvent flashlightLevelEvent4 = (FlashlightLevelEvent) CollectionsKt___CollectionsKt.last((List) arrayList);
                        if (flashlightLevelEvent4.getLevel() == flashlightLevelEvent3.getLevel()) {
                            flashlightLevelEvent4.setEndTime(flashlightLevelEvent3.getEndTime());
                            flashlightLevelEvent4.setDuration(flashlightLevelEvent4.getEndTime() - flashlightLevelEvent4.getStartTime());
                        } else {
                            arrayList.add(flashlightLevelEvent3.copy(flashlightLevelEvent3.startTime, flashlightLevelEvent3.endTime, flashlightLevelEvent3.duration, flashlightLevelEvent3.level, flashlightLevelEvent3.triggerMethod, flashlightLevelEvent3.foregroundApp));
                        }
                    }
                }
                toggleFlashlightLevelEvents = arrayList;
            }
            for (FlashlightLevelEvent flashlightLevelEvent5 : toggleFlashlightLevelEvents) {
                flashlightLevelEvent5.setStartTime(flashlightLevelEvent5.getStartTime() / 1000);
                flashlightLevelEvent5.setEndTime(flashlightLevelEvent5.getEndTime() / 1000);
                flashlightLevelEvent5.setDuration(flashlightLevelEvent5.getDuration() / 1000);
            }
            List<FlashlightLevelEvent> list2 = toggleFlashlightLevelEvents;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                if (((FlashlightLevelEvent) obj).getDuration() > 0) {
                    arrayList2.add(obj);
                }
            }
            List<FlashlightLevelEvent> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            if (!mutableList.isEmpty()) {
                long j = jCurrentTimeMillis / 1000;
                mutableList.add(new FlashlightLevelEvent(j, j, 0L, 0, z ? 1 : 2, ""));
                dailyAllToggleFlashlightLevelEvents.add(mutableList);
            }
        }
        flashlightOnEvent = null;
        adjustFlashlightLevelEvent = null;
        toggleFlashlightLevelEvents.clear();
    }

    public static void trackFlashlightOn() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "FlashlightUsageDailyStatisticHelper-->trackFlashlightOn");
        }
        flashlightOnEvent = null;
        adjustFlashlightLevelEvent = null;
        toggleFlashlightLevelEvents.clear();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String packageNameHash = OplusAmEncryptionUtils.getPackageNameHash(AppInfoUtil.getCurrentTopAppPackageName());
        packageNameHash.getClass();
        flashlightOnEvent = new FlashlightLevelEvent(jCurrentTimeMillis, 0L, 0L, 0, 1, packageNameHash);
    }

    public final void uploadFlashlightUsageEvents(Context context) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "FlashlightUsageDailyStatisticHelper-->uploadFlashlightUsageEvents");
        }
        List<List<FlashlightLevelEvent>> list = dailyAllToggleFlashlightLevelEvents;
        if (list.isEmpty()) {
            return;
        }
        QsStatisticUtil.collectFlashlightUsageEvent(context, list);
        list.clear();
    }
}
