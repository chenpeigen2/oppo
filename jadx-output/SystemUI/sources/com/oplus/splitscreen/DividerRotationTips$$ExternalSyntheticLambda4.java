package com.oplus.splitscreen;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DividerRotationTips$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public /* synthetic */ DividerRotationTips f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DividerRotationTips dividerRotationTips = this.f$0;
        dividerRotationTips.setHasSeenTipsIfNeed();
        dividerRotationTips.hideInner();
    }
}
