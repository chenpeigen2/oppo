package com.android.systemui.controls.ui;

import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ControlsUiControllerImpl$special$$inlined$compareBy$1 implements Comparator {
    public /* synthetic */ Comparator $comparator;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.$comparator.compare(((SelectionItem) obj).getTitle(), ((SelectionItem) obj2).getTitle());
    }
}
