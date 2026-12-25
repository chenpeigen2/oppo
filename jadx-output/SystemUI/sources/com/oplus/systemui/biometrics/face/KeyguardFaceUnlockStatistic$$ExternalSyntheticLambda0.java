package com.oplus.systemui.biometrics.face;

import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ int f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f$0;
        ((HashMap) KeyguardFaceUnlockStatistic.sFaceUnlockFailReasonCntMap).merge(String.valueOf(i), 1, new KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda4());
        if (i != 15) {
            KeyguardFaceUnlockStatistic.sFaceunlockFailCnt++;
        }
    }
}
