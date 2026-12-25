package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CaptureTargetSelectorKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ DrawableLoaderViewModel f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Function3 f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        int i = this.f$1;
        Function1 function1 = this.f$2;
        DrawableLoaderViewModel drawableLoaderViewModel = this.f$3;
        Modifier modifier = this.f$4;
        Function3 function3 = this.f$5;
        Function3 function32 = this.f$6;
        int i2 = this.f$7;
        int i3 = this.f$8;
        ((Integer) obj2).intValue();
        CaptureTargetSelectorKt.CaptureTargetSelector(list, i, function1, drawableLoaderViewModel, modifier, function3, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
