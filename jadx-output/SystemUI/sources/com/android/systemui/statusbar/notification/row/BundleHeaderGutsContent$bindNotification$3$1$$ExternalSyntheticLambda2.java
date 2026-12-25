package com.android.systemui.statusbar.notification.row;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ BundleHeaderGutsViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BundleHeaderGutsViewModel bundleHeaderGutsViewModel = this.f$0;
        BundleHeaderGutsContent$$ExternalSyntheticLambda1 bundleHeaderGutsContent$$ExternalSyntheticLambda1 = new BundleHeaderGutsContent$$ExternalSyntheticLambda1(1);
        bundleHeaderGutsContent$$ExternalSyntheticLambda1.f$0 = bundleHeaderGutsViewModel;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onLongClick((SemanticsPropertyReceiver) obj, null, bundleHeaderGutsContent$$ExternalSyntheticLambda1);
        return Unit.INSTANCE;
    }
}
