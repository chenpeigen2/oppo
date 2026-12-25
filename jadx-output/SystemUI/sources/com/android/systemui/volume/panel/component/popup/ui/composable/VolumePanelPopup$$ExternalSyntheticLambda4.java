package com.android.systemui.volume.panel.component.popup.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumePanelPopup$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ VolumePanelPopup f$0;
    public /* synthetic */ SystemUIDialog f$1;
    public /* synthetic */ Function4 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        VolumePanelPopup volumePanelPopup = this.f$0;
        SystemUIDialog systemUIDialog = this.f$1;
        Function4 function4 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        volumePanelPopup.PopupComposable(systemUIDialog, function4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
