package com.android.settingslib.users;

import android.view.View;
import com.android.settingslib.RestrictedLockUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CreateUserDialogController$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public /* synthetic */ CreateUserDialogController f$0;
    public /* synthetic */ RestrictedLockUtils.EnforcedAdmin f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CreateUserDialogController createUserDialogController = this.f$0;
        RestrictedLockUtils.sendShowAdminSupportDetailsIntent(createUserDialogController.mActivity, this.f$1);
    }
}
