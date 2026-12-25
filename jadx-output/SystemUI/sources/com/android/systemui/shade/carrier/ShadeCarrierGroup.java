package com.android.systemui.shade.carrier;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ShadeCarrierGroup extends LinearLayout {
    public ShadeCarrierGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ShadeCarrier getCarrier1View() {
        return (ShadeCarrier) findViewById(R.id.carrier1);
    }

    public ShadeCarrier getCarrier2View() {
        return (ShadeCarrier) findViewById(R.id.carrier2);
    }

    public ShadeCarrier getCarrier3View() {
        return (ShadeCarrier) findViewById(R.id.carrier3);
    }

    public View getCarrierDivider1() {
        return findViewById(R.id.shade_carrier_divider1);
    }

    public View getCarrierDivider2() {
        return findViewById(R.id.shade_carrier_divider2);
    }

    public TextView getNoSimTextView() {
        return (TextView) findViewById(R.id.no_carrier_text);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        getNoSimTextView().setGravity(8388629);
    }
}
