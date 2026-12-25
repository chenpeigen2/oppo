package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LargeScreenCaptureShareScreenContent$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LargeScreenCaptureShareScreenContent f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                LargeScreenCaptureShareScreenContent largeScreenCaptureShareScreenContent = this.f$0;
                int i = this.f$1;
                ((Integer) obj2).getClass();
                largeScreenCaptureShareScreenContent.Content((Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                LargeScreenCaptureShareScreenContent largeScreenCaptureShareScreenContent2 = this.f$0;
                int i2 = this.f$1;
                ((Integer) obj2).getClass();
                largeScreenCaptureShareScreenContent2.Content((Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
