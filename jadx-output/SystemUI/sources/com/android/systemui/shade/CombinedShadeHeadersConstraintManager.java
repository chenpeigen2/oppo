package com.android.systemui.shade;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CombinedShadeHeadersConstraintManager {
    ConstraintsChanges centerCutoutConstraints(boolean z, int i);

    ConstraintsChanges edgesGuidelinesConstraints(int i, int i2, int i3, int i4);

    ConstraintsChanges emptyCutoutConstraints();

    ConstraintsChanges privacyChipVisibilityConstraints(boolean z);
}
