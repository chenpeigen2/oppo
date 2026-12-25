package com.oplus.systemui.notification.aon;

import android.content.Context;
import android.hardware.face.FaceManager;
import com.oplus.keyguard.security.KeyguardSecurityStatistic;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FaceAuth$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FaceAuth$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Context context = (Context) obj;
                if (context.getPackageManager().hasSystemFeature("android.hardware.biometrics.face")) {
                    return (FaceManager) context.getSystemService(KeyguardSecurityStatistic.FACE_TYPE);
                }
                return null;
            default:
                return FaceAuth.$r8$lambda$S5CxGlnQl_DxT52jThnga0v0e2w((FaceAuth) obj);
        }
    }
}
