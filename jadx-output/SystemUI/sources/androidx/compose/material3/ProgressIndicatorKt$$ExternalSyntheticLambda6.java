package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ProgressIndicatorKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Modifier modifier = this.f$0;
                long j = this.f$1;
                float f = this.f$2;
                long j2 = this.f$3;
                int i = this.f$4;
                float f2 = this.f$5;
                int i2 = this.f$6;
                int i3 = this.f$7;
                ((Integer) obj2).intValue();
                ProgressIndicatorKt.m1535CircularProgressIndicator4lLiAd8(modifier, j, f, j2, i, f2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                break;
            default:
                float f3 = this.f$2;
                Modifier modifier2 = this.f$0;
                long j3 = this.f$1;
                float f4 = this.f$5;
                long j4 = this.f$3;
                int i4 = this.f$4;
                int i5 = this.f$6;
                int i6 = this.f$7;
                ((Integer) obj2).intValue();
                ProgressIndicatorKt.m1536CircularProgressIndicatorDUhRLBM(f3, modifier2, j3, f4, j4, i4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
