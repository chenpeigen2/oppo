package com.oplus.systemui.qs.slider.detail.tile;

import android.content.Intent;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface QsDetailTile {
    void addCallback(QSTile.Callback callback);

    void click(Expandable expandable);

    int getClickTipsType();

    int getDetailType();

    Intent getLongClickIntent();

    String getSecondaryLabel(QSTile.State state);

    String getTileLabel();

    String getTileSpec();

    boolean isAvailable();

    void longClick(Expandable expandable);

    void removeCallback(QSTile.Callback callback);

    void secondaryClick(Expandable expandable);

    void setListening(boolean z);
}
