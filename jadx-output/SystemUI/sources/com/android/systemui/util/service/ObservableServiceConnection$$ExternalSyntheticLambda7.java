package com.android.systemui.util.service;

import com.android.systemui.util.service.ObservableServiceConnection;
import java.lang.ref.WeakReference;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ObservableServiceConnection$$ExternalSyntheticLambda7 implements Predicate {
    public /* synthetic */ ObservableServiceConnection.Callback f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ObservableServiceConnection.lambda$removeCallback$2(this.f$0, (WeakReference) obj);
    }
}
