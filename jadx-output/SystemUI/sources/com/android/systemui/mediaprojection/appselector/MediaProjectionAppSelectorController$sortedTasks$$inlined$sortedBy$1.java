package com.android.systemui.mediaprojection.appselector;

import android.content.ComponentName;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaProjectionAppSelectorController$sortedTasks$$inlined$sortedBy$1 implements Comparator {
    public /* synthetic */ MediaProjectionAppSelectorController this$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ComponentName topActivityComponent = ((RecentTask) obj).getTopActivityComponent();
        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(topActivityComponent != null ? topActivityComponent.getPackageName() : null, this.this$0.callerPackageName));
        ComponentName topActivityComponent2 = ((RecentTask) obj2).getTopActivityComponent();
        return ComparisonsKt__ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(Intrinsics.areEqual(topActivityComponent2 != null ? topActivityComponent2.getPackageName() : null, this.this$0.callerPackageName)));
    }
}
