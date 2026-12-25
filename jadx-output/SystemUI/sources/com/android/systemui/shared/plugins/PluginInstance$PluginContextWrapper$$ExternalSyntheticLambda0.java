package com.android.systemui.shared.plugins;

import android.view.LayoutInflater;
import com.android.systemui.shared.plugins.PluginInstance;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class PluginInstance$PluginContextWrapper$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PluginInstance.PluginContextWrapper f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PluginInstance.PluginContextWrapper pluginContextWrapper = this.f$0;
        int i = PluginInstance.PluginContextWrapper.$r8$clinit;
        return LayoutInflater.from(pluginContextWrapper.getBaseContext()).cloneInContext(pluginContextWrapper);
    }
}
