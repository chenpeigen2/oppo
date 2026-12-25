package com.oplus.deviceplugin.sdk.utils;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlobalManager {
    private static final String TAG = "GlobalManager";
    public Context pluginContext;
    public Context sysUiContext;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0() { // from class: com.oplus.deviceplugin.sdk.utils.GlobalManager$Companion$instance$2
        @Override // kotlin.jvm.functions.Function0
        public final GlobalManager invoke() {
            return new GlobalManager();
        }
    });

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final GlobalManager getInstance() {
            return (GlobalManager) GlobalManager.instance$delegate.getValue();
        }
    }

    public static final GlobalManager getInstance() {
        return Companion.getInstance();
    }

    public final Context getPluginContext() {
        Context context = this.pluginContext;
        if (context != null) {
            return context;
        }
        return null;
    }

    public final Context getSysUiContext() {
        Context context = this.sysUiContext;
        if (context != null) {
            return context;
        }
        return null;
    }

    public final void init(Context context, Context context2) {
        setSysUiContext(context);
        setPluginContext(context2);
    }

    public final void setPluginContext(Context context) {
        this.pluginContext = context;
    }

    public final void setSysUiContext(Context context) {
        this.sysUiContext = context;
    }
}
