package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.material3.TooltipState;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditModeButtonKt$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ TooltipState f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ EditModeButtonViewModel f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TooltipState tooltipState = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        EditModeButtonViewModel editModeButtonViewModel = this.f$2;
        if (tooltipState.isVisible()) {
            BuildersKt.launch$default(coroutineScope, null, null, new EditModeButtonKt$EditModeButton$2$5$1$1(tooltipState, null), 3);
        }
        editModeButtonViewModel.onTooltipDisposed();
        return Unit.INSTANCE;
    }
}
