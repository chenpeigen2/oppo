package com.android.systemui.common.ui.compose;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PagerDotsKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PagerState f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                PagerState pagerState = this.f$0;
                long j = this.f$1;
                long j2 = this.f$2;
                Modifier modifier = this.f$3;
                float f = this.f$4;
                float f2 = this.f$5;
                boolean z = this.f$6;
                boolean z2 = this.f$7;
                int i = this.f$8;
                int i2 = this.f$9;
                ((Integer) obj2).getClass();
                PagerDotsKt.m5563PagerDotsi5GaTEE(pagerState, j, j2, modifier, f, f2, z, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                PagerState pagerState2 = this.f$0;
                long j3 = this.f$1;
                long j4 = this.f$2;
                Modifier modifier2 = this.f$3;
                float f3 = this.f$4;
                float f4 = this.f$5;
                boolean z3 = this.f$6;
                boolean z4 = this.f$7;
                int i3 = this.f$8;
                int i4 = this.f$9;
                ((Integer) obj2).intValue();
                PagerDotsKt.m5563PagerDotsi5GaTEE(pagerState2, j3, j4, modifier2, f3, f4, z3, z4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
