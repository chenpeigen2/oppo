package com.android.app.displaylib;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PerDisplayRepository {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface InitCallback {
        void onInit(String str, Object obj);
    }

    void forEach(boolean z, Consumer<Object> consumer);

    Object get(int i);

    String getDebugName();
}
