package com.android.systemui.volume.panel.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumePanelRootKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ VolumePanelViewModel f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        VolumePanelViewModel volumePanelViewModel = this.f$0;
        boolean z = this.f$1;
        Modifier modifier = this.f$2;
        int i = this.f$3;
        int i2 = this.f$4;
        ((Integer) obj2).intValue();
        VolumePanelRootKt.VolumePanelRoot(volumePanelViewModel, z, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
