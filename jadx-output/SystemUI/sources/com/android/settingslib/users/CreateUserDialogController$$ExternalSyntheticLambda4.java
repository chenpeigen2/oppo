package com.android.settingslib.users;

import android.widget.RadioGroup;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CreateUserDialogController$$ExternalSyntheticLambda4 implements RadioGroup.OnCheckedChangeListener {
    public /* synthetic */ CreateUserDialogController f$0;

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i) {
        CreateUserDialogController createUserDialogController = this.f$0;
        createUserDialogController.mCustomDialogHelper.setButtonEnabled(true);
        createUserDialogController.mIsAdmin = Boolean.valueOf(i == R.id.grant_admin_yes);
    }
}
