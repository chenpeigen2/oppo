package androidx.lifecycle.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LifecycleEffectKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ LifecycleOwner f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Object obj3 = this.f$0;
                Object obj4 = this.f$1;
                LifecycleOwner lifecycleOwner = this.f$2;
                Function1 function1 = this.f$3;
                int i = this.f$4;
                int i2 = this.f$5;
                ((Integer) obj2).intValue();
                LifecycleEffectKt.LifecycleStartEffect(obj3, obj4, lifecycleOwner, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Object obj5 = this.f$0;
                Object obj6 = this.f$1;
                LifecycleOwner lifecycleOwner2 = this.f$2;
                Function1 function12 = this.f$3;
                int i3 = this.f$4;
                int i4 = this.f$5;
                ((Integer) obj2).intValue();
                LifecycleEffectKt.LifecycleResumeEffect(obj5, obj6, lifecycleOwner2, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
