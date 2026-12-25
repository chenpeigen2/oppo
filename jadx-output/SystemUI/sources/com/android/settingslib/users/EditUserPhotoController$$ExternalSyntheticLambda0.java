package com.android.settingslib.users;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EditUserPhotoController$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ EditUserPhotoController f$0;
    public /* synthetic */ boolean f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditUserPhotoController editUserPhotoController = this.f$0;
        boolean z = this.f$1;
        Intent intent = new Intent("com.android.avatarpicker.FULL_SCREEN_ACTIVITY");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.putExtra("is_user_new", z);
        Activity activity = editUserPhotoController.mActivity;
        intent.setClassName(activity.getString(R.string.config_avatar_picker_package), activity.getString(R.string.config_avatar_picker_class));
        intent.putExtra("file_authority", editUserPhotoController.mFileAuthority);
        editUserPhotoController.mActivityStarter.startActivityForResult(intent);
    }
}
