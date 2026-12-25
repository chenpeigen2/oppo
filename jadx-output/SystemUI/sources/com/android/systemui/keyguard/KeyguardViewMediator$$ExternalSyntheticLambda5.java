package com.android.systemui.keyguard;

import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import java.util.function.IntFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda5 implements IntFunction {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardViewMediator$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i) {
        switch (this.$r8$classId) {
            case 0:
                return new AnimatedSurface[i];
            case 1:
                return KeyguardViewMediator.AnonymousClass10.lambda$onAnimationStart$4(i);
            case 2:
                return KeyguardViewMediator.AnonymousClass7.lambda$onAnimationStart$0(i);
            case 3:
                return KeyguardViewMediator.ActivityLaunchRemoteAnimationRunner.lambda$onAnimationStart$0(i);
            case 4:
                return KeyguardViewMediator.ActivityLaunchRemoteAnimationRunner.lambda$onAnimationStart$1(i);
            case 5:
                return KeyguardViewMediator.ActivityLaunchRemoteAnimationRunner.lambda$onAnimationStart$2(i);
            case 6:
                return new AnimatedSurface[i];
            default:
                return new AnimatedSurface[i];
        }
    }
}
