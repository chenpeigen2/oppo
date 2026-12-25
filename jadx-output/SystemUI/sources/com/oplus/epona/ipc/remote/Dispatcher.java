package com.oplus.epona.ipc.remote;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Dispatcher {
    public static volatile Dispatcher sInstance;
    public Map mComponents;
    public Map mTransferBinders;

    public static Dispatcher getInstance() {
        if (sInstance == null) {
            synchronized (Dispatcher.class) {
                try {
                    if (sInstance == null) {
                        Dispatcher dispatcher = new Dispatcher();
                        dispatcher.mTransferBinders = new ConcurrentHashMap();
                        dispatcher.mComponents = new ConcurrentHashMap();
                        VarHandle.storeStoreFence();
                        sInstance = dispatcher;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public final void updateComponent(String str, String str2) {
        List arrayList = (List) this.mComponents.get(str2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.mComponents.put(str2, arrayList);
        }
        arrayList.add(str);
    }
}
