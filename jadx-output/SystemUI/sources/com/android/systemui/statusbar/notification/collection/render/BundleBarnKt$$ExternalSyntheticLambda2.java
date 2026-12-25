package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleBarnKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ BundleHeaderViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        BundleHeaderViewModel bundleHeaderViewModel = this.f$1;
        expandableNotificationRow.setBundleHeaderViewModel(bundleHeaderViewModel);
        BundleBarnKt$HeaderComposeViewContent$1$1$1$1 bundleBarnKt$HeaderComposeViewContent$1$1$1$1 = new BundleBarnKt$HeaderComposeViewContent$1$1$1$1();
        bundleBarnKt$HeaderComposeViewContent$1$1$1$1.$viewModel = bundleHeaderViewModel;
        bundleBarnKt$HeaderComposeViewContent$1$1$1$1.$row = expandableNotificationRow;
        VarHandle.storeStoreFence();
        expandableNotificationRow.setOnBundleHeaderClickedListener(bundleBarnKt$HeaderComposeViewContent$1$1$1$1);
        BundleBarnKt$HeaderComposeViewContent$lambda$3$lambda$2$lambda$1$$inlined$onDispose$1 bundleBarnKt$HeaderComposeViewContent$lambda$3$lambda$2$lambda$1$$inlined$onDispose$1 = new BundleBarnKt$HeaderComposeViewContent$lambda$3$lambda$2$lambda$1$$inlined$onDispose$1();
        bundleBarnKt$HeaderComposeViewContent$lambda$3$lambda$2$lambda$1$$inlined$onDispose$1.$row$inlined = expandableNotificationRow;
        VarHandle.storeStoreFence();
        return bundleBarnKt$HeaderComposeViewContent$lambda$3$lambda$2$lambda$1$$inlined$onDispose$1;
    }
}
