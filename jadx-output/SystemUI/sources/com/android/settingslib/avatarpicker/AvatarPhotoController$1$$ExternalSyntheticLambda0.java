package com.android.settingslib.avatarpicker;

import com.android.settingslib.avatarpicker.AvatarPhotoController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AvatarPhotoController$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AvatarPhotoController.AnonymousClass1 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        AvatarPhotoController avatarPhotoController = this.f$0.this$0;
        AvatarPickerActivity avatarPickerActivity = avatarPhotoController.mAvatarUi.mActivity;
        if (avatarPickerActivity.isFinishing() || avatarPickerActivity.isDestroyed()) {
            return;
        }
        avatarPhotoController.cropPhoto(avatarPhotoController.mPreCropPictureUri);
    }
}
