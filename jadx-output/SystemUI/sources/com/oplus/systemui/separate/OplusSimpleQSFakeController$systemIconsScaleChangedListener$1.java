package com.oplus.systemui.separate;

import android.view.View;
import com.oplus.systemui.statusbar.seeding.ScaleChangedListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSimpleQSFakeController$systemIconsScaleChangedListener$1 implements ScaleChangedListener {
    public /* synthetic */ OplusSimpleQSFakeController this$0;

    @Override // com.oplus.systemui.statusbar.seeding.ScaleChangedListener
    public final void onScaleChanged(float f) {
        View statusIcons = this.this$0.getStatusIcons();
        if (statusIcons != null) {
            statusIcons.setScaleX(f);
            statusIcons.setScaleY(f);
        }
    }
}
