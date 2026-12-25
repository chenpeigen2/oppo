package com.android.systemui.qs.footer.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.footer.domain.model.FooterTextButtonModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FooterActionsForegroundServicesButtonViewModel implements FooterTextButtonViewModel {
    private final FooterTextButtonModel.FooterForegroundServicesButtonModel model;
    private final Function2 onClick;

    public FooterActionsForegroundServicesButtonViewModel(String str, int i, boolean z, Function2 function2, boolean z2) {
        this(new FooterTextButtonModel.FooterForegroundServicesButtonModel(new Icon.Resource(R.drawable.ic_qs_footer_info, null), str, z2, z, i), function2);
    }

    @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterTextButtonViewModel
    public Function2 getOnClick() {
        return this.onClick;
    }

    @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterTextButtonViewModel
    public FooterTextButtonModel.FooterForegroundServicesButtonModel getModel() {
        return this.model;
    }

    public FooterActionsForegroundServicesButtonViewModel(FooterTextButtonModel.FooterForegroundServicesButtonModel footerForegroundServicesButtonModel, Function2 function2) {
        this.model = footerForegroundServicesButtonModel;
        this.onClick = function2;
    }
}
