package androidx.lifecycle.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LifecycleEffectKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ LifecycleOwner f$1;
    public /* synthetic */ Function f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    public /* synthetic */ LifecycleEffectKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Object obj3 = this.f$0;
                LifecycleOwner lifecycleOwner = this.f$1;
                Function1 function1 = (Function1) this.f$2;
                int i = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).intValue();
                LifecycleEffectKt.LifecycleStartEffect(obj3, lifecycleOwner, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            case 1:
                Object obj4 = this.f$0;
                LifecycleOwner lifecycleOwner2 = this.f$1;
                Function1 function12 = (Function1) this.f$2;
                int i3 = this.f$3;
                int i4 = this.f$4;
                ((Integer) obj2).intValue();
                LifecycleEffectKt.LifecycleResumeEffect(obj4, lifecycleOwner2, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
            default:
                Lifecycle.Event event = (Lifecycle.Event) this.f$0;
                LifecycleOwner lifecycleOwner3 = this.f$1;
                Function0 function0 = (Function0) this.f$2;
                int i5 = this.f$3;
                int i6 = this.f$4;
                ((Integer) obj2).intValue();
                LifecycleEffectKt.LifecycleEventEffect(event, lifecycleOwner3, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
