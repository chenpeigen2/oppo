package com.oplus.posteffect.config;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import com.oplus.posteffect.util.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ConfigurationObserverImpl implements ConfigurationObserver {
    private static final String TAG = "ConfigurationObserver";
    private final Context appContext;
    private final Function1 callback;
    public boolean enable;
    public static final Companion Companion = new Companion();
    private static final List<ConfigurationObserver> registeredObservers = new ArrayList();
    private static final ComponentCallbacks componentCallbacks = new ConfigurationObserverImpl$Companion$componentCallbacks$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ConfigurationObserverImpl(Context context, Function1 function1) {
        this.callback = function1;
        this.appContext = context.getApplicationContext();
    }

    @Override // com.oplus.posteffect.config.ConfigurationObserver
    public boolean getEnable() {
        return this.enable;
    }

    @Override // com.oplus.posteffect.config.ConfigurationObserver
    public void onChanged(Configuration configuration) {
        this.callback.invoke(configuration);
    }

    @Override // com.oplus.posteffect.config.ConfigurationObserver
    public void setEnable(boolean z) {
        if (z != this.enable) {
            this.enable = z;
            Context context = this.appContext;
            if (z) {
                synchronized (Companion) {
                    try {
                        if (registeredObservers.add(this) && registeredObservers.size() == 1) {
                            if (Log.DEBUG) {
                                Log.d(TAG, "[registerCallback] register component callback");
                            }
                            context.registerComponentCallbacks(componentCallbacks);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            synchronized (Companion) {
                try {
                    if (registeredObservers.remove(this) && registeredObservers.isEmpty()) {
                        if (Log.DEBUG) {
                            Log.d(TAG, "[unregisterCallback] unregister component callback");
                        }
                        context.unregisterComponentCallbacks(componentCallbacks);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
