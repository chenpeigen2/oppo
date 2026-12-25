package com.android.systemui.shade;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        int i2 = this.f$1;
        int i3 = this.f$2;
        int i4 = this.f$3;
        ConstraintSet constraintSet = (ConstraintSet) obj;
        constraintSet.setGuidelineBegin(R.id.begin_guide, Math.max(i - i2, 0));
        constraintSet.setGuidelineEnd(R.id.end_guide, Math.max(i3 - i4, 0));
        return Unit.INSTANCE;
    }
}
