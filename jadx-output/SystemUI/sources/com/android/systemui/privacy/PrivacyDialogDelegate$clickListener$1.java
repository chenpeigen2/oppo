package com.android.systemui.privacy;

import android.view.View;
import com.android.systemui.privacy.PrivacyDialogDelegate;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyDialogDelegate$clickListener$1 implements View.OnClickListener {
    public /* synthetic */ Function4 $activityStarter;
    public /* synthetic */ PrivacyDialogDelegate this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag != null) {
            Function4 function4 = this.$activityStarter;
            PrivacyDialogDelegate privacyDialogDelegate = this.this$0;
            PrivacyDialogDelegate.PrivacyElement privacyElement = (PrivacyDialogDelegate.PrivacyElement) tag;
            function4.invoke(privacyElement.getPackageName(), Integer.valueOf(privacyElement.getUserId()), privacyElement.getAttributionTag(), privacyElement.getNavigationIntent());
            QsStatisticUtil.collectQsRivacyIconEvent(privacyDialogDelegate.context, privacyElement.getType().getLogName(), PrivacyDialogController.Companion.getPrivacyPermissionCount(), false);
        }
    }
}
