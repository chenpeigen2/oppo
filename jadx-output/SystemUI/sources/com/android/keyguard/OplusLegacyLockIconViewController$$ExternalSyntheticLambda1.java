package com.android.keyguard;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusLegacyLockIconViewController$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusLegacyLockIconViewController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.f$0;
        switch (i) {
            case 0:
                Float f = (Float) obj;
                int i2 = OplusLegacyLockIconViewController.sLockIconRadiusPx;
                oplusLegacyLockIconViewController.mInterpolatedDarkAmount = f.floatValue();
                oplusLegacyLockIconViewController.mView.setDozeAmount(f.floatValue());
                oplusLegacyLockIconViewController.updateBurnInOffsets$1();
                break;
            case 1:
                int i3 = OplusLegacyLockIconViewController.sLockIconRadiusPx;
                oplusLegacyLockIconViewController.mIsDozing = ((Boolean) obj).booleanValue();
                oplusLegacyLockIconViewController.updateBurnInOffsets$1();
                oplusLegacyLockIconViewController.updateVisibility$2();
                break;
            default:
                int i4 = OplusLegacyLockIconViewController.sLockIconRadiusPx;
                oplusLegacyLockIconViewController.mIsActiveDreamLockscreenHosted = ((Boolean) obj).booleanValue();
                oplusLegacyLockIconViewController.updateVisibility$2();
                break;
        }
    }
}
