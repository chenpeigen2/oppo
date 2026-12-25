package com.android.systemui.statusbar.notification.collection.render;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import com.oplus.channel.client.data.Action;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleBarn$initBundleHeaderView$1$1$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ BundleHeaderViewModel.Factory f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        BundleHeaderViewModel.Factory factory = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-870488072, iIntValue, -1, "com.android.systemui.statusbar.notification.collection.render.BundleBarn.initBundleHeaderView.<anonymous>.<anonymous>.<anonymous> (BundleBarn.kt:141)");
            }
            boolean zChangedInstance = composer.changedInstance(factory);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                BundleBarn$initBundleHeaderView$1$1$1$1$1 bundleBarn$initBundleHeaderView$1$1$1$1$1 = new BundleBarn$initBundleHeaderView$1$1$1$1$1(0, factory, BundleHeaderViewModel.Factory.class, Action.LIFE_CIRCLE_VALUE_CREATE, "create()Lcom/android/systemui/statusbar/notification/row/ui/viewmodel/BundleHeaderViewModel;", 0);
                composer.updateRememberedValue(bundleBarn$initBundleHeaderView$1$1$1$1$1);
                objRememberedValue = bundleBarn$initBundleHeaderView$1$1$1$1$1;
            }
            BundleBarnKt.HeaderComposeViewContent(expandableNotificationRow, (Function0) ((KFunction) objRememberedValue), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
