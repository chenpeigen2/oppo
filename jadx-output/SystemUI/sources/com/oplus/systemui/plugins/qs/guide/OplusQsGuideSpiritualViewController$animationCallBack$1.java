package com.oplus.systemui.plugins.qs.guide;

import android.os.Handler;
import com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualView;
import com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualViewController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsGuideSpiritualViewController$animationCallBack$1 implements OplusQsGuideSpiritualView.AnimationCallBack {
    public /* synthetic */ OplusQsGuideSpiritualViewController this$0;

    @Override // com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualView.AnimationCallBack
    public final void onAnimationCancel(OplusQsGuideSpiritualView.AnimationType animationType) {
        OplusQsGuideSpiritualViewController oplusQsGuideSpiritualViewController = this.this$0;
        Handler handler = oplusQsGuideSpiritualViewController.handler;
        OplusQsGuideSpiritualViewController.AnonymousClass1 anonymousClass1 = new OplusQsGuideSpiritualViewController.AnonymousClass1(1);
        anonymousClass1.$animationType = animationType;
        anonymousClass1.this$0 = oplusQsGuideSpiritualViewController;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualView.AnimationCallBack
    public final void onAnimationEnd(OplusQsGuideSpiritualView.AnimationType animationType) {
        OplusQsGuideSpiritualViewController oplusQsGuideSpiritualViewController = this.this$0;
        Handler handler = oplusQsGuideSpiritualViewController.handler;
        OplusQsGuideSpiritualViewController.AnonymousClass1 anonymousClass1 = new OplusQsGuideSpiritualViewController.AnonymousClass1(2);
        anonymousClass1.$animationType = animationType;
        anonymousClass1.this$0 = oplusQsGuideSpiritualViewController;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.oplus.systemui.plugins.qs.guide.OplusQsGuideSpiritualView.AnimationCallBack
    public final void onAnimationStart(OplusQsGuideSpiritualView.AnimationType animationType) {
        OplusQsGuideSpiritualViewController oplusQsGuideSpiritualViewController = this.this$0;
        Handler handler = oplusQsGuideSpiritualViewController.handler;
        OplusQsGuideSpiritualViewController.AnonymousClass1 anonymousClass1 = new OplusQsGuideSpiritualViewController.AnonymousClass1(3);
        anonymousClass1.$animationType = animationType;
        anonymousClass1.this$0 = oplusQsGuideSpiritualViewController;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }
}
