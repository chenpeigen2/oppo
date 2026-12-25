package com.android.systemui.keyguard.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenBehindScrimViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class LockscreenBehindScrimKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenBehindScrimViewModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                LockscreenBehindScrimViewModel lockscreenBehindScrimViewModel = this.f$0;
                Modifier modifier = this.f$1;
                int i = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                LockscreenBehindScrimKt.LockscreenBehindScrim(lockscreenBehindScrimViewModel, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                LockscreenBehindScrimViewModel lockscreenBehindScrimViewModel2 = this.f$0;
                Modifier modifier2 = this.f$1;
                int i3 = this.f$2;
                int i4 = this.f$3;
                ((Integer) obj2).intValue();
                LockscreenBehindScrimKt.LockscreenBehindScrim(lockscreenBehindScrimViewModel2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
