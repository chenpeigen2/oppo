package com.android.systemui.qs.footer.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.footer.domain.model.FooterTextButtonModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FooterActionsSecurityButtonViewModel implements FooterTextButtonViewModel {
    private final FooterTextButtonModel.FooterBasicButtonModel model;
    private final Function2 onClick;

    public FooterActionsSecurityButtonViewModel(String str, Icon icon, Function2 function2) {
        this(new FooterTextButtonModel.FooterBasicButtonModel(icon, str, false), function2);
    }

    @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterTextButtonViewModel
    public Function2 getOnClick() {
        return this.onClick;
    }

    @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterTextButtonViewModel
    public FooterTextButtonModel.FooterBasicButtonModel getModel() {
        return this.model;
    }

    public FooterActionsSecurityButtonViewModel(FooterTextButtonModel.FooterBasicButtonModel footerBasicButtonModel, Function2 function2) {
        this.model = footerBasicButtonModel;
        this.onClick = function2;
    }
}
