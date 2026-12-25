package com.oplus.systemui.keyguard.anim;

import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusWallpaperAnimControllerImpl$LockScreenWallpaperAnimController$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        OplusWallpaperAnimControllerImpl.LockScreenWallpaperAnimController lockScreenWallpaperAnimController = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        switch (i) {
            case 0:
                lockScreenWallpaperAnimController.notifyLockScreenWallpaperScale(fFloatValue);
                break;
            default:
                lockScreenWallpaperAnimController.notifyLockScreenWallpaperScale(fFloatValue);
                break;
        }
        return Unit.INSTANCE;
    }
}
