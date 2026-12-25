package com.android.systemui.keyguard;

import com.android.systemui.keyguard.KeyguardViewMediator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardViewMediator$10$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardViewMediator.AnonymousClass10 f$0;

    public /* synthetic */ KeyguardViewMediator$10$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        KeyguardViewMediator.AnonymousClass10 anonymousClass10 = this.f$0;
        switch (i) {
            case 0:
                anonymousClass10.lambda$onAnimationCancelled$0();
                break;
            case 1:
                anonymousClass10.lambda$onAnimationCancelled$1();
                break;
            case 2:
                anonymousClass10.lambda$onAnimationStart$3();
                break;
            case 3:
                anonymousClass10.lambda$onAnimationStart$5();
                break;
            default:
                anonymousClass10.lambda$onAnimationStart$6();
                break;
        }
    }
}
