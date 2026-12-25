package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.collection.BundleEntry;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class RowInflaterTask$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return "mAsyncRowInflater.inflate bundle: " + ((BundleEntry) obj).getKey();
            default:
                return "mListener.onInflationFinished for bundle:" + ((RowInflaterTask) obj).mBundleEntry.getKey();
        }
    }
}
