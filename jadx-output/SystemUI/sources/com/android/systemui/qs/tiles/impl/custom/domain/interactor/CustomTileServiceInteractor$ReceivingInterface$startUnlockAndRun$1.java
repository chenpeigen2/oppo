package com.android.systemui.qs.tiles.impl.custom.domain.interactor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTileServiceInteractor$ReceivingInterface$startUnlockAndRun$1 implements Runnable {
    public /* synthetic */ CustomTileServiceInteractor this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.getTileServiceInterface().onUnlockComplete();
    }
}
