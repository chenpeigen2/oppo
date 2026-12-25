package com.heytap.accessory.discovery;

import com.heytap.accessory.discovery.BaseManager;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeripheralManager$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PeripheralManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        BaseManager.ManagerCallbackWrapper managerCallbackWrapper = (BaseManager.ManagerCallbackWrapper) obj;
        switch (this.$r8$classId) {
        }
        return managerCallbackWrapper.mCallback;
    }
}
