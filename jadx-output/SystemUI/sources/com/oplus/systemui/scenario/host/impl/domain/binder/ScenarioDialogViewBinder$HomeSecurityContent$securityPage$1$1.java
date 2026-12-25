package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.oplusos.systemui.common.viewdialog.model.ComposeDialogPage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioDialogViewBinder$HomeSecurityContent$securityPage$1$1 implements ComposeDialogPage {
    @Override // com.oplusos.systemui.common.viewdialog.model.ComposeDialogPage
    public final void content(Composer composer, int i) {
        composer.startReplaceGroup(1131164652);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1131164652, i, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.HomeSecurityContent.<anonymous>.<no name provided>.content (ScenarioDialogViewBinder.kt:574)");
        }
        ScenarioDialogViewBinder.INSTANCE.SecurityDetailLayout(composer, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
    }

    @Override // com.oplusos.systemui.common.viewdialog.model.ComposeDialogPage, com.oplusos.systemui.common.viewdialog.model.DialogPage
    public String getId() {
        return "security_detail";
    }
}
