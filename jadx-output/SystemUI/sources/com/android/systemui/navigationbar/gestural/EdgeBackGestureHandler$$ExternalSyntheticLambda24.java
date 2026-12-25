package com.android.systemui.navigationbar.gestural;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda24 implements Runnable {
    public /* synthetic */ EdgeBackGestureHandler f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ String f$2;

    @Override // java.lang.Runnable
    public final void run() {
        EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
        edgeBackGestureHandler.mTopUiController.setRequestTopUi(this.f$1, this.f$2);
    }
}
