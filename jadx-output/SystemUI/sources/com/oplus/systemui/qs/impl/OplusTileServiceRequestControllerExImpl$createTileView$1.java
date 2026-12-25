package com.oplus.systemui.qs.impl;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.systemui.qs.tileimpl.OplusQSTileViewImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusTileServiceRequestControllerExImpl$createTileView$1 implements Runnable {
    public /* synthetic */ Context $context;
    public /* synthetic */ OplusQSTileViewImpl $tile;

    @Override // java.lang.Runnable
    public final void run() {
        this.$tile.setStateDescription("");
        this.$tile.setClickable(false);
        this.$tile.setSelected(true);
        View label = this.$tile.getLabel();
        TextView textView = label instanceof TextView ? (TextView) label : null;
        ColorStateList colorStateList = this.$context.getColorStateList(R.color.status_bar_qs_tile_label_color);
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }
}
