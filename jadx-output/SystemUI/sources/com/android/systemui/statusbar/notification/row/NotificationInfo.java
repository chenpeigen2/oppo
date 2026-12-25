package com.android.systemui.statusbar.notification.row;

import android.animation.TimeInterpolator;
import android.app.INotificationManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.metrics.LogMaker;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.notifications.content.icon.AppIconProvider;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.PackageDemotionInteractor;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationInfo extends LinearLayout implements NotificationGuts.GutsContent {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int mActualHeight;
    public AppIconProvider mAppIconProvider;
    public String mAppName;
    public int mAppUid;
    public ChannelEditorDialogController mChannelEditorDialogController;
    public Integer mChosenImportance;
    public String mDelegatePkg;
    public EntryAdapter mEntryAdapter;
    public OnFeedbackClickListener mFeedbackClickListener;
    public NotificationGuts mGutsContainer;
    public INotificationManager mINotificationManager;
    public boolean mIsDeviceProvisioned;
    public boolean mIsDismissable;
    public boolean mIsNonblockable;
    public boolean mIsSingleDefaultChannel;
    public boolean mIsSystemRegisteredCall;
    public MetricsLogger mMetricsLogger;
    public final NotificationInfo$$ExternalSyntheticLambda3 mOnAlert;
    public View.OnClickListener mOnCloseClickListener;
    public final NotificationInfo$$ExternalSyntheticLambda3 mOnDismissSettings;
    public OnSettingsClickListener mOnSettingsClickListener;
    public final NotificationInfo$$ExternalSyntheticLambda3 mOnSilent;
    public String mPackageName;
    public Drawable mPkgIcon;
    public PackageManager mPm;
    public boolean mPresentingChannelEditorDialog;
    public boolean mPressedApply;
    public TextView mPriorityDescriptionView;
    public NotificationListenerService.Ranking mRanking;
    public StatusBarNotification mSbn;
    public TextView mSilentDescriptionView;
    public NotificationChannel mSingleNotificationChannel;

    @VisibleForTesting
    boolean mSkipPost;
    public int mStartingChannelImportance;
    public UiEventLogger mUiEventLogger;
    public boolean mWasShownHighPriority;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface OnAppSettingsClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface OnFeedbackClickListener {
        void onClick(Intent intent);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface OnSettingsClickListener {
        void onClick(NotificationChannel notificationChannel, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class UpdateImportanceRunnable implements Runnable {
        public int mAppUid;
        public NotificationChannel mChannelToUpdate;
        public int mCurrentImportance;
        public INotificationManager mINotificationManager;
        public int mNewImportance;
        public String mPackageName;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                NotificationChannel notificationChannel = this.mChannelToUpdate;
                if (notificationChannel == null) {
                    this.mINotificationManager.setNotificationsEnabledWithImportanceLockForPackage(this.mPackageName, this.mAppUid, this.mNewImportance >= this.mCurrentImportance);
                    return;
                }
                notificationChannel.setImportance(this.mNewImportance);
                this.mChannelToUpdate.lockFields(4);
                this.mINotificationManager.updateNotificationChannelForPackage(this.mPackageName, this.mAppUid, this.mChannelToUpdate);
            } catch (RemoteException e) {
                Log.e("InfoGuts", "Unable to update notification importance", e);
            }
        }
    }

    public NotificationInfo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPresentingChannelEditorDialog = false;
        this.mSkipPost = false;
        NotificationInfo$$ExternalSyntheticLambda3 notificationInfo$$ExternalSyntheticLambda3 = new NotificationInfo$$ExternalSyntheticLambda3(0);
        notificationInfo$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnAlert = notificationInfo$$ExternalSyntheticLambda3;
        NotificationInfo$$ExternalSyntheticLambda3 notificationInfo$$ExternalSyntheticLambda32 = new NotificationInfo$$ExternalSyntheticLambda3(1);
        notificationInfo$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnSilent = notificationInfo$$ExternalSyntheticLambda32;
        NotificationInfo$$ExternalSyntheticLambda3 notificationInfo$$ExternalSyntheticLambda33 = new NotificationInfo$$ExternalSyntheticLambda3(2);
        notificationInfo$$ExternalSyntheticLambda33.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnDismissSettings = notificationInfo$$ExternalSyntheticLambda33;
    }

    private int getAlertingBehavior() {
        return !this.mWasShownHighPriority ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[LOOP:1: B:48:0x00c2->B:86:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent getAssistantFeedbackIntent(android.app.INotificationManager r7, android.content.pm.PackageManager r8, java.lang.String r9, android.service.notification.NotificationListenerService.Ranking r10) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.NotificationInfo.getAssistantFeedbackIntent(android.app.INotificationManager, android.content.pm.PackageManager, java.lang.String, android.service.notification.NotificationListenerService$Ranking):android.content.Intent");
    }

    private LogMaker getLogMaker() {
        StatusBarNotification statusBarNotification = this.mSbn;
        return statusBarNotification == null ? new LogMaker(1621) : statusBarNotification.getLogMaker().setCategory(1621);
    }

    private View.OnClickListener getSettingsOnClickListener() {
        int i = this.mAppUid;
        if (i < 0 || this.mOnSettingsClickListener == null || !this.mIsDeviceProvisioned) {
            return null;
        }
        NotificationInfo$$ExternalSyntheticLambda2 notificationInfo$$ExternalSyntheticLambda2 = new NotificationInfo$$ExternalSyntheticLambda2();
        notificationInfo$$ExternalSyntheticLambda2.f$0 = this;
        notificationInfo$$ExternalSyntheticLambda2.f$1 = i;
        VarHandle.storeStoreFence();
        return notificationInfo$$ExternalSyntheticLambda2;
    }

    public final void applyAlertingBehavior(int i, boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            TransitionSet transitionSetAddTransition = transitionSet.addTransition(new Fade(2)).addTransition(new ChangeBounds());
            Transition duration = new Fade(1).setStartDelay(150L).setDuration(200L);
            Interpolator interpolator = Interpolators.FAST_OUT_SLOW_IN;
            transitionSetAddTransition.addTransition(duration.setInterpolator(interpolator));
            transitionSet.setDuration(350L);
            transitionSet.setInterpolator((TimeInterpolator) interpolator);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        View viewFindViewById = findViewById(R.id.alert);
        View viewFindViewById2 = findViewById(R.id.silence);
        if (i == 0) {
            this.mPriorityDescriptionView.setVisibility(0);
            this.mSilentDescriptionView.setVisibility(8);
            NotificationInfo$$ExternalSyntheticLambda0 notificationInfo$$ExternalSyntheticLambda0 = new NotificationInfo$$ExternalSyntheticLambda0(0);
            notificationInfo$$ExternalSyntheticLambda0.f$0 = viewFindViewById;
            notificationInfo$$ExternalSyntheticLambda0.f$1 = viewFindViewById2;
            VarHandle.storeStoreFence();
            post(notificationInfo$$ExternalSyntheticLambda0);
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unrecognized alerting behavior: "));
                return;
            }
            this.mSilentDescriptionView.setVisibility(0);
            this.mPriorityDescriptionView.setVisibility(8);
            NotificationInfo$$ExternalSyntheticLambda0 notificationInfo$$ExternalSyntheticLambda02 = new NotificationInfo$$ExternalSyntheticLambda0(1);
            notificationInfo$$ExternalSyntheticLambda02.f$0 = viewFindViewById;
            notificationInfo$$ExternalSyntheticLambda02.f$1 = viewFindViewById2;
            VarHandle.storeStoreFence();
            post(notificationInfo$$ExternalSyntheticLambda02);
        }
        ((TextView) findViewById(R.id.done)).setText(getAlertingBehavior() != i ? R.string.inline_ok_button : R.string.inline_done_button);
    }

    public void bindInlineControls() {
        int i = 0;
        int i2 = 8;
        if (this.mIsSystemRegisteredCall) {
            findViewById(R.id.non_configurable_call_text).setVisibility(0);
            findViewById(R.id.non_configurable_text).setVisibility(8);
            findViewById(R.id.non_configurable_multichannel_text).setVisibility(8);
            findViewById(R.id.interruptiveness_settings).setVisibility(8);
            ((TextView) findViewById(R.id.done)).setText(R.string.inline_done_button);
            findViewById(R.id.turn_off_notifications).setVisibility(8);
        } else if (this.mIsNonblockable) {
            findViewById(R.id.non_configurable_text).setVisibility(0);
            findViewById(R.id.non_configurable_call_text).setVisibility(8);
            findViewById(R.id.non_configurable_multichannel_text).setVisibility(8);
            findViewById(R.id.interruptiveness_settings).setVisibility(8);
            ((TextView) findViewById(R.id.done)).setText(R.string.inline_done_button);
            findViewById(R.id.turn_off_notifications).setVisibility(8);
        } else {
            findViewById(R.id.non_configurable_call_text).setVisibility(8);
            findViewById(R.id.non_configurable_text).setVisibility(8);
            findViewById(R.id.non_configurable_multichannel_text).setVisibility(8);
            findViewById(R.id.interruptiveness_settings).setVisibility(0);
        }
        View viewFindViewById = findViewById(R.id.turn_off_notifications);
        NotificationChannel notificationChannel = this.mSingleNotificationChannel;
        NotificationInfo$$ExternalSyntheticLambda6 notificationInfo$$ExternalSyntheticLambda6 = new NotificationInfo$$ExternalSyntheticLambda6(i);
        notificationInfo$$ExternalSyntheticLambda6.f$0 = this;
        notificationInfo$$ExternalSyntheticLambda6.f$1 = notificationChannel;
        VarHandle.storeStoreFence();
        viewFindViewById.setOnClickListener(notificationInfo$$ExternalSyntheticLambda6);
        viewFindViewById.setVisibility((!viewFindViewById.hasOnClickListeners() || this.mIsNonblockable) ? 8 : 0);
        View viewFindViewById2 = findViewById(R.id.inline_dismiss);
        viewFindViewById2.setOnClickListener(this.mOnCloseClickListener);
        if (viewFindViewById2.hasOnClickListeners() && this.mIsDismissable) {
            i2 = 0;
        }
        viewFindViewById2.setVisibility(i2);
        View viewFindViewById3 = findViewById(R.id.done);
        viewFindViewById3.setOnClickListener(this.mOnDismissSettings);
        viewFindViewById3.setAccessibilityDelegate(this.mGutsContainer.getAccessibilityDelegate());
        View viewFindViewById4 = findViewById(R.id.silence);
        View viewFindViewById5 = findViewById(R.id.alert);
        viewFindViewById4.setOnClickListener(this.mOnSilent);
        viewFindViewById5.setOnClickListener(this.mOnAlert);
        applyAlertingBehavior(getAlertingBehavior(), false);
    }

    public void bindNotification(PackageManager packageManager, INotificationManager iNotificationManager, AppIconProvider appIconProvider, NotificationIconStyleProvider notificationIconStyleProvider, OnUserInteractionCallback onUserInteractionCallback, ChannelEditorDialogController channelEditorDialogController, PackageDemotionInteractor packageDemotionInteractor, String str, NotificationListenerService.Ranking ranking, StatusBarNotification statusBarNotification, EntryAdapter entryAdapter, OnSettingsClickListener onSettingsClickListener, OnAppSettingsClickListener onAppSettingsClickListener, OnFeedbackClickListener onFeedbackClickListener, UiEventLogger uiEventLogger, boolean z, boolean z2, boolean z3, boolean z4, MetricsLogger metricsLogger, View.OnClickListener onClickListener) {
        NotificationChannelGroup notificationChannelGroupForPackage;
        this.mINotificationManager = iNotificationManager;
        this.mAppIconProvider = appIconProvider;
        this.mMetricsLogger = metricsLogger;
        this.mChannelEditorDialogController = channelEditorDialogController;
        this.mPackageName = str;
        this.mSbn = statusBarNotification;
        this.mRanking = ranking;
        this.mEntryAdapter = entryAdapter;
        this.mPm = packageManager;
        this.mFeedbackClickListener = onFeedbackClickListener;
        this.mAppName = str;
        this.mOnSettingsClickListener = onSettingsClickListener;
        NotificationChannel channel = ranking.getChannel();
        this.mSingleNotificationChannel = channel;
        this.mStartingChannelImportance = channel.getImportance();
        this.mWasShownHighPriority = z4;
        this.mIsNonblockable = z2;
        this.mIsDismissable = z3;
        this.mAppUid = this.mSbn.getUid();
        this.mDelegatePkg = this.mSbn.getOpPkg();
        this.mIsDeviceProvisioned = z;
        this.mUiEventLogger = uiEventLogger;
        this.mOnCloseClickListener = onClickListener;
        int i = 1;
        this.mIsSystemRegisteredCall = this.mSbn.getNotification().isStyle(Notification.CallStyle.class) && this.mINotificationManager.isInCall(this.mSbn.getPackageName(), this.mSbn.getUid());
        this.mIsSingleDefaultChannel = this.mSingleNotificationChannel.getId().equals("miscellaneous") && this.mINotificationManager.getNumNotificationChannelsForPackage(str, this.mAppUid, false) == 1;
        CharSequence name = null;
        this.mPkgIcon = null;
        ApplicationInfo applicationInfo = (ApplicationInfo) this.mSbn.getNotification().extras.getParcelable("android.appInfo", ApplicationInfo.class);
        if (applicationInfo != null) {
            try {
                this.mAppName = String.valueOf(this.mPm.getApplicationLabel(applicationInfo));
                this.mPkgIcon = this.mAppIconProvider.getOrFetchAppIcon(applicationInfo.packageName, UserHandle.of(this.mSbn.getNormalizedUserId()), "LEGACY");
            } catch (Exception unused) {
            }
        }
        ((ImageView) findViewById(R.id.pkg_icon)).setImageDrawable(this.mPkgIcon);
        ((TextView) findViewById(R.id.pkg_name)).setText(this.mAppName);
        TextView textView = (TextView) findViewById(R.id.delegate_name);
        if (TextUtils.equals(this.mPackageName, this.mDelegatePkg)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        View viewFindViewById = findViewById(R.id.feedback);
        if (viewFindViewById != null) {
            Intent assistantFeedbackIntent = getAssistantFeedbackIntent(this.mINotificationManager, this.mPm, this.mSbn.getKey(), this.mRanking);
            if (assistantFeedbackIntent == null) {
                viewFindViewById.setVisibility(8);
            } else {
                viewFindViewById.setVisibility(0);
                NotificationInfo$$ExternalSyntheticLambda6 notificationInfo$$ExternalSyntheticLambda6 = new NotificationInfo$$ExternalSyntheticLambda6(i);
                notificationInfo$$ExternalSyntheticLambda6.f$0 = this;
                notificationInfo$$ExternalSyntheticLambda6.f$1 = assistantFeedbackIntent;
                VarHandle.storeStoreFence();
                viewFindViewById.setOnClickListener(notificationInfo$$ExternalSyntheticLambda6);
            }
        }
        if (this.mSbn.getNotification().getBridgedNotificationMetadata() == null) {
            View viewFindViewById2 = findViewById(R.id.info);
            viewFindViewById2.setOnClickListener(getSettingsOnClickListener());
            viewFindViewById2.setVisibility(viewFindViewById2.hasOnClickListeners() ? 0 : 8);
        }
        TextView textView2 = (TextView) findViewById(R.id.channel_name);
        if (this.mIsSingleDefaultChannel) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(this.mSingleNotificationChannel.getName());
        }
        NotificationChannel notificationChannel = this.mSingleNotificationChannel;
        if (notificationChannel != null && notificationChannel.getGroup() != null && (notificationChannelGroupForPackage = this.mINotificationManager.getNotificationChannelGroupForPackage(this.mSingleNotificationChannel.getGroup(), this.mPackageName, this.mAppUid)) != null) {
            name = notificationChannelGroupForPackage.getName();
        }
        TextView textView3 = (TextView) findViewById(R.id.group_name);
        if (name != null) {
            textView3.setText(name);
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        bindInlineControls();
        logUiEvent(NotificationControlsEvent.NOTIFICATION_CONTROLS_OPEN);
        this.mMetricsLogger.write(getLogMaker().setCategory(204).setType(1).setSubtype(0));
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public int getActualHeight() {
        return this.mActualHeight;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public View getContentView() {
        return this;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean handleCloseControls(boolean z, boolean z2) {
        ChannelEditorDialogController channelEditorDialogController;
        if (this.mPresentingChannelEditorDialog && (channelEditorDialogController = this.mChannelEditorDialogController) != null) {
            this.mPresentingChannelEditorDialog = false;
            channelEditorDialogController.setOnFinishListener(null);
            this.mChannelEditorDialogController.done();
        }
        if (z && !this.mIsNonblockable) {
            if (this.mChosenImportance == null) {
                this.mChosenImportance = Integer.valueOf(this.mStartingChannelImportance);
            }
            if (this.mChosenImportance != null) {
                logUiEvent(NotificationControlsEvent.NOTIFICATION_CONTROLS_SAVE_IMPORTANCE);
                MetricsLogger metricsLogger = this.mMetricsLogger;
                Integer num = this.mChosenImportance;
                metricsLogger.write(getLogMaker().setCategory(291).setType(4).setSubtype((num != null ? num.intValue() : this.mStartingChannelImportance) - this.mStartingChannelImportance));
                int iIntValue = this.mChosenImportance.intValue();
                if (this.mStartingChannelImportance != -1000 && ((this.mWasShownHighPriority && this.mChosenImportance.intValue() >= 3) || (!this.mWasShownHighPriority && this.mChosenImportance.intValue() < 3))) {
                    iIntValue = this.mStartingChannelImportance;
                }
                Handler handler = new Handler((Looper) Dependency.sDependency.getDependencyInner(Dependency.BG_LOOPER));
                INotificationManager iNotificationManager = this.mINotificationManager;
                String str = this.mPackageName;
                int i = this.mAppUid;
                NotificationChannel notificationChannel = this.mSingleNotificationChannel;
                int i2 = this.mStartingChannelImportance;
                UpdateImportanceRunnable updateImportanceRunnable = new UpdateImportanceRunnable();
                updateImportanceRunnable.mINotificationManager = iNotificationManager;
                updateImportanceRunnable.mPackageName = str;
                updateImportanceRunnable.mAppUid = i;
                updateImportanceRunnable.mChannelToUpdate = notificationChannel;
                updateImportanceRunnable.mCurrentImportance = i2;
                updateImportanceRunnable.mNewImportance = iIntValue;
                VarHandle.storeStoreFence();
                handler.post(updateImportanceRunnable);
                this.mEntryAdapter.onImportanceChanged();
            }
        }
        this.mChosenImportance = null;
        this.mPressedApply = false;
        return false;
    }

    @VisibleForTesting
    public boolean isAnimating() {
        return false;
    }

    public final void logUiEvent(NotificationControlsEvent notificationControlsEvent) {
        StatusBarNotification statusBarNotification = this.mSbn;
        if (statusBarNotification != null) {
            this.mUiEventLogger.logWithInstanceId(notificationControlsEvent, statusBarNotification.getUid(), this.mSbn.getPackageName(), this.mSbn.getInstanceId());
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean needsFalsingProtection() {
        return true;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mPriorityDescriptionView = (TextView) findViewById(R.id.alert_summary);
        this.mSilentDescriptionView = (TextView) findViewById(R.id.silence_summary);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final void onFinishedClosing() {
        bindInlineControls();
        logUiEvent(NotificationControlsEvent.NOTIFICATION_CONTROLS_CLOSE);
        this.mMetricsLogger.write(getLogMaker().setCategory(204).setType(1).setSubtype(0).setType(2));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (this.mGutsContainer == null || accessibilityEvent.getEventType() != 32) {
            return;
        }
        if (this.mGutsContainer.mExposed) {
            accessibilityEvent.getText().add(((LinearLayout) this).mContext.getString(R.string.notification_channel_controls_opened_accessibility, this.mAppName));
        } else {
            accessibilityEvent.getText().add(((LinearLayout) this).mContext.getString(R.string.notification_channel_controls_closed_accessibility, this.mAppName));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mActualHeight = getHeight();
    }

    @Override // android.view.View
    public final boolean post(Runnable runnable) {
        if (!this.mSkipPost) {
            return super.post(runnable);
        }
        runnable.run();
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public void setGutsParent(NotificationGuts notificationGuts) {
        this.mGutsContainer = notificationGuts;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean shouldBeSavedOnClose() {
        return this.mPressedApply;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean willBeRemoved() {
        return false;
    }
}
