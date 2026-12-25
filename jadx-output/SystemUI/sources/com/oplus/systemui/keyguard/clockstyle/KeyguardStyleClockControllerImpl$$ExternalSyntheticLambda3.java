package com.oplus.systemui.keyguard.clockstyle;

import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                KeyguardStyleClockControllerImpl$oplusLockscreenWallpaperScaleListener$2$1 keyguardStyleClockControllerImpl$oplusLockscreenWallpaperScaleListener$2$1 = new KeyguardStyleClockControllerImpl$oplusLockscreenWallpaperScaleListener$2$1();
                keyguardStyleClockControllerImpl$oplusLockscreenWallpaperScaleListener$2$1.this$0 = (KeyguardStyleClockControllerImpl) obj;
                VarHandle.storeStoreFence();
                return keyguardStyleClockControllerImpl$oplusLockscreenWallpaperScaleListener$2$1;
            case 1:
                return KeyguardStyleClockControllerImpl.$r8$lambda$uuq2wSY7lQDa_hHsg6DV0qmSxUM((KeyguardStyleClockControllerImpl) obj);
            case 2:
                return Boolean.valueOf(KeyguardStyleClockControllerImpl.$r8$lambda$qs7Oejpma8kMI_4CbzxJ7S0HFp4((KeyguardStyleClockControllerImpl) obj));
            case 3:
                return Boolean.valueOf(KeyguardStyleClockControllerImpl.$r8$lambda$fmWRJ0ZV0_Cg3YEpYpjNRWRGeq0((KeyguardStyleClockControllerImpl) obj));
            case 4:
                return KeyguardStyleClockControllerImpl.$r8$lambda$v_3NTxre41Zlk_wsp0LKl8jWi2o((KeyguardStyleClockControllerImpl) obj);
            case 5:
                KeyguardStyleClockControllerImpl.C20612 c20612 = new KeyguardStyleClockControllerImpl.C20612(1);
                c20612.this$0 = (KeyguardStyleClockControllerImpl) obj;
                VarHandle.storeStoreFence();
                return c20612;
            case 6:
                return KeyguardStyleClockControllerImpl.$r8$lambda$Zc9vskeJxrvBsBagZEL1f0lpgPQ((KeyguardStyleClockControllerImpl) obj);
            case 7:
                return Boolean.valueOf(((KeyguardStyleClockControllerImpl) obj).wallpaperDeliveryController.shouldEnableLiveWallpaperMixColor(null).getEnabled());
            case 8:
                return Boolean.valueOf(KeyguardStyleClockControllerImpl.$r8$lambda$LdI8jPj0G12F1A8dd5ZEErmayaw((KeyguardStyleClockControllerImpl) obj));
            default:
                return KeyguardStyleClockControllerImpl$screenObserver$1.m10242$r8$lambda$TIysncDRbXW_CU6SpMweL19xO0((KeyguardStyleClockControllerImpl$screenObserver$1) obj);
        }
    }
}
