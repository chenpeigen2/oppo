package com.android.systemui.statusbar.phone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda13 implements Runnable {
    public /* synthetic */ CentralSurfacesImpl f$0;
    public /* synthetic */ float f$1;

    @Override // java.lang.Runnable
    public final void run() {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        float f = this.f$1;
        ScrimController scrimController = centralSurfacesImpl.mScrimController;
        scrimController.setAdditionalScrimBehindAlphaKeyguard(f);
        scrimController.applyCompositeAlphaOnScrimBehindKeyguard();
    }
}
