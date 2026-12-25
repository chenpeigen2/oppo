package com.oplus.posteffect.config;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import com.oplus.posteffect.util.Log;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ConfigurationObserverImpl$Companion$componentCallbacks$1 implements ComponentCallbacks {
    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        List list;
        synchronized (ConfigurationObserverImpl.Companion) {
            list = CollectionsKt___CollectionsKt.toList(ConfigurationObserverImpl.registeredObservers);
        }
        if (Log.DEBUG) {
            Log.d("ConfigurationObserver", "[notifyCallbacks] num=" + list.size());
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ConfigurationObserver) it.next()).onChanged(configuration);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
