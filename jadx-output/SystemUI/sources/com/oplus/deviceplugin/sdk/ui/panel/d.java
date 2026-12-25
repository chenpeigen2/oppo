package com.oplus.deviceplugin.sdk.ui.panel;

import com.oplus.deviceplugin.sdk.entity.PanelInfo;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class d implements com.oplus.deviceplugin.sdk.port.b {
    public /* synthetic */ h a;

    @Override // com.oplus.deviceplugin.sdk.port.b
    public final void a(int i) {
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.d("ClassicModePanel", "onCornerShapeChanged");
        h hVar = this.a;
        pluginLog.i("ClassicModePanel", "updateCornerShape shapeType=" + i);
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new e(hVar, i, null), 3);
    }

    @Override // com.oplus.deviceplugin.sdk.port.b
    public final void a(PanelInfo panelInfo) {
        PluginLog.INSTANCE.d("ClassicModePanel", "panelInfo size:" + panelInfo.getPanelDevices().size());
        this.a.a(panelInfo, false);
    }
}
