package com.android.systemui.screencapture.sharescreen.smallscreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenCaptureShareScreenContent$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SmallScreenCaptureShareScreenContent f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SmallScreenCaptureShareScreenContent smallScreenCaptureShareScreenContent = this.f$0;
        int i = this.f$1;
        ((Integer) obj2).getClass();
        smallScreenCaptureShareScreenContent.Content((Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
