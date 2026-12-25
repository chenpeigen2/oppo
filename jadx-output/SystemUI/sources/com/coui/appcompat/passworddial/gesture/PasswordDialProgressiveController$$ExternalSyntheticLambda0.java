package com.coui.appcompat.passworddial.gesture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class PasswordDialProgressiveController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PasswordDialProgressiveController f$0;

    public /* synthetic */ PasswordDialProgressiveController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PasswordDialProgressiveController passwordDialProgressiveController = this.f$0;
        switch (i) {
            case 0:
                PasswordDialProgressiveController.setDeleteKeyChainActive$lambda$4(passwordDialProgressiveController);
                break;
            case 1:
                PasswordDialProgressiveController.$r8$lambda$3OwNc26GQB1XEBCreMKZ0hiboAM(passwordDialProgressiveController);
                break;
            default:
                int i2 = PasswordDialProgressiveController.$r8$clinit;
                passwordDialProgressiveController.finishPendingSnapAnimationIfReady();
                break;
        }
    }
}
