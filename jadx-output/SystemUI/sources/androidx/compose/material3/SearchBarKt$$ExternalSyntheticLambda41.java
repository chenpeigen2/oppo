package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.material3.internal.MutableWindowInsets;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda41 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableWindowInsets f$0;
    public /* synthetic */ WindowInsets f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.setInsets(WindowInsetsKt.exclude(this.f$1, (WindowInsets) obj));
                break;
            default:
                this.f$0.setInsets(WindowInsetsKt.exclude(this.f$1, (WindowInsets) obj));
                break;
        }
        return Unit.INSTANCE;
    }
}
