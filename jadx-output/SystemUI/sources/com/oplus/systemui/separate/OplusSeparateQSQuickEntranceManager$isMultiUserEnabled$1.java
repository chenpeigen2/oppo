package com.oplus.systemui.separate;

import com.android.systemui.R;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusSeparateQSQuickEntranceManager$isMultiUserEnabled$1 implements Supplier {
    public /* synthetic */ OplusSeparateQSQuickEntranceManager this$0;

    @Override // java.util.function.Supplier
    public final Boolean get() {
        return Boolean.valueOf(this.this$0.userManager.isUserSwitcherEnabled(this.this$0.context.getResources().getBoolean(R.bool.qs_show_user_switcher_for_single_user)));
    }
}
