package com.android.systemui.shade;

import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CombinedShadeHeadersConstraintManagerImpl implements CombinedShadeHeadersConstraintManager {
    public static final CombinedShadeHeadersConstraintManagerImpl INSTANCE = new CombinedShadeHeadersConstraintManagerImpl();

    @Override // com.android.systemui.shade.CombinedShadeHeadersConstraintManager
    public ConstraintsChanges centerCutoutConstraints(boolean z, int i) {
        int i2 = R.id.center_right;
        int i3 = !z ? R.id.center_left : R.id.center_right;
        if (z) {
            i2 = R.id.center_left;
        }
        CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2 combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2 = new CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2(0);
        combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2.f$0 = i3;
        combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2.f$1 = i;
        combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2.f$2 = i2;
        VarHandle.storeStoreFence();
        CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2 combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda22 = new CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2(1);
        combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda22.f$0 = i3;
        combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda22.f$1 = i;
        combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda22.f$2 = i2;
        VarHandle.storeStoreFence();
        return new ConstraintsChanges(combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2, combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda22, 4);
    }

    @Override // com.android.systemui.shade.CombinedShadeHeadersConstraintManager
    public ConstraintsChanges edgesGuidelinesConstraints(int i, int i2, int i3, int i4) {
        CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda1 combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda1 = new CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda1();
        combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda1.f$0 = i;
        combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda1.f$1 = i2;
        combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda1.f$2 = i3;
        combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda1.f$3 = i4;
        VarHandle.storeStoreFence();
        return new ConstraintsChanges(combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda1, combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda1, combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.shade.CombinedShadeHeadersConstraintManager
    public ConstraintsChanges emptyCutoutConstraints() {
        return new ConstraintsChanges(new CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda0(), (CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2) null, 6);
    }

    @Override // com.android.systemui.shade.CombinedShadeHeadersConstraintManager
    public ConstraintsChanges privacyChipVisibilityConstraints(boolean z) {
        int i = z ? 4 : 0;
        CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda4 combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda4 = new CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda4();
        combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda4.f$0 = i;
        VarHandle.storeStoreFence();
        return new ConstraintsChanges(combinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda4, (CombinedShadeHeadersConstraintManagerImpl$$ExternalSyntheticLambda2) null, 6);
    }
}
