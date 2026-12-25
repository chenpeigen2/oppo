package com.oplus.systemui.common.appsettings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGameModeAppSettingsHandler$gameModeObserver$1$onChange$2 implements Runnable {
    public /* synthetic */ OplusGameModeAppSettingsHandler this$0;
    public /* synthetic */ OplusGameModeAppSettingsHandler$gameModeObserver$1 this$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.syncFlagWithGameMode(this.this$1.isInGameMode);
    }
}
