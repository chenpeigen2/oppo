package com.android.systemui.qs;

import android.content.Context;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.LifecycleOwner;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import com.android.systemui.util.LargeScreenUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSUtils {
    public static final QSUtils INSTANCE = new QSUtils();
    public static boolean headsetConnected;

    public static final boolean getHeadsetConnected() {
        return headsetConnected;
    }

    public static /* synthetic */ void getHeadsetConnected$annotations() {
    }

    public static final int getQsHeaderSystemIconsAreaHeight(Context context) {
        if (LargeScreenUtils.shouldUseLargeScreenShadeHeader(context.getResources())) {
            return 0;
        }
        return SystemBarUtils.getQuickQsOffsetHeight(context);
    }

    public static final void setFooterActionsViewContent(ComposeView composeView, FooterActionsViewModel footerActionsViewModel, LifecycleOwner lifecycleOwner) {
        QSUtils$$ExternalSyntheticLambda0 qSUtils$$ExternalSyntheticLambda0 = new QSUtils$$ExternalSyntheticLambda0();
        qSUtils$$ExternalSyntheticLambda0.f$0 = lifecycleOwner;
        qSUtils$$ExternalSyntheticLambda0.f$1 = footerActionsViewModel;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-416510701, true, qSUtils$$ExternalSyntheticLambda0));
    }

    public static final void setHeadsetConnected(boolean z) {
        headsetConnected = z;
    }
}
