package com.android.settingslib.users;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MotionEvent;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class CreateUserActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public CreateUserDialogController mCreateUserDialogController;

    @VisibleForTesting
    Dialog mSetupUserDialog;

    @VisibleForTesting
    public void cancel() {
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        this.mCreateUserDialogController.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.mCreateUserDialogController = new CreateUserDialogController(intent.getStringExtra("file_authority"));
        setContentView(R.layout.activity_create_new_user);
        if (bundle != null) {
            this.mCreateUserDialogController.onRestoreInstanceState(bundle);
        }
        boolean booleanExtra = intent.getBooleanExtra("can_create_admin", false);
        boolean booleanExtra2 = intent.getBooleanExtra("can_edit_user_info", true);
        CreateUserDialogController createUserDialogController = this.mCreateUserDialogController;
        CreateUserActivity$$ExternalSyntheticLambda0 createUserActivity$$ExternalSyntheticLambda0 = new CreateUserActivity$$ExternalSyntheticLambda0();
        createUserActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        CreateUserActivity$$ExternalSyntheticLambda0 createUserActivity$$ExternalSyntheticLambda02 = new CreateUserActivity$$ExternalSyntheticLambda0();
        createUserActivity$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        CreateUserActivity$$ExternalSyntheticLambda2 createUserActivity$$ExternalSyntheticLambda2 = new CreateUserActivity$$ExternalSyntheticLambda2();
        createUserActivity$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        Dialog dialogCreateDialog = createUserDialogController.createDialog(this, createUserActivity$$ExternalSyntheticLambda0, booleanExtra, booleanExtra2, createUserActivity$$ExternalSyntheticLambda02, createUserActivity$$ExternalSyntheticLambda2);
        this.mSetupUserDialog = dialogCreateDialog;
        dialogCreateDialog.show();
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

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cancel();
        return super.onTouchEvent(motionEvent);
    }

    @VisibleForTesting
    public void setSuccessResult(String str, Drawable drawable, String str2, Boolean bool) {
        Intent intent = new Intent(this, (Class<?>) CreateUserActivity.class);
        intent.putExtra("new_user_name", str);
        intent.putExtra("is_admin", bool);
        intent.putExtra("user_icon_path", str2);
        setResult(-1, intent);
        finish();
    }
}
