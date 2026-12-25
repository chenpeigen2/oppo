package com.oplus.systemui.biometrics.face;

import android.content.Context;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Context f$2;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.f$0;
        int i = this.f$1;
        Context context = this.f$2;
        HashMap map = new HashMap();
        if (z) {
            i = -100;
        }
        map.put("face_filllight_result", String.valueOf(i));
        KeyguardStatistic.sendEventData(context, "face_filllight", map);
    }
}
