package com.android.systemui.controls.management;

import android.view.View;
import android.widget.TextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ZoneHolder extends Holder {
    private final TextView zone;

    public ZoneHolder(View view) {
        super(view);
        this.zone = (TextView) this.itemView;
    }

    @Override // com.android.systemui.controls.management.Holder
    public void bindData(ElementWrapper elementWrapper) {
        this.zone.setText(((ZoneNameWrapper) elementWrapper).getZoneName());
    }
}
