package androidx.compose.foundation.layout;

import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OffsetKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                float f = this.f$0;
                float f2 = this.f$1;
                InspectorInfo inspectorInfo = (InspectorInfo) obj;
                inspectorInfo.setName("absoluteOffset");
                ClickableElement$$ExternalSyntheticOutline0.m(f, inspectorInfo.getProperties(), SurfaceAnimValueHolder.PROPERTY_X, inspectorInfo).set(SurfaceAnimValueHolder.PROPERTY_Y, Dp.m4512boximpl(f2));
                break;
            default:
                float f3 = this.f$0;
                float f4 = this.f$1;
                InspectorInfo inspectorInfo2 = (InspectorInfo) obj;
                inspectorInfo2.setName("offset");
                ClickableElement$$ExternalSyntheticOutline0.m(f3, inspectorInfo2.getProperties(), SurfaceAnimValueHolder.PROPERTY_X, inspectorInfo2).set(SurfaceAnimValueHolder.PROPERTY_Y, Dp.m4512boximpl(f4));
                break;
        }
        return Unit.INSTANCE;
    }
}
