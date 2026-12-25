package com.android.systemui.display.data.repository;

import android.os.Trace;
import android.util.Log;
import com.android.app.displaylib.PerDisplayInstanceProviderWithSetup;
import com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.display.shared.DisplayNotFoundException;
import kotlin.jvm.JvmClassMappingKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayComponentInstanceProvider implements PerDisplayInstanceProviderWithTeardown, PerDisplayInstanceProviderWithSetup {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DisplayComponentInstanceProvider";
    private final SystemUIDisplaySubcomponent.Factory componentFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DisplayComponentInstanceProvider(SystemUIDisplaySubcomponent.Factory factory) {
        this.componentFactory = factory;
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown, com.android.app.displaylib.PerDisplayInstanceProvider
    public SystemUIDisplaySubcomponent createInstance(int i) {
        try {
            return this.componentFactory.create(i);
        } catch (Exception e) {
            Log.e(TAG, "DisplayComponentInstanceProvider cannot create instance for display " + i, e);
            return null;
        }
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown
    public void destroyInstance(SystemUIDisplaySubcomponent systemUIDisplaySubcomponent) {
        String str = Trace.isTagEnabled(4096L) ? "Destroying a display component instance" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            CoroutineScopeKt.cancel(systemUIDisplaySubcomponent.getDisplayAwareMainCoroutineScope(), "Cancelling main scope associated to the display.", null);
            CoroutineScopeKt.cancel(systemUIDisplaySubcomponent.getDisplayCoroutineScope(), "Cancelling scope associated to the display.", null);
            if (z) {
                Trace.traceEnd(4096L);
            }
            try {
                for (Object obj : systemUIDisplaySubcomponent.getLifecycleListeners()) {
                    String str2 = Trace.isTagEnabled(4096L) ? "LifecycleListener#stop()#" + ((Class) new DisplayComponentInstanceProvider$destroyInstance$$inlined$forEachTraced$1(obj, JvmClassMappingKt.class, "javaClass", "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;", 1).get()).getName() : null;
                    z = str2 != null;
                    if (z) {
                        TraceUtilsKt.beginSlice(4096L, str2);
                    }
                    try {
                        ((SystemUIDisplaySubcomponent.LifecycleListener) obj).stop();
                        if (z) {
                            Trace.traceEnd(4096L);
                        }
                    } catch (Throwable th) {
                    }
                }
            } catch (DisplayNotFoundException e) {
                Log.e(TAG, "Display no longer exists. Can't destroyInstance", e);
            }
        } finally {
            if (!z) {
                throw th;
            }
            Trace.traceEnd(4096L);
        }
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProviderWithSetup
    public void setupInstance(SystemUIDisplaySubcomponent systemUIDisplaySubcomponent) {
        try {
            for (Object obj : systemUIDisplaySubcomponent.getLifecycleListeners()) {
                String str = Trace.isTagEnabled(4096L) ? "LifecycleListener#start()#" + ((Class) new DisplayComponentInstanceProvider$setupInstance$$inlined$forEachTraced$1(obj, JvmClassMappingKt.class, "javaClass", "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;", 1).get()).getName() : null;
                boolean z = str != null;
                if (z) {
                    TraceUtilsKt.beginSlice(4096L, str);
                }
                try {
                    ((SystemUIDisplaySubcomponent.LifecycleListener) obj).start();
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                } catch (Throwable th) {
                    if (!z) {
                        throw th;
                    }
                    Trace.traceEnd(4096L);
                    throw th;
                }
            }
        } catch (DisplayNotFoundException e) {
            Log.e(TAG, "Display no longer exists. Can't setupInstance", e);
        }
    }
}
