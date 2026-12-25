package com.android.systemui.qs.external.ui.dialog;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.qs.external.ui.viewmodel.TileRequestDialogViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileRequestDialogDelegate$$ExternalSyntheticLambda15 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ TileRequestDialogViewModel f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        TileRequestDialogViewModel tileRequestDialogViewModel = this.f$1;
        boolean z = this.f$2;
        Function0 function0 = this.f$3;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str + ", " + tileRequestDialogViewModel.getUiState().getLabel());
        SemanticsPropertiesKt.setSelected(semanticsPropertyReceiver, z);
        TileRequestDialogDelegate$$ExternalSyntheticLambda9 tileRequestDialogDelegate$$ExternalSyntheticLambda9 = new TileRequestDialogDelegate$$ExternalSyntheticLambda9(4);
        tileRequestDialogDelegate$$ExternalSyntheticLambda9.f$0 = function0;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onClick(semanticsPropertyReceiver, null, tileRequestDialogDelegate$$ExternalSyntheticLambda9);
        SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4079getRadioButtono7Vup1c());
        return Unit.INSTANCE;
    }
}
