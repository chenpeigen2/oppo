package com.android.systemui.navigationbar.gestural;

import com.android.internal.view.AppearanceRegion;
import com.android.wm.shell.back.BackAnimation;
import com.android.wm.shell.back.StatusBarCustomizer;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda9 implements StatusBarCustomizer, BackAnimation.TopUiRequest {
    public /* synthetic */ EdgeBackGestureHandler f$0;
    public /* synthetic */ Executor f$1;

    @Override // com.android.wm.shell.back.StatusBarCustomizer
    public void customizeStatusBarAppearance(AppearanceRegion appearanceRegion) {
        EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
        Executor executor = this.f$1;
        EdgeBackGestureHandler$$ExternalSyntheticLambda23 edgeBackGestureHandler$$ExternalSyntheticLambda23 = new EdgeBackGestureHandler$$ExternalSyntheticLambda23(0);
        edgeBackGestureHandler$$ExternalSyntheticLambda23.f$0 = edgeBackGestureHandler;
        edgeBackGestureHandler$$ExternalSyntheticLambda23.f$1 = appearanceRegion;
        VarHandle.storeStoreFence();
        executor.execute(edgeBackGestureHandler$$ExternalSyntheticLambda23);
    }

    @Override // com.android.wm.shell.back.BackAnimation.TopUiRequest
    public void requestTopUi(boolean z, String str) {
        EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
        Executor executor = this.f$1;
        EdgeBackGestureHandler$$ExternalSyntheticLambda24 edgeBackGestureHandler$$ExternalSyntheticLambda24 = new EdgeBackGestureHandler$$ExternalSyntheticLambda24();
        edgeBackGestureHandler$$ExternalSyntheticLambda24.f$0 = edgeBackGestureHandler;
        edgeBackGestureHandler$$ExternalSyntheticLambda24.f$1 = z;
        edgeBackGestureHandler$$ExternalSyntheticLambda24.f$2 = str;
        VarHandle.storeStoreFence();
        executor.execute(edgeBackGestureHandler$$ExternalSyntheticLambda24);
    }
}
