package com.oplus.systemui.keyguard;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialSpaceBean;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPreviewInflater {
    public static final Companion Companion = new Companion();
    private static final String META_DATA_KEYGUARD_LAYOUT = "com.android.keyguard.layout";
    private static final String META_DATA_KEYGUARD_LAYOUT_NONE_FOLD_REMAP = "com.android.keyguard.layout.none.fold.remap";
    private static final String TAG = "OplusPreviewInflater";
    private static OplusPreviewInflater instance;
    private final Context context;
    private final ActivityIntentHelper mActivityIntentHelper;
    private ImageView mCameraPreview;
    private ImageView mPictorialPreview;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusPreviewInflater getInstance(Context context) {
            OplusPreviewInflater oplusPreviewInflater;
            OplusPreviewInflater oplusPreviewInflater2 = OplusPreviewInflater.instance;
            if (oplusPreviewInflater2 != null) {
                return oplusPreviewInflater2;
            }
            synchronized (OplusPreviewInflater.class) {
                oplusPreviewInflater = OplusPreviewInflater.instance;
                if (oplusPreviewInflater == null) {
                    oplusPreviewInflater = new OplusPreviewInflater(context);
                    OplusPreviewInflater.instance = oplusPreviewInflater;
                }
            }
            return oplusPreviewInflater;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WidgetInfo {
        private String contextPackage;
        public int layoutId;

        public final String getContextPackage() {
            return this.contextPackage;
        }

        public final int getLayoutId() {
            return this.layoutId;
        }

        public final void setContextPackage(String str) {
            this.contextPackage = str;
        }

        public final void setLayoutId(int i) {
            this.layoutId = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.OplusPreviewInflater$inflatePictorialPreview$2, reason: invalid class name */
    public final class AnonymousClass2 implements PictorialWallpaperLoader.WallpaperLoadListener {
        public /* synthetic */ OplusPreviewInflater this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.OplusPreviewInflater$inflatePictorialPreview$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ Drawable $drawable;
            public /* synthetic */ OplusPreviewInflater this$0;

            @Override // java.lang.Runnable
            public final void run() {
                ImageView imageView = this.this$0.mPictorialPreview;
                if (imageView != null) {
                    imageView.setImageDrawable(this.$drawable);
                }
            }
        }

        @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader.WallpaperLoadListener
        public final void onLoadWallpaperFinished(PictorialWallpaperLoader.WallpaperLoadRequest wallpaperLoadRequest, Drawable drawable) {
            OplusPreviewInflater oplusPreviewInflater = this.this$0;
            PictorialSpaceBean pictorialSpaceBean = PictorialWallpaperHelper.getInstance(oplusPreviewInflater.context).getPictorialSpaceBean();
            if (pictorialSpaceBean != null) {
                pictorialSpaceBean.setPreviewDrawable(drawable);
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = oplusPreviewInflater;
            anonymousClass1.$drawable = drawable;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(anonymousClass1);
        }
    }

    public OplusPreviewInflater(Context context) {
        this.context = context;
        this.mActivityIntentHelper = new ActivityIntentHelper(context);
    }

    public static WidgetInfo getWidgetInfoFromMetaData(Bundle bundle, String str) {
        if (bundle == null) {
            return null;
        }
        int i = bundle.getInt(META_DATA_KEYGUARD_LAYOUT);
        FeatureOption.INSTANCE.getClass();
        int i2 = FeatureOption.isFoldRemapDisabled() ? bundle.getInt(META_DATA_KEYGUARD_LAYOUT_NONE_FOLD_REMAP) : 0;
        if (i2 != 0) {
            i = i2;
        }
        if (i == 0) {
            return null;
        }
        WidgetInfo widgetInfo = new WidgetInfo();
        widgetInfo.setContextPackage(str);
        widgetInfo.setLayoutId(i);
        return widgetInfo;
    }

    public final View inflateCameraPreview() {
        if (this.mCameraPreview == null) {
            ImageView imageView = new ImageView(this.context);
            this.mCameraPreview = imageView;
            imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            ImageView imageView2 = this.mCameraPreview;
            if (imageView2 != null) {
                imageView2.setBackgroundColor(-16777216);
            }
        }
        return this.mCameraPreview;
    }

    public final View inflatePictorialPreview() throws Throwable {
        if (this.mPictorialPreview == null) {
            ImageView imageView = new ImageView(this.context);
            this.mPictorialPreview = imageView;
            imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            ImageView imageView2 = this.mPictorialPreview;
            if (imageView2 != null) {
                imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        }
        if (PictorialWallpaperHelper.getInstance(this.context).getPictorialSpaceBean() == null || !((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).hasPictorialSpace()) {
            Drawable preloadWallpaper = PictorialWallpaperHelper.getInstance(this.context).getPreloadWallpaper();
            ImageView imageView3 = this.mPictorialPreview;
            if (imageView3 != null) {
                imageView3.setImageDrawable(preloadWallpaper);
            }
            return this.mPictorialPreview;
        }
        PictorialSpaceBean pictorialSpaceBean = PictorialWallpaperHelper.getInstance(this.context).getPictorialSpaceBean();
        if (this.mPictorialPreview == null) {
            ImageView imageView4 = new ImageView(this.context);
            this.mPictorialPreview = imageView4;
            imageView4.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            ImageView imageView5 = this.mPictorialPreview;
            if (imageView5 != null) {
                imageView5.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        }
        if (pictorialSpaceBean.getPreviewDrawable() != null) {
            ImageView imageView6 = this.mPictorialPreview;
            if (imageView6 != null) {
                imageView6.setImageDrawable(pictorialSpaceBean.getPreviewDrawable());
            }
        } else {
            PictorialWallpaperLoader.WallpaperLoadRequest sync = new PictorialWallpaperLoader.WallpaperLoadRequest().setUri(Uri.parse(pictorialSpaceBean.getFileUri())).setSync(false);
            PictorialWallpaperLoader pictorialWallpaperLoader = PictorialWallpaperLoader.getInstance();
            Context context = this.context;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            pictorialWallpaperLoader.loadWallpaper(context, sync, anonymousClass2);
        }
        return this.mPictorialPreview;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplus.systemui.keyguard.KeyguardPreviewContainer inflatePreview(com.oplus.systemui.keyguard.OplusPreviewInflater.WidgetInfo r9) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L4
            goto L3e
        L4:
            java.lang.String r1 = "Error creating widget view"
            java.lang.String r2 = "OplusPreviewInflater"
            android.content.Context r3 = r8.context     // Catch: java.lang.RuntimeException -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            java.lang.String r4 = r9.getContextPackage()     // Catch: java.lang.RuntimeException -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            r5 = 4
            android.content.Context r3 = r3.createPackageContext(r4, r5)     // Catch: java.lang.RuntimeException -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            java.lang.String r4 = "layout_inflater"
            java.lang.Object r4 = r3.getSystemService(r4)     // Catch: java.lang.RuntimeException -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            android.view.LayoutInflater r4 = (android.view.LayoutInflater) r4     // Catch: java.lang.RuntimeException -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            com.oplus.keyguard.utils.KeyguardUtils$Companion r5 = com.oplus.keyguard.utils.KeyguardUtils.Companion     // Catch: java.lang.RuntimeException -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            r6 = 6
            r7 = 0
            android.content.Context r3 = com.oplus.keyguard.utils.KeyguardUtils.Companion.updateDisplayConfiguration$default(r5, r3, r7, r6)     // Catch: java.lang.RuntimeException -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            android.view.LayoutInflater r3 = r4.cloneInContext(r3)     // Catch: java.lang.RuntimeException -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            int r9 = r9.getLayoutId()     // Catch: java.lang.RuntimeException -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            android.view.View r9 = r3.inflate(r9, r0, r7)     // Catch: java.lang.RuntimeException -> L30 android.content.pm.PackageManager.NameNotFoundException -> L32
            goto L3c
        L30:
            r9 = move-exception
            goto L34
        L32:
            r9 = move-exception
            goto L38
        L34:
            android.util.Log.w(r2, r1, r9)
            goto L3b
        L38:
            android.util.Log.w(r2, r1, r9)
        L3b:
            r9 = r0
        L3c:
            if (r9 != 0) goto L3f
        L3e:
            return r0
        L3f:
            com.oplus.systemui.keyguard.KeyguardPreviewContainer r1 = new com.oplus.systemui.keyguard.KeyguardPreviewContainer
            android.content.Context r8 = r8.context
            r1.<init>(r8, r0)
            r1.addView(r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.OplusPreviewInflater.inflatePreview(com.oplus.systemui.keyguard.OplusPreviewInflater$WidgetInfo):com.oplus.systemui.keyguard.KeyguardPreviewContainer");
    }

    public final View inflateVoiceAssitPreview(ComponentName componentName) throws PackageManager.NameNotFoundException {
        WidgetInfo widgetInfoFromMetaData;
        if (componentName == null) {
            return null;
        }
        try {
            widgetInfoFromMetaData = getWidgetInfoFromMetaData(this.context.getPackageManager().getServiceInfo(componentName, 128).metaData, componentName.getPackageName());
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(TAG, "Failed to load preview; " + componentName.flattenToShortString() + " not found", e);
            widgetInfoFromMetaData = null;
        }
        KeyguardPreviewContainer keyguardPreviewContainerInflatePreview = inflatePreview(widgetInfoFromMetaData);
        if (keyguardPreviewContainerInflatePreview == null) {
            return null;
        }
        return keyguardPreviewContainerInflatePreview;
    }

    public final View inflatePreview(Intent intent) {
        ActivityInfo activityInfo;
        WidgetInfo widgetInfoFromMetaData = null;
        if (intent == null) {
            return null;
        }
        PackageManager packageManager = this.context.getPackageManager();
        if (packageManager.queryIntentActivitiesAsUser(intent, 851968, KeyguardUpdateMonitor.getCurrentUser()).size() != 0) {
            ResolveInfo resolveInfoResolveActivityAsUser = packageManager.resolveActivityAsUser(intent, 852096, KeyguardUpdateMonitor.getCurrentUser());
            if (this.mActivityIntentHelper.getTargetActivityInfo(intent, KeyguardUpdateMonitor.getCurrentUser(), false) != null && resolveInfoResolveActivityAsUser != null && (activityInfo = resolveInfoResolveActivityAsUser.activityInfo) != null) {
                widgetInfoFromMetaData = getWidgetInfoFromMetaData(activityInfo.metaData, activityInfo.packageName);
            }
        }
        return inflatePreview(widgetInfoFromMetaData);
    }
}
