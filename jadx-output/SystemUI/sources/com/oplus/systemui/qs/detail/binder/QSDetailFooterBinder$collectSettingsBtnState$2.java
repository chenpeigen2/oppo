package com.oplus.systemui.qs.detail.binder;

import android.view.View;
import com.oplus.systemui.qs.detail.viewmodel.QSDetailFooterViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QSDetailFooterBinder$collectSettingsBtnState$2 implements View.OnClickListener {
    public /* synthetic */ View $detailContainer;
    public /* synthetic */ QSDetailFooterViewModel $viewModel;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.$viewModel.onSettingsBtnClick(this.$detailContainer);
    }
}
