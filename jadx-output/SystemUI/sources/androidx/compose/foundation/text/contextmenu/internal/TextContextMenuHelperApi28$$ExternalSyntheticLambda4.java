package androidx.compose.foundation.text.contextmenu.internal;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextContextMenuHelperApi28$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextContextMenuHelperApi28 f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                this.f$0.IconBox((Icon) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
            case 1:
                ((Integer) obj2).getClass();
                this.f$0.IconBox((Icon) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
            default:
                ((Integer) obj2).getClass();
                this.f$0.IconBox((Drawable) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
                break;
        }
        return Unit.INSTANCE;
    }
}
