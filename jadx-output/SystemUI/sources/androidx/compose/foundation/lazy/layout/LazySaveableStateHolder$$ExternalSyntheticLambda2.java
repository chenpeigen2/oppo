package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.saveable.SaveableStateRegistry;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazySaveableStateHolder$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ SaveableStateRegistry f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SaveableStateRegistry saveableStateRegistry = this.f$0;
        return Boolean.valueOf(saveableStateRegistry != null ? saveableStateRegistry.canBeSaved(obj) : true);
    }
}
