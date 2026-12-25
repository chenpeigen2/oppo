package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleHeaderKt$$ExternalSyntheticLambda7 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BundleHeaderViewModel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                BundleHeaderViewModel bundleHeaderViewModel = this.f$0;
                ContentScope contentScope = (ContentScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changed(contentScope) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-860876447, iIntValue, -1, "com.android.systemui.notifications.ui.composable.row.BundleHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BundleHeader.kt:159)");
                    }
                    BundleHeaderKt.BundleHeaderContent(contentScope, bundleHeaderViewModel, true, null, composer, (iIntValue & 14) | 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                BundleHeaderViewModel bundleHeaderViewModel2 = this.f$0;
                ContentScope contentScope2 = (ContentScope) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= composer2.changed(contentScope2) ? 4 : 2;
                }
                if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(864532362, iIntValue2, -1, "com.android.systemui.notifications.ui.composable.row.BundleHeader.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BundleHeader.kt:162)");
                    }
                    BundleHeaderKt.BundleHeaderContent(contentScope2, bundleHeaderViewModel2, false, null, composer2, (iIntValue2 & 14) | 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
