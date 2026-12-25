package com.android.systemui.controls.management;

import com.android.systemui.controls.ControlsServiceInfo;
import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppAdapter$callback$1$onServicesUpdated$1$run$$inlined$compareBy$1 implements Comparator {
    public /* synthetic */ Comparator $comparator;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.CharSequence] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparator comparator = this.$comparator;
        CharSequence charSequenceLoadLabel = ((ControlsServiceInfo) obj).loadLabel();
        if (charSequenceLoadLabel == null) {
            charSequenceLoadLabel = "";
        }
        ?? LoadLabel = ((ControlsServiceInfo) obj2).loadLabel();
        return comparator.compare(charSequenceLoadLabel, LoadLabel != 0 ? LoadLabel : "");
    }
}
