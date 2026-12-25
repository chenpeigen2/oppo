package com.oplus.systemui.aod.common;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.view.Display;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.multiapp.OplusMultiAppManager;
import com.oplus.systemui.aod.aodclock.constant.AodConstants;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.common.NotificationManager;
import com.oplus.systemui.aod.surface.OplusAodCurvedDisplayView;
import com.oplus.systemui.qs.OplusNoDisturbListener;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.statusbar.notification.helper.NotificationKeyguardHelper;
import com.oplus.systemui.statusbar.policy.ZenModeControllerExImpl;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class CurvedDisplayManager implements NotificationManager.NotificationListener {
    public final int mAodDisplayNotificationMsgSwitch;
    public final Context mContext;
    public String mCurvedDisplayNotificationColor;
    public final int mCurvedDisplayNotificationSwitch;
    public HashMap mCurvedDisplayRecordMap;
    public OplusAodCurvedDisplayView mCurvedDisplayView;
    public final Handler mHandler;
    public String mLastShownNotificationKey;
    public long mLastShownNotificationPostTime = Long.MIN_VALUE;
    public final NotificationKeyguardHelper mNotificationKeyguardHelper;
    public final ArrayList mPackages;
    public StatusBarNotification mReceivedNotification;
    public final int mZenMode;
    public final int mZenModeCurveDisplay;
    public final int mZenModeNotification;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ShowCurvedNotification implements Runnable {
        public CurvedDisplayManager instance;
        public StatusBarNotification mNotification;

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            StatusBarNotification statusBarNotification;
            CurvedDisplayManager curvedDisplayManager = this.instance;
            if (curvedDisplayManager == null || (statusBarNotification = this.mNotification) == null) {
                LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "instance == null or mNotification == null");
                return;
            }
            StatusBarNotification statusBarNotification2 = curvedDisplayManager.mReceivedNotification;
            if (statusBarNotification2 == null || !TextUtils.equals(statusBarNotification.getKey(), statusBarNotification2.getKey()) || this.mNotification.getPostTime() != statusBarNotification2.getPostTime()) {
                LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "mShowCurvedNotification: skip stale notification, pkgName: " + this.mNotification.getPackageName());
                return;
            }
            CurvedDisplayManager curvedDisplayManager2 = this.instance;
            StatusBarNotification statusBarNotification3 = this.mNotification;
            if (statusBarNotification3 == null) {
                curvedDisplayManager2.getClass();
            } else if (TextUtils.equals(curvedDisplayManager2.mLastShownNotificationKey, statusBarNotification3.getKey()) && curvedDisplayManager2.mLastShownNotificationPostTime == statusBarNotification3.getPostTime()) {
                LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "mShowCurvedNotification: skip duplicated notification, key=" + this.mNotification.getKey() + ", postTime=" + this.mNotification.getPostTime());
                return;
            }
            boolean zShouldShowOnKeyguard = this.instance.mNotificationKeyguardHelper.shouldShowOnKeyguard(this.mNotification);
            String packageName = this.mNotification.getPackageName();
            boolean z = AodData.getInstance(this.instance.mContext).mIsShowingCurvedDisplay;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("mShowCurvedNotification,pkgName: ", packageName, " show on keyguard : ", zShouldShowOnKeyguard, " ongoing : ");
            sbM.append(this.mNotification.isOngoing());
            sbM.append(" isShowingCurvedDisplay:");
            sbM.append(z);
            LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", sbM.toString());
            if (!zShouldShowOnKeyguard || this.mNotification.isOngoing() || z) {
                return;
            }
            AodManager.getInstance(this.instance.mContext).acquireWakeLock(6000L);
            CurvedDisplayManager curvedDisplayManager3 = this.instance;
            StatusBarNotification statusBarNotification4 = this.mNotification;
            String secureStringValue = MultiUserContentHelper.getSecureStringValue(curvedDisplayManager3.mContext, "oplus_customize_comm_incallui_curved_display_notification_color", OsBinderCacheUtils.getCurrentUserId());
            curvedDisplayManager3.mCurvedDisplayNotificationColor = secureStringValue;
            if (TextUtils.isEmpty(secureStringValue)) {
                curvedDisplayManager3.mCurvedDisplayNotificationColor = AodConstants.getDefaultCurvedDisplayNotiColor(curvedDisplayManager3.mContext);
            }
            LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "initWaveView mCurvedDisplayNotificationSwitch : " + curvedDisplayManager3.mCurvedDisplayNotificationSwitch + ",mCurvedDisplayNotificationColor : " + curvedDisplayManager3.mCurvedDisplayNotificationColor + ",mAodDisplayNotificationMsgSwitch : " + curvedDisplayManager3.mAodDisplayNotificationMsgSwitch);
            curvedDisplayManager3.mCurvedDisplayView = new OplusAodCurvedDisplayView(curvedDisplayManager3.mContext, curvedDisplayManager3.mCurvedDisplayNotificationColor, false, false, false, curvedDisplayManager3);
            FlavorOneFeatureOption.INSTANCE.getClass();
            if (!FlavorOneFeatureOption.isFlavorOneDevice() || curvedDisplayManager3.mAodDisplayNotificationMsgSwitch == 1) {
                curvedDisplayManager3.mCurvedDisplayView.updateReceiveNotification(statusBarNotification4);
            }
            OplusAodCurvedDisplayView oplusAodCurvedDisplayView = curvedDisplayManager3.mCurvedDisplayView;
            CurvedDisplayManager$$ExternalSyntheticLambda0 curvedDisplayManager$$ExternalSyntheticLambda0 = new CurvedDisplayManager$$ExternalSyntheticLambda0();
            curvedDisplayManager$$ExternalSyntheticLambda0.f$0 = curvedDisplayManager3;
            VarHandle.storeStoreFence();
            oplusAodCurvedDisplayView.setAnimationEndListener(curvedDisplayManager$$ExternalSyntheticLambda0);
            Display display = curvedDisplayManager3.mContext.getDisplay();
            LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "addSideFlash,display:" + display);
            if (display != null) {
                DreamHelper dreamHelper = DreamHelper.getInstance();
                OplusAodCurvedDisplayView oplusAodCurvedDisplayView2 = curvedDisplayManager3.mCurvedDisplayView;
                ChildHelper$$ExternalSyntheticOutline0.m("DreamHelper", new StringBuilder("addCurvedDisplayView mDreamPolicy "), dreamHelper.mDreamPolicy == null);
                IDreamPolicy iDreamPolicy = dreamHelper.mDreamPolicy;
                if (iDreamPolicy != null ? iDreamPolicy.addCurvedDisplayView(oplusAodCurvedDisplayView2) : false) {
                    if (curvedDisplayManager3.mCurvedDisplayRecordMap == null) {
                        curvedDisplayManager3.mCurvedDisplayRecordMap = new HashMap();
                    }
                    int i = curvedDisplayManager3.mCurvedDisplayRecordMap.containsKey(packageName) ? 1 + Integer.parseInt((String) curvedDisplayManager3.mCurvedDisplayRecordMap.get(packageName)) : 1;
                    curvedDisplayManager3.mCurvedDisplayRecordMap.put(packageName, String.valueOf(i));
                    LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "addSideFlash,curvedDisplayCount:" + i + ",pkgName:" + packageName);
                } else {
                    LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "addSideFlash, addCurvedDisplayView fail");
                }
            }
            CurvedDisplayManager curvedDisplayManager4 = this.instance;
            StatusBarNotification statusBarNotification5 = this.mNotification;
            curvedDisplayManager4.getClass();
            if (statusBarNotification5 == null) {
                return;
            }
            curvedDisplayManager4.mLastShownNotificationKey = statusBarNotification5.getKey();
            curvedDisplayManager4.mLastShownNotificationPostTime = statusBarNotification5.getPostTime();
        }
    }

    public CurvedDisplayManager(Context context) {
        this.mCurvedDisplayNotificationSwitch = 0;
        this.mAodDisplayNotificationMsgSwitch = 0;
        this.mZenMode = 0;
        this.mZenModeNotification = 0;
        this.mZenModeCurveDisplay = 0;
        ArrayList arrayList = new ArrayList();
        this.mPackages = arrayList;
        this.mNotificationKeyguardHelper = (NotificationKeyguardHelper) DependencyEx.sDependency.getDependency(NotificationKeyguardHelper.class);
        this.mContext = context;
        this.mHandler = new Handler();
        ContentResolver contentResolver = context.getContentResolver();
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isExpRegion()) {
            arrayList.addAll(Arrays.asList(context.getResources().getStringArray(R.array.aod_show_packages)));
        }
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportCurvedDisplay()) {
            this.mCurvedDisplayNotificationSwitch = MultiUserContentHelper.getSecureIntValue(context, "oplus_customize_aod_curved_display_notification_switch", AodConstants.getDefaultCurvedDisplayNotiSwitch(context), OsBinderCacheUtils.getCurrentUserId());
            this.mAodDisplayNotificationMsgSwitch = MultiUserContentHelper.getSecureIntValue(context, "oplus_customize_aod_display_notification_msg_switch", context.getResources().getInteger(R.integer.oplus_aod_display_notification_msg_switch_default), OsBinderCacheUtils.getCurrentUserId());
            String secureStringValue = MultiUserContentHelper.getSecureStringValue(context, "oplus_customize_comm_incallui_curved_display_notification_color", OsBinderCacheUtils.getCurrentUserId());
            this.mCurvedDisplayNotificationColor = secureStringValue;
            if (TextUtils.isEmpty(secureStringValue)) {
                this.mCurvedDisplayNotificationColor = AodConstants.getDefaultCurvedDisplayNotiColor(context);
            }
            this.mZenMode = Settings.Global.getInt(contentResolver, OplusNoDisturbListener.ZEN_MODE_SETTING, 0);
            this.mZenModeNotification = Settings.Secure.getIntForUser(contentResolver, "zen_suppressed_effect_notification_list", 0, OsBinderCacheUtils.getCurrentUserId());
            this.mZenModeCurveDisplay = Settings.Secure.getIntForUser(contentResolver, ZenModeControllerExImpl.ZEN_SUPPRESSED_EFFECT_CURVED_DISPLAY, 0, OsBinderCacheUtils.getCurrentUserId());
            StringBuilder sb = new StringBuilder("mZenMode : ");
            sb.append(this.mZenMode);
            sb.append(",mZenModeNotification : ");
            sb.append(this.mZenModeNotification);
            sb.append(",mZenModeCurveDisplay : ");
            EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mZenModeCurveDisplay, LogUtil.TAG_AOD, "CurvedDisplayManager", sb);
        }
        if (checkCurvedState()) {
            this.mCurvedDisplayRecordMap = new HashMap();
            LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "mCurvedDisplayNotificationSwitch : " + this.mCurvedDisplayNotificationSwitch + " ,mCurvedDisplayNotificationColor : " + this.mCurvedDisplayNotificationColor);
        }
    }

    public final boolean checkCurvedState() {
        StringBuilder sb = new StringBuilder("checkCurvedState AodFeatureOptions.isSupportCurvedDisplay() =");
        AodFeatureOption.INSTANCE.getClass();
        sb.append(AodFeatureOption.isSupportCurvedDisplay());
        sb.append(",mCurvedDisplayNotificationSwitch=");
        int i = this.mCurvedDisplayNotificationSwitch;
        sb.append(i);
        sb.append(",mAodDisplayNotificationMsgSwitch=");
        int i2 = this.mAodDisplayNotificationMsgSwitch;
        sb.append(i2);
        sb.append(",mCurvedDisplayNotificationColor=");
        sb.append(this.mCurvedDisplayNotificationColor);
        sb.append(", mAodSwitchEnable= ");
        sb.append(AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentAodSwitchEnable());
        LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", sb.toString());
        if (AodFeatureOption.isSupportCurvedDisplay()) {
            return ((TextUtils.isEmpty(this.mCurvedDisplayNotificationColor) || TextUtils.equals(AodConstants.getDefaultCurvedDisplayNotiColor(this.mContext), this.mCurvedDisplayNotificationColor)) && i == 0 && i2 == 0) ? false : true;
        }
        return false;
    }

    public int getCurvedDisplayNotificationSwitchState() {
        return this.mAodDisplayNotificationMsgSwitch | this.mCurvedDisplayNotificationSwitch;
    }

    public OplusAodCurvedDisplayView getCurvedDisplayView() {
        return this.mCurvedDisplayView;
    }

    @Override // com.oplus.systemui.aod.common.NotificationManager.NotificationListener
    public final void onReceiveNotification(StatusBarNotification[] statusBarNotificationArr, StatusBarNotification statusBarNotification, boolean z) {
        if (statusBarNotification == null || !z) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "CurvedDisplayManager", "onHasActiveNotifications receivedNotification == null");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "CurvedDisplayManager", "onHasActiveNotifications receivedNotification" + statusBarNotification.getPackageName());
        }
        this.mReceivedNotification = statusBarNotification;
        String packageName = statusBarNotification.getPackageName();
        if (TextUtils.equals("com.oplus.olc", packageName)) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "CurvedDisplayManager", "updateNotification, package: " + this.mReceivedNotification.getPackageName() + " id: " + this.mReceivedNotification.getId() + " isForegroundService: " + this.mReceivedNotification.getNotification().isForegroundService() + " ongoing: " + this.mReceivedNotification.isOngoing());
        }
        if (this.mReceivedNotification.getNotification().isForegroundService()) {
            LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "updateNotification: return for foreground service");
            return;
        }
        if (this.mReceivedNotification.getUser().getIdentifier() == CommonUtils.getSystemUserId() || (CommonUtils.getSystemUserId() == 0 && OplusMultiAppManager.getInstance().isMultiAppUserId(this.mReceivedNotification.getUser().getIdentifier()))) {
            int id = this.mReceivedNotification.getId();
            LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", KeyguardLogger$$ExternalSyntheticOutline0.m("showCurvedView packageName=", packageName, ",notificationID=", id));
            if (TextUtils.isEmpty(packageName)) {
                return;
            }
            StatusBarNotification statusBarNotification2 = this.mReceivedNotification;
            if (statusBarNotification2 != null && TextUtils.equals(this.mLastShownNotificationKey, statusBarNotification2.getKey()) && this.mLastShownNotificationPostTime == statusBarNotification2.getPostTime()) {
                LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "showCurvedView: skip duplicated notification, key=" + this.mReceivedNotification.getKey() + ", postTime=" + this.mReceivedNotification.getPostTime());
                return;
            }
            if (!checkCurvedState() || packageName.equals("com.android.incallui") || packageName.equals("com.google.android.dialer")) {
                return;
            }
            if (OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow()) {
                LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "showCurvedView: don't show in sub display");
                return;
            }
            StringBuilder sb = new StringBuilder("AodFeatureOptions.isExpRegion() =");
            FeatureOption.INSTANCE.getClass();
            sb.append(FeatureOption.isExpRegion());
            sb.append(" mPackages.contains(packageName) =");
            sb.append(this.mPackages.contains(packageName));
            LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", sb.toString());
            if (!FeatureOption.isExpRegion() && !this.mPackages.contains(packageName)) {
                LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "showCurvedView: don't need to show curved view");
                return;
            }
            if (this.mZenMode == 1 && (this.mZenModeNotification != 1 || this.mZenModeCurveDisplay != 1)) {
                LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "is zenmode refuse curved display");
                return;
            }
            if (SuperPowerSaveSettingsObserver.getInstance().isSuperPowerSaveState) {
                LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "is superPowerSaveModelsuperPowerSaveModel refuse curved display");
                return;
            }
            if (packageName.equals("com.tencent.mm") && id == 40) {
                return;
            }
            if (TextUtils.equals(packageName, "com.tencent.mobileqq") && (id == 2130840368 || id == 129)) {
                return;
            }
            if (AodData.getInstance(this.mContext).mIsShowingCurvedDisplay) {
                LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "is showing  notification anamation ".concat(packageName));
                return;
            }
            if (AodManager.getInstance(this.mContext).isInCall()) {
                LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "isInCall,don't show notification curved display");
                return;
            }
            Handler handler = this.mHandler;
            WeakReference weakReference = new WeakReference(this);
            ShowCurvedNotification showCurvedNotification = new ShowCurvedNotification();
            CurvedDisplayManager curvedDisplayManager = (CurvedDisplayManager) weakReference.get();
            showCurvedNotification.instance = curvedDisplayManager;
            showCurvedNotification.mNotification = curvedDisplayManager == null ? null : curvedDisplayManager.mReceivedNotification;
            handler.postDelayed(showCurvedNotification, 400L);
        }
    }

    @Override // com.oplus.systemui.aod.common.NotificationManager.NotificationListener
    public final void onRemoveNotification(StatusBarNotification[] statusBarNotificationArr, StatusBarNotification statusBarNotification) {
    }
}
