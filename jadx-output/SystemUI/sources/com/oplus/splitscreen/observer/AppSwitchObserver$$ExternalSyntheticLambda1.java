package com.oplus.splitscreen.observer;

import com.android.wm.shell.splitscreen.tips.GestureGuideManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class AppSwitchObserver$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ AppSwitchObserver f$0;

    @Override // java.lang.Runnable
    public final void run() {
        GestureGuideManager.getInstance(this.f$0.mContext).removeGestureGuideIfNeed();
    }
}
