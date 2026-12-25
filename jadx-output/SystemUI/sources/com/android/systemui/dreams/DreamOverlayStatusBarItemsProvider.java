package com.android.systemui.dreams;

import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController$$ExternalSyntheticLambda7;
import com.android.systemui.statusbar.policy.CallbackController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DreamOverlayStatusBarItemsProvider implements CallbackController {
    public final Executor mExecutor;
    public final List mItems = new ArrayList();
    public final List mCallbacks = new ArrayList();

    public DreamOverlayStatusBarItemsProvider(Executor executor) {
        this.mExecutor = executor;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        Executor executor = this.mExecutor;
        DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 = new DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0(0);
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$0 = this;
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$1 = (AmbientStatusBarViewController$$ExternalSyntheticLambda7) obj;
        VarHandle.storeStoreFence();
        executor.execute(dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        Executor executor = this.mExecutor;
        DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 = new DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0(1);
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$0 = this;
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$1 = (AmbientStatusBarViewController$$ExternalSyntheticLambda7) obj;
        VarHandle.storeStoreFence();
        executor.execute(dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0);
    }
}
