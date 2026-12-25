package com.oplus.systemui.biometrics.face;

import android.content.Context;
import android.util.ArrayMap;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.DataStorageHelper;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ Context f$0;

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f$0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long longData = KeyguardFaceUnlockStatistic.sLastSendTime;
        if (longData <= 0) {
            longData = DataStorageHelper.getInstance(context).getLongData("keyguard_faceunlock_last_statistic_time", -1L);
            KeyguardFaceUnlockStatistic.sLastSendTime = longData;
        }
        if (jCurrentTimeMillis - longData > 86400000) {
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("faceunlock_succ_cnt", String.valueOf(KeyguardFaceUnlockStatistic.sFaceunlockSucceedCnt));
            arrayMap.put("faceunlock_fail_cnt", String.valueOf(KeyguardFaceUnlockStatistic.sFaceunlockFailCnt));
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : ((HashMap) KeyguardFaceUnlockStatistic.sFaceUnlockFailReasonCntMap).entrySet()) {
                if (!sb.isEmpty()) {
                    sb.append("|");
                }
                sb.append((String) entry.getKey());
                sb.append(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                sb.append(entry.getValue());
            }
            String string = sb.toString();
            if (!string.isEmpty()) {
                arrayMap.put("faceunlock_fail_reason_cnt", string);
            }
            KeyguardStatistic.sendEventData(context, "faceverify_unlock", arrayMap);
            KeyguardFaceUnlockStatistic.sFaceunlockSucceedCnt = 0L;
            KeyguardFaceUnlockStatistic.sFaceunlockFailCnt = 0L;
            KeyguardFaceUnlockStatistic.sFaceUnlockFailReasonCntMap.clear();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            DataStorageHelper.getInstance(context).saveLongData("keyguard_faceunlock_last_statistic_time", jCurrentTimeMillis2);
            KeyguardFaceUnlockStatistic.sLastSendTime = jCurrentTimeMillis2;
        }
    }
}
