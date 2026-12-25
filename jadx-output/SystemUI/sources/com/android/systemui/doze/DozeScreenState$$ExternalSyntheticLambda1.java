package com.android.systemui.doze;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeScreenState$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ DozeScreenState f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        DozeScreenState dozeScreenState = this.f$0;
        int i = this.f$1;
        boolean z = DozeScreenState.DEBUG;
        dozeScreenState.applyScreenState(i);
    }
}
