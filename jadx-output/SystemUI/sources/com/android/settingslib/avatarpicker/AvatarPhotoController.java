package com.android.settingslib.avatarpicker;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.android.settingslib.internal.resource.InternalResLoader;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.transition.ShellContinuousTransitionController;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AvatarPhotoController {
    public AvatarUiImpl mAvatarUi;
    public ContextInjectorImpl mContextInjector;
    public Uri mCropPictureUri;
    public File mImagesDir;
    public int mPhotoSize;
    public Uri mPreCropPictureUri;
    public Uri mTakePictureUri;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.avatarpicker.AvatarPhotoController$1, reason: invalid class name */
    public final class AnonymousClass1 implements FutureCallback {
        public /* synthetic */ AvatarPhotoController this$0;
        public /* synthetic */ boolean val$delayBeforeCrop;

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onFailure(Throwable th) {
            Log.e("AvatarPhotoController", "Error performing copy-and-crop", th);
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onSuccess(Object obj) {
            if (((Uri) obj) == null) {
                return;
            }
            AvatarPhotoController$1$$ExternalSyntheticLambda0 avatarPhotoController$1$$ExternalSyntheticLambda0 = new AvatarPhotoController$1$$ExternalSyntheticLambda0();
            avatarPhotoController$1$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            if (this.val$delayBeforeCrop) {
                this.this$0.mContextInjector.getContext().getMainThreadHandler().postDelayed(avatarPhotoController$1$$ExternalSyntheticLambda0, 150L);
            } else {
                avatarPhotoController$1$$ExternalSyntheticLambda0.run();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.avatarpicker.AvatarPhotoController$2, reason: invalid class name */
    public final class AnonymousClass2 implements FutureCallback {
        public /* synthetic */ AvatarPhotoController this$0;

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onFailure(Throwable th) {
            Log.e("AvatarPhotoController", "Error performing internal crop", th);
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onSuccess(Object obj) {
            if (((Bitmap) obj) != null) {
                AvatarPhotoController avatarPhotoController = this.this$0;
                AvatarUiImpl avatarUiImpl = avatarPhotoController.mAvatarUi;
                Uri uri = avatarPhotoController.mCropPictureUri;
                AvatarPickerActivity avatarPickerActivity = avatarUiImpl.mActivity;
                Intent intent = new Intent();
                intent.setData(uri);
                avatarPickerActivity.setResult(-1, intent);
                avatarPickerActivity.finish();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AvatarUi {
        int getPhotoSize();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AvatarUiImpl implements AvatarUi {
        public AvatarPickerActivity mActivity;

        @Override // com.android.settingslib.avatarpicker.AvatarPhotoController.AvatarUi
        public int getPhotoSize() {
            AvatarPickerActivity avatarPickerActivity = this.mActivity;
            return avatarPickerActivity.getResources().getDimensionPixelSize(((Integer) InternalResLoader.getInternalResId(avatarPickerActivity, "com.android.internal.R.dimen.user_icon_size")).intValue());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ContextInjector {
        File getCacheDir();

        ContentResolver getContentResolver();

        Context getContext();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ContextInjectorImpl implements ContextInjector {
        public AvatarPickerActivity mContext;
        public String mFileAuthority;

        public final Uri createTempImageUri(String str, File file, boolean z) {
            File file2 = new File(file, str);
            if (z) {
                file2.delete();
            }
            return FileProvider.getUriForFile(this.mContext, this.mFileAuthority, file2);
        }

        @Override // com.android.settingslib.avatarpicker.AvatarPhotoController.ContextInjector
        public File getCacheDir() {
            return this.mContext.getCacheDir();
        }

        @Override // com.android.settingslib.avatarpicker.AvatarPhotoController.ContextInjector
        public ContentResolver getContentResolver() {
            return this.mContext.getContentResolver();
        }

        @Override // com.android.settingslib.avatarpicker.AvatarPhotoController.ContextInjector
        public Context getContext() {
            return this.mContext;
        }
    }

    public final void copyAndCropPhoto(boolean z, Uri uri) {
        ListeningExecutorService backgroundExecutor = ThreadUtils.getBackgroundExecutor();
        AvatarPhotoController$$ExternalSyntheticLambda0 avatarPhotoController$$ExternalSyntheticLambda0 = new AvatarPhotoController$$ExternalSyntheticLambda0(0);
        avatarPhotoController$$ExternalSyntheticLambda0.f$0 = this;
        avatarPhotoController$$ExternalSyntheticLambda0.f$1 = uri;
        VarHandle.storeStoreFence();
        ListenableFuture listenableFutureSubmit = ((MoreExecutors.ListeningDecorator) backgroundExecutor).submit((Callable) avatarPhotoController$$ExternalSyntheticLambda0);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$delayBeforeCrop = z;
        VarHandle.storeStoreFence();
        Futures.addCallback(listenableFutureSubmit, anonymousClass1, this.mContextInjector.getContext().getMainExecutor());
    }

    public final void cropPhoto(Uri uri) {
        Intent intent = new Intent("com.android.camera.action.CROP");
        intent.setDataAndType(uri, "image/*");
        Uri uri2 = this.mCropPictureUri;
        intent.putExtra("output", uri2);
        intent.addFlags(3);
        intent.setClipData(ClipData.newRawUri("output", uri2));
        intent.putExtra("crop", "true");
        intent.putExtra(SurfaceAnimValueHolder.PROPERTY_SCALE, true);
        intent.putExtra("scaleUpIfNeeded", true);
        intent.putExtra("aspectX", 1);
        intent.putExtra("aspectY", 1);
        int i = this.mPhotoSize;
        intent.putExtra("outputX", i);
        intent.putExtra("outputY", i);
        try {
            StrictMode.disableDeathOnFileUriExposure();
            AvatarPickerActivity avatarPickerActivity = this.mAvatarUi.mActivity;
            List<ResolveInfo> listQueryIntentActivities = avatarPickerActivity.getPackageManager().queryIntentActivities(intent, ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE);
            boolean z = false;
            if (listQueryIntentActivities.isEmpty()) {
                Log.w("AvatarPhotoController", "No system package activity could be found for code 1003");
            } else {
                intent.setPackage(listQueryIntentActivities.get(0).activityInfo.packageName);
                avatarPickerActivity.startActivityForResult(intent, 1003);
                z = true;
            }
            if (z) {
                return;
            }
            StrictMode.enableDeathOnFileUriExposure();
            ListeningExecutorService backgroundExecutor = ThreadUtils.getBackgroundExecutor();
            AvatarPhotoController$$ExternalSyntheticLambda0 avatarPhotoController$$ExternalSyntheticLambda0 = new AvatarPhotoController$$ExternalSyntheticLambda0(1);
            avatarPhotoController$$ExternalSyntheticLambda0.f$0 = this;
            avatarPhotoController$$ExternalSyntheticLambda0.f$1 = uri;
            VarHandle.storeStoreFence();
            ListenableFuture listenableFutureSubmit = ((MoreExecutors.ListeningDecorator) backgroundExecutor).submit((Callable) avatarPhotoController$$ExternalSyntheticLambda0);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            Futures.addCallback(listenableFutureSubmit, anonymousClass2, this.mContextInjector.getContext().getMainExecutor());
        } finally {
            StrictMode.enableDeathOnFileUriExposure();
        }
    }
}
