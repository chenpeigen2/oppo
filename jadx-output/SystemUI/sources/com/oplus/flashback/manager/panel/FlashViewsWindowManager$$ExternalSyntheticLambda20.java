package com.oplus.flashback.manager.panel;

import android.view.View;
import com.oplus.flashback.animation.IOnAnimationEnd;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashViewsWindowManager$$ExternalSyntheticLambda20 implements IOnAnimationEnd {
    public /* synthetic */ FlashViewsWindowManager f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ View f$2;

    @Override // com.oplus.flashback.animation.IOnAnimationEnd
    public final void onAnimationEnd() {
        FlashViewsWindowManager flashViewsWindowManager = this.f$0;
        boolean z = this.f$1;
        View view = this.f$2;
        if (z && flashViewsWindowManager.mDragViewHelper.isDragging) {
            view.setVisibility(4);
        }
    }
}
