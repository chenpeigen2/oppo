package com.android.systemui.statusbar.quickactions.sharescreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.quickactions.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorPopupViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ShareScreenPrivacyIndicatorPopupKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ ShareScreenPrivacyIndicatorPopupViewModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShareScreenPrivacyIndicatorPopupViewModel shareScreenPrivacyIndicatorPopupViewModel = this.f$0;
        Modifier modifier = this.f$1;
        int i = this.f$2;
        int i2 = this.f$3;
        ((Integer) obj2).intValue();
        ShareScreenPrivacyIndicatorPopupKt.ShareScreenPrivacyIndicatorPopup(shareScreenPrivacyIndicatorPopupViewModel, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
