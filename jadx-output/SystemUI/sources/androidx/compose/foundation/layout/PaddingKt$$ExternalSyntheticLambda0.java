package androidx.compose.foundation.layout;

import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PaddingKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;

    public /* synthetic */ PaddingKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return PaddingKt.padding_qDBjuR0$lambda$0(this.f$0, this.f$1, this.f$2, this.f$3, (InspectorInfo) obj);
            default:
                float f = this.f$0;
                float f2 = this.f$1;
                float f3 = this.f$2;
                float f4 = this.f$3;
                InspectorInfo inspectorInfo = (InspectorInfo) obj;
                inspectorInfo.setName("absolutePadding");
                ClickableElement$$ExternalSyntheticOutline0.m(f3, ClickableElement$$ExternalSyntheticOutline0.m(f2, ClickableElement$$ExternalSyntheticOutline0.m(f, inspectorInfo.getProperties(), "left", inspectorInfo), "top", inspectorInfo), "right", inspectorInfo).set("bottom", Dp.m4512boximpl(f4));
                return Unit.INSTANCE;
        }
    }
}
