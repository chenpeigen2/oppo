package com.android.settingslib.avatarpicker;

import android.content.ClipData;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import com.android.settingslib.avatarpicker.AvatarPickerActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AvatarPickerActivity$AvatarAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ AvatarPickerActivity.AvatarAdapter f$0;
    public /* synthetic */ int f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        AvatarPickerActivity.AvatarAdapter avatarAdapter = this.f$0;
        int i = this.f$1;
        AvatarPickerActivity avatarPickerActivity = AvatarPickerActivity.this;
        if (avatarAdapter.mTakePhotoPosition == i && avatarAdapter.mLastSelectedPosition != i) {
            AvatarPhotoController avatarPhotoController = avatarPickerActivity.mAvatarPhotoController;
            avatarPhotoController.getClass();
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE_SECURE");
            Uri uri = avatarPhotoController.mTakePictureUri;
            intent.putExtra("output", uri);
            intent.addFlags(3);
            intent.setClipData(ClipData.newRawUri("output", uri));
            avatarPhotoController.mAvatarUi.mActivity.startActivityForResult(intent, 1002);
        } else if (avatarAdapter.mChoosePhotoPosition != i || avatarAdapter.mLastSelectedPosition == i) {
            int i2 = avatarAdapter.mSelectedPosition;
            if (i2 == i) {
                avatarAdapter.mSelectedPosition = -1;
                avatarAdapter.notifyItemChanged(i);
                avatarPickerActivity.mDoneButton.setEnabled(false);
            } else {
                avatarAdapter.mSelectedPosition = i;
                avatarAdapter.notifyItemChanged(i);
                if (i2 != -1) {
                    avatarAdapter.notifyItemChanged(i2);
                } else {
                    avatarPickerActivity.mDoneButton.setEnabled(true);
                }
            }
        } else {
            AvatarPhotoController avatarPhotoController2 = avatarPickerActivity.mAvatarPhotoController;
            avatarPhotoController2.getClass();
            Intent intent2 = new Intent("android.provider.action.PICK_IMAGES", (Uri) null);
            intent2.setType("image/*");
            avatarPhotoController2.mAvatarUi.mActivity.startActivityForResult(intent2, 1001);
        }
        avatarAdapter.mLastSelectedPosition = i;
    }
}
