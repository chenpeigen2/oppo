package com.android.systemui.notifications.ui.composable.row;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleHeaderKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BundleHeaderViewModel f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                BundleHeaderViewModel bundleHeaderViewModel = this.f$0;
                bundleHeaderViewModel.setState((MutableSceneTransitionLayoutState) this.f$1);
                BundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1 bundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1 = new BundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1(0);
                bundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1.$viewModel$inlined = bundleHeaderViewModel;
                VarHandle.storeStoreFence();
                return bundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1;
            default:
                BundleHeaderViewModel bundleHeaderViewModel2 = this.f$0;
                bundleHeaderViewModel2.setComposeScope((CoroutineScope) this.f$1);
                BundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1 bundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$12 = new BundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$1(1);
                bundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$12.$viewModel$inlined = bundleHeaderViewModel2;
                VarHandle.storeStoreFence();
                return bundleHeaderKt$BundleHeader$lambda$12$lambda$11$$inlined$onDispose$12;
        }
    }
}
