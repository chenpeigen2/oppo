package androidx.lifecycle.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LifecycleEffectKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ LifecycleOwner f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Object obj3 = this.f$0;
                Object obj4 = this.f$1;
                Object obj5 = this.f$2;
                LifecycleOwner lifecycleOwner = this.f$3;
                Function1 function1 = this.f$4;
                int i = this.f$5;
                int i2 = this.f$6;
                ((Integer) obj2).intValue();
                LifecycleEffectKt.LifecycleResumeEffect(obj3, obj4, obj5, lifecycleOwner, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Object obj6 = this.f$0;
                Object obj7 = this.f$1;
                Object obj8 = this.f$2;
                LifecycleOwner lifecycleOwner2 = this.f$3;
                Function1 function12 = this.f$4;
                int i3 = this.f$5;
                int i4 = this.f$6;
                ((Integer) obj2).intValue();
                LifecycleEffectKt.LifecycleStartEffect(obj6, obj7, obj8, lifecycleOwner2, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
