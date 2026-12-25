package com.android.systemui.shade;

import com.android.systemui.R;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationShadeWindowViewController$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationShadeWindowViewController f$0;

    public /* synthetic */ NotificationShadeWindowViewController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        NotificationShadeWindowViewController notificationShadeWindowViewController = this.f$0;
        switch (i) {
            case 0:
                notificationShadeWindowViewController.mIsOcclusionTransitionRunning = ((TransitionStep) obj).getTransitionState() == TransitionState.RUNNING;
                break;
            case 1:
                notificationShadeWindowViewController.setExpandAnimationRunning(((Boolean) obj).booleanValue());
                break;
            case 2:
                notificationShadeWindowViewController.setBrightnessMirrorShowingForDepth(((Boolean) obj).booleanValue());
                break;
            case 3:
                ((NotificationPanelUnfoldAnimationController) obj).setup(notificationShadeWindowViewController.mView);
                break;
            case 4:
                ((UnfoldTransitionProgressProvider) obj).addCallback(notificationShadeWindowViewController.mDisableSubpixelTextTransitionListener);
                break;
            default:
                GlanceableHubContainerController glanceableHubContainerController = notificationShadeWindowViewController.mGlanceableHubContainerController;
                NotificationShadeWindowView notificationShadeWindowView = notificationShadeWindowViewController.mView;
                if (!((Boolean) obj).booleanValue()) {
                    glanceableHubContainerController.disposeView();
                    break;
                } else {
                    notificationShadeWindowView.addView(glanceableHubContainerController.initView(notificationShadeWindowView.getContext()), notificationShadeWindowView.indexOfChild(notificationShadeWindowView.findViewById(R.id.communal_ui_stub)));
                    break;
                }
        }
    }
}
