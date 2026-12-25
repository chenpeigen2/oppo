package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarState$Companion$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ AnimationSpec f$0;
    public /* synthetic */ AnimationSpec f$1;
    public /* synthetic */ AnimationSpec f$2;
    public /* synthetic */ AnimationSpec f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnimationSpec animationSpec = this.f$0;
        AnimationSpec animationSpec2 = this.f$1;
        AnimationSpec animationSpec3 = this.f$2;
        AnimationSpec animationSpec4 = this.f$3;
        List list = (List) obj;
        Object obj2 = list.get(0);
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return new SearchBarState(new Animatable(obj2, VectorConvertersKt.getVectorConverter(floatCompanionObject), null, null, 12), new Animatable(list.get(1), VectorConvertersKt.getVectorConverter(floatCompanionObject), null, null, 12), animationSpec, animationSpec2, animationSpec3, animationSpec4);
    }
}
