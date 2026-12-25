package com.android.systemui.dreams;

import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController;
import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController$$ExternalSyntheticLambda14;
import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController$$ExternalSyntheticLambda7;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DreamOverlayStatusBarItemsProvider f$0;
    public /* synthetic */ AmbientStatusBarViewController$$ExternalSyntheticLambda7 f$1;

    public /* synthetic */ DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DreamOverlayStatusBarItemsProvider dreamOverlayStatusBarItemsProvider = this.f$0;
                AmbientStatusBarViewController$$ExternalSyntheticLambda7 ambientStatusBarViewController$$ExternalSyntheticLambda7 = this.f$1;
                Objects.requireNonNull(ambientStatusBarViewController$$ExternalSyntheticLambda7, "Callback must not be null.");
                if (!dreamOverlayStatusBarItemsProvider.mCallbacks.contains(ambientStatusBarViewController$$ExternalSyntheticLambda7)) {
                    dreamOverlayStatusBarItemsProvider.mCallbacks.add(ambientStatusBarViewController$$ExternalSyntheticLambda7);
                    if (!dreamOverlayStatusBarItemsProvider.mItems.isEmpty()) {
                        List list = dreamOverlayStatusBarItemsProvider.mItems;
                        AmbientStatusBarViewController ambientStatusBarViewController = ambientStatusBarViewController$$ExternalSyntheticLambda7.f$0;
                        Executor executor = ambientStatusBarViewController.mMainExecutor;
                        AmbientStatusBarViewController$$ExternalSyntheticLambda14 ambientStatusBarViewController$$ExternalSyntheticLambda14 = new AmbientStatusBarViewController$$ExternalSyntheticLambda14();
                        ambientStatusBarViewController$$ExternalSyntheticLambda14.f$0 = ambientStatusBarViewController;
                        ambientStatusBarViewController$$ExternalSyntheticLambda14.f$1 = list;
                        VarHandle.storeStoreFence();
                        executor.execute(ambientStatusBarViewController$$ExternalSyntheticLambda14);
                        break;
                    }
                }
                break;
            default:
                DreamOverlayStatusBarItemsProvider dreamOverlayStatusBarItemsProvider2 = this.f$0;
                AmbientStatusBarViewController$$ExternalSyntheticLambda7 ambientStatusBarViewController$$ExternalSyntheticLambda72 = this.f$1;
                Objects.requireNonNull(ambientStatusBarViewController$$ExternalSyntheticLambda72, "Callback must not be null.");
                dreamOverlayStatusBarItemsProvider2.mCallbacks.remove(ambientStatusBarViewController$$ExternalSyntheticLambda72);
                break;
        }
    }
}
