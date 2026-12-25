package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazySaveableStateHolderKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SaveableStateRegistry f$0;
    public /* synthetic */ SaveableStateHolder f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new LazySaveableStateHolder(this.f$0, MapsKt__MapsKt.emptyMap(), this.f$1);
    }
}
