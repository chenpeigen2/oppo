package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class IconKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    public /* synthetic */ IconKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ImageVector imageVector = (ImageVector) this.f$0;
                String str = this.f$1;
                Modifier modifier = this.f$2;
                long j = this.f$3;
                int i = this.f$4;
                int i2 = this.f$5;
                ((Integer) obj2).intValue();
                IconKt.m1372Iconww6aTOc(imageVector, str, modifier, j, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            case 1:
                ImageBitmap imageBitmap = (ImageBitmap) this.f$0;
                String str2 = this.f$1;
                Modifier modifier2 = this.f$2;
                long j2 = this.f$3;
                int i3 = this.f$4;
                int i4 = this.f$5;
                ((Integer) obj2).intValue();
                IconKt.m1370Iconww6aTOc(imageBitmap, str2, modifier2, j2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
            default:
                Painter painter = (Painter) this.f$0;
                String str3 = this.f$1;
                Modifier modifier3 = this.f$2;
                long j3 = this.f$3;
                int i5 = this.f$4;
                int i6 = this.f$5;
                ((Integer) obj2).intValue();
                IconKt.m1371Iconww6aTOc(painter, str3, modifier3, j3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
