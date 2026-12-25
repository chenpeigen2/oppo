package com.oplus.systemui.qs.widget;

import com.android.systemui.R;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSMultiUserSwitch$$ExternalSyntheticLambda1 implements Supplier {
    public /* synthetic */ OplusQSMultiUserSwitch f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        OplusQSMultiUserSwitch oplusQSMultiUserSwitch = this.f$0;
        return Boolean.valueOf(oplusQSMultiUserSwitch.mUserManager.isUserSwitcherEnabled(oplusQSMultiUserSwitch.getResources().getBoolean(R.bool.qs_show_user_switcher_for_single_user)));
    }
}
