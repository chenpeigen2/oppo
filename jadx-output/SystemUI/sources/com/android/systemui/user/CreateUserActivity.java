package com.android.systemui.user;

import android.app.Activity;
import android.app.Dialog;
import android.app.IActivityManager;
import android.content.Intent;
import android.os.Bundle;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.oplus.IntentUtils;
import com.android.settingslib.users.CreateUserDialogController;
import com.android.systemui.R;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class CreateUserActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final IActivityManager mActivityManager;
    public final ActivityStarter mActivityStarter;
    public final CreateUserActivity$$ExternalSyntheticLambda3 mBackCallback;
    public final CreateUserDialogController mCreateUserDialogController;
    public Dialog mSetupUserDialog;
    public final UserCreator mUserCreator;

    public CreateUserActivity(UserCreator userCreator, CreateUserDialogController createUserDialogController, IActivityManager iActivityManager, ActivityStarter activityStarter, UiEventLogger uiEventLogger) {
        CreateUserActivity$$ExternalSyntheticLambda3 createUserActivity$$ExternalSyntheticLambda3 = new CreateUserActivity$$ExternalSyntheticLambda3();
        createUserActivity$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBackCallback = createUserActivity$$ExternalSyntheticLambda3;
        this.mUserCreator = userCreator;
        this.mCreateUserDialogController = createUserDialogController;
        this.mActivityManager = iActivityManager;
        this.mActivityStarter = activityStarter;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.mCreateUserDialogController.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        Dialog dialog = this.mSetupUserDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setShowWhenLocked(true);
        setContentView(R.layout.activity_create_new_user);
        if (bundle != null) {
            this.mCreateUserDialogController.onRestoreInstanceState(bundle);
        }
        getString(R.string.user_new_user_name);
        boolean booleanExtra = IntentUtils.getBooleanExtra("extra_is_keyguard_showing", getIntent(), true);
        CreateUserActivity$$ExternalSyntheticLambda0 createUserActivity$$ExternalSyntheticLambda0 = new CreateUserActivity$$ExternalSyntheticLambda0();
        createUserActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        UserCreator userCreator = this.mUserCreator;
        boolean z = userCreator.canCreateAdminUser() && userCreator.isUserAdmin() && !booleanExtra;
        CreateUserActivity$$ExternalSyntheticLambda0 createUserActivity$$ExternalSyntheticLambda02 = new CreateUserActivity$$ExternalSyntheticLambda0();
        createUserActivity$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        CreateUserActivity$$ExternalSyntheticLambda2 createUserActivity$$ExternalSyntheticLambda2 = new CreateUserActivity$$ExternalSyntheticLambda2(0);
        createUserActivity$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        Dialog dialogCreateDialog = this.mCreateUserDialogController.createDialog(this, createUserActivity$$ExternalSyntheticLambda0, z, true, createUserActivity$$ExternalSyntheticLambda02, createUserActivity$$ExternalSyntheticLambda2);
        this.mSetupUserDialog = dialogCreateDialog;
        dialogCreateDialog.show();
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.mBackCallback);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.mBackCallback);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        Dialog dialog;
        super.onRestoreInstanceState(bundle);
        Bundle bundle2 = bundle.getBundle("create_user_dialog_state");
        if (bundle2 == null || (dialog = this.mSetupUserDialog) == null) {
            return;
        }
        dialog.onRestoreInstanceState(bundle2);
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        Dialog dialog = this.mSetupUserDialog;
        if (dialog != null && dialog.isShowing()) {
            bundle.putBundle("create_user_dialog_state", this.mSetupUserDialog.onSaveInstanceState());
        }
        this.mCreateUserDialogController.onSaveInstanceState(bundle);
        super.onSaveInstanceState(bundle);
    }
}
