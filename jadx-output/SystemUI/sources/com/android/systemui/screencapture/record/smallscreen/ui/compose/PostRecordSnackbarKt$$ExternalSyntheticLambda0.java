package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.material3.SnackbarData;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostRecordSnackbarKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DrawableLoaderViewModel f$0;
    public /* synthetic */ SnackbarData f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                DrawableLoaderViewModel drawableLoaderViewModel = this.f$0;
                SnackbarData snackbarData = this.f$1;
                Modifier modifier = this.f$2;
                int i = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).getClass();
                PostRecordSnackbarKt.PostRecordSnackbar(drawableLoaderViewModel, snackbarData, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                DrawableLoaderViewModel drawableLoaderViewModel2 = this.f$0;
                SnackbarData snackbarData2 = this.f$1;
                Modifier modifier2 = this.f$2;
                int i3 = this.f$3;
                int i4 = this.f$4;
                ((Integer) obj2).intValue();
                PostRecordSnackbarKt.PostRecordSnackbar(drawableLoaderViewModel2, snackbarData2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
