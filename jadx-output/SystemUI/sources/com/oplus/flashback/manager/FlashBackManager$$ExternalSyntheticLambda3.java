package com.oplus.flashback.manager;

import android.os.IBinder;
import com.oplus.flashback.model.data.FlashViewsImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashBackManager$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ IBinder f$0;

    @Override // java.lang.Runnable
    public final void run() {
        FlashViewsImpl flashViewsImpl = (FlashViewsImpl) FlashBackManager.INSTANCE.getElement(this.f$0);
        if (flashViewsImpl != null) {
            synchronized (flashViewsImpl) {
                if (!flashViewsImpl.mInForeground) {
                    flashViewsImpl.showLocked(FlashViewsImpl.REASON_APP_REQUEST);
                }
            }
        }
    }
}
