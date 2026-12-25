package com.android.systemui.biometrics;

import android.R;
import android.util.Log;
import com.android.systemui.biometrics.AuthController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AuthController$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ AuthController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                AuthController authController = (AuthController) this.f$0;
                int i = this.f$1;
                AuthContainerView authContainerView = authController.mCurrentDialog;
                if (authContainerView != null) {
                    authContainerView.onAuthenticationFailed(i, authController.mContext.getString(R.string.indeterminate_progress_06));
                    break;
                } else {
                    Log.i("AuthController", "onBiometricError, mCurrentDialog == null");
                    break;
                }
            case 1:
                ((AuthController.AnonymousClass4) this.f$0).lambda$onStateChanged$1(this.f$1);
                break;
            default:
                ((AuthController.AnonymousClass5) this.f$0).lambda$onStateChanged$1(this.f$1);
                break;
        }
    }
}
