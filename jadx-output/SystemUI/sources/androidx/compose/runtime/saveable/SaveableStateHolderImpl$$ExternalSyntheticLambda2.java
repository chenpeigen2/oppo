package androidx.compose.runtime.saveable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SaveableStateHolderImpl$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ SaveableStateHolderImpl f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SaveableStateHolderImpl saveableStateHolderImpl = this.f$0;
        Object obj3 = this.f$1;
        Function2 function2 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        SaveableStateHolderImpl.Companion companion = SaveableStateHolderImpl.Companion;
        saveableStateHolderImpl.SaveableStateProvider(obj3, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
