package androidx.lifecycle.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LifecycleEffectKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object[] f$0;
    public /* synthetic */ LifecycleOwner f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Object[] objArr = this.f$0;
                LifecycleOwner lifecycleOwner = this.f$1;
                Function1 function1 = this.f$2;
                int i = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).getClass();
                LifecycleEffectKt.LifecycleStartEffect(objArr, lifecycleOwner, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Object[] objArr2 = this.f$0;
                LifecycleOwner lifecycleOwner2 = this.f$1;
                Function1 function12 = this.f$2;
                int i3 = this.f$3;
                int i4 = this.f$4;
                ((Integer) obj2).getClass();
                LifecycleEffectKt.LifecycleResumeEffect(objArr2, lifecycleOwner2, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
