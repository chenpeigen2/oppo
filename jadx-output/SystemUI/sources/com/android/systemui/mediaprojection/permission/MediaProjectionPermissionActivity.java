package com.android.systemui.mediaprojection.permission;

import android.annotation.Nullable;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.KeyguardManager;
import android.app.StatusBarManager;
import android.app.compat.CompatChanges;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.media.projection.IMediaProjection;
import android.media.projection.MediaProjectionConfig;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.BidiFormatter;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import com.android.settingslib.oplus.IntentUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.OplusMediaProjectionEx;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.MediaProjectionServiceHelper;
import com.android.systemui.mediaprojection.MediaProjectionUtils;
import com.android.systemui.mediaprojection.SessionCreationSource;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorActivity;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDevicePolicyResolver;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDisabledDialogDelegate;
import com.android.systemui.screencapture.sharescreen.domain.interactor.ScreenCaptureShareScreenFeaturesInteractor;
import com.android.systemui.screencapture.ui.ShareScreenActivity;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class MediaProjectionPermissionActivity extends Activity {
    public static final List DEFAULT_DISPLAY_BLACK_LIST = Arrays.asList("com.tencent.tmgp.pubgmhd", "com.tencent.tmgp.sgame");
    public SystemUIDialog mDialog;
    public final KeyguardManager mKeyguardManager;
    public OplusMediaProjectionEx mMediaProjectionEx;
    public final MediaProjectionMetricsLogger mMediaProjectionMetricsLogger;
    public String mPackageName;
    public final Lazy mScreenCaptureDevicePolicyResolver;
    public final ScreenCaptureDisabledDialogDelegate mScreenCaptureDisabledDialogDelegate;
    public final ScreenCaptureShareScreenFeaturesInteractor mScreenCaptureShareScreenFeaturesInteractor;
    public final StatusBarManager mStatusBarManager;
    public final SystemUIDialog.Factory mSystemUIDialogFactory;
    public int mUid;
    public boolean mReviewGrantedConsentRequired = false;
    public boolean mUserSelectingTask = false;

    public static void $r8$lambda$FMhQR47ABU9uUA4J2sGJktlFOvo(MediaProjectionPermissionActivity mediaProjectionPermissionActivity) {
        IMediaProjection iMediaProjectionCreateOrReuseProjection;
        MediaProjectionConfig mediaProjectionConfig = mediaProjectionPermissionActivity.getMediaProjectionConfig();
        boolean z = mediaProjectionPermissionActivity.mReviewGrantedConsentRequired;
        if (z) {
            try {
                iMediaProjectionCreateOrReuseProjection = MediaProjectionServiceHelper.createOrReuseProjection(mediaProjectionPermissionActivity.mUid, mediaProjectionPermissionActivity.mPackageName, z, mediaProjectionPermissionActivity.getDisplayId(), 0);
            } catch (RemoteException e) {
                Log.e("MediaProjectionPermissionActivity", "Error creating projection for large screen review", e);
                mediaProjectionPermissionActivity.finishAsCancelled();
                return;
            }
        } else {
            iMediaProjectionCreateOrReuseProjection = null;
        }
        Intent intent = new Intent(mediaProjectionPermissionActivity, (Class<?>) ShareScreenActivity.class);
        if (iMediaProjectionCreateOrReuseProjection != null) {
            intent.putExtra("android.media.projection.extra.EXTRA_MEDIA_PROJECTION", iMediaProjectionCreateOrReuseProjection.asBinder());
        }
        intent.putExtra("launched_from_user_handle", mediaProjectionPermissionActivity.getHostUserHandle());
        intent.putExtra("package_name", mediaProjectionPermissionActivity.mPackageName);
        intent.putExtra("launched_from_host_uid", mediaProjectionPermissionActivity.getLaunchedFromUid());
        intent.putExtra("extra_media_projection_user_consent_required", mediaProjectionPermissionActivity.mReviewGrantedConsentRequired);
        intent.putExtra("android.media.projection.extra.EXTRA_MEDIA_PROJECTION_CONFIG", mediaProjectionConfig);
        intent.setFlags(33554432);
        mediaProjectionPermissionActivity.mUserSelectingTask = true;
        mediaProjectionPermissionActivity.startActivityAsUser(intent, UserHandle.of(0));
        mediaProjectionPermissionActivity.mStatusBarManager.collapsePanels();
        mediaProjectionPermissionActivity.finish();
    }

    public static void $r8$lambda$cSK1tIlvw4FnuXZobA9fPyOWqDY(MediaProjectionPermissionActivity mediaProjectionPermissionActivity, boolean z, BaseMediaProjectionPermissionDialogDelegate baseMediaProjectionPermissionDialogDelegate) {
        ScreenShareOption selectedScreenShareOption = baseMediaProjectionPermissionDialogDelegate.getSelectedScreenShareOption();
        int mode = selectedScreenShareOption.getMode();
        int displayId = selectedScreenShareOption.getDisplayId();
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(mode, "grantMediaProjectionPermission screenShareMode ", LogUtil.TAG_COMMON, "MediaProjectionPermissionActivity");
        }
        try {
            try {
                IMediaProjection iMediaProjectionCreateOrReuseProjection = MediaProjectionServiceHelper.createOrReuseProjection(mediaProjectionPermissionActivity.mUid, mediaProjectionPermissionActivity.mPackageName, mediaProjectionPermissionActivity.mReviewGrantedConsentRequired, displayId, 0);
                String str = ShareToAppChipViewModel.KEY;
                if (mode == 1 || mode == 2) {
                    Intent intent = new Intent();
                    intent.putExtra("android.media.projection.extra.EXTRA_MEDIA_PROJECTION", iMediaProjectionCreateOrReuseProjection.asBinder());
                    if (z) {
                        MediaProjectionAppSelectorActivity.ScreenShareType screenShareType = MediaProjectionAppSelectorActivity.ScreenShareType.SystemCast;
                        str = "SystemCast";
                    } else {
                        MediaProjectionAppSelectorActivity.ScreenShareType screenShareType2 = MediaProjectionAppSelectorActivity.ScreenShareType.SystemCast;
                    }
                    intent.putExtra(MediaProjectionAppSelectorActivity.EXTRA_SCREEN_SHARE_TYPE, str);
                    mediaProjectionPermissionActivity.setResult(-1, intent);
                    mediaProjectionPermissionActivity.finish(1, iMediaProjectionCreateOrReuseProjection);
                } else if (mode == 0) {
                    Intent intent2 = new Intent(mediaProjectionPermissionActivity, (Class<?>) MediaProjectionAppSelectorActivity.class);
                    intent2.putExtra("android.media.projection.extra.EXTRA_MEDIA_PROJECTION", iMediaProjectionCreateOrReuseProjection.asBinder());
                    if (z) {
                        MediaProjectionAppSelectorActivity.ScreenShareType screenShareType3 = MediaProjectionAppSelectorActivity.ScreenShareType.SystemCast;
                        str = "SystemCast";
                    } else {
                        MediaProjectionAppSelectorActivity.ScreenShareType screenShareType4 = MediaProjectionAppSelectorActivity.ScreenShareType.SystemCast;
                    }
                    intent2.putExtra(MediaProjectionAppSelectorActivity.EXTRA_SCREEN_SHARE_TYPE, str);
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_COMMON, "MediaProjectionPermissionActivity", "grantMediaProjectionPermission partialScreenSharingEnabled");
                    }
                    intent2.putExtra("launched_from_user_handle", mediaProjectionPermissionActivity.getHostUserHandle());
                    intent2.putExtra("launched_from_host_uid", mediaProjectionPermissionActivity.getLaunchedFromUid());
                    intent2.putExtra("extra_media_projection_user_consent_required", mediaProjectionPermissionActivity.mReviewGrantedConsentRequired);
                    intent2.setFlags(33554432);
                    mediaProjectionPermissionActivity.mUserSelectingTask = true;
                    mediaProjectionPermissionActivity.startActivityAsUser(intent2, UserHandle.of(0));
                    mediaProjectionPermissionActivity.mStatusBarManager.collapsePanels();
                }
                SystemUIDialog systemUIDialog = mediaProjectionPermissionActivity.mDialog;
                if (systemUIDialog != null) {
                    systemUIDialog.dismiss();
                }
            } catch (RemoteException e) {
                Log.e("MediaProjectionPermissionActivity", "Error granting projection permission", e);
                mediaProjectionPermissionActivity.finishAsCancelled();
                SystemUIDialog systemUIDialog2 = mediaProjectionPermissionActivity.mDialog;
                if (systemUIDialog2 != null) {
                    systemUIDialog2.dismiss();
                }
            }
        } catch (Throwable th) {
            SystemUIDialog systemUIDialog3 = mediaProjectionPermissionActivity.mDialog;
            if (systemUIDialog3 != null) {
                systemUIDialog3.dismiss();
            }
            throw th;
        }
    }

    public MediaProjectionPermissionActivity(Lazy lazy, StatusBarManager statusBarManager, KeyguardManager keyguardManager, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, ScreenCaptureDisabledDialogDelegate screenCaptureDisabledDialogDelegate, ScreenCaptureShareScreenFeaturesInteractor screenCaptureShareScreenFeaturesInteractor, SystemUIDialog.Factory factory) {
        this.mScreenCaptureDevicePolicyResolver = lazy;
        this.mStatusBarManager = statusBarManager;
        this.mKeyguardManager = keyguardManager;
        this.mMediaProjectionMetricsLogger = mediaProjectionMetricsLogger;
        this.mScreenCaptureDisabledDialogDelegate = screenCaptureDisabledDialogDelegate;
        this.mScreenCaptureShareScreenFeaturesInteractor = screenCaptureShareScreenFeaturesInteractor;
        this.mSystemUIDialogFactory = factory;
    }

    private UserHandle getHostUserHandle() {
        return UserHandle.getUserHandleForUid(getLaunchedFromUid());
    }

    @Nullable
    private MediaProjectionConfig getMediaProjectionConfig() {
        Intent intent = getIntent();
        if (intent == null) {
            return null;
        }
        String str = this.mPackageName;
        return (str == null || !DEFAULT_DISPLAY_BLACK_LIST.contains(str)) ? (MediaProjectionConfig) IntentUtils.getParcelableExtra(intent, "android.media.projection.extra.EXTRA_MEDIA_PROJECTION_CONFIG") : MediaProjectionConfig.createConfigForDefaultDisplay();
    }

    private OplusMediaProjectionEx getMediaProjectionExImpl() {
        if (this.mMediaProjectionEx == null) {
            this.mMediaProjectionEx = (OplusMediaProjectionEx) DependencyEx.sDependency.getDependency(OplusMediaProjectionEx.class);
        }
        return this.mMediaProjectionEx;
    }

    private void setUpDialog(SystemUIDialog systemUIDialog) {
        MediaProjectionPermissionActivity$$ExternalSyntheticLambda2 mediaProjectionPermissionActivity$$ExternalSyntheticLambda2 = new MediaProjectionPermissionActivity$$ExternalSyntheticLambda2(0);
        mediaProjectionPermissionActivity$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        SystemUIDialog.registerDismissListener(systemUIDialog, mediaProjectionPermissionActivity$$ExternalSyntheticLambda2);
        SystemUIDialog.applyFlags(systemUIDialog, false);
        SystemUIDialog.setDialogSize(systemUIDialog);
        MediaProjectionPermissionActivity$$ExternalSyntheticLambda3 mediaProjectionPermissionActivity$$ExternalSyntheticLambda3 = new MediaProjectionPermissionActivity$$ExternalSyntheticLambda3();
        mediaProjectionPermissionActivity$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        systemUIDialog.setOnCancelListener(mediaProjectionPermissionActivity$$ExternalSyntheticLambda3);
        systemUIDialog.create();
        systemUIDialog.getButton(-1).setFilterTouchesWhenObscured(true);
        systemUIDialog.getWindow().addSystemFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
    }

    @Override // android.app.Activity
    public final void finish() {
        if (this.mUserSelectingTask) {
            super.finish();
        } else {
            finish(0, null);
        }
    }

    public final void finishAsCancelled() {
        setResult(0);
        finish(0, null);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws PackageManager.NameNotFoundException {
        final MediaProjectionPermissionActivity$$ExternalSyntheticLambda2 mediaProjectionPermissionActivity$$ExternalSyntheticLambda2;
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.mReviewGrantedConsentRequired = IntentUtils.getBooleanExtra("extra_media_projection_user_consent_required", intent, false);
        this.mPackageName = getLaunchedFromPackage();
        if (getCallingPackage() == null) {
            if (!intent.hasExtra("extra_media_projection_package_reusing_consent")) {
                finishAsCancelled();
                return;
            }
            this.mPackageName = IntentUtils.getStringExtra(intent, "extra_media_projection_package_reusing_consent");
        }
        PackageManager packageManager = getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(this.mPackageName, 0);
            this.mUid = applicationInfo.uid;
            int uid = getMediaProjectionExImpl().getUid(this.mUid, getIntent());
            this.mUid = uid;
            try {
                boolean zHasProjectionPermission = MediaProjectionServiceHelper.hasProjectionPermission(uid, this.mPackageName);
                int i = 1;
                MediaProjectionMetricsLogger mediaProjectionMetricsLogger = this.mMediaProjectionMetricsLogger;
                if (zHasProjectionPermission) {
                    if (bundle == null) {
                        mediaProjectionMetricsLogger.notifyProjectionInitiated(this.mUid, SessionCreationSource.APP);
                    }
                    IMediaProjection iMediaProjectionCreateOrReuseProjection = MediaProjectionServiceHelper.createOrReuseProjection(this.mUid, this.mPackageName, this.mReviewGrantedConsentRequired, 0, 0);
                    ActivityOptions.LaunchCookie launchCookie = (ActivityOptions.LaunchCookie) intent.getParcelableExtra("android.media.projection.extra.EXTRA_LAUNCH_COOKIE", ActivityOptions.LaunchCookie.class);
                    if (launchCookie != null) {
                        iMediaProjectionCreateOrReuseProjection.setLaunchCookie(launchCookie);
                    }
                    Intent intent2 = new Intent();
                    intent2.putExtra("android.media.projection.extra.EXTRA_MEDIA_PROJECTION", iMediaProjectionCreateOrReuseProjection.asBinder());
                    setResult(-1, intent2);
                    finish(1, iMediaProjectionCreateOrReuseProjection);
                    return;
                }
                if (((ScreenCaptureDevicePolicyResolver) this.mScreenCaptureDevicePolicyResolver.get()).isScreenCaptureCompletelyDisabled(getHostUserHandle())) {
                    SystemUIDialog systemUIDialogCreateDialog = this.mScreenCaptureDisabledDialogDelegate.createDialog();
                    setUpDialog(systemUIDialogCreateDialog);
                    systemUIDialogCreateDialog.show();
                    finishAsCancelled();
                    return;
                }
                if (getMediaProjectionExImpl().checkIsSystemScreenRecord(this, this.mPackageName, packageManager, this.mUid) || getMediaProjectionExImpl().isAppInCustomVoIPRecordList(this, this.mPackageName, this.mUid) || getMediaProjectionExImpl().forbidRecordScreenState(this, this.mPackageName)) {
                    return;
                }
                String string = applicationInfo.loadLabel(packageManager).toString();
                int length = string.length();
                int iCharCount = 0;
                while (iCharCount < length) {
                    int iCodePointAt = string.codePointAt(iCharCount);
                    int type = Character.getType(iCodePointAt);
                    if (type == 13 || type == 15 || type == 14) {
                        string = string.substring(0, iCharCount).concat("…");
                        break;
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                if (string.isEmpty()) {
                    string = this.mPackageName;
                }
                String strUnicodeWrap = BidiFormatter.getInstance().unicodeWrap(TextUtils.ellipsize(string, new TextPaint(), 500.0f, TextUtils.TruncateAt.END).toString());
                if (strUnicodeWrap == null || strUnicodeWrap.isEmpty()) {
                    strUnicodeWrap = this.mPackageName;
                }
                String str = strUnicodeWrap;
                boolean zPackageHasCastingCapabilities = MediaProjectionUtils.INSTANCE.packageHasCastingCapabilities(packageManager, this.mPackageName);
                if (bundle == null) {
                    mediaProjectionMetricsLogger.notifyProjectionInitiated(this.mUid, zPackageHasCastingCapabilities ? SessionCreationSource.CAST : SessionCreationSource.APP);
                }
                if (zPackageHasCastingCapabilities || !this.mScreenCaptureShareScreenFeaturesInteractor.isLargeScreenSharingEnabled()) {
                    Context contextCreateDisplayContext = createDisplayContext(getDisplay());
                    boolean zIsChangeEnabled = CompatChanges.isChangeEnabled(316897322L, this.mPackageName, getHostUserHandle());
                    MediaProjectionConfig mediaProjectionConfig = getMediaProjectionConfig();
                    MediaProjectionPermissionActivity$$ExternalSyntheticLambda6 mediaProjectionPermissionActivity$$ExternalSyntheticLambda6 = new MediaProjectionPermissionActivity$$ExternalSyntheticLambda6();
                    mediaProjectionPermissionActivity$$ExternalSyntheticLambda6.f$0 = this;
                    mediaProjectionPermissionActivity$$ExternalSyntheticLambda6.f$1 = zPackageHasCastingCapabilities;
                    VarHandle.storeStoreFence();
                    MediaProjectionPermissionActivity$$ExternalSyntheticLambda2 mediaProjectionPermissionActivity$$ExternalSyntheticLambda22 = new MediaProjectionPermissionActivity$$ExternalSyntheticLambda2(2);
                    mediaProjectionPermissionActivity$$ExternalSyntheticLambda22.f$0 = this;
                    VarHandle.storeStoreFence();
                    if (LogUtil.getNormalDebug()) {
                        MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("BaseMediaProjectionPermissionDialogDelegate hasCastingCapabilities = ", LogUtil.TAG_COMMON, "MediaProjectionPermissionActivity", zPackageHasCastingCapabilities);
                    }
                    int i2 = this.mUid;
                    MediaProjectionMetricsLogger mediaProjectionMetricsLogger2 = this.mMediaProjectionMetricsLogger;
                    SystemUIDialog.Factory factory = this.mSystemUIDialogFactory;
                    SystemUIDialog systemUIDialogCreateDialog2 = (zPackageHasCastingCapabilities ? new SystemCastPermissionDialogDelegate(contextCreateDisplayContext, mediaProjectionConfig, mediaProjectionPermissionActivity$$ExternalSyntheticLambda6, mediaProjectionPermissionActivity$$ExternalSyntheticLambda22, str, zIsChangeEnabled, i2, mediaProjectionMetricsLogger2, factory) : new ShareToAppPermissionDialogDelegate(contextCreateDisplayContext, mediaProjectionConfig, mediaProjectionPermissionActivity$$ExternalSyntheticLambda6, mediaProjectionPermissionActivity$$ExternalSyntheticLambda22, str, zIsChangeEnabled, i2, mediaProjectionMetricsLogger2, factory)).createDialog();
                    this.mDialog = systemUIDialogCreateDialog2;
                    setUpDialog(systemUIDialogCreateDialog2);
                    SystemUIDialog systemUIDialog = this.mDialog;
                    Objects.requireNonNull(systemUIDialog);
                    MediaProjectionPermissionActivity$$ExternalSyntheticLambda2 mediaProjectionPermissionActivity$$ExternalSyntheticLambda23 = new MediaProjectionPermissionActivity$$ExternalSyntheticLambda2(3);
                    mediaProjectionPermissionActivity$$ExternalSyntheticLambda23.f$0 = systemUIDialog;
                    VarHandle.storeStoreFence();
                    mediaProjectionPermissionActivity$$ExternalSyntheticLambda2 = mediaProjectionPermissionActivity$$ExternalSyntheticLambda23;
                } else {
                    mediaProjectionPermissionActivity$$ExternalSyntheticLambda2 = new MediaProjectionPermissionActivity$$ExternalSyntheticLambda2(i);
                    mediaProjectionPermissionActivity$$ExternalSyntheticLambda2.f$0 = this;
                    VarHandle.storeStoreFence();
                }
                if (this.mKeyguardManager.isDeviceLocked()) {
                    this.mKeyguardManager.requestDismissKeyguard(this, new KeyguardManager.KeyguardDismissCallback() { // from class: com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity.1
                        @Override // android.app.KeyguardManager.KeyguardDismissCallback
                        public final void onDismissCancelled() {
                            MediaProjectionPermissionActivity mediaProjectionPermissionActivity = MediaProjectionPermissionActivity.this;
                            List list = MediaProjectionPermissionActivity.DEFAULT_DISPLAY_BLACK_LIST;
                            mediaProjectionPermissionActivity.finishAsCancelled();
                        }

                        @Override // android.app.KeyguardManager.KeyguardDismissCallback
                        public final void onDismissError() {
                            MediaProjectionPermissionActivity mediaProjectionPermissionActivity = MediaProjectionPermissionActivity.this;
                            List list = MediaProjectionPermissionActivity.DEFAULT_DISPLAY_BLACK_LIST;
                            mediaProjectionPermissionActivity.finishAsCancelled();
                        }

                        @Override // android.app.KeyguardManager.KeyguardDismissCallback
                        public final void onDismissSucceeded() {
                            mediaProjectionPermissionActivity$$ExternalSyntheticLambda2.run();
                        }
                    });
                } else {
                    mediaProjectionPermissionActivity$$ExternalSyntheticLambda2.run();
                }
                if (bundle == null) {
                    mediaProjectionMetricsLogger.notifyPermissionRequestDisplayed(this.mUid);
                }
            } catch (RemoteException e) {
                Log.e("MediaProjectionPermissionActivity", "Error checking projection permissions", e);
                finishAsCancelled();
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("MediaProjectionPermissionActivity", "Unable to look up package name", e2);
            finishAsCancelled();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        SystemUIDialog systemUIDialog = this.mDialog;
        if (systemUIDialog != null) {
            systemUIDialog.setOnDismissListener(null);
            this.mDialog.setOnCancelListener(null);
            this.mDialog.dismiss();
        }
    }

    public final void finish(int i, IMediaProjection iMediaProjection) {
        MediaProjectionServiceHelper.setReviewedConsentIfNeeded(i, this.mReviewGrantedConsentRequired, iMediaProjection);
        super.finish();
    }
}
