package com.oplus.systemui.aod.plugin;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.content.FileProvider;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.oplus.onehanded.OneHandedConstant;
import com.oplus.systemui.aod.aodclock.constant.AodConstants;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.AodFileUtils;
import com.oplus.systemui.aod.proxy.AodSettingsValueProxy;
import com.oplus.systemui.aod.utils.SurfaceData;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AodDataMigration {
    public static boolean sHasNotifyAod;
    public static long sLastThemeModify;
    public static boolean sMigrationing;
    public ExecutorService mExecutor;
    public HashSet mPublishSet;
    public AodServiceConnection mServiceConnection;
    public AodDataMigration$$ExternalSyntheticLambda0 mUnbindServiceWhenMigrationFinish;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class AodServiceConnection implements ServiceConnection {
        public Messenger mMessenger;
        public int msgType = 0;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", "onServiceConnected");
            }
            this.mMessenger = new Messenger(iBinder);
            sendMessage();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", "onServiceDisconnected");
            }
            this.mMessenger = null;
        }

        public final void sendMessage() throws RemoteException {
            if (this.mMessenger != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = this.msgType;
                try {
                    this.mMessenger.send(messageObtain);
                } catch (RemoteException e) {
                    LogUtil.w(LogUtil.TAG_AOD, "AodDataMigration", "messenger send message failed: " + e);
                }
            }
        }

        public void setMsgType(int i) {
            this.msgType = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class SingletonHelper {
        public static final AodDataMigration INSTANCE;

        static {
            AodDataMigration aodDataMigration = new AodDataMigration();
            aodDataMigration.mPublishSet = new HashSet();
            aodDataMigration.mExecutor = Executors.newSingleThreadExecutor();
            aodDataMigration.mServiceConnection = new AodServiceConnection();
            INSTANCE = aodDataMigration;
        }
    }

    public static AodDataMigration getInstance() {
        return SingletonHelper.INSTANCE;
    }

    public static long getLastThemeModify() {
        return sLastThemeModify;
    }

    public static void setHasNotifyAod(boolean z) {
        sHasNotifyAod = z;
    }

    public static void setLastThemeModify(long j) {
        sLastThemeModify = j;
    }

    public static void setMigrationing(boolean z) {
        AodDataMigration$$ExternalSyntheticLambda0 aodDataMigration$$ExternalSyntheticLambda0;
        sMigrationing = z;
        AodDataMigration aodDataMigration = getInstance();
        aodDataMigration.getClass();
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("onMigrationStateChanged migrationing:", LogUtil.TAG_AOD, "AodDataMigration", z);
        }
        if (z || (aodDataMigration$$ExternalSyntheticLambda0 = aodDataMigration.mUnbindServiceWhenMigrationFinish) == null) {
            return;
        }
        aodDataMigration$$ExternalSyntheticLambda0.run();
    }

    public final void bindAodService(int i, Context context) {
        if (this.mServiceConnection == null) {
            this.mServiceConnection = new AodServiceConnection();
        }
        this.mServiceConnection.setMsgType(i);
        this.mUnbindServiceWhenMigrationFinish = null;
        if (this.mServiceConnection.mMessenger != null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", "bindAodService valid");
            }
            this.mServiceConnection.sendMessage();
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", "bindAodService invalid and bind");
        }
        Intent intent = new Intent("com.oplus.aod.migration");
        intent.setComponent(new ComponentName("com.oplus.aod", "com.oplus.aod.migration.MigrationService"));
        try {
            boolean zBindService = context.bindService(intent, this.mServiceConnection, 1);
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", "bindAodService result:" + zBindService);
            }
            if (zBindService) {
                sHasNotifyAod = true;
            }
        } catch (Exception e) {
            LogUtil.w(LogUtil.TAG_AOD, "AodDataMigration", "bind aod service failed: " + e);
        }
    }

    public final void publishFile(Context context, String str) {
        File file = new File(str);
        if (!file.exists()) {
            LogUtil.w(LogUtil.TAG_AOD, "AodDataMigration", "publish file failed");
            return;
        }
        Uri uriForFile = FileProvider.getUriForFile(context, "com.android.systemui.fileprovider", file);
        context.grantUriPermission("com.oplus.aod", uriForFile, 1);
        this.mPublishSet.add(uriForFile);
    }

    public final void saveAodThemeFile(Context context, View view) {
        Bitmap bitmap;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap2;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("saveAodThemeFile width: ");
            sb.append(view.getLayoutParams().width);
            sb.append(", height: ");
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(view.getLayoutParams().height, LogUtil.TAG_AOD, "AodDataMigration", sb);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, height, config);
        view.draw(new Canvas(bitmapCreateBitmap2));
        String dynamicProviderFilePath = AodFileUtils.getDynamicProviderFilePath(context, "dynamic_theme_thumbnail.png");
        if (AodFileUtils.saveBitmap(bitmapCreateBitmap2, dynamicProviderFilePath)) {
            publishFile(context, dynamicProviderFilePath);
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.aod_personalise_icon);
        if (bitmapDecodeResource == null) {
            LogUtil.e(LogUtil.TAG_AOD, "AodDataMigration", "aodBg is null, saveAodThemeFile failure");
            return;
        }
        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight(), config);
        Canvas canvas = new Canvas(bitmapCreateBitmap3);
        canvas.drawBitmap(bitmapDecodeResource, new Matrix(), null);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        if (bitmapCreateBitmap2 != null) {
            options.inSampleSize = bitmapDecodeResource.getWidth() / bitmapCreateBitmap2.getWidth();
            float width2 = bitmapDecodeResource.getWidth() / bitmapCreateBitmap2.getWidth();
            int width3 = bitmapCreateBitmap2.getWidth() - 20;
            int height2 = bitmapCreateBitmap2.getHeight();
            Matrix matrix = new Matrix();
            matrix.postScale(width2, width2);
            bitmap = bitmapDecodeResource;
            canvas.drawBitmap(Bitmap.createBitmap(bitmapCreateBitmap2, 0, 0, width3, height2, matrix, true), (bitmap.getWidth() - r8.getWidth()) / 2, 40.0f, (Paint) null);
        } else {
            bitmap = bitmapDecodeResource;
        }
        String dynamicProviderFilePath2 = AodFileUtils.getDynamicProviderFilePath(context, "dynamic_theme_preview.png");
        if (AodFileUtils.saveBitmap(bitmapCreateBitmap3, dynamicProviderFilePath2)) {
            publishFile(context, dynamicProviderFilePath2);
        }
        String secureStringValue = MultiUserContentHelper.getSecureStringValue(context, "oplus_customize_comm_incallui_curved_display_notification_color");
        SurfaceData surfaceData = SurfaceData.getInstance(context);
        SurfaceData.StyleItem styleInner = surfaceData.getStyleInner(secureStringValue);
        if (styleInner == null) {
            styleInner = surfaceData.getDefaultStyle();
        }
        int preview = styleInner != null ? styleInner.getPreview() : R.drawable.aod_surface_setting_purple;
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(context.getResources(), R.drawable.aod_surface_settingbg);
        Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(bitmapDecodeResource2.getWidth(), bitmapDecodeResource2.getHeight(), bitmapDecodeResource2.getConfig());
        new Canvas(bitmapCreateBitmap4).drawBitmap(Bitmap.createScaledBitmap(bitmapDecodeResource2, (int) (bitmapDecodeResource2.getWidth() * 0.98f), (int) (bitmapDecodeResource2.getHeight() * 0.98f), true), (Rect) null, new Rect((int) (bitmapDecodeResource2.getWidth() * 0.01f), (int) (bitmapDecodeResource2.getHeight() * 0.01f), (int) ((bitmapDecodeResource2.getWidth() * 0.98f) + (bitmapDecodeResource2.getWidth() * 0.01f)), (int) ((bitmapDecodeResource2.getHeight() * 0.98f) + (bitmapDecodeResource2.getHeight() * 0.01f))), (Paint) null);
        if (bitmapCreateBitmap4 == null) {
            LogUtil.e(LogUtil.TAG_AOD, "AodDataMigration", "surfacebg is null, saveAodThemeFile failure");
            return;
        }
        Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource(context.getResources(), preview);
        if (!AodData.getInstance(context).mAodOptionsMgr.isCurrentAodSwitchEnable()) {
            bitmapCreateBitmap2 = Bitmap.createBitmap(OneHandedConstant.ARROW_BITMAP_WIDTH, OneHandedConstant.ARROW_BITMAP_WIDTH, config);
        }
        Bitmap bitmap3 = bitmapCreateBitmap2;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        int aodSwitchEnable = AodSettingsValueProxy.getAodSwitchEnable(context);
        int iMyUserId = UserHandle.myUserId();
        AodFeatureOption.INSTANCE.getClass();
        boolean z = AodFeatureOption.isSupportAod() && aodSwitchEnable == 1 && iMyUserId == 0;
        SurfaceData.getInstance(context).initData();
        Bitmap bitmapCreateBitmap5 = Bitmap.createBitmap(bitmapCreateBitmap4.getWidth(), bitmapCreateBitmap4.getHeight(), bitmapCreateBitmap4.getConfig());
        Canvas canvas2 = new Canvas(bitmapCreateBitmap5);
        canvas2.drawBitmap(bitmapCreateBitmap4, new Matrix(), paint);
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inJustDecodeBounds = false;
        if (bitmap3 != null && z) {
            options2.inSampleSize = bitmap3.getWidth() / bitmapCreateBitmap4.getWidth();
            float width4 = bitmapCreateBitmap4.getWidth() / bitmap3.getWidth();
            int width5 = bitmap3.getWidth() - 20;
            int height3 = bitmap3.getHeight();
            Matrix matrix2 = new Matrix();
            matrix2.postScale(width4, width4);
            canvas2.drawBitmap(Bitmap.createBitmap(bitmap3, 0, 0, width5, height3, matrix2, true), (bitmapCreateBitmap4.getWidth() - r7.getWidth()) / 2, 40.0f, paint);
        }
        SurfaceData surfaceData2 = SurfaceData.getInstance(context);
        Context context2 = surfaceData2.mContext;
        if (!((TextUtils.isEmpty(surfaceData2.mSurfaceColorEnable) || TextUtils.isEmpty(AodConstants.getDefaultCurvedDisplayNotiColor(context2))) ? false : !TextUtils.equals(r9, r7))) {
            Bitmap bitmapDecodeResource4 = BitmapFactory.decodeResource(context.getResources(), R.drawable.aod_surface_setting_purple_half);
            if (bitmapDecodeResource4 != null) {
                canvas2.drawBitmap(bitmapDecodeResource4, new Matrix(), paint);
            }
        } else if (bitmapDecodeResource3 != null) {
            canvas2.drawBitmap(bitmapDecodeResource3, new Matrix(), paint);
        }
        int color = context.getColor(R.color.surface_personalise_normal);
        if (bitmapCreateBitmap5 == null) {
            bitmapCreateBitmap = null;
            bitmap2 = bitmapCreateBitmap5;
        } else {
            Rect rect = new Rect(0, 0, bitmapCreateBitmap5.getHeight(), bitmapCreateBitmap5.getHeight());
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap5.getHeight(), bitmapCreateBitmap5.getHeight(), bitmapCreateBitmap5.getConfig());
            Paint paint2 = new Paint();
            paint2.setColor(color);
            Paint paint3 = new Paint();
            paint3.setAntiAlias(true);
            Canvas canvas3 = new Canvas(bitmapCreateBitmap);
            canvas3.drawRect(rect, paint2);
            Matrix matrix3 = new Matrix();
            matrix3.postScale(0.92f, 0.92f);
            bitmap2 = bitmapCreateBitmap5;
            canvas3.drawBitmap(Bitmap.createBitmap(bitmap2, 0, 0, bitmapCreateBitmap5.getWidth(), bitmapCreateBitmap5.getHeight(), matrix3, true), (bitmapCreateBitmap.getWidth() / 2) - (r2.getWidth() / 2), (bitmapCreateBitmap.getHeight() / 2) - (r2.getHeight() / 2), paint3);
        }
        String dynamicProviderFilePath3 = AodFileUtils.getDynamicProviderFilePath(context, "dynamic_theme_surface_preview.png");
        if (AodFileUtils.saveBitmap(bitmapCreateBitmap, dynamicProviderFilePath3)) {
            publishFile(context, dynamicProviderFilePath3);
        }
        if (bitmap3 != null) {
            bitmap3.recycle();
        }
        if (bitmapCreateBitmap3 != null) {
            bitmapCreateBitmap3.recycle();
        }
        bitmap.recycle();
        bitmapCreateBitmap4.recycle();
        if (bitmapDecodeResource3 != null) {
            bitmapDecodeResource3.recycle();
        }
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        if (bitmapCreateBitmap != null) {
            bitmapCreateBitmap.recycle();
        }
    }

    public void setThemePreview(Context context) throws Resources.NotFoundException {
        if (UserHandle.myUserId() != 0) {
            return;
        }
        boolean zIsNightMode = OplusDarkModeUtil.isNightMode(context);
        File file = new File("/data/theme/com.android.systemui");
        int integer = context.getResources().getInteger(R.integer.aod_clock_theme_type);
        boolean z = context.getResources().getBoolean(R.bool.aod_clock_global_theme);
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("setThemePreview clockType: ", integer, ", isGlobalTheme: ", ", mLastThemeModify: ", z);
            sbM.append(sLastThemeModify);
            sbM.append(", isNightMode: ");
            sbM.append(zIsNightMode);
            LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", sbM.toString());
        }
        if (!z || integer == 0 || !file.exists() || zIsNightMode) {
            return;
        }
        if (sLastThemeModify == 0 || file.lastModified() != sLastThemeModify) {
            AodData aodData = AodData.getInstance(context);
            boolean zIsCurrentAodSwitchEnable = aodData.mAodOptionsMgr.isCurrentAodSwitchEnable();
            aodData.setAodSwitchEnable(1);
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("setThemePreview oldswitch: ", LogUtil.TAG_AOD, "AodDataMigration", zIsCurrentAodSwitchEnable);
            }
            synchronized (AodDataMigration.class) {
                try {
                    View viewInflate = LayoutInflater.from(context.createConfigurationContext(context.getResources().getConfiguration())).inflate(R.layout.aod_clock_layout_global_theme, (ViewGroup) null);
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", "saveAodThemeFile view: " + viewInflate);
                    }
                    if (viewInflate == null) {
                        return;
                    }
                    if (viewInflate.getLayoutParams() == null) {
                        viewInflate.setLayoutParams(new RelativeLayout.LayoutParams(context.getResources().getDimensionPixelSize(R.dimen.aod_preview_height), context.getResources().getDimensionPixelSize(R.dimen.aod_preview_height)));
                    }
                    viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
                    aodData.setAodSwitchEnable(zIsCurrentAodSwitchEnable ? 1 : 0);
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", "resetThemePreview oldswitch: " + zIsCurrentAodSwitchEnable);
                    }
                    ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                    AodDataMigration$$ExternalSyntheticLambda3 aodDataMigration$$ExternalSyntheticLambda3 = new AodDataMigration$$ExternalSyntheticLambda3();
                    aodDataMigration$$ExternalSyntheticLambda3.f$0 = this;
                    aodDataMigration$$ExternalSyntheticLambda3.f$1 = context;
                    aodDataMigration$$ExternalSyntheticLambda3.f$2 = viewInflate;
                    aodDataMigration$$ExternalSyntheticLambda3.f$3 = file;
                    aodDataMigration$$ExternalSyntheticLambda3.f$4 = executorServiceNewSingleThreadExecutor;
                    VarHandle.storeStoreFence();
                    executorServiceNewSingleThreadExecutor.submit(aodDataMigration$$ExternalSyntheticLambda3);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void unbindAodService(Context context) {
        if (LogUtil.getNormalDebug()) {
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_AOD, "AodDataMigration", new StringBuilder("unbindService sMigrationing:"), sMigrationing);
        }
        this.mUnbindServiceWhenMigrationFinish = null;
        AodServiceConnection aodServiceConnection = this.mServiceConnection;
        if (aodServiceConnection == null || aodServiceConnection.mMessenger == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AodDataMigration", "unbindService not valid");
                return;
            }
            return;
        }
        if (sMigrationing) {
            AodDataMigration$$ExternalSyntheticLambda0 aodDataMigration$$ExternalSyntheticLambda0 = new AodDataMigration$$ExternalSyntheticLambda0(0);
            aodDataMigration$$ExternalSyntheticLambda0.f$0 = this;
            aodDataMigration$$ExternalSyntheticLambda0.f$1 = context;
            VarHandle.storeStoreFence();
            this.mUnbindServiceWhenMigrationFinish = aodDataMigration$$ExternalSyntheticLambda0;
            return;
        }
        context.getApplicationContext().unbindService(this.mServiceConnection);
        this.mServiceConnection = null;
        HashSet hashSet = this.mPublishSet;
        AodDataMigration$$ExternalSyntheticLambda1 aodDataMigration$$ExternalSyntheticLambda1 = new AodDataMigration$$ExternalSyntheticLambda1();
        aodDataMigration$$ExternalSyntheticLambda1.f$0 = context;
        VarHandle.storeStoreFence();
        hashSet.forEach(aodDataMigration$$ExternalSyntheticLambda1);
        this.mPublishSet.clear();
    }
}
