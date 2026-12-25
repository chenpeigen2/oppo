package com.android.keyguard;

import android.media.MediaRouter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class KeyguardDisplayManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardDisplayManager f$0;

    public /* synthetic */ KeyguardDisplayManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        KeyguardDisplayManager keyguardDisplayManager = this.f$0;
        switch (i) {
            case 0:
                keyguardDisplayManager.mMediaRouter = (MediaRouter) keyguardDisplayManager.mContext.getSystemService(MediaRouter.class);
                break;
            case 1:
                if (((OplusKeyguardDisplayManagerEx) keyguardDisplayManager.mOplusKeyguardDisplayManagerExLazy.get()).isAodEnable()) {
                    keyguardDisplayManager.mRequestEarlyKeyguardPresentation.setValue(Boolean.TRUE);
                    keyguardDisplayManager.show();
                    break;
                }
                break;
            default:
                ((OplusKeyguardDisplayManagerEx) keyguardDisplayManager.mOplusKeyguardDisplayManagerExLazy.get()).stopWakeup();
                break;
        }
    }
}
