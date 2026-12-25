package com.android.systemui.statusbar.quickactions.av.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.graphics.Shape;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.ButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StudioLookDrillInKt$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ Shape f$0;
    public /* synthetic */ ButtonViewModel f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Shape shape = this.f$0;
        ButtonViewModel buttonViewModel = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).intValue();
        StudioLookDrillInKt.StudioLookSwitch(shape, buttonViewModel, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
