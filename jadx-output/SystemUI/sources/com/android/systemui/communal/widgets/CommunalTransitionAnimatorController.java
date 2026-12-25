package com.android.systemui.communal.widgets;

import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DelegateTransitionAnimatorController;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalTransitionAnimatorController extends DelegateTransitionAnimatorController {
    private final Optional<CentralSurfaces> centralSurfaces;
    private final CommunalSceneInteractor communalSceneInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        CommunalTransitionAnimatorController create(ActivityTransitionAnimator.Controller controller);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.widgets.CommunalTransitionAnimatorController$onTransitionAnimationStart$1, reason: invalid class name */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ CommunalTransitionAnimatorController this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            CommunalSceneInteractor.snapToScene$default(this.this$0.communalSceneInteractor, CommunalScenes.Blank, "CommunalTransitionAnimatorController", ActivityTransitionAnimator.TIMINGS.getTotalDuration(), null, 8);
        }
    }

    public CommunalTransitionAnimatorController(ActivityTransitionAnimator.Controller controller, Optional<CentralSurfaces> optional, CommunalSceneInteractor communalSceneInteractor) {
        super(controller);
        this.centralSurfaces = optional;
        this.communalSceneInteractor = communalSceneInteractor;
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onIntentStarted(boolean z) {
        if (!z) {
            this.communalSceneInteractor.setIsLaunchingWidget(false);
        }
        getDelegate().onIntentStarted(z);
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public void onTransitionAnimationCancelled(Boolean bool) {
        this.communalSceneInteractor.setIsLaunchingWidget(false);
        getDelegate().onTransitionAnimationCancelled(bool);
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        this.communalSceneInteractor.setIsLaunchingWidget(false);
        getDelegate().onTransitionAnimationEnd(z);
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        getDelegate().onTransitionAnimationStart(z);
        Optional<CentralSurfaces> optional = this.centralSurfaces;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(anonymousClass1);
    }
}
