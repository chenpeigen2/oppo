package com.android.systemui.qs.external.ui.dialog;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.external.ui.viewmodel.TileRequestDialogViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileRequestDialogDelegate$$ExternalSyntheticLambda16 implements Function2 {
    public /* synthetic */ TileRequestDialogDelegate f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ TileRequestDialogViewModel f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TileRequestDialogDelegate tileRequestDialogDelegate = this.f$0;
        boolean z = this.f$1;
        TileRequestDialogViewModel tileRequestDialogViewModel = this.f$2;
        String str = this.f$3;
        Modifier modifier = this.f$4;
        Function0 function0 = this.f$5;
        Function2 function2 = this.f$6;
        int i = this.f$7;
        ((Integer) obj2).getClass();
        tileRequestDialogDelegate.TileFormatRadioButton(z, tileRequestDialogViewModel, str, modifier, function0, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
