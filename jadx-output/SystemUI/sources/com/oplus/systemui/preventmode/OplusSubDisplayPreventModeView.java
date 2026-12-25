package com.oplus.systemui.preventmode;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusSubDisplayPreventModeView extends OplusPreventModeView {
    public OplusSubDisplayPreventModeView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // com.oplus.systemui.preventmode.OplusPreventModeView, android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        this.mPhone.setImageResource(R.drawable.kgd_prevent_mode_sketch_map_fold_img);
    }

    public OplusSubDisplayPreventModeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public OplusSubDisplayPreventModeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public OplusSubDisplayPreventModeView(Context context) {
        super(context);
    }
}
