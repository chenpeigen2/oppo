package com.android.systemui.qs.composefragment;

import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSFragmentCompose$onCreateView$canScrollQs$1 implements CanScrollQs {
    public /* synthetic */ QSFragmentCompose this$0;

    public final boolean forward() {
        QSFragmentCompose qSFragmentCompose = this.this$0;
        if (qSFragmentCompose.scrollState.getCanScrollForward()) {
            QSFragmentComposeViewModel qSFragmentComposeViewModel = qSFragmentCompose.viewModel;
            if (qSFragmentComposeViewModel == null) {
                qSFragmentComposeViewModel = null;
            }
            if (qSFragmentComposeViewModel.isQsFullyExpanded()) {
                return true;
            }
        }
        return qSFragmentCompose.isCustomizing();
    }
}
