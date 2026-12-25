package com.google.android.setupdesign.view;

import android.view.View;
import com.google.android.material.button.MaterialButton;
import com.google.android.setupdesign.view.ToolTipOverlayView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ToolTipOverlayView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public /* synthetic */ MaterialButton f$0;
    public /* synthetic */ ToolTipOverlayView f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MaterialButton materialButton = this.f$0;
        ToolTipOverlayView toolTipOverlayView = this.f$1;
        ToolTipOverlayView.Companion companion = ToolTipOverlayView.Companion;
        materialButton.setClickable(false);
        toolTipOverlayView.animateOut();
    }
}
