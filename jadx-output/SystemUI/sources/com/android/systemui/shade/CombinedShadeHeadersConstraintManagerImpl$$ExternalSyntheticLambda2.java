package com.android.systemui.shade;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                int i = this.f$0;
                int i2 = this.f$1;
                int i3 = this.f$2;
                ConstraintSet constraintSet = (ConstraintSet) obj;
                constraintSet.setGuidelineBegin(i, i2);
                constraintSet.setGuidelineEnd(i3, i2);
                constraintSet.connect(R.id.date, 7, i, 6);
                constraintSet.connect(R.id.shade_header_system_icons, 6, i3, 7);
                constraintSet.connect(R.id.privacy_container, 6, i3, 7);
                constraintSet.constrainedWidth(R.id.date, true);
                constraintSet.constrainedWidth(R.id.shade_header_system_icons, true);
                break;
            default:
                int i4 = this.f$0;
                int i5 = this.f$1;
                int i6 = this.f$2;
                ConstraintSet constraintSet2 = (ConstraintSet) obj;
                constraintSet2.setGuidelineBegin(i4, i5);
                constraintSet2.setGuidelineEnd(i6, i5);
                constraintSet2.connect(R.id.privacy_container, 6, i6, 7);
                break;
        }
        return Unit.INSTANCE;
    }
}
