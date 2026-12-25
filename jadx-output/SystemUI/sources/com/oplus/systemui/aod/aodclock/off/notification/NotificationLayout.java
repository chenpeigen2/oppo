package com.oplus.systemui.aod.aodclock.off.notification;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.constants.Constants;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.helper.AodClockHelper;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.common.NotificationManager;
import com.oplus.systemui.aod.utils.AodUtils;
import com.oplus.systemui.keyguard.data.quickaffordance.OplusPhoneQuickAffordanceConfig;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class NotificationLayout extends LinearLayout implements NotificationManager.NotificationListener {
    public static final String[] PREVIEW_DEFAULT_NOTIFICATION = {OplusPhoneQuickAffordanceConfig.PKG_PHONE, "com.tencent.mobileqq", "com.tencent.mm", "com.android.mms"};
    public static final String[] PREVIEW_EXPREGION_NOTIFICATION = {"facebook", Constants.KEY_MESSAGE, "twitter", "phone"};
    public ColorMatrixColorFilter mColorMatrixColorFilter;
    public final Context mContext;
    public int mDataIconSize;
    public int mDataNotificationIconMargin;
    public ArrayList mHasShowNotificationList;
    public int mIconColor;
    public int mIconSize;
    public boolean mIsNeedShowNotification;
    public boolean mIsRegister;
    public int mNotificationIconMargin;
    public HashMap mViewMap;

    public NotificationLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mIconColor = -1;
        this.mContext = context;
        int i2 = 0;
        setOrientation(0);
        initData();
        if (this.mIsNeedShowNotification) {
            clearNotificationView();
            if (AodUtils.isShowAodView()) {
                return;
            }
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isExpRegion()) {
                String[] strArr = PREVIEW_EXPREGION_NOTIFICATION;
                while (i2 < 4) {
                    updatePreviewNotificationView(strArr[i2]);
                    i2++;
                }
                return;
            }
            String[] strArr2 = PREVIEW_DEFAULT_NOTIFICATION;
            while (i2 < 4) {
                updatePreviewNotificationView(strArr2[i2]);
                i2++;
            }
        }
    }

    public final void clearNotificationView() {
        removeAllViews();
        ArrayList arrayList = this.mHasShowNotificationList;
        if (arrayList != null) {
            arrayList.clear();
        }
        HashMap map = this.mViewMap;
        if (map != null) {
            map.clear();
        }
    }

    public final void initData() {
        AodFeatureOption.INSTANCE.getClass();
        boolean z = AodFeatureOption.isSupportAod() && AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentAodSwitchEnable() && AodData.getInstance(this.mContext).getAodEnableClockOnly() == 0 && !AodData.getInstance(this.mContext).shouldUseNewRenderMethod();
        this.mIsNeedShowNotification = z;
        if (!z) {
            setVisibility(8);
            return;
        }
        this.mIconSize = getContext().getResources().getDimensionPixelSize(R.dimen.aod_notification_icon_size);
        this.mDataIconSize = getContext().getResources().getDimensionPixelSize(R.dimen.aod_data_notification_icon_size);
        this.mNotificationIconMargin = getResources().getDimensionPixelOffset(R.dimen.aod_notification_icon_margin);
        this.mDataNotificationIconMargin = getResources().getDimensionPixelOffset(R.dimen.aod_data_notification_icon_margin);
        this.mHasShowNotificationList = new ArrayList();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        this.mColorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
        this.mViewMap = new HashMap();
        AodClockHelper aodClockHelper = AodClockHelper.getInstance();
        Context context = this.mContext;
        aodClockHelper.getClass();
        this.mIconColor = AodClockHelper.getTextColorForLockScreen(context);
        setVisibility(0);
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder(" expRegion = ");
            FeatureOption.INSTANCE.getClass();
            sb.append(FeatureOption.isExpRegion());
            LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", sb.toString());
        }
    }

    @Override // com.oplus.systemui.aod.common.NotificationManager.NotificationListener
    public final void onReceiveNotification(StatusBarNotification[] statusBarNotificationArr, StatusBarNotification statusBarNotification, boolean z) {
        if (!AodData.getInstance(this.mContext).mAodIsInShow || AodManager.getInstance(this.mContext).isInCall()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "onReceiveNotification: checkStatus return");
                return;
            }
            return;
        }
        if (this.mHasShowNotificationList == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "mHasShowNotificationList == null, return");
                return;
            }
            return;
        }
        if (statusBarNotificationArr == null) {
            clearNotificationView();
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "hasNotifications == null, return");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("mIsNeedShowNotification: ");
            sb.append(this.mIsNeedShowNotification);
            sb.append("mAodDelayState: ");
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_AOD, "NotificationLayout", sb, !AodData.getInstance(this.mContext).mAodDelayState);
        }
        if (!this.mIsNeedShowNotification || AodData.getInstance(this.mContext).mAodDelayState) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "updateNotification: don't need show notification");
                return;
            }
            return;
        }
        clearNotificationView();
        for (StatusBarNotification statusBarNotification2 : statusBarNotificationArr) {
            if (statusBarNotification2.getNotification().isForegroundService()) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "updateNotification: return for foreground service");
                }
            } else if (!TextUtils.equals("com.oplus.olc", statusBarNotification2.getPackageName())) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "doUpdateNotificationView: receive notification  package: " + statusBarNotification2.getPackageName() + " id: " + statusBarNotification2.getId() + " isForegroundService: " + statusBarNotification2.getNotification().isForegroundService() + " ongoing: " + statusBarNotification2.isOngoing());
                }
                updateNotificationView(statusBarNotification2);
            }
        }
    }

    @Override // com.oplus.systemui.aod.common.NotificationManager.NotificationListener
    public final void onRemoveNotification(StatusBarNotification[] statusBarNotificationArr, StatusBarNotification statusBarNotification) {
    }

    public final void updateCurrentNotification() {
        if (AodData.getInstance(this.mContext).mAodIsInShow && !AodManager.getInstance(this.mContext).isInCall() && this.mIsNeedShowNotification) {
            StatusBarNotification[] activeNotifications = NotificationManager.getInstance(this.mContext).getActiveNotifications();
            if (activeNotifications == null || activeNotifications.length == 0) {
                clearNotificationView();
                return;
            }
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "has notification when screen off  package: " + statusBarNotification.getPackageName() + " id: " + statusBarNotification.getId() + " ongoing: " + statusBarNotification.isOngoing());
                }
                if (AodData.getInstance(this.mContext).mAodIsInShow && this.mHasShowNotificationList != null && !TextUtils.equals("com.oplus.olc", statusBarNotification.getPackageName())) {
                    updateNotificationView(statusBarNotification);
                }
            }
        }
    }

    public final void updateNotificationView(StatusBarNotification statusBarNotification) {
        Drawable applicationIcon;
        if (statusBarNotification == null) {
            return;
        }
        String packageName = statusBarNotification.getPackageName();
        if (this.mHasShowNotificationList == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "updateNotificationView: mHasShowNotificationList is null ");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug()) {
            FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("updateNotificationView: packageName is ", packageName, LogUtil.TAG_AOD, "NotificationLayout");
        }
        ImageView imageView = new ImageView(this.mContext);
        int i = this.mDataIconSize;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        layoutParams.gravity = 16;
        if (!this.mHasShowNotificationList.isEmpty()) {
            layoutParams.setMarginStart(this.mDataNotificationIconMargin);
        }
        this.mHasShowNotificationList.add(packageName);
        if (this.mHasShowNotificationList.size() >= 6) {
            applicationIcon = this.mContext.getDrawable(R.drawable.aod_clock_ellipsis_icon);
        } else {
            Icon smallIcon = statusBarNotification.getNotification().getSmallIcon();
            Context context = this.mContext;
            if (smallIcon != null) {
                applicationIcon = smallIcon.loadDrawable(context);
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "updateNotificationView: get small icon drawable");
                }
            } else {
                applicationIcon = CommonUtils.getApplicationIcon(context, packageName);
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "updateNotificationView: get desktop icon drawable");
                }
            }
        }
        if (applicationIcon == null) {
            this.mHasShowNotificationList.remove(packageName);
            return;
        }
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportRamLessAod()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "updateNotificationView: this screen is support ramless");
            }
            applicationIcon.setColorFilter(this.mColorMatrixColorFilter);
        }
        imageView.setImageDrawable(applicationIcon);
        imageView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.systemui.aod.aodclock.off.notification.NotificationLayout.1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), NotificationLayout.this.mContext.getResources().getDimension(R.dimen.keyguard_notification_capsule_icon_rounder_radius));
            }
        });
        imageView.setClipToOutline(true);
        if (this.mHasShowNotificationList.size() <= 6) {
            addView(imageView, layoutParams);
        }
        if (this.mViewMap.containsKey(packageName)) {
            return;
        }
        this.mViewMap.put(packageName, imageView);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void updatePreviewNotificationView(String str) throws Resources.NotFoundException {
        if (this.mHasShowNotificationList == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "updatePreviewNotificationView: mHasShowNotificationList is null ");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug()) {
            FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("updatePreviewNotificationView: packageName is ", str, LogUtil.TAG_AOD, "NotificationLayout");
        }
        ImageView imageView = new ImageView(this.mContext);
        int i = this.mIconSize;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        layoutParams.gravity = 16;
        if (!this.mHasShowNotificationList.isEmpty()) {
            layoutParams.setMarginStart(this.mNotificationIconMargin);
        }
        this.mHasShowNotificationList.add(str);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -973170826:
                if (str.equals("com.tencent.mm")) {
                    c = 0;
                    break;
                }
                break;
            case -916346253:
                if (str.equals("twitter")) {
                    c = 1;
                    break;
                }
                break;
            case -845193793:
                if (str.equals(OplusPhoneQuickAffordanceConfig.PKG_PHONE)) {
                    c = 2;
                    break;
                }
                break;
            case -695601689:
                if (str.equals("com.android.mms")) {
                    c = 3;
                    break;
                }
                break;
            case 106642798:
                if (str.equals("phone")) {
                    c = 4;
                    break;
                }
                break;
            case 361910168:
                if (str.equals("com.tencent.mobileqq")) {
                    c = 5;
                    break;
                }
                break;
            case 497130182:
                if (str.equals("facebook")) {
                    c = 6;
                    break;
                }
                break;
            case 954925063:
                if (str.equals(Constants.KEY_MESSAGE)) {
                    c = 7;
                    break;
                }
                break;
        }
        Drawable drawable = null;
        switch (c) {
            case 0:
                drawable = getResources().getDrawable(R.drawable.aod_notification_wechat, null);
                break;
            case 1:
                drawable = getResources().getDrawable(R.drawable.aod_exp_notification_twitter, null);
                break;
            case 2:
                drawable = getResources().getDrawable(R.drawable.aod_notification_tel, null);
                break;
            case 3:
                drawable = getResources().getDrawable(R.drawable.aod_notification_message, null);
                break;
            case 4:
                drawable = getResources().getDrawable(R.drawable.aod_exp_notification_phone, null);
                break;
            case 5:
                drawable = getResources().getDrawable(R.drawable.aod_notification_qq, null);
                break;
            case 6:
                drawable = getResources().getDrawable(R.drawable.aod_exp_notification_facebook, null);
                break;
            case 7:
                drawable = getResources().getDrawable(R.drawable.aod_exp_notification_message, null);
                break;
            default:
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "getPreviewDrawable: pacekageName is others");
                    break;
                }
                break;
        }
        if (drawable != null) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isExpRegion()) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "getPreviewDrawable: start tint drawable");
                }
                drawable.mutate().setTint(this.mIconColor);
            }
        }
        if (drawable == null) {
            this.mHasShowNotificationList.remove(str);
            return;
        }
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportRamLessAod()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "NotificationLayout", "updatePreviewNotificationView: this screen is support ramless");
            }
            drawable.setColorFilter(this.mColorMatrixColorFilter);
        }
        imageView.setImageDrawable(drawable);
        if (this.mHasShowNotificationList.size() <= 6) {
            addView(imageView, layoutParams);
        }
        if (this.mViewMap.containsKey(str)) {
            return;
        }
        this.mViewMap.put(str, imageView);
    }

    public NotificationLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NotificationLayout(Context context) {
        this(context, null);
    }
}
