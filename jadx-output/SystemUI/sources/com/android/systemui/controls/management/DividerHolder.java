package com.android.systemui.controls.management;

import android.view.View;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DividerHolder extends Holder {
    private final View divider;
    private final View frame;

    public DividerHolder(View view) {
        super(view);
        this.frame = this.itemView.requireViewById(R.id.frame);
        this.divider = this.itemView.requireViewById(R.id.divider);
    }

    @Override // com.android.systemui.controls.management.Holder
    public void bindData(ElementWrapper elementWrapper) {
        DividerWrapper dividerWrapper = (DividerWrapper) elementWrapper;
        this.frame.setVisibility(dividerWrapper.getShowNone() ? 0 : 8);
        this.divider.setVisibility(dividerWrapper.getShowDivider() ? 0 : 8);
    }
}
