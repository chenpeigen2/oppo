package androidx.compose.material3.carousel;

import androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarouselStateKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ LazyLayoutScrollScope f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Ref$FloatRef ref$FloatRef = this.f$0;
        LazyLayoutScrollScope lazyLayoutScrollScope = this.f$1;
        float fFloatValue = ((Float) obj).floatValue();
        ((Float) obj2).getClass();
        ref$FloatRef.element += lazyLayoutScrollScope.scrollBy(fFloatValue - ref$FloatRef.element);
        return Unit.INSTANCE;
    }
}
