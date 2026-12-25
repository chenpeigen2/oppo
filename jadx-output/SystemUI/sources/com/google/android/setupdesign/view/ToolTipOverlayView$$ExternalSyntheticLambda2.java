package com.google.android.setupdesign.view;

import android.view.View;
import com.google.android.setupdesign.view.ToolTipOverlayView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ToolTipOverlayView$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public /* synthetic */ ToolTipOverlayView f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ToolTipOverlayView toolTipOverlayView = this.f$0;
        ToolTipOverlayView.Companion companion = ToolTipOverlayView.Companion;
        toolTipOverlayView.setClickable(false);
        toolTipOverlayView.animateOut();
    }
}
