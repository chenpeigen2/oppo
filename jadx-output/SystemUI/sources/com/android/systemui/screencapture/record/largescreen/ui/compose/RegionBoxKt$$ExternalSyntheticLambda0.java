package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.IntSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                RegionBoxState regionBoxState = (RegionBoxState) obj2;
                IntSize intSize = (IntSize) obj;
                regionBoxState.setScreenWidth((int) (intSize.packedValue >> 32));
                regionBoxState.setScreenHeight((int) (intSize.packedValue & 4294967295L));
                break;
            default:
                SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver) obj, (String) obj2);
                break;
        }
        return Unit.INSTANCE;
    }
}
