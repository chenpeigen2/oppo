package com.oplus.systemui.statusbar.notification.customcard.guidetips;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CustomCardGuideTipsViewController$showGuideTips$$inlined$doOnLayout$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ CustomCardGuideTipsViewController this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ViewTreeObserver viewTreeObserver;
        view.removeOnLayoutChangeListener(this);
        SeedlingGuideLightView seedlingGuideLightView = this.this$0.guideView;
        if (seedlingGuideLightView != null) {
            seedlingGuideLightView.setPosition(this.this$0.hotRect);
        }
        View view2 = this.this$0.customRowView;
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this.this$0.layoutChangeListener);
        }
        SeedlingGuideLightView seedlingGuideLightView2 = this.this$0.guideView;
        if (seedlingGuideLightView2 != null) {
            seedlingGuideLightView2.startAnimator();
        }
    }
}
