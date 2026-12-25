package com.android.systemui.statusbar.notification.row;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RowInflaterTask$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ RowInflaterTask f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ ViewGroup f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RowInflaterTask rowInflaterTask = this.f$0;
        return "mAsyncRowInflater.inflate onInflateFinished: " + this.f$1 + " parent: " + this.f$2 + " mEntry: " + rowInflaterTask.mEntry + " mBundleEntry: " + rowInflaterTask.mBundleEntry + " mCancelled: " + rowInflaterTask.mCancelled;
    }
}
