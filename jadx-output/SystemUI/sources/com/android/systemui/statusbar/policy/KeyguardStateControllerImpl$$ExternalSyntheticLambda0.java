package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardStateControllerImpl$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardStateControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        KeyguardStateController.Callback callback = (KeyguardStateController.Callback) obj;
        switch (this.$r8$classId) {
            case 0:
                callback.onKeyguardFadingAwayChanged();
                break;
            case 1:
                callback.onKeyguardShowingChanged();
                break;
            case 2:
                callback.onUnlockedChanged();
                break;
            case 3:
                callback.onKeyguardGoingAwayChanged();
                break;
            case 4:
                callback.onLaunchTransitionFadingAwayChanged();
                break;
            case 5:
                callback.onPrimaryBouncerShowingChanged();
                break;
            default:
                callback.onFaceEnrolledChanged();
                break;
        }
    }
}
