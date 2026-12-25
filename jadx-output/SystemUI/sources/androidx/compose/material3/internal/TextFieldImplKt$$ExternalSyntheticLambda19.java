package androidx.compose.material3.internal;

import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldImplKt$$ExternalSyntheticLambda19 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ ColorProducer f$1;

    public /* synthetic */ TextFieldImplKt$$ExternalSyntheticLambda19(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Shape shape = (Shape) this.f$0;
                ColorProducer colorProducer = this.f$1;
                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
                Outline outlineMo170createOutlinePq9zytI = shape.mo170createOutlinePq9zytI(cacheDrawScope.m2744getSizeNHjbRc(), cacheDrawScope.getLayoutDirection(), cacheDrawScope);
                TextFieldImplKt$$ExternalSyntheticLambda19 textFieldImplKt$$ExternalSyntheticLambda19 = new TextFieldImplKt$$ExternalSyntheticLambda19(1);
                textFieldImplKt$$ExternalSyntheticLambda19.f$0 = outlineMo170createOutlinePq9zytI;
                textFieldImplKt$$ExternalSyntheticLambda19.f$1 = colorProducer;
                VarHandle.storeStoreFence();
                return cacheDrawScope.onDrawBehind(textFieldImplKt$$ExternalSyntheticLambda19);
            default:
                OutlineKt.m3110drawOutlinewDX37Ww$default((DrawScope) obj, (Outline) this.f$0, this.f$1.mo1245invoke0d7_KjU(), 0.0f, 60);
                return Unit.INSTANCE;
        }
    }
}
