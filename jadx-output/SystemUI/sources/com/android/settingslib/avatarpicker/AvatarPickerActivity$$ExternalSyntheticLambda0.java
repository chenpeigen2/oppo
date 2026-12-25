package com.android.settingslib.avatarpicker;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.android.settingslib.avatarpicker.AvatarPickerActivity;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AvatarPickerActivity$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AvatarPickerActivity f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        AvatarPickerActivity avatarPickerActivity = this.f$0;
        switch (i) {
            case 0:
                int i2 = AvatarPickerActivity.$r8$clinit;
                avatarPickerActivity.setResult(0);
                avatarPickerActivity.finish();
                break;
            default:
                AvatarPickerActivity.AvatarAdapter avatarAdapter = avatarPickerActivity.mAdapter;
                AvatarPickerActivity avatarPickerActivity2 = avatarAdapter.this$0;
                int i3 = avatarAdapter.mSelectedPosition - avatarAdapter.mPreselectedImageStartPosition;
                if (avatarAdapter.mPreselectedImages.length() <= 0) {
                    int i4 = avatarAdapter.mUserIconColors[i3];
                    Intent intent = new Intent();
                    intent.putExtra("default_icon_tint_color", i4);
                    avatarPickerActivity2.setResult(-1, intent);
                    avatarPickerActivity2.finish();
                    break;
                } else {
                    int resourceId = avatarAdapter.mPreselectedImages.getResourceId(i3, -1);
                    if (resourceId == -1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("Preselected avatar images must be resources.");
                        break;
                    } else {
                        Uri uriBuild = new Uri.Builder().scheme("android.resource").authority(avatarPickerActivity2.getResources().getResourcePackageName(resourceId)).appendPath(avatarPickerActivity2.getResources().getResourceTypeName(resourceId)).appendPath(avatarPickerActivity2.getResources().getResourceEntryName(resourceId)).build();
                        Intent intent2 = new Intent();
                        intent2.setData(uriBuild);
                        avatarPickerActivity2.setResult(-1, intent2);
                        avatarPickerActivity2.finish();
                        break;
                    }
                }
        }
    }
}
