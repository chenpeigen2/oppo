package androidx.compose.material3.internal;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AccessibilityUtilKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((Placeable.PlacementScope) obj).place(this.f$0, -this.f$1, 0, 0.0f);
                break;
            default:
                ((Placeable.PlacementScope) obj).place(this.f$0, 0, -this.f$1, 0.0f);
                break;
        }
        return Unit.INSTANCE;
    }
}
