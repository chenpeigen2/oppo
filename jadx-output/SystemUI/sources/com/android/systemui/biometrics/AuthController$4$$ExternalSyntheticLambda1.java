package com.android.systemui.biometrics;

import com.android.systemui.biometrics.AuthController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AuthController$4$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ boolean f$3;

    public /* synthetic */ AuthController$4$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((AuthController.AnonymousClass4) this.f$0).lambda$onEnrollmentsChanged$0(this.f$1, this.f$2, this.f$3);
                break;
            default:
                ((AuthController.AnonymousClass5) this.f$0).lambda$onEnrollmentsChanged$0(this.f$1, this.f$2, this.f$3);
                break;
        }
    }
}
