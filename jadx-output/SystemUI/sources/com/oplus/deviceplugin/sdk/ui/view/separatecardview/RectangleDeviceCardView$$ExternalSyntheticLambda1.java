package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import android.view.View;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.ui.adapter.g;
import com.oplus.deviceplugin.sdk.utils.PluginLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RectangleDeviceCardView$$ExternalSyntheticLambda1 implements View.OnLongClickListener {
    public /* synthetic */ RectangleDeviceCardView f$0;
    public /* synthetic */ PanelDevice f$1;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        RectangleDeviceCardView rectangleDeviceCardView = this.f$0;
        PanelDevice panelDevice = this.f$1;
        int i = RectangleDeviceCardView.$r8$clinit;
        PluginLog.INSTANCE.d("RectangleDeviceCardView", "setOnLongClickListener");
        g gVar = rectangleDeviceCardView.C;
        if (gVar == null) {
            return true;
        }
        gVar.a(panelDevice);
        return true;
    }
}
