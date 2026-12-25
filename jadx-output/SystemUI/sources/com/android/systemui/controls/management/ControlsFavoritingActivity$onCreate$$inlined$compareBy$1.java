package com.android.systemui.controls.management;

import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsFavoritingActivity$onCreate$$inlined$compareBy$1 implements Comparator {
    public /* synthetic */ Comparator $comparator;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.$comparator.compare(((StructureContainer) obj).getStructureName(), ((StructureContainer) obj2).getStructureName());
    }
}
