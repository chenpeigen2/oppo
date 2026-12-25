package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Trace;
import com.android.systemui.DependencyEx;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.wallpaper.PubResource;
import com.oplusos.keyguard.utils.FileUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PictorialWallpaperLoader {
    public boolean mIsForceUpdate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class HolderInnerClass {
        public static final PictorialWallpaperLoader INSTANCE;

        static {
            PictorialWallpaperLoader pictorialWallpaperLoader = new PictorialWallpaperLoader();
            pictorialWallpaperLoader.mIsForceUpdate = true;
            INSTANCE = pictorialWallpaperLoader;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WallpaperALTask implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public Context mContext;
        public WallpaperLoadListener mListener;
        public WallpaperLoadRequest mRequest;
        public /* synthetic */ PictorialWallpaperLoader this$0;

        public /* synthetic */ WallpaperALTask(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            switch (this.$r8$classId) {
                case 0:
                    Trace.traceBegin(8L, "WallpaperALTask");
                    PictorialWallpaperLoader pictorialWallpaperLoader = this.this$0;
                    Context context = this.mContext;
                    WallpaperLoadRequest wallpaperLoadRequest = this.mRequest;
                    pictorialWallpaperLoader.getClass();
                    this.mListener.onLoadWallpaperFinished(this.mRequest, PictorialWallpaperLoader.processLoadWallpaperRequest(context, wallpaperLoadRequest));
                    Trace.traceEnd(8L);
                    break;
                default:
                    Trace.traceBegin(8L, "WallpaperWelcomeTask");
                    Context context2 = this.mContext;
                    BitmapDrawable bitmapDrawable = null;
                    if (this.mRequest != null) {
                        KgdLogUtil.i("PictorialWallpaperLoader", "processLoadWallpaperWelcomeReq");
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        WallpaperLoadRequest.getWelcomeWallpaper(options);
                        int i = options.outWidth;
                        int i2 = options.outHeight;
                        Bitmap bitmapFetchOneFromRecycleBin = PubResource.fetchOneFromRecycleBin();
                        if (bitmapFetchOneFromRecycleBin != null && bitmapFetchOneFromRecycleBin.getWidth() >= i && bitmapFetchOneFromRecycleBin.getHeight() >= i2) {
                            options.inMutable = true;
                            options.inBitmap = bitmapFetchOneFromRecycleBin;
                        }
                        options.inJustDecodeBounds = false;
                        Bitmap welcomeWallpaper = WallpaperLoadRequest.getWelcomeWallpaper(options);
                        if (welcomeWallpaper != null) {
                            KgdLogUtil.i("PictorialWallpaperLoader", "processLoadWallpaperReq,src is not null!");
                            bitmapDrawable = new BitmapDrawable(context2.getResources(), welcomeWallpaper);
                        }
                    }
                    this.mListener.onLoadWallpaperFinished(this.mRequest, bitmapDrawable);
                    Trace.traceEnd(8L);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface WallpaperLoadListener {
        void onLoadWallpaperFinished(WallpaperLoadRequest wallpaperLoadRequest, Drawable drawable);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WallpaperLoadRequest {
        public boolean mSync;
        public Uri mUri;
        public ParcelFileDescriptor mWallPFD;
        public PictorialWallpaperInfo mWallpaperInfo;

        public static Bitmap getWelcomeWallpaper(BitmapFactory.Options options) {
            Bitmap bitmapFromFile;
            Resources pictorialResources = ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).getPictorialResources();
            if (pictorialResources == null || (bitmapFromFile = FileUtils.getBitmapFromFile(pictorialResources, ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).getWelcomeResourcesId(), options)) == null) {
                return null;
            }
            return bitmapFromFile.copy(Bitmap.Config.RGB_565, true);
        }

        public String getCacheKey() {
            FlavorOneFeatureOption.INSTANCE.getClass();
            if (FlavorOneFeatureOption.isFlavorOneDevice()) {
                KeyguardFeatureOption.INSTANCE.getClass();
                if (KeyguardFeatureOption.isSupportOtherPictorial) {
                    PictorialWallpaperInfo pictorialWallpaperInfo = this.mWallpaperInfo;
                    return pictorialWallpaperInfo != null ? pictorialWallpaperInfo.getFilePath() : "null";
                }
            }
            Uri uri = this.mUri;
            return uri == null ? "null" : uri.toString();
        }

        public ParcelFileDescriptor getParcelFileDescriptor() {
            return this.mWallPFD;
        }

        public PictorialWallpaperInfo getPictorialWallpaperInfo() {
            return this.mWallpaperInfo;
        }

        public Uri getUri() {
            return this.mUri;
        }

        public WallpaperLoadRequest setGauss(boolean z) {
            return this;
        }

        public WallpaperLoadRequest setPictorialWallpaperInfo(PictorialWallpaperInfo pictorialWallpaperInfo) {
            this.mWallpaperInfo = pictorialWallpaperInfo;
            return this;
        }

        public WallpaperLoadRequest setSync(boolean z) {
            this.mSync = z;
            return this;
        }

        public WallpaperLoadRequest setUri(Uri uri) {
            this.mUri = uri;
            return this;
        }

        public WallpaperLoadRequest setWallPFD(ParcelFileDescriptor parcelFileDescriptor) {
            this.mWallPFD = parcelFileDescriptor;
            return this;
        }
    }

    public static PictorialWallpaperLoader getInstance() {
        return HolderInnerClass.INSTANCE;
    }

    public static Drawable loadWallpaperSync(Context context, PictorialWallpaperInfo pictorialWallpaperInfo, ParcelFileDescriptor parcelFileDescriptor, boolean z) {
        if (context == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("why context is null? why? why? check it quickly!");
            return null;
        }
        if (pictorialWallpaperInfo == null) {
            return null;
        }
        return processLoadWallpaperRequest(context, new WallpaperLoadRequest().setGauss(z).setSync(true).setWallPFD(parcelFileDescriptor).setPictorialWallpaperInfo(pictorialWallpaperInfo).setUri(pictorialWallpaperInfo.getFileUri()));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.drawable.Drawable processLoadWallpaperRequest(android.content.Context r13, com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader.WallpaperLoadRequest r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader.processLoadWallpaperRequest(android.content.Context, com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader$WallpaperLoadRequest):android.graphics.drawable.Drawable");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void loadWallpaper(Context context, WallpaperLoadRequest wallpaperLoadRequest, WallpaperLoadListener wallpaperLoadListener) throws Throwable {
        if (context == null) {
            KgdLogUtil.w("PictorialWallpaperLoader", "loadWallpaper, context = null");
            return;
        }
        if (wallpaperLoadRequest == null) {
            KgdLogUtil.w("PictorialWallpaperLoader", "loadWallpaper, req = null");
            return;
        }
        Object[] objArr = 0;
        if (wallpaperLoadRequest.mSync) {
            Drawable drawableProcessLoadWallpaperRequest = processLoadWallpaperRequest(context, wallpaperLoadRequest);
            OplusChargeAnimController$$ExternalSyntheticOutline0.m("PictorialWallpaperLoader", new StringBuilder("loadWallpaper, isSuccess = "), drawableProcessLoadWallpaperRequest != null);
            wallpaperLoadListener.onLoadWallpaperFinished(wallpaperLoadRequest, drawableProcessLoadWallpaperRequest);
            return;
        }
        WallpaperALTask wallpaperALTask = new WallpaperALTask(objArr == true ? 1 : 0);
        wallpaperALTask.this$0 = this;
        wallpaperALTask.mContext = context;
        wallpaperALTask.mRequest = wallpaperLoadRequest;
        wallpaperALTask.mListener = wallpaperLoadListener;
        VarHandle.storeStoreFence();
        PictorialUtils.runOnWorkThread(wallpaperALTask);
    }

    public final void loadWallpaperWelcome(Context context, WallpaperLoadRequest wallpaperLoadRequest, WallpaperLoadListener wallpaperLoadListener) {
        if (context == null) {
            KgdLogUtil.w("PictorialWallpaperLoader", "loadWallpaperWelcome, context is null");
            return;
        }
        if (wallpaperLoadRequest == null) {
            KgdLogUtil.w("PictorialWallpaperLoader", "loadWallpaperWelcome, req is null");
            return;
        }
        WallpaperALTask wallpaperALTask = new WallpaperALTask(1);
        wallpaperALTask.this$0 = this;
        wallpaperALTask.mContext = context;
        wallpaperALTask.mRequest = wallpaperLoadRequest;
        wallpaperALTask.mListener = wallpaperLoadListener;
        VarHandle.storeStoreFence();
        PictorialUtils.runOnWorkThread(wallpaperALTask);
    }

    public void setForceUpdate(boolean z) {
        this.mIsForceUpdate = z;
    }
}
