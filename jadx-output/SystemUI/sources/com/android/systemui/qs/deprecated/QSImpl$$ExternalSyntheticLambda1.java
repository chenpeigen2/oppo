package com.android.systemui.qs.deprecated;

import android.view.View;
import com.android.systemui.plugins.qs.QS;
import com.oplus.systemui.qs.OplusQSAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSImpl$$ExternalSyntheticLambda1 implements View.OnScrollChangeListener {
    public /* synthetic */ QSImpl f$0;

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        QSImpl qSImpl = this.f$0;
        ((OplusQSAnimator) qSImpl.mQSAnimator).mNeedsAnimatorUpdate = true;
        QS.ScrollListener scrollListener = qSImpl.mScrollListener;
        if (scrollListener != null) {
            scrollListener.onQsPanelScrollChanged(i2);
        }
    }
}
