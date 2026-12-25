package com.android.systemui.keyguard.ui.view.layout.sections;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SmartspaceSection$smartspaceVisibilityListener$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ SmartspaceSection this$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view = this.this$0.smartspaceView;
        if (view != null) {
            SmartspaceSection smartspaceSection = this.this$0;
            int visibility = view.getVisibility();
            if (smartspaceSection.pastVisibility != visibility) {
                smartspaceSection.keyguardSmartspaceInteractor.setBcSmartspaceVisibility(visibility);
                smartspaceSection.pastVisibility = visibility;
            }
        }
    }
}
