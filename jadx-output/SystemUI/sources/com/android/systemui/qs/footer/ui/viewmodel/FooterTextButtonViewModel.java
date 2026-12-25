package com.android.systemui.qs.footer.ui.viewmodel;

import com.android.systemui.qs.footer.domain.model.FooterTextButtonModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface FooterTextButtonViewModel {
    FooterTextButtonModel getModel();

    Function2 getOnClick();
}
