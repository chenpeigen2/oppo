package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenCaptureRecordContentKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                SmallScreenCaptureRecordContentKt.TransientSurface(this.f$0, (Shape) this.f$1, this.f$2, (Function3) this.f$3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(3073));
                break;
            default:
                ((Integer) obj2).getClass();
                SmallScreenCaptureRecordContentKt.ToolbarPrimaryButton(this.f$0, (DrawableLoaderViewModel) this.f$1, (Function0) this.f$3, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(3073));
                break;
        }
        return Unit.INSTANCE;
    }
}
