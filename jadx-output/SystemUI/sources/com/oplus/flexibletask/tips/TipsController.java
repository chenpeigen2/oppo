package com.oplus.flexibletask.tips;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.UserHandle;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.ShellExecutor;
import com.coloros.operationmanual.sdk.OperationManualHelper;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.flexibletask.common.FlexibleTaskPositionInfo;
import com.oplus.flexibletask.common.FlexibleTaskSharedPrefHelper;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.flexibletask.utils.LogUtils;
import com.oplus.zoom.common.ZoomDisplayController;
import com.oplus.zoom.common.ZoomInsetsController;
import com.oplus.zoom.common.ZoomSettingDispatcher;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class TipsController implements ZoomSettingDispatcher.CallbackListener, ZoomInsetsController.ImePositionListener, FlexibleUtils.NotificationClickListener {
    private static final int ANIM_VIEW_HEIGHT = 240;
    private static final int ANIM_VIEW_HEIGHT_FOLD = 179;
    private static final int ANIM_VIEW_HEIGHT_PAD = 178;
    private static final String COMMUNITY_GROUP = "community";
    private static final String COMMUNITY_KEY = "community";
    private static final String COMMUNITY_URI = "opluscommunity://www.community.com/detail?article_id=402473478";
    private static final String COMMUNITY_URI_NEW = "opluscommunity://www.community.com/detail?article_id=402639046";
    private static final int FLEXIBLE_BUTTON_MODE = 0;
    private static final String FLEXIBLE_CHANNEL = "FLEXIBLE";
    private static final String FLEXIBLE_FIRST_EXIT = "FlexibleFirstExit";
    private static final int FLEXIBLE_GESTURE_MODE = 1;
    private static final String FREEFORM_RECOMMEND_TAG = "FZTJ0051";
    private static final int Max_FLEXIBLE_COUNT = 49;
    private static final String NOTIFICATION_ACTIVITY_KEY = "notification_activity";
    private static final String NOTIFICATION_TAG = "FLEXIBLE_USAGE_GUIDE";
    private static final String NOTIFICATION_USERID_KEY = "notification_userid";
    private static final String OPPO_COMMUNITY = "com.oppo.community";
    private static final String PACKAGE_SAFECONTROL_APP = "com.oplus.safecenter";
    private static final String TAG = "TipsController";
    private static WeakReference<FlexibleUtils.NotificationClickListener> sListenerRef;
    private final Context mContext;
    private TipsManager mDoubleTapSwitchAppTipsManager;
    private TipsManager mDragToFloatTipsManager;
    private FlexibleTaskLingGuangTipsManager mFlexibleTaskLingGuangTipsManager;
    private TipsManager mFlingToFloatTipsManager;
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private TipsManager mMiniGestureCloseTipsManager;
    private TipsManager mMiniTipsManager;
    private TipsManager mNormalLowerHandleTipsManager;
    private NotificationManager mNotificationManager;
    private int mIsTipsViewShowing = 0;
    private boolean mHideAllTips = false;
    private int mLastFlexibleTaskState = 0;
    private int mCurrentMode = 1;
    private int mNextFreeformMode = 1;
    private Dialog mModeChooseBottomDialog = null;
    private boolean mHaveShowMini = false;
    private boolean mHaveFlingToFloat = false;
    private boolean mCanShowDoubleTapTip = true;
    private int mCurrentUserId = ActivityManager.getCurrentUser();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public class NotificationClickReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra(TipsController.NOTIFICATION_USERID_KEY, -1);
            LogUtils.d(TipsController.TAG, "notification clicked, userid: " + intExtra);
            if (intExtra != -1 && TipsController.sListenerRef != null && TipsController.sListenerRef.get() != null) {
                ((FlexibleUtils.NotificationClickListener) TipsController.sListenerRef.get()).onNotificationClicked(intExtra);
            }
            Intent intent2 = (Intent) intent.getParcelableExtra(TipsController.NOTIFICATION_ACTIVITY_KEY);
            if (intent2 != null) {
                intent2.addFlags(268435456);
                context.startActivity(intent2);
            }
        }
    }

    public TipsController(Context context, Handler handler, ShellExecutor shellExecutor) {
        this.mContext = context;
        this.mMainHandler = handler;
        this.mMainExecutor = shellExecutor;
        initManager(context);
        ZoomSettingDispatcher.getInstance().addCallbackListener(this);
        ZoomInsetsController.getInstance().addImePositionListener(this);
        this.mFlexibleTaskLingGuangTipsManager = new FlexibleTaskLingGuangTipsManager(context, handler, shellExecutor);
        setClickListener(this);
    }

    private void adjustParamForAnimView(EffectiveAnimationView effectiveAnimationView, EffectiveAnimationView effectiveAnimationView2) {
        int i;
        int i2;
        int iDip2px;
        if (FlexibleUtils.isTabletDevice()) {
            i = R.raw.button_mode_anim_pad;
            i2 = R.raw.gesture_mode_anim_pad;
            iDip2px = FlexibleUtils.dip2px(this.mContext, 178.0f);
        } else if (FlexibleUtils.isFoldDevice() && !FlexibleUtils.isFlipDevice() && FlexibleUtils.isFoldOpenMode(this.mContext)) {
            i = R.raw.button_mode_anim_fold;
            i2 = R.raw.gesture_mode_anim_fold;
            iDip2px = FlexibleUtils.dip2px(this.mContext, 179.0f);
        } else {
            i = R.raw.button_mode_anim;
            i2 = R.raw.gesture_mode_anim;
            iDip2px = FlexibleUtils.dip2px(this.mContext, 240.0f);
        }
        effectiveAnimationView.setAnimation(i);
        effectiveAnimationView2.setAnimation(i2);
        effectiveAnimationView.setRepeatCount(-1);
        effectiveAnimationView2.setRepeatCount(-1);
        ViewGroup.LayoutParams layoutParams = effectiveAnimationView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = effectiveAnimationView2.getLayoutParams();
        layoutParams.height = iDip2px;
        layoutParams2.height = iDip2px;
        effectiveAnimationView.setLayoutParams(layoutParams);
        effectiveAnimationView2.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeSimpleModeBehavior(int i) {
        Context context = this.mContext;
        if (context == null) {
            LogUtils.w(TAG, "changeSimpleModeBehavior fail for context is null");
            return;
        }
        Settings.System.putInt(context.getContentResolver(), "setting_zoom_simple_mode", i);
        LogUtils.d(TAG, "Change SimpleMode to " + i);
    }

    private NotificationChannel createChannel() {
        NotificationManager notificationManager = this.mNotificationManager;
        if (notificationManager == null) {
            LogUtils.e(TAG, "createChannel error,NotificationManager null");
            return null;
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel(FLEXIBLE_CHANNEL);
        if (notificationChannel != null) {
            return notificationChannel;
        }
        NotificationChannel notificationChannel2 = new NotificationChannel(FLEXIBLE_CHANNEL, this.mContext.getString(R.string.flexible_notification_usage_guide_channel), 4);
        notificationChannel2.setSound(null, null);
        this.mNotificationManager.createNotificationChannel(notificationChannel2);
        return notificationChannel2;
    }

    private int getString(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        Locale locale = configuration != null ? configuration.locale : null;
        return (locale == null || !locale.getLanguage().startsWith("ka")) ? android.R.string.ok : R.string.ok;
    }

    private boolean isAppLock(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ComponentName componentName = runningTaskInfo.topActivity;
        if (componentName == null || !"com.oplus.safecenter".equals(componentName.getPackageName())) {
            return false;
        }
        LogUtils.d(TAG, "isAppLock we will not show tips componentName:" + componentName);
        return true;
    }

    private boolean isLargeScreenDisplay() {
        if (FlexibleUtils.isFoldDevice() && !FlexibleUtils.isFlipDevice() && FlexibleUtils.isFoldOpenMode(this.mContext)) {
            return true;
        }
        return FlexibleUtils.isTabletDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initManager$0(FlexibleTaskPositionInfo flexibleTaskPositionInfo) {
        this.mCanShowDoubleTapTip = true;
        LogUtils.d(TAG, "close tip dismissed, restore mCanShowDoubleTapTip=true");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showTipsInFlexibleTaskIfNeed$1(FlexibleTaskPositionInfo flexibleTaskPositionInfo, int i) {
        showLingGuangTipsView(flexibleTaskPositionInfo, 105, this.mFlexibleTaskLingGuangTipsManager, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.coloros.operationmanual.sdk.OperationManualHelper] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    private void sendTagAndClear(Context context, String str) {
        String string = "sendTagAndClear send tag: ";
        try {
            try {
                FlexibleTaskSharedPrefHelper.clearTagList(context);
                OperationManualHelper.INSTANCE.sendTag(context, str);
                context = new StringBuilder("sendTagAndClear send tag: ");
            } catch (Exception e) {
                LogUtils.e(TAG, "sendTagAndClear error:" + e.toString());
                OperationManualHelper.INSTANCE.sendTag(context, str);
                context = new StringBuilder("sendTagAndClear send tag: ");
            }
            context.append(str);
            string = context.toString();
            LogUtils.d(TAG, string);
        } catch (Throwable th) {
            OperationManualHelper.INSTANCE.sendTag(context, str);
            LogUtils.d(TAG, string + str);
            throw th;
        }
    }

    private void setClickListener(FlexibleUtils.NotificationClickListener notificationClickListener) {
        sListenerRef = new WeakReference<>(notificationClickListener);
    }

    private DialogInterface.OnClickListener setPositiveButtonListener(final FlexibleTaskPositionInfo flexibleTaskPositionInfo) {
        return new DialogInterface.OnClickListener() { // from class: com.oplus.flexibletask.tips.TipsController.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (TipsController.this.mCurrentMode != TipsController.this.mNextFreeformMode) {
                    TipsController tipsController = TipsController.this;
                    tipsController.changeSimpleModeBehavior(tipsController.mNextFreeformMode);
                    int i2 = TipsController.this.mNextFreeformMode;
                    TipsController tipsController2 = TipsController.this;
                    if (i2 != 1) {
                        tipsController2.hideAllTipsView(0);
                        return;
                    }
                    int lingGuangTipsTag = tipsController2.mFlexibleTaskLingGuangTipsManager.getLingGuangTipsTag(TipsController.this.mCurrentUserId, TipsController.this.mContext);
                    LogUtils.d(TipsController.TAG, "switch gesture LingGuangTipsTag=" + lingGuangTipsTag);
                    if (lingGuangTipsTag != -1) {
                        LogUtils.d(TipsController.TAG, "switch gesture mode to show bottom handle tips");
                        TipsController tipsController3 = TipsController.this;
                        tipsController3.showLingGuangTipsView(flexibleTaskPositionInfo, 105, tipsController3.mFlexibleTaskLingGuangTipsManager, lingGuangTipsTag);
                    }
                }
            }
        };
    }

    private void setRadioGroupListener(RadioGroup radioGroup, final EffectiveAnimationView effectiveAnimationView, final EffectiveAnimationView effectiveAnimationView2, RadioButton radioButton, RadioButton radioButton2) {
        if (radioGroup == null) {
            return;
        }
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.oplus.flexibletask.tips.TipsController.1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            @SuppressLint({"NonConstantResourceId", "ResourceAsColor"})
            public void onCheckedChanged(RadioGroup radioGroup2, int i) {
                if (i == R.id.button_mode_btn) {
                    TipsController.this.mNextFreeformMode = 0;
                    effectiveAnimationView.playAnimation();
                    effectiveAnimationView2.cancelAnimation();
                    effectiveAnimationView2.setProgress(0.0f);
                    return;
                }
                if (i == R.id.gesture_mode_btn) {
                    TipsController.this.mNextFreeformMode = 1;
                    effectiveAnimationView2.playAnimation();
                    effectiveAnimationView.cancelAnimation();
                    effectiveAnimationView.setProgress(0.0f);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLingGuangTipsView(FlexibleTaskPositionInfo flexibleTaskPositionInfo, int i, FlexibleTaskLingGuangTipsManager flexibleTaskLingGuangTipsManager, int i2) {
        if (flexibleTaskLingGuangTipsManager == null) {
            return;
        }
        if (this.mIsTipsViewShowing == i) {
            LogUtils.w(TAG, "is tip view showing on zoom show");
            return;
        }
        hideAllTipsView(0);
        this.mHideAllTips = false;
        LogUtils.d(TAG, "showLingGuangTipsView:" + flexibleTaskPositionInfo + " flag :" + i + " tag=" + i2);
        setIsTipsViewShowing(i);
        this.mFlexibleTaskLingGuangTipsManager.showLingGuangTipsIfNeed(flexibleTaskPositionInfo, i2, this.mCurrentUserId, this);
    }

    private void showNotification() throws NoSuchMethodException, PackageManager.NameNotFoundException, SecurityException {
        LogUtils.d(TAG, "showNotification");
        if (this.mCurrentUserId != this.mContext.getUserId()) {
            LogUtils.w(TAG, "showNotification not support multi-user");
            return;
        }
        if (this.mNotificationManager == null) {
            this.mNotificationManager = (NotificationManager) this.mContext.getSystemService("notification");
        }
        PackageManager packageManager = this.mContext.getPackageManager();
        if (this.mNotificationManager == null || packageManager == null) {
            LogUtils.e(TAG, "showNotification error, manager null");
            return;
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(OPPO_COMMUNITY, 0);
            Icon iconCreateWithResource = Icon.createWithResource(packageManager.getResourcesForApplication(applicationInfo), applicationInfo.iconRes);
            NotificationChannel notificationChannelCreateChannel = createChannel();
            if (notificationChannelCreateChannel == null) {
                LogUtils.e(TAG, "showNotification error, communityChannel null");
                return;
            }
            String string = this.mContext.getString(R.string.flexible_notification_usage_guide_title);
            String string2 = this.mContext.getString(R.string.flexible_notification_click_to_community);
            String uriForFlexibleWindow = FlexibleUtils.getUriForFlexibleWindow("community");
            if (uriForFlexibleWindow == null) {
                LogUtils.e(TAG, "showNotification error, communityUri from RUS null, try local uri");
                uriForFlexibleWindow = COMMUNITY_URI_NEW;
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(this.mContext, 0, new Intent(this.mContext, (Class<?>) NotificationClickReceiver.class).putExtra(NOTIFICATION_ACTIVITY_KEY, new Intent("android.intent.action.VIEW", Uri.parse(uriForFlexibleWindow))).putExtra(NOTIFICATION_USERID_KEY, this.mCurrentUserId), 67108864);
            Bundle bundle = new Bundle();
            bundle.putString("android.substName", packageManager.getApplicationLabel(applicationInfo).toString());
            Notification notificationBuild = new Notification.Builder(this.mContext, notificationChannelCreateChannel.getId()).setSmallIcon(iconCreateWithResource).setContentTitle(string).setContentText(string2).setCategory("sys").setGroup("community").setAutoCancel(true).setContentIntent(broadcast).setExtras(bundle).build();
            Notification notificationBuild2 = new Notification.Builder(this.mContext, notificationChannelCreateChannel.getId()).setSmallIcon(iconCreateWithResource).setContentTitle(string).setContentText(string2).setGroup("community").setGroupSummary(true).setExtras(bundle).build();
            this.mNotificationManager.notifyAsUser(NOTIFICATION_TAG, 1, notificationBuild, UserHandle.of(this.mCurrentUserId));
            this.mNotificationManager.notifyAsUser(NOTIFICATION_TAG, 0, notificationBuild2, UserHandle.of(this.mCurrentUserId));
            FlexibleTaskSharedPrefHelper.putInt(this.mContext, FLEXIBLE_FIRST_EXIT, 1);
        } catch (PackageManager.NameNotFoundException | IllegalArgumentException unused) {
            LogUtils.e(TAG, "showNotification error, can't find oppo community");
        }
    }

    private void showTipsView(FlexibleTaskPositionInfo flexibleTaskPositionInfo, int i, TipsManager tipsManager) {
        if (tipsManager == null) {
            return;
        }
        if (this.mIsTipsViewShowing == i) {
            LogUtils.w(TAG, "is tip view showing on zoom show");
            return;
        }
        hideAllTipsView(0);
        this.mHideAllTips = false;
        LogUtils.d(TAG, "showTipsView:" + flexibleTaskPositionInfo + " flag :" + i);
        setIsTipsViewShowing(i);
        tipsManager.showTips(flexibleTaskPositionInfo, i);
        FlexibleTaskSharedPrefHelper.putInt(this.mContext, TipsManager.getTipsFlagName(i) + "_" + this.mCurrentUserId, 1);
    }

    public void dismissModeChooseBottomDialogIfNeed() {
        Dialog dialog = this.mModeChooseBottomDialog;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.mModeChooseBottomDialog.dismiss();
        LogUtils.d(TAG, "dismiss ModeChooseBottomDialog");
    }

    public boolean haveFlingToFloat() {
        Context context = this.mContext;
        StringBuilder sb = new StringBuilder("FlingToFloat_");
        sb.append(this.mCurrentUserId);
        return FlexibleTaskSharedPrefHelper.getInt(context, sb.toString(), 0) == 1;
    }

    public void hideAllTipsView(int i) {
        if (this.mDragToFloatTipsManager == null || this.mMiniTipsManager == null || this.mMiniGestureCloseTipsManager == null || this.mFlingToFloatTipsManager == null || this.mNormalLowerHandleTipsManager == null || this.mDoubleTapSwitchAppTipsManager == null) {
            LogUtils.w(TAG, "hideAllTipsView error, manager null");
            return;
        }
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "hideAllTipsView reason:", " caller:");
        sbM.append(Debug.getCallers(6));
        LogUtils.d(TAG, sbM.toString());
        this.mHideAllTips = true;
        this.mMiniTipsManager.lambda$new$0();
        this.mMiniGestureCloseTipsManager.lambda$new$0();
        this.mFlingToFloatTipsManager.lambda$new$0();
        this.mNormalLowerHandleTipsManager.lambda$new$0();
        this.mDragToFloatTipsManager.lambda$new$0();
        this.mDoubleTapSwitchAppTipsManager.lambda$new$0();
        this.mFlexibleTaskLingGuangTipsManager.hideLingGuangTips(i, this);
        setIsTipsViewShowing(0);
    }

    public void initManager(Context context) {
        this.mMiniTipsManager = new TipsManager(context);
        this.mMiniGestureCloseTipsManager = new TipsManager(context);
        this.mFlingToFloatTipsManager = new TipsManager(context);
        this.mNormalLowerHandleTipsManager = new TipsManager(context);
        this.mDragToFloatTipsManager = new TipsManager(context);
        this.mDoubleTapSwitchAppTipsManager = new TipsManager(context);
        TipsManager tipsManager = this.mMiniGestureCloseTipsManager;
        TipsController$$ExternalSyntheticLambda2 tipsController$$ExternalSyntheticLambda2 = new TipsController$$ExternalSyntheticLambda2();
        tipsController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        tipsManager.setTipsChangeListener(tipsController$$ExternalSyntheticLambda2);
    }

    @Override // com.oplus.zoom.common.ZoomInsetsController.ImePositionListener
    public void onImePositionChanged(int i, boolean z, int i2, boolean z2) {
        if (!z || z2) {
            return;
        }
        hideAllTipsView(0);
    }

    @Override // com.oplus.flexibletask.utils.FlexibleUtils.NotificationClickListener
    public void onNotificationClicked(int i) {
        FlexibleTaskSharedPrefHelper.putInt(this.mContext, FlexibleUtils.NOTIFICATION_CLICKED_TAG + i, 1);
    }

    @Override // com.oplus.zoom.common.ZoomSettingDispatcher.CallbackListener
    public void onUserSwitched(int i) {
        this.mCurrentUserId = i;
    }

    public void sendTagToBreenoRecommendIfNeed() {
        String str = "BreenoRecommend_" + this.mCurrentUserId;
        int i = FlexibleTaskSharedPrefHelper.getInt(this.mContext, str, 0);
        if (i > 49) {
            return;
        }
        String tagByVersionAndCount = FlexibleUtils.getTagByVersionAndCount(i, FlexibleUtils.isFoldDevice());
        if (!tagByVersionAndCount.equals(FlexibleUtils.DEFAULT_TAG)) {
            sendTagAndClear(this.mContext, tagByVersionAndCount);
        }
        FlexibleTaskSharedPrefHelper.putInt(this.mContext, str, i + 1);
    }

    public void setIsTipsViewShowing(int i) {
        this.mIsTipsViewShowing = i;
    }

    public void setLastFlexibleTaskState(int i) {
        if (i != this.mLastFlexibleTaskState) {
            this.mLastFlexibleTaskState = i;
        }
    }

    public void showDragToFloatTips(FlexibleTaskPositionInfo flexibleTaskPositionInfo) {
        if (flexibleTaskPositionInfo == null) {
            return;
        }
        if (FlexibleTaskSharedPrefHelper.getInt(this.mContext, TipsManager.getTipsFlagName(104) + "_" + this.mCurrentUserId, 0) == 0) {
            showTipsView(flexibleTaskPositionInfo, 104, this.mDragToFloatTipsManager);
            LogUtils.d(TAG, "showDragToFloatTips drag to float tips");
        }
    }

    /* renamed from: showModeChooseBottomDialog, reason: merged with bridge method [inline-methods] */
    public void lambda$showTipsInFlexibleTaskIfNeed$2(FlexibleTaskPositionInfo flexibleTaskPositionInfo) {
        TipsController tipsController;
        if (FlexibleUtils.isAgingVersion() || FlexibleUtils.isAutoTest() || FlexibleUtils.getSystemApiLevel() > 34) {
            return;
        }
        int intForUser = Settings.System.getIntForUser(this.mContext.getContentResolver(), "setting_zoom_simple_mode", 1, -2);
        this.mCurrentMode = intForUser;
        Context context = this.mContext;
        if (intForUser == 1) {
            FlexibleTaskSharedPrefHelper.putInt(context, "ModeChooseBottomDialog_" + this.mCurrentUserId, 1);
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.mode_switch_view, (ViewGroup) null);
        if (viewInflate != null) {
            EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) viewInflate.findViewById(R.id.button_mode_anim);
            EffectiveAnimationView effectiveAnimationView2 = (EffectiveAnimationView) viewInflate.findViewById(R.id.gesture_mode_anim);
            RadioGroup radioGroup = (RadioGroup) viewInflate.findViewById(R.id.mode_switch_group);
            RadioButton radioButton = (RadioButton) viewInflate.findViewById(R.id.button_mode_btn);
            RadioButton radioButton2 = (RadioButton) viewInflate.findViewById(R.id.gesture_mode_btn);
            if (effectiveAnimationView == null || effectiveAnimationView2 == null || radioGroup == null || radioButton2 == null || radioButton == null) {
                tipsController = this;
            } else {
                adjustParamForAnimView(effectiveAnimationView, effectiveAnimationView2);
                radioGroup.check(R.id.gesture_mode_btn);
                effectiveAnimationView2.playAnimation();
                tipsController = this;
                tipsController.setRadioGroupListener(radioGroup, effectiveAnimationView, effectiveAnimationView2, radioButton, radioButton2);
            }
            AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(tipsController.mContext, com.android.systemui.R.style.COUIAlertDialog_BottomAssignment).setView(viewInflate).setNegativeButton(android.R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(tipsController.getString(tipsController.mContext), tipsController.setPositiveButtonListener(flexibleTaskPositionInfo)).create();
            tipsController.mModeChooseBottomDialog = alertDialogCreate;
            if (alertDialogCreate.getWindow() != null) {
                tipsController.mModeChooseBottomDialog.getWindow().setType(FlexibleUtils.FLEXIBLE_TASK_CLOSE_EVENT);
                tipsController.mModeChooseBottomDialog.getWindow().addPrivateFlags(16);
                tipsController.mModeChooseBottomDialog.show();
                FlexibleTaskSharedPrefHelper.putInt(tipsController.mContext, "ModeChooseBottomDialog_" + tipsController.mCurrentUserId, 1);
            }
        }
    }

    public void showNotificationWhenFirstExit(int i) {
        int i2 = FlexibleTaskSharedPrefHelper.getInt(this.mContext, "BreenoRecommend_" + this.mCurrentUserId, 0);
        Context context = this.mContext;
        StringBuilder sb = new StringBuilder(FlexibleUtils.NOTIFICATION_CLICKED_TAG);
        sb.append(this.mCurrentUserId);
        boolean z = FlexibleTaskSharedPrefHelper.getInt(context, sb.toString(), 0) == 0;
        LogUtils.d(TAG, "showNotificationWhenFirstExit count = " + i2 + ",isUnclicked = " + z);
        if (i == 0 && z) {
            if ((i2 == 0 || i2 == 49) && FlexibleUtils.isExpRegion()) {
                showNotification();
            }
        }
    }

    public void showTipsInFlexibleTaskIfNeed(FlexibleTaskPositionInfo flexibleTaskPositionInfo, int i, ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (flexibleTaskPositionInfo == null || i == this.mLastFlexibleTaskState || runningTaskInfo == null || isAppLock(runningTaskInfo)) {
            return;
        }
        if (!this.mHideAllTips) {
            hideAllTipsView(0);
        }
        LogUtils.d(TAG, "showTipsInFlexibleTaskIfNeed currentState:" + i);
        if (i == 1) {
            flexibleTaskPositionInfo.setFlexibleTaskCaptionViewMaxScale(FlexibleUtils.getFlexibleTaskCaptionViewMaxScale(runningTaskInfo));
            int lingGuangTipsTag = this.mFlexibleTaskLingGuangTipsManager.getLingGuangTipsTag(this.mCurrentUserId, this.mContext);
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(lingGuangTipsTag, "showTipsInFlexibleTaskIfNeed tag=", " userId=");
            sbM.append(this.mCurrentUserId);
            LogUtils.d(TAG, sbM.toString());
            int i2 = FlexibleTaskSharedPrefHelper.getInt(this.mContext, "ModeChooseBottomDialog_" + this.mCurrentUserId, 0);
            if (lingGuangTipsTag != -1) {
                int intForUser = Settings.System.getIntForUser(this.mContext.getContentResolver(), "setting_zoom_simple_mode", 1, -2);
                this.mCurrentMode = intForUser;
                if (1 == intForUser) {
                    LogUtils.d(TAG, "showTipsInFlexibleTaskIfNeed bottom handle tips");
                    ShellExecutor shellExecutor = this.mMainExecutor;
                    TipsController$$ExternalSyntheticLambda0 tipsController$$ExternalSyntheticLambda0 = new TipsController$$ExternalSyntheticLambda0();
                    tipsController$$ExternalSyntheticLambda0.f$0 = this;
                    tipsController$$ExternalSyntheticLambda0.f$1 = flexibleTaskPositionInfo;
                    tipsController$$ExternalSyntheticLambda0.f$2 = lingGuangTipsTag;
                    VarHandle.storeStoreFence();
                    shellExecutor.execute(tipsController$$ExternalSyntheticLambda0);
                }
            }
            if (i2 == 0 && (isLargeScreenDisplay() || !ZoomDisplayController.getInstance().isLandscape())) {
                Handler handler = this.mMainHandler;
                TipsController$$ExternalSyntheticLambda1 tipsController$$ExternalSyntheticLambda1 = new TipsController$$ExternalSyntheticLambda1();
                tipsController$$ExternalSyntheticLambda1.f$0 = this;
                tipsController$$ExternalSyntheticLambda1.f$1 = flexibleTaskPositionInfo;
                VarHandle.storeStoreFence();
                handler.post(tipsController$$ExternalSyntheticLambda1);
                LogUtils.d(TAG, "showTipsInFlexibleTaskIfNeed show mode switch Dialog");
            }
            if (this.mLastFlexibleTaskState == 4) {
                if (FlexibleTaskSharedPrefHelper.getInt(this.mContext, TipsManager.getTipsFlagName(102) + "_" + this.mCurrentUserId, 0) == 0 && !haveFlingToFloat()) {
                    int intForUser2 = Settings.System.getIntForUser(this.mContext.getContentResolver(), "setting_zoom_simple_mode", 1, -2);
                    this.mCurrentMode = intForUser2;
                    if (intForUser2 == 1) {
                        LogUtils.d(TAG, "showTipsInFlexibleTaskIfNeed fling to float tips");
                        showTipsView(flexibleTaskPositionInfo, 102, this.mFlingToFloatTipsManager);
                    }
                }
            }
        } else if (i == 2) {
            if (FlexibleUtils.isStateFromSuperMini(runningTaskInfo)) {
                return;
            }
            boolean z = FlexibleUtils.getFlexibleAnimatingType(runningTaskInfo) == 101;
            int i3 = FlexibleTaskSharedPrefHelper.getInt(this.mContext, TipsManager.getTipsFlagName(106) + "_" + this.mCurrentUserId, 0);
            if (FlexibleTaskSharedPrefHelper.getInt(this.mContext, TipsManager.getTipsFlagName(101) + "_" + this.mCurrentUserId, 0) == 0 && this.mHaveShowMini) {
                LogUtils.d(TAG, "showTipsInFlexibleTaskIfNeed mini state gesture close");
                showTipsView(flexibleTaskPositionInfo, 101, this.mMiniGestureCloseTipsManager);
                this.mCanShowDoubleTapTip = false;
            } else if (z && i3 == 0 && this.mCanShowDoubleTapTip) {
                LogUtils.d(TAG, "showTipsInFlexibleTaskIfNeed double tap to switch app tips");
                showTipsView(flexibleTaskPositionInfo, 106, this.mDoubleTapSwitchAppTipsManager);
            }
            this.mHaveShowMini = true;
        }
        setLastFlexibleTaskState(i);
    }

    public void updateFlingToFloat() {
        if (this.mHaveFlingToFloat) {
            return;
        }
        FlexibleTaskSharedPrefHelper.putInt(this.mContext, "FlingToFloat_" + this.mCurrentUserId, 1);
        this.mHaveFlingToFloat = true;
    }

    public void updateHideAllTipsTag(int i) {
        if (this.mHideAllTips) {
            this.mHideAllTips = false;
            setIsTipsViewShowing(i);
            LogUtils.d(TAG, "updateHideAllTipsTag will update mHideAllTips false reason:last hide lingguang but not hide ");
        }
    }
}
