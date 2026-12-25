package com.coui.appcompat.animation.rt;

import android.view.View;
import com.coui.appcompat.poplist.RoundFrameLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RtViewWrites$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ View f$0;
    public /* synthetic */ RoundFrameLayout f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f$0;
        RoundFrameLayout roundFrameLayout = this.f$1;
        float f = this.f$2;
        float f2 = this.f$3;
        if (view.isAttachedToWindow()) {
            roundFrameLayout.updateBlurCornerRadiusInternal(f, f2, true);
        }
    }
}
