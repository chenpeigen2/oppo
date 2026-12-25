package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.sharescreen.ui.viewmodel.ScreenCaptureShareScreenViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PreShareToolbarKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ ScreenCaptureShareScreenViewModel f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScreenCaptureShareScreenViewModel screenCaptureShareScreenViewModel = this.f$0;
        boolean z = this.f$1;
        Function0 function0 = this.f$2;
        Modifier modifier = this.f$3;
        boolean z2 = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).intValue();
        PreShareToolbarKt.PreShareToolbar(screenCaptureShareScreenViewModel, z, function0, modifier, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
