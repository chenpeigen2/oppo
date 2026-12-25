package com.android.systemui.navigationbar.gestural;

import android.util.Log;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda30 implements Runnable {
    public /* synthetic */ EdgeBackGestureHandler f$0;
    public /* synthetic */ BackGestureTfClassifierProvider f$1;
    public /* synthetic */ Map f$2;
    public /* synthetic */ float f$3;

    @Override // java.lang.Runnable
    public final void run() {
        EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
        BackGestureTfClassifierProvider backGestureTfClassifierProvider = this.f$1;
        float f = this.f$3;
        edgeBackGestureHandler.mUiThreadContext.isCurrentThread();
        edgeBackGestureHandler.mMLModelIsLoading = false;
        if (!edgeBackGestureHandler.mUseMLModel) {
            Log.d("EdgeBackGestureHandler", "Model finished loading but isn't needed.");
        } else {
            edgeBackGestureHandler.mBackGestureTfClassifierProvider = backGestureTfClassifierProvider;
            edgeBackGestureHandler.mMLModelThreshold = f;
        }
    }
}
