package com.oplus.deviceplugin.sdk.ui.view.separatecardview;

import android.view.View;
import com.oplus.deviceplugin.sdk.utils.PluginLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SquareEntranceCardView$$ExternalSyntheticLambda1 implements View.OnLongClickListener {
    public /* synthetic */ SquareEntranceCardView f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        SquareEntranceCardView squareEntranceCardView = this.f$0;
        int i = SquareEntranceCardView.$r8$clinit;
        PluginLog.INSTANCE.i("SquareEntranceCardView", "long click jumpToHomePage");
        squareEntranceCardView.f();
        return true;
    }
}
