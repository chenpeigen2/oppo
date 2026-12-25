package com.oplus.splitscreen;

import android.view.View;
import android.widget.AdapterView;
import com.oplus.splitscreen.DividerMenu;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DividerMenu$$ExternalSyntheticLambda1 implements AdapterView.OnItemClickListener {
    public /* synthetic */ DividerMenu f$0;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        DividerMenu dividerMenu = this.f$0;
        DividerMenu.SplitMenuHandler splitMenuHandler = dividerMenu.mMenuHandler;
        if (splitMenuHandler == null) {
            return;
        }
        if (i == 0) {
            splitMenuHandler.onSwapDockedTask();
        } else if (i == 1) {
            splitMenuHandler.onSaveSplitPair();
        } else if (i == 2) {
            splitMenuHandler.toggleDividerOrientation();
        }
        dividerMenu.hideMenuIfNeed();
    }
}
