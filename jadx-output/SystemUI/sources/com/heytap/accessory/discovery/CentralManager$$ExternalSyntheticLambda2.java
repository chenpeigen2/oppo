package com.heytap.accessory.discovery;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CentralManager$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        IManagerCallback iManagerCallback = (IManagerCallback) obj;
        switch (this.$r8$classId) {
            case 0:
                iManagerCallback.onInited();
                break;
            default:
                iManagerCallback.onReleased();
                break;
        }
    }
}
