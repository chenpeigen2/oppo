package com.android.systemui;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExpandHelper$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ ExpandHelper f$0;
    public /* synthetic */ float f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ExpandHelper expandHelper = this.f$0;
        expandHelper.mCallback.onFinishExpandFlingFollow(this.f$1);
    }
}
