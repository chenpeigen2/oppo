package com.android.systemui.wallpapers.domain.interactor;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor;
import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DisplayWallpaperPresentationInteractorImpl f$0;
    public /* synthetic */ DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1.AnonymousClass1 f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ DisplayWallpaperPresentationInteractor.WallpaperPresentationType f$6;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DisplayWallpaperPresentationInteractorImpl displayWallpaperPresentationInteractorImpl = this.f$0;
        DisplayWallpaperPresentationInteractorImpl$presentationFactoryFlow$2$combFlows$1.AnonymousClass1 anonymousClass1 = this.f$1;
        boolean z = this.f$2;
        int i = this.f$3;
        boolean z2 = this.f$4;
        boolean z3 = this.f$5;
        DisplayWallpaperPresentationInteractor.WallpaperPresentationType wallpaperPresentationType = this.f$6;
        int displayId = displayWallpaperPresentationInteractorImpl.display.getDisplayId();
        boolean z4 = anonymousClass1.isKeyguardShowing;
        Boolean requestEarlyKeyguardPresentation = anonymousClass1.getRequestEarlyKeyguardPresentation();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Display ", displayId, " - isKeyguardShowing: ", ", requestEarlyKeyguardPresentation: ", z4);
        sbM.append(requestEarlyKeyguardPresentation);
        sbM.append(", isDeviceProvisioned: ");
        sbM.append(z);
        sbM.append(", shadeDisplayId: ");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i, ", isDreamingWithOverlay: ", ", isMirroringEnabled: ", sbM, z2);
        sbM.append(z3);
        sbM.append(" -> presentationType: ");
        sbM.append(wallpaperPresentationType);
        return sbM.toString();
    }
}
