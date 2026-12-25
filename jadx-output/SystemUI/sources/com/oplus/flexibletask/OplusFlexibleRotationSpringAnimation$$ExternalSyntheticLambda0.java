package com.oplus.flexibletask;

import com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusFlexibleRotationSpringAnimation$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((OplusFlexibleRotationSpringAnimation) obj).lambda$releaseAnimation$10();
                break;
            case 1:
                ((OplusFlexibleRotationSpringAnimation) obj).lambda$cancelAndEndAnimationImmediate$7();
                break;
            case 2:
                ((OplusFlexibleRotationSpringAnimation) obj).lambda$cancelAndEndAnimationImmediate$8();
                break;
            case 3:
                ((OplusFlexibleRotationSpringAnimation) obj).lambda$releaseAnimation$9();
                break;
            default:
                ((OplusFlexibleRotationSpringAnimation.AnonymousClass6) obj).lambda$onAnimationEnd$0();
                break;
        }
    }
}
