package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.qs.footer.domain.model.FooterTextButtonModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda26 implements Function4 {
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Function1 function1 = this.f$0;
        FooterTextButtonModel footerTextButtonModel = (FooterTextButtonModel) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(774459074, iIntValue, -1, "com.android.systemui.qs.footer.ui.compose.AnimatedFooterTextButton.<anonymous>.<anonymous>.<anonymous> (FooterActions.kt:321)");
        }
        if (footerTextButtonModel instanceof FooterTextButtonModel.FooterBasicButtonModel) {
            composer.startReplaceGroup(-653936850);
            FooterTextButtonModel.FooterBasicButtonModel footerBasicButtonModel = (FooterTextButtonModel.FooterBasicButtonModel) footerTextButtonModel;
            FooterActionsKt.TextButtonContent(footerBasicButtonModel.getIcon(), footerBasicButtonModel.getText(), null, false, function1 != null, composer, 0, 12);
            composer.endReplaceGroup();
        } else if (footerTextButtonModel instanceof FooterTextButtonModel.FooterForegroundServicesButtonModel) {
            composer.startReplaceGroup(-653734172);
            FooterTextButtonModel.FooterForegroundServicesButtonModel footerForegroundServicesButtonModel = (FooterTextButtonModel.FooterForegroundServicesButtonModel) footerTextButtonModel;
            FooterActionsKt.TextButtonContent(footerForegroundServicesButtonModel.getIcon(), footerForegroundServicesButtonModel.getText(), null, footerForegroundServicesButtonModel.getHasNewChanges(), function1 != null, composer, 0, 4);
            composer.endReplaceGroup();
        } else {
            if (footerTextButtonModel != null) {
                throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, 1225829097);
            }
            composer.startReplaceGroup(-653432418);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
