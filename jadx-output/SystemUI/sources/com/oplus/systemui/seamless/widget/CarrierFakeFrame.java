package com.oplus.systemui.seamless.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CarrierFakeFrame extends StartSideFakeFrame {
    public CarrierFakeFrame(Context context) {
        super(context);
    }

    @Override // com.android.systemui.plugins.qs.QSFakeStatusElement
    public final boolean shouldAnimation() {
        CharSequence text;
        View mView = getMView();
        TextView textView = mView instanceof TextView ? (TextView) mView : null;
        return (textView == null || (text = textView.getText()) == null || text.length() == 0) ? false : true;
    }
}
