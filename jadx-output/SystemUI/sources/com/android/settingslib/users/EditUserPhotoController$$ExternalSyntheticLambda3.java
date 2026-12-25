package com.android.settingslib.users;

import android.graphics.Bitmap;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EditUserPhotoController$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ EditUserPhotoController f$0;

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        EditUserPhotoController editUserPhotoController = this.f$0;
        File file = null;
        if (editUserPhotoController.mNewUserPhotoBitmap != null) {
            try {
                File file2 = new File(editUserPhotoController.mImagesDir, "NewUserPhoto.png");
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                editUserPhotoController.mNewUserPhotoBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                file = file2;
            } catch (IOException e) {
                Log.e("EditUserPhotoController", "Cannot create temp file", e);
            }
        }
        editUserPhotoController.mCachedDrawablePath = file.getPath();
    }
}
