package com.android.systemui.statusbar.notification.mergeanimator;

import android.os.Build;
import android.os.SystemProperties;
import android.util.SparseArray;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusMergedAnimator$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusMergedAnimator$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = false;
        switch (this.$r8$classId) {
            case 0:
                if (Build.IS_DEBUGGABLE && SystemProperties.getBoolean("debug.animator.merge.log", false)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                return new SparseArray();
            case 2:
                OplusMergedAnimator$Companion$PROGRESS_VALUE_HOLDER$2$1 oplusMergedAnimator$Companion$PROGRESS_VALUE_HOLDER$2$1 = new OplusMergedAnimator$Companion$PROGRESS_VALUE_HOLDER$2$1("OplusMergedAnimator-progress");
                oplusMergedAnimator$Companion$PROGRESS_VALUE_HOLDER$2$1.equalsFinalValueSet$delegate = LazyKt__LazyJVMKt.lazy(new OplusMergedAnimator$$ExternalSyntheticLambda0(4));
                VarHandle.storeStoreFence();
                return oplusMergedAnimator$Companion$PROGRESS_VALUE_HOLDER$2$1;
            case 3:
                return new ArrayMap(0);
            default:
                return new ArraySet(0);
        }
    }
}
