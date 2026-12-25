package com.oplus.systemui.shutdown;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.airbnb.lottie.LottieAnimationView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OpAssistNavigationDialog$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ OpAssistNavigationDialog f$0;
    public /* synthetic */ LottieAnimationView f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        OpAssistNavigationDialog opAssistNavigationDialog = this.f$0;
        LottieAnimationView lottieAnimationView = this.f$1;
        int i = this.f$2;
        if (lottieAnimationView.getHeight() <= opAssistNavigationDialog.mCardBottom.getHeight()) {
            return;
        }
        lottieAnimationView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.systemui.shutdown.OpAssistNavigationDialog.4
            public final /* synthetic */ int val$radius;

            public AnonymousClass4(int i2) {
                i = i2;
            }

            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), OpAssistNavigationDialog.this.mCardBottom.getHeight(), i);
            }
        });
        lottieAnimationView.setClipToOutline(true);
    }
}
