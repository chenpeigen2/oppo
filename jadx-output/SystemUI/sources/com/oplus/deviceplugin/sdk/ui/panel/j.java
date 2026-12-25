package com.oplus.deviceplugin.sdk.ui.panel;

import com.android.systemui.plugins.qs.SpanSizeInPlugin;
import com.oplus.deviceplugin.sdk.entity.PanelInfo;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class j implements com.oplus.deviceplugin.sdk.port.b {
    public /* synthetic */ m a;

    @Override // com.oplus.deviceplugin.sdk.port.b
    public final void a(PanelInfo panelInfo) {
        SpanSizeInPlugin spanSizeInPlugin;
        PluginLog.INSTANCE.i("FixedSeparateModelPanel", "onPanelInfoChanged");
        m mVar = this.a;
        synchronized (this) {
            spanSizeInPlugin = mVar.p;
        }
        if (!Intrinsics.areEqual(this.a.l, panelInfo)) {
            this.a.l = panelInfo;
        }
        if (spanSizeInPlugin != null) {
            m mVar2 = this.a;
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new l(mVar2, panelInfo, spanSizeInPlugin, mVar2.d, null), 3);
        }
    }

    @Override // com.oplus.deviceplugin.sdk.port.b
    public final void a(int i) {
        PluginLog.INSTANCE.i("FixedSeparateModelPanel", "onCornerShapeChanged: shapeType=" + i);
        this.a.i = i;
    }
}
