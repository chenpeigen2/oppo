package com.android.systemui.statusbar.notification.collection.render;

import android.content.Context;
import android.view.View;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.NotificationSectionsFeatureManager;
import com.android.systemui.statusbar.notification.OnboardingAffordanceManager;
import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.statusbar.notification.collection.provider.SectionHeaderVisibilityProvider;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeViewManager implements PipelineDumpable {
    private final BundleBarn bundleBarn;
    private final RootNodeController rootController;
    private final NodeSpecBuilder specBuilder;
    private final NotifViewBarn viewBarn;
    private final ShadeViewDiffer viewDiffer;
    private final ShadeViewManager$viewRenderer$1 viewRenderer;

    public ShadeViewManager(Context context, NotificationListContainer notificationListContainer, MediaContainerController mediaContainerController, NotificationSectionsFeatureManager notificationSectionsFeatureManager, SectionHeaderVisibilityProvider sectionHeaderVisibilityProvider, NodeSpecBuilderLogger nodeSpecBuilderLogger, ShadeViewDifferLogger shadeViewDifferLogger, NotifViewBarn notifViewBarn, BundleBarn bundleBarn, OnboardingAffordanceManager onboardingAffordanceManager, OnboardingAffordanceManager onboardingAffordanceManager2) {
        this.viewBarn = notifViewBarn;
        this.bundleBarn = bundleBarn;
        RootNodeController rootNodeController = new RootNodeController(notificationListContainer, new View(context));
        this.rootController = rootNodeController;
        this.specBuilder = new NodeSpecBuilder(mediaContainerController, notificationSectionsFeatureManager, sectionHeaderVisibilityProvider, notifViewBarn, bundleBarn, nodeSpecBuilderLogger, onboardingAffordanceManager, onboardingAffordanceManager2, (OplusNodeSpecBuilderEx) DependencyEx.sDependency.createNewInstance(OplusNodeSpecBuilderEx.class));
        this.viewDiffer = new ShadeViewDiffer(rootNodeController, shadeViewDifferLogger);
        ShadeViewManager$viewRenderer$1 shadeViewManager$viewRenderer$1 = new ShadeViewManager$viewRenderer$1();
        shadeViewManager$viewRenderer$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.viewRenderer = shadeViewManager$viewRenderer$1;
    }

    public final void attach(RenderStageManager renderStageManager) {
        renderStageManager.setViewRenderer(this.viewRenderer);
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump("rootController", this.rootController);
        pipelineDumper.dump("specBuilder", this.specBuilder);
        pipelineDumper.dump("viewDiffer", this.viewDiffer);
        pipelineDumper.dump("bundleBarn", this.bundleBarn);
    }
}
