package com.android.settingslib.widget;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CollapsableTextView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ CollapsableTextView f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CollapsableTextView collapsableTextView = this.f$0;
        collapsableTextView.isCollapsed = !collapsableTextView.isCollapsed;
        collapsableTextView.updateView();
    }
}
