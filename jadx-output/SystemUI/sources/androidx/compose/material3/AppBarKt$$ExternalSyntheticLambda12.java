package androidx.compose.material3;

import androidx.compose.foundation.ScrollState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda12 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ ScrollState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        ScrollState scrollState = this.f$1;
        return Boolean.valueOf(!z ? scrollState.getCanScrollBackward() : scrollState.getCanScrollForward());
    }
}
