package com.android.settingslib.users;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import com.android.settingslib.drawable.CircleFramedDrawable;
import com.android.settingslib.utils.ThreadUtils;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.io.File;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EditUserPhotoController {
    public final Activity mActivity;
    public final ActivityStarter mActivityStarter;
    public String mCachedDrawablePath;
    public final ListeningExecutorService mExecutorService;
    public final String mFileAuthority;
    public final ImageView mImageView;
    public final File mImagesDir;
    public Bitmap mNewUserPhotoBitmap;
    public Drawable mNewUserPhotoDrawable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.users.EditUserPhotoController$1, reason: invalid class name */
    public final class AnonymousClass1 implements FutureCallback {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ EditUserPhotoController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        private final void onFailure$com$android$settingslib$users$EditUserPhotoController$2(Throwable th) {
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onFailure(Throwable th) {
            switch (this.$r8$classId) {
                case 0:
                    Log.e("EditUserPhotoController", "Error processing default icon", th);
                    break;
            }
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onSuccess(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    EditUserPhotoController.m5377$$Nest$monPhotoProcessed(this.this$0, (Bitmap) obj);
                    break;
                default:
                    EditUserPhotoController.m5377$$Nest$monPhotoProcessed(this.this$0, (Bitmap) obj);
                    break;
            }
        }
    }

    /* renamed from: -$$Nest$monPhotoProcessed, reason: not valid java name */
    public static void m5377$$Nest$monPhotoProcessed(EditUserPhotoController editUserPhotoController, Bitmap bitmap) {
        if (bitmap == null) {
            editUserPhotoController.getClass();
            return;
        }
        editUserPhotoController.mNewUserPhotoBitmap = bitmap;
        ListeningExecutorService listeningExecutorService = editUserPhotoController.mExecutorService;
        EditUserPhotoController$$ExternalSyntheticLambda3 editUserPhotoController$$ExternalSyntheticLambda3 = new EditUserPhotoController$$ExternalSyntheticLambda3();
        editUserPhotoController$$ExternalSyntheticLambda3.f$0 = editUserPhotoController;
        VarHandle.storeStoreFence();
        ((MoreExecutors.ListeningDecorator) listeningExecutorService).submit((Runnable) editUserPhotoController$$ExternalSyntheticLambda3);
        CircleFramedDrawable circleFramedDrawable = CircleFramedDrawable.getInstance(editUserPhotoController.mImageView.getContext(), editUserPhotoController.mNewUserPhotoBitmap);
        editUserPhotoController.mNewUserPhotoDrawable = circleFramedDrawable;
        editUserPhotoController.mImageView.setImageDrawable(circleFramedDrawable);
    }

    public EditUserPhotoController(Activity activity, ActivityStarter activityStarter, ImageView imageView, Bitmap bitmap, CircleFramedDrawable circleFramedDrawable, String str, boolean z) {
        this.mActivity = activity;
        this.mActivityStarter = activityStarter;
        this.mFileAuthority = str;
        File file = new File(activity.getCacheDir(), "multi_user");
        this.mImagesDir = file;
        file.mkdir();
        this.mImageView = imageView;
        EditUserPhotoController$$ExternalSyntheticLambda0 editUserPhotoController$$ExternalSyntheticLambda0 = new EditUserPhotoController$$ExternalSyntheticLambda0();
        editUserPhotoController$$ExternalSyntheticLambda0.f$0 = this;
        editUserPhotoController$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        imageView.setOnClickListener(editUserPhotoController$$ExternalSyntheticLambda0);
        this.mNewUserPhotoBitmap = bitmap;
        this.mNewUserPhotoDrawable = circleFramedDrawable;
        this.mExecutorService = ThreadUtils.getBackgroundExecutor();
    }

    public String getCachedDrawablePath() {
        return this.mCachedDrawablePath;
    }

    public Drawable getNewUserPhotoDrawable() {
        return this.mNewUserPhotoDrawable;
    }
}
