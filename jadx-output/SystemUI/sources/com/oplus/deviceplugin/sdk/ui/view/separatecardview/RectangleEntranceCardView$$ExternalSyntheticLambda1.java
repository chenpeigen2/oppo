package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import android.view.View;
import com.oplus.deviceplugin.sdk.utils.PluginLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RectangleEntranceCardView$$ExternalSyntheticLambda1 implements View.OnLongClickListener {
    public /* synthetic */ RectangleEntranceCardView f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        RectangleEntranceCardView rectangleEntranceCardView = this.f$0;
        int i = RectangleEntranceCardView.$r8$clinit;
        PluginLog.INSTANCE.i("RectangleEntranceCardView", "long click jumpToHomePage");
        rectangleEntranceCardView.f();
        return true;
    }
}
