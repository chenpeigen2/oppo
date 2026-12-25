package com.android.systemui.ambient.statusbar.ui;

import com.android.systemui.statusbar.window.StatusBarWindowStateListener;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AmbientStatusBarViewController$$ExternalSyntheticLambda8 implements StatusBarWindowStateListener {
    public /* synthetic */ AmbientStatusBarViewController f$0;

    @Override // com.android.systemui.statusbar.window.StatusBarWindowStateListener
    public final void onStatusBarWindowStateChanged(int i) {
        AmbientStatusBarViewController ambientStatusBarViewController = this.f$0;
        if (ambientStatusBarViewController.mIsAttached && ambientStatusBarViewController.mEntryAnimationsFinished) {
            Executor executor = ambientStatusBarViewController.mMainExecutor;
            AmbientStatusBarViewController$$ExternalSyntheticLambda13 ambientStatusBarViewController$$ExternalSyntheticLambda13 = new AmbientStatusBarViewController$$ExternalSyntheticLambda13();
            ambientStatusBarViewController$$ExternalSyntheticLambda13.f$0 = ambientStatusBarViewController;
            VarHandle.storeStoreFence();
            executor.execute(ambientStatusBarViewController$$ExternalSyntheticLambda13);
        }
    }
}
