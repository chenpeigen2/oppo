package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import android.view.View;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.ui.adapter.g;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SquareDeviceCardView$$ExternalSyntheticLambda1 implements View.OnLongClickListener {
    public /* synthetic */ SquareDeviceCardView f$0;
    public /* synthetic */ PanelDevice f$1;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        SquareDeviceCardView squareDeviceCardView = this.f$0;
        PanelDevice panelDevice = this.f$1;
        g gVar = squareDeviceCardView.x;
        if (gVar == null) {
            return true;
        }
        gVar.a(panelDevice);
        return true;
    }
}
