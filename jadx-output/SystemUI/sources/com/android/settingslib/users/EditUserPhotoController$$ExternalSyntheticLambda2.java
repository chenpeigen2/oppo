package com.android.settingslib.users;

import android.content.res.Resources;
import com.android.internal.util.UserIcons;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EditUserPhotoController$$ExternalSyntheticLambda2 implements Callable {
    public /* synthetic */ EditUserPhotoController f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        EditUserPhotoController editUserPhotoController = this.f$0;
        int i = this.f$1;
        Resources resources = editUserPhotoController.mActivity.getResources();
        return UserIcons.convertToBitmapAtUserIconSize(resources, UserIcons.getDefaultUserIconInColor(resources, i));
    }
}
