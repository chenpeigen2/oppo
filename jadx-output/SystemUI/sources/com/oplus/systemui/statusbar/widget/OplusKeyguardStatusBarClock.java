package com.oplus.systemui.statusbar.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.android.systemui.FontSizeUtils;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.Clock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardStatusBarClock extends Clock {
    public OplusKeyguardStatusBarClock(Context context) {
        this(context, null);
    }

    @Override // com.android.systemui.statusbar.policy.Clock
    public final void reloadDimens() {
        FontSizeUtils.updateFontSize(this, R.dimen.stat_clock_size);
        setPaddingRelative(((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.oplus_carrier_padding), 0, ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.oplus_carrier_padding), ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.op_status_bar_battery_text_margin_bottom));
        refreshWidth();
    }

    public OplusKeyguardStatusBarClock(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
