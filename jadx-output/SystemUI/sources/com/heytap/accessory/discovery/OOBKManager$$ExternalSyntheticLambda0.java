package com.heytap.accessory.discovery;

import com.heytap.accessory.discovery.BaseManager;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OOBKManager$$ExternalSyntheticLambda0 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        BaseManager.ManagerCallbackWrapper managerCallbackWrapper = (BaseManager.ManagerCallbackWrapper) obj;
        boolean z = !managerCallbackWrapper.mConnected;
        managerCallbackWrapper.mConnected = true;
        return z;
    }
}
