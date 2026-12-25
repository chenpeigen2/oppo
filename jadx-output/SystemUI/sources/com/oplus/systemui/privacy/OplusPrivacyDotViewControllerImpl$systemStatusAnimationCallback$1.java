package com.oplus.systemui.privacy;

import androidx.core.animation.Animator;
import com.android.systemui.privacy.PrivacyConfig;
import com.android.systemui.statusbar.events.SystemStatusAnimationCallback;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPrivacyDotViewControllerImpl$systemStatusAnimationCallback$1 implements SystemStatusAnimationCallback {
    public /* synthetic */ OplusPrivacyDotViewControllerImpl this$0;

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final Animator onHidePersistentDot() {
        OplusPrivacyDotViewControllerImplKt.access$dlog("onHidePersistentDot");
        OplusPrivacyDotViewControllerImpl oplusPrivacyDotViewControllerImpl = this.this$0;
        OplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1 oplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1 = new OplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1(6);
        oplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1.f$0 = oplusPrivacyDotViewControllerImpl;
        VarHandle.storeStoreFence();
        oplusPrivacyDotViewControllerImpl.runOnSdThread(oplusPrivacyDotViewControllerImpl$init$1$$ExternalSyntheticLambda1);
        return null;
    }

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public /* bridge */ /* synthetic */ Animator onSystemEventAnimationBegin() {
        return super.onSystemEventAnimationBegin();
    }

    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public /* bridge */ /* synthetic */ Animator onSystemEventAnimationFinish(boolean z) {
        return super.onSystemEventAnimationFinish(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public final Animator onSystemStatusAnimationTransitionToPersistentDot(String str, List list) {
        OplusPrivacyDotViewControllerImplKt.access$dlog("onSystemStatusAnimationTransitionToPersistentDot");
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        int privacyColorRes = PrivacyConfig.Companion.getPrivacyColorRes(list);
        OplusPrivacyDotViewControllerImpl oplusPrivacyDotViewControllerImpl = this.this$0;
        OplusPrivacyDotViewControllerImpl$systemStatusAnimationCallback$1$$ExternalSyntheticLambda0 oplusPrivacyDotViewControllerImpl$systemStatusAnimationCallback$1$$ExternalSyntheticLambda0 = new OplusPrivacyDotViewControllerImpl$systemStatusAnimationCallback$1$$ExternalSyntheticLambda0();
        oplusPrivacyDotViewControllerImpl$systemStatusAnimationCallback$1$$ExternalSyntheticLambda0.f$0 = oplusPrivacyDotViewControllerImpl;
        oplusPrivacyDotViewControllerImpl$systemStatusAnimationCallback$1$$ExternalSyntheticLambda0.f$1 = privacyColorRes;
        oplusPrivacyDotViewControllerImpl$systemStatusAnimationCallback$1$$ExternalSyntheticLambda0.f$2 = str;
        VarHandle.storeStoreFence();
        oplusPrivacyDotViewControllerImpl.runOnSdThread(oplusPrivacyDotViewControllerImpl$systemStatusAnimationCallback$1$$ExternalSyntheticLambda0);
        return null;
    }
}
