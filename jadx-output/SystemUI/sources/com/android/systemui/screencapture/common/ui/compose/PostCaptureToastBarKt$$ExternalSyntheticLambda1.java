package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardElevation;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostCaptureToastBarKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ CardColors f$2;
    public /* synthetic */ CardElevation f$3;
    public /* synthetic */ RoundedCornerShape f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        Modifier modifier = this.f$1;
        CardColors cardColors = this.f$2;
        CardElevation cardElevation = this.f$3;
        RoundedCornerShape roundedCornerShape = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).intValue();
        PostCaptureToastBarKt.PostCaptureToastBar(list, modifier, cardColors, cardElevation, roundedCornerShape, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
