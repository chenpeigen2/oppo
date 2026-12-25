package com.oplus.systemui.keyguard.wallpaper.pictorial.app;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.IPackageDataObserver;
import android.provider.Settings;
import android.text.TextUtils;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialRomUpdateUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PictorialAppDataImpl extends PictorialAppData {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Context mContext;
    public final PictorialAppInfo mCurrentPictorialAppInfo;
    public final int mCurrentUser;
    public final PictorialAppInfo mDefaultPictorialAppInfo;
    public boolean mIsSupportTaglineMessageView;
    public volatile boolean mIsSupportWidgetTaglineMessageView;
    public final boolean mIsVersionChanged;
    public final boolean mMainSwitchOn;
    public PictorialAppInfo mNextPictorialAppInfo;
    public final PictorialAppInfo mOplusGLPictorialAppInfo;
    public boolean mPictorialExist;
    public int mPreviousPictorialID;

    /* JADX WARN: Removed duplicated region for block: B:53:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PictorialAppDataImpl(android.content.Context r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppDataImpl.<init>(android.content.Context, boolean):void");
    }

    private int getDefaultSetting() {
        return Settings.System.getIntForUser(this.mContext.getContentResolver(), "pictorial_keyguard_decouping_version", 0, this.mContext.getUserId());
    }

    private int getIdFromSettings() {
        try {
            return Settings.System.getIntForUser(this.mContext.getContentResolver(), "other_pictorial_support", this.mCurrentUser);
        } catch (Settings.SettingNotFoundException unused) {
            KgdLogUtil.w("PictorialAppData", "getIdFromSettings switch error");
            return -1;
        }
    }

    private int getOtherPictorialAvailable() {
        return Settings.System.getIntForUser(this.mContext.getContentResolver(), "oplus_customize_other_pictorial_available", -1, this.mCurrentUser);
    }

    public static boolean isSamePackage(PictorialAppInfo pictorialAppInfo, PictorialAppInfo pictorialAppInfo2) {
        if (pictorialAppInfo == null || pictorialAppInfo2 == null) {
            return false;
        }
        return TextUtils.equals(pictorialAppInfo.getPkgName(), pictorialAppInfo2.getPkgName());
    }

    private void updateRomConfig(List<PictorialAppInfo> list, PictorialAppInfo pictorialAppInfo) {
        if (list == null || list.size() <= 0) {
            return;
        }
        PictorialAppInfo pictorialAppInfo2 = null;
        PictorialAppInfo pictorialAppInfo3 = null;
        for (PictorialAppInfo pictorialAppInfo4 : list) {
            if (pictorialAppInfo4.getEnable()) {
                pictorialAppInfo3 = pictorialAppInfo4;
            }
            if (TextUtils.equals(pictorialAppInfo.getPkgName(), pictorialAppInfo4.getPkgName())) {
                pictorialAppInfo.copyFrom(pictorialAppInfo4, true);
                pictorialAppInfo.setEnable(true);
            }
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportOplusGLPictorial) {
                updateDefGLPictorialAppInfo(pictorialAppInfo4);
            }
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportOplusGLPictorial || pictorialAppInfo3 == null) {
            pictorialAppInfo2 = pictorialAppInfo3;
        } else {
            StringBuilder sb = new StringBuilder("updateRomConfigForRus mDef: ");
            PictorialAppInfo pictorialAppInfo5 = this.mDefaultPictorialAppInfo;
            sb.append(pictorialAppInfo5);
            sb.append(" ,mGLinfo: ");
            PictorialAppInfo pictorialAppInfo6 = this.mOplusGLPictorialAppInfo;
            sb.append(pictorialAppInfo6);
            KgdLogUtil.i("PictorialAppData", sb.toString());
            if ("com.heytap.pictorial".equals(pictorialAppInfo3.getPkgName())) {
                pictorialAppInfo5.setEnable(true);
                pictorialAppInfo6.setEnable(false);
            } else if ("com.glance.lockscreenOp".equals(pictorialAppInfo3.getPkgName())) {
                pictorialAppInfo6.setEnable(true);
                if (!KeyguardFeatureOption.isKeepHeyTapPictorial || !this.mMainSwitchOn) {
                }
            }
            pictorialAppInfo2 = pictorialAppInfo3;
        }
        if (pictorialAppInfo2 != null && !isSamePackage(pictorialAppInfo, pictorialAppInfo2)) {
            Context context = this.mContext;
            String pkgName = pictorialAppInfo2.getPkgName();
            StringBuilder sb2 = PictorialUtils.sStringBuilder;
            if (KeyguardUtils.hasPackage(context, pkgName)) {
                pictorialAppInfo.copyFrom(pictorialAppInfo2, true);
            }
        }
        if (pictorialAppInfo.getPkgName().equals("com.heytap.pictorial")) {
            pictorialAppInfo.setShowTipsFeatherSupport(pictorialAppInfo.isPictorialTipsFeatherSupport());
        }
    }

    public final void clearPictorialApp(PictorialAppInfo pictorialAppInfo) {
        if (pictorialAppInfo == null) {
            return;
        }
        try {
            ActivityManager.getService().clearApplicationUserData(pictorialAppInfo.getPkgName(), false, new IPackageDataObserver.Stub(this) { // from class: com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppDataImpl.1
                public void onRemoveCompleted(String str, boolean z) {
                }
            }, this.mCurrentUser);
        } catch (Exception e) {
            KgdLogUtil.i("PictorialAppData", e.getMessage());
        }
    }

    public final void clearPictorialAppForPgName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context context = this.mContext;
        StringBuilder sb = PictorialUtils.sStringBuilder;
        if (KeyguardUtils.hasPackage(context, str)) {
            try {
                ActivityManager.getService().clearApplicationUserData(str, false, new IPackageDataObserver.Stub(this) { // from class: com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppDataImpl.2
                    public void onRemoveCompleted(String str2, boolean z) {
                        if (LogUtil.getNormalDebug()) {
                            KgdLogUtil.d("PictorialAppData", "clearPictorialAppForPgName clear =" + str2 + ", result=" + z);
                        }
                    }
                }, this.mCurrentUser);
            } catch (Exception e) {
                KgdLogUtil.i("PictorialAppData", "clearPictorialAppForPgName error：" + e.getMessage());
            }
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppData
    public PictorialAppInfo getDefPictorialAppInfo() {
        return this.mDefaultPictorialAppInfo;
    }

    public PictorialAppInfo getNextPictorialAppInfo() {
        return this.mNextPictorialAppInfo;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppData
    public PictorialAppInfo getOplusGLPictorialAppInfo() {
        return this.mOplusGLPictorialAppInfo;
    }

    public PictorialAppInfo getPictorialAppInfo() {
        return this.mCurrentPictorialAppInfo;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppData
    public String getPictorialAppPackage() {
        return this.mCurrentPictorialAppInfo.getPkgName();
    }

    public int getPictorialStyle() {
        return this.mCurrentPictorialAppInfo.getStyle();
    }

    public final void putIdToSettings(int i) {
        if (this.mPreviousPictorialID != i) {
            Settings.System.putIntForUser(this.mContext.getContentResolver(), "other_pictorial_support", i, this.mCurrentUser);
            this.mPreviousPictorialID = i;
        }
        Settings.System.putString(this.mContext.getContentResolver(), "pictorial_region", "persist.sys.oplus.region");
    }

    public final void putSourceToSetting(int i) {
        ContentResolver contentResolver = this.mContext.getContentResolver();
        int i2 = this.mCurrentUser;
        if (Settings.System.getIntForUser(contentResolver, "other_pictorial_support", -1, i2) == -1 || this.mCurrentPictorialAppInfo.getPkgName() != "com.haokan.pictorial") {
            Settings.System.putIntForUser(this.mContext.getContentResolver(), "pictorial_update_source", i, i2);
        }
    }

    public final void setDevicesSupportTaglineState(Context context) {
        if (context == null) {
            return;
        }
        PictorialAppDataImpl$$ExternalSyntheticLambda5 pictorialAppDataImpl$$ExternalSyntheticLambda5 = new PictorialAppDataImpl$$ExternalSyntheticLambda5();
        pictorialAppDataImpl$$ExternalSyntheticLambda5.f$0 = this;
        pictorialAppDataImpl$$ExternalSyntheticLambda5.f$1 = context;
        VarHandle.storeStoreFence();
        PictorialUtils.runOnWorkThread(pictorialAppDataImpl$$ExternalSyntheticLambda5);
    }

    public void setSupportPictorialTipsFromMeta(boolean z) {
        this.mCurrentPictorialAppInfo.setSupportPictorialTipsFromMeta(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean trySwitchPictorialApp() {
        /*
            r7 = this;
            com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo r0 = r7.mNextPictorialAppInfo
            r1 = 0
            if (r0 == 0) goto L48
            com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo r2 = r7.mCurrentPictorialAppInfo
            boolean r0 = isSamePackage(r0, r2)
            r3 = 0
            if (r0 != 0) goto L46
            boolean r0 = r2.getClearable()
            if (r0 == 0) goto L17
            r7.clearPictorialApp(r2)
        L17:
            com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo r0 = r7.mNextPictorialAppInfo
            r2.copyFrom(r0, r1)
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isPictorialDisabled
            r4 = 1
            if (r0 != 0) goto L36
            android.content.Context r0 = r7.mContext
            java.lang.String r5 = r2.getPkgName()
            java.lang.StringBuilder r6 = com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils.sStringBuilder
            boolean r0 = com.oplus.keyguard.utils.KeyguardUtils.hasPackage(r0, r5)
            if (r0 == 0) goto L36
            r0 = r4
            goto L37
        L36:
            r0 = r1
        L37:
            r7.mPictorialExist = r0
            r2.setClearable(r1)
            r7.mNextPictorialAppInfo = r3
            int r0 = r2.getId()
            r7.putIdToSettings(r0)
            return r4
        L46:
            r7.mNextPictorialAppInfo = r3
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppDataImpl.trySwitchPictorialApp():boolean");
    }

    public final void updateCurrentPictorialToLH() {
        PictorialAppInfo pictorialAppInfo = new PictorialAppInfo("com.heytap.pictorial", this.mContext);
        updateRomConfig(PictorialRomUpdateUtils.loadLocalConfiguration(this.mContext), pictorialAppInfo);
        this.mCurrentPictorialAppInfo.setClearable(true);
        this.mNextPictorialAppInfo = pictorialAppInfo;
        PictorialAppDataImpl$$ExternalSyntheticLambda0 pictorialAppDataImpl$$ExternalSyntheticLambda0 = new PictorialAppDataImpl$$ExternalSyntheticLambda0(3);
        pictorialAppDataImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardThreadUtil.runOnWorkThread(pictorialAppDataImpl$$ExternalSyntheticLambda0);
    }

    public final void updateDefGLPictorialAppInfo(PictorialAppInfo pictorialAppInfo) {
        if ("com.heytap.pictorial".equals(pictorialAppInfo.getPkgName())) {
            PictorialAppInfo pictorialAppInfo2 = this.mDefaultPictorialAppInfo;
            pictorialAppInfo2.copyFrom(pictorialAppInfo, false);
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isKeepHeyTapPictorial) {
                pictorialAppInfo2.setEnable(true);
            } else {
                pictorialAppInfo2.setEnable(false);
            }
        }
        if ("com.glance.lockscreenOp".equals(pictorialAppInfo.getPkgName())) {
            PictorialAppInfo pictorialAppInfo3 = this.mOplusGLPictorialAppInfo;
            pictorialAppInfo3.copyFrom(pictorialAppInfo, false);
            pictorialAppInfo3.setEnable(true);
        }
    }

    public void updateRomConfigForRus(List<PictorialAppInfo> list, boolean z) {
        PictorialAppInfo pictorialAppInfo;
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<PictorialAppInfo> it = list.iterator();
        PictorialAppInfo pictorialAppInfo2 = null;
        while (true) {
            boolean zHasNext = it.hasNext();
            pictorialAppInfo = this.mCurrentPictorialAppInfo;
            if (!zHasNext) {
                break;
            }
            PictorialAppInfo next = it.next();
            if (next.getEnable()) {
                pictorialAppInfo2 = next;
            }
            if (TextUtils.equals(pictorialAppInfo.getPkgName(), next.getPkgName())) {
                pictorialAppInfo.copyFrom(next, true);
                pictorialAppInfo.setEnable(true);
            }
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportOplusGLPictorial) {
                updateDefGLPictorialAppInfo(next);
            }
        }
        if (pictorialAppInfo2 != null && !isSamePackage(pictorialAppInfo, pictorialAppInfo2)) {
            Context context = this.mContext;
            String pkgName = pictorialAppInfo2.getPkgName();
            StringBuilder sb = PictorialUtils.sStringBuilder;
            if (KeyguardUtils.hasPackage(context, pkgName)) {
                this.mNextPictorialAppInfo = pictorialAppInfo2;
            }
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportOplusGLPictorial && pictorialAppInfo2 != null) {
            boolean zEquals = "com.heytap.pictorial".equals(pictorialAppInfo2.getPkgName());
            PictorialAppInfo pictorialAppInfo3 = this.mOplusGLPictorialAppInfo;
            if (zEquals) {
                this.mDefaultPictorialAppInfo.setEnable(true);
                pictorialAppInfo3.setEnable(false);
            } else if ("com.glance.lockscreenOp".equals(pictorialAppInfo2.getPkgName())) {
                pictorialAppInfo3.setEnable(true);
            }
            if (KeyguardFeatureOption.isKeepHeyTapPictorial && z && this.mNextPictorialAppInfo != null) {
                this.mNextPictorialAppInfo = null;
            }
        }
        if (this.mNextPictorialAppInfo == null) {
            pictorialAppInfo.setClearable(false);
            return;
        }
        KgdLogUtil.i("PictorialAppData", "will switch app from " + pictorialAppInfo.getPkgName() + " to " + this.mNextPictorialAppInfo.getPkgName());
    }

    public void updateRomConfigForRus(List<PictorialAppInfo> list) {
        updateRomConfigForRus(list, false);
    }

    public PictorialAppDataImpl(Context context) {
        this(context, false);
    }
}
