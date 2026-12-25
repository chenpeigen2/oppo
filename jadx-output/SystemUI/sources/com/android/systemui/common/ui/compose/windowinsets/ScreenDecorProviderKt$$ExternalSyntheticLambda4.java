package com.android.systemui.common.ui.compose.windowinsets;

import androidx.compose.ui.unit.Dp;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenDecorProviderKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ScreenDecorProviderKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return new ScreenDecorProviderKt$$ExternalSyntheticLambda4(2);
            case 1:
                return Dp.m4512boximpl(Dp.m4514constructorimpl(0.0f));
            default:
                return new DisplayCutout(0, 0, 0, 0, CutoutLocation.NONE, null);
        }
    }
}
