package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MaterialThemeKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorScheme f$0;
    public /* synthetic */ MotionScheme f$1;
    public /* synthetic */ Shapes f$2;
    public /* synthetic */ Typography f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    public /* synthetic */ MaterialThemeKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ColorScheme colorScheme = this.f$0;
                MotionScheme motionScheme = this.f$1;
                Shapes shapes = this.f$2;
                Typography typography = this.f$3;
                Function2 function2 = this.f$4;
                int i = this.f$5;
                int i2 = this.f$6;
                ((Integer) obj2).intValue();
                MaterialThemeKt.MaterialTheme(colorScheme, motionScheme, shapes, typography, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                ColorScheme colorScheme2 = this.f$0;
                MotionScheme motionScheme2 = this.f$1;
                Shapes shapes2 = this.f$2;
                Typography typography2 = this.f$3;
                Function2 function22 = this.f$4;
                int i3 = this.f$5;
                int i4 = this.f$6;
                ((Integer) obj2).intValue();
                MaterialThemeKt.MaterialExpressiveTheme(colorScheme2, motionScheme2, shapes2, typography2, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
