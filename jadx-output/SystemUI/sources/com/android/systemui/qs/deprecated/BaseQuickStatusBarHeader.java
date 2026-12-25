package com.android.systemui.qs.deprecated;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import java.io.PrintWriter;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class BaseQuickStatusBarHeader extends LinearLayout {
    public BaseQuickStatusBarHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void dump(PrintWriter printWriter) {
    }

    public void onAttach(TintedIconManager tintedIconManager, List<String> list, StatusBarContentInsetsProvider statusBarContentInsetsProvider, boolean z, boolean z2) {
    }

    public void setChipVisibility(boolean z) {
    }

    public void setExpanded(boolean z, QuickQSPanelController quickQSPanelController) {
    }

    public void setExpandedScrollAmount(int i) {
    }

    public void setIsSingleCarrier(boolean z) {
    }
}
