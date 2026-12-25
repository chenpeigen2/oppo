package com.android.settingslib.users;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.android.settingslib.drawable.CircleFramedDrawable;
import java.io.File;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CreateUserDialogController$$ExternalSyntheticLambda5 implements Callable {
    public /* synthetic */ CreateUserDialogController f$0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        CreateUserDialogController createUserDialogController = this.f$0;
        createUserDialogController.getClass();
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(new File(createUserDialogController.mCachedDrawablePath).getAbsolutePath());
        createUserDialogController.mSavedPhoto = bitmapDecodeFile;
        CircleFramedDrawable circleFramedDrawable = CircleFramedDrawable.getInstance(createUserDialogController.mActivity, bitmapDecodeFile);
        createUserDialogController.mSavedDrawable = circleFramedDrawable;
        return circleFramedDrawable;
    }
}
