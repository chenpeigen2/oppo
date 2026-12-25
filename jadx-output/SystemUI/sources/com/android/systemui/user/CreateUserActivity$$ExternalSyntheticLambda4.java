package com.android.systemui.user;

import android.content.Intent;
import com.android.systemui.plugins.ActivityStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CreateUserActivity$$ExternalSyntheticLambda4 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ CreateUserActivity f$0;
    public /* synthetic */ Intent f$1;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        CreateUserActivity createUserActivity = this.f$0;
        Intent intent = this.f$1;
        createUserActivity.mCreateUserDialogController.mWaitingForActivityResult = true;
        createUserActivity.startActivityForResult(intent, 1004);
        return true;
    }
}
