package com.android.systemui.biometrics;

import android.content.res.Resources;
import com.android.systemui.biometrics.AuthController;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AuthController$6$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ List f$1;

    public /* synthetic */ AuthController$6$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                ((AuthController.AnonymousClass6) this.f$0).lambda$onAllAuthenticatorsRegistered$0(this.f$1);
                break;
            default:
                ((AuthController.AnonymousClass7) this.f$0).lambda$onAllAuthenticatorsRegistered$0(this.f$1);
                break;
        }
    }
}
