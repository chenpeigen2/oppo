package com.android.systemui.keyguard;

import android.util.Log;
import com.android.internal.policy.IKeyguardDismissCallback;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class DismissCallbackRegistry {
    public final ArrayList mDismissCallbacks = new ArrayList();
    public final Executor mUiBgExecutor;

    public DismissCallbackRegistry(Executor executor) {
        this.mUiBgExecutor = executor;
    }

    public final void addCallback(IKeyguardDismissCallback iKeyguardDismissCallback) {
        Log.d("DismissCallbackRegistry", "Adding callback: " + iKeyguardDismissCallback);
        ArrayList arrayList = this.mDismissCallbacks;
        DismissCallbackWrapper dismissCallbackWrapper = new DismissCallbackWrapper();
        dismissCallbackWrapper.mCallback = iKeyguardDismissCallback;
        arrayList.add(dismissCallbackWrapper);
    }

    public final void notifyDismissCancelled() {
        Log.d("DismissCallbackRegistry", "notifyDismissCancelled(" + this.mDismissCallbacks.size() + ")");
        int size = this.mDismissCallbacks.size() - 1;
        while (true) {
            ArrayList arrayList = this.mDismissCallbacks;
            if (size < 0) {
                arrayList.clear();
                return;
            }
            DismissCallbackWrapper dismissCallbackWrapper = (DismissCallbackWrapper) arrayList.get(size);
            Executor executor = this.mUiBgExecutor;
            Objects.requireNonNull(dismissCallbackWrapper);
            DismissCallbackRegistry$$ExternalSyntheticLambda0 dismissCallbackRegistry$$ExternalSyntheticLambda0 = new DismissCallbackRegistry$$ExternalSyntheticLambda0(1);
            dismissCallbackRegistry$$ExternalSyntheticLambda0.f$0 = dismissCallbackWrapper;
            VarHandle.storeStoreFence();
            executor.execute(dismissCallbackRegistry$$ExternalSyntheticLambda0);
            size--;
        }
    }
}
