package com.oplus.systemui;

import android.content.Context;
import android.os.Vibrator;
import com.oplus.os.LinearmotorVibrator;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusVibrateHelper$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Context context = this.f$0;
        switch (i) {
            case 0:
                Object systemService = context.getSystemService("linearmotor");
                if (systemService instanceof LinearmotorVibrator) {
                    return (LinearmotorVibrator) systemService;
                }
                return null;
            default:
                Object systemService2 = context.getSystemService("vibrator");
                if (systemService2 instanceof Vibrator) {
                    return (Vibrator) systemService2;
                }
                return null;
        }
    }
}
