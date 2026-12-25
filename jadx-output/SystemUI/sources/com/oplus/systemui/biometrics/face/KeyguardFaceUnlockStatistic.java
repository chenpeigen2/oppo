package com.oplus.systemui.biometrics.face;

import android.content.Context;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class KeyguardFaceUnlockStatistic {
    public static final Map sFaceUnlockFailReasonCntMap = new HashMap();
    public static long sFaceunlockFailCnt;
    public static long sFaceunlockSucceedCnt;
    public static long sLastSendTime;

    public static void collectDataOfFaceUnlockFailEventWhileFillLight(Context context, int i, boolean z) {
        KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda2 keyguardFaceUnlockStatistic$$ExternalSyntheticLambda2 = new KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda2();
        keyguardFaceUnlockStatistic$$ExternalSyntheticLambda2.f$0 = z;
        keyguardFaceUnlockStatistic$$ExternalSyntheticLambda2.f$1 = i;
        keyguardFaceUnlockStatistic$$ExternalSyntheticLambda2.f$2 = context;
        VarHandle.storeStoreFence();
        KeyguardThreadUtil.runOnWorkThread(keyguardFaceUnlockStatistic$$ExternalSyntheticLambda2);
    }
}
