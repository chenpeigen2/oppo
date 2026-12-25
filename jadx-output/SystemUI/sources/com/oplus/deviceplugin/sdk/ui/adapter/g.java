package com.oplus.deviceplugin.sdk.ui.adapter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.port.a;
import com.oplus.deviceplugin.sdk.utils.PlatformUtils;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplus.view.inputmethod.OplusInputMethodManager;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class g {
    public final Context a;
    public final a b;
    public final CoroutineScope c;
    public final boolean d;

    public g(Context context, a aVar, CoroutineScope coroutineScope, boolean z) {
        this.a = context;
        this.b = aVar;
        this.c = coroutineScope;
        this.d = z;
    }

    public final void a(PanelDevice panelDevice) {
        if (PlatformUtils.getIsEditMode() && this.d) {
            PluginLog.INSTANCE.w("ItemClickProcessor", "Click event is disabled, isEditMode=true, isSeparateMode=true");
            return;
        }
        try {
            OplusInputMethodManager.getInstance().hideCurrentInputMethod();
        } catch (Exception e) {
            e.printStackTrace();
        }
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.d("ItemClickProcessor", "click panelDevice = " + panelDevice + " hideCurrentInputMethod");
        PluginUtils.unlockSecurityOrCollapsePanels(this.a);
        long j = 300;
        if (PluginUtils.isKeyguardLocked(this.a)) {
            pluginLog.i("ItemClickProcessor", "calculateDelayTime: keyguard locked, force delay=300");
        } else if (!PluginUtils.isMaterialBlurEnable(this.a) || !PlatformUtils.isHeightGaussianLevel()) {
            j = 0;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        g$$ExternalSyntheticLambda0 g__externalsyntheticlambda0 = new g$$ExternalSyntheticLambda0();
        g__externalsyntheticlambda0.f$0 = panelDevice;
        g__externalsyntheticlambda0.f$1 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(g__externalsyntheticlambda0, j);
    }
}
