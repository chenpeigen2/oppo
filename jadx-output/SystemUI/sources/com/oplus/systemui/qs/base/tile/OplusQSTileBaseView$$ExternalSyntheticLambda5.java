package com.oplus.systemui.qs.base.tile;

import android.view.View;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.oplus.systemui.qs.base.util.QsFastClickUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSTileBaseView$$ExternalSyntheticLambda5 implements View.OnLongClickListener {
    public /* synthetic */ QSTile f$0;
    public /* synthetic */ Expandable f$1;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        QSTile qSTile = this.f$0;
        Expandable expandable = this.f$1;
        if (QsFastClickUtil.isFastClick(QsFastClickUtil.TYPE_QS_SHOW_DIALOG)) {
            return true;
        }
        qSTile.longClick(expandable);
        return true;
    }
}
