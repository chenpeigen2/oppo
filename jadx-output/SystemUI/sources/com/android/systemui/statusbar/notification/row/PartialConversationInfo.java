package com.android.systemui.statusbar.notification.row;

import android.app.INotificationManager;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.NotificationInfo;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class PartialConversationInfo extends LinearLayout implements NotificationGuts.GutsContent {
    public String mAppName;
    public int mAppUid;
    public ChannelEditorDialogController mChannelEditorDialogController;
    public String mDelegatePkg;
    public NotificationGutsManager$$ExternalSyntheticLambda3 mFeedbackClickListener;
    public NotificationGuts mGutsContainer;
    public INotificationManager mINotificationManager;
    public boolean mIsDeviceProvisioned;
    public boolean mIsNonBlockable;
    public NotificationChannel mNotificationChannel;
    public final PartialConversationInfo$$ExternalSyntheticLambda0 mOnDone;
    public NotificationInfo.OnSettingsClickListener mOnSettingsClickListener;
    public String mPackageName;
    public Drawable mPkgIcon;
    public PackageManager mPm;
    public boolean mPresentingChannelEditorDialog;
    public NotificationListenerService.Ranking mRanking;
    public StatusBarNotification mSbn;

    @VisibleForTesting
    boolean mSkipPost;

    public PartialConversationInfo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPresentingChannelEditorDialog = false;
        this.mSkipPost = false;
        PartialConversationInfo$$ExternalSyntheticLambda0 partialConversationInfo$$ExternalSyntheticLambda0 = new PartialConversationInfo$$ExternalSyntheticLambda0(0);
        partialConversationInfo$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnDone = partialConversationInfo$$ExternalSyntheticLambda0;
    }

    private View.OnClickListener getSettingsOnClickListener() {
        int i = this.mAppUid;
        if (i < 0 || this.mOnSettingsClickListener == null || !this.mIsDeviceProvisioned) {
            return null;
        }
        PartialConversationInfo$$ExternalSyntheticLambda2 partialConversationInfo$$ExternalSyntheticLambda2 = new PartialConversationInfo$$ExternalSyntheticLambda2();
        partialConversationInfo$$ExternalSyntheticLambda2.f$0 = this;
        partialConversationInfo$$ExternalSyntheticLambda2.f$1 = i;
        VarHandle.storeStoreFence();
        return partialConversationInfo$$ExternalSyntheticLambda2;
    }

    private View.OnClickListener getTurnOffNotificationsClickListener() {
        PartialConversationInfo$$ExternalSyntheticLambda0 partialConversationInfo$$ExternalSyntheticLambda0 = new PartialConversationInfo$$ExternalSyntheticLambda0(1);
        partialConversationInfo$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return partialConversationInfo$$ExternalSyntheticLambda0;
    }

    public final void bindNotification(PackageManager packageManager, INotificationManager iNotificationManager, ChannelEditorDialogController channelEditorDialogController, String str, NotificationListenerService.Ranking ranking, StatusBarNotification statusBarNotification, NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda2, NotificationGutsManager$$ExternalSyntheticLambda3 notificationGutsManager$$ExternalSyntheticLambda3, boolean z, boolean z2) {
        this.mINotificationManager = iNotificationManager;
        this.mPackageName = str;
        this.mSbn = statusBarNotification;
        this.mPm = packageManager;
        this.mAppName = str;
        this.mOnSettingsClickListener = notificationGutsManager$$ExternalSyntheticLambda2;
        this.mRanking = ranking;
        this.mNotificationChannel = ranking.getChannel();
        this.mAppUid = this.mSbn.getUid();
        this.mDelegatePkg = this.mSbn.getOpPkg();
        this.mIsDeviceProvisioned = z;
        this.mIsNonBlockable = z2;
        this.mChannelEditorDialogController = channelEditorDialogController;
        this.mFeedbackClickListener = notificationGutsManager$$ExternalSyntheticLambda3;
        try {
            ApplicationInfo applicationInfo = this.mPm.getApplicationInfo(this.mPackageName, 795136);
            if (applicationInfo != null) {
                this.mAppName = String.valueOf(this.mPm.getApplicationLabel(applicationInfo));
                this.mPkgIcon = this.mPm.getApplicationIcon(applicationInfo);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            this.mPkgIcon = this.mPm.getDefaultActivityIcon();
        }
        ((TextView) findViewById(R.id.name)).setText(this.mAppName);
        ((ImageView) findViewById(R.id.icon)).setImageDrawable(this.mPkgIcon);
        TextView textView = (TextView) findViewById(R.id.delegate_name);
        int i = 8;
        if (TextUtils.equals(this.mPackageName, this.mDelegatePkg)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        View.OnClickListener settingsOnClickListener = getSettingsOnClickListener();
        View viewFindViewById = findViewById(R.id.info);
        viewFindViewById.setOnClickListener(settingsOnClickListener);
        viewFindViewById.setVisibility(viewFindViewById.hasOnClickListeners() ? 0 : 8);
        findViewById(R.id.settings_link).setOnClickListener(settingsOnClickListener);
        View viewFindViewById2 = findViewById(R.id.feedback);
        Intent assistantFeedbackIntent = NotificationInfo.getAssistantFeedbackIntent(this.mINotificationManager, this.mPm, this.mSbn.getKey(), this.mRanking);
        if (assistantFeedbackIntent == null) {
            viewFindViewById2.setVisibility(8);
        } else {
            viewFindViewById2.setVisibility(0);
            PartialConversationInfo$$ExternalSyntheticLambda3 partialConversationInfo$$ExternalSyntheticLambda3 = new PartialConversationInfo$$ExternalSyntheticLambda3();
            partialConversationInfo$$ExternalSyntheticLambda3.f$0 = this;
            partialConversationInfo$$ExternalSyntheticLambda3.f$1 = assistantFeedbackIntent;
            VarHandle.storeStoreFence();
            viewFindViewById2.setOnClickListener(partialConversationInfo$$ExternalSyntheticLambda3);
        }
        ((TextView) findViewById(R.id.non_configurable_text)).setText(getResources().getString(R.string.no_shortcut, this.mAppName));
        View viewFindViewById3 = findViewById(R.id.turn_off_notifications);
        viewFindViewById3.setOnClickListener(getTurnOffNotificationsClickListener());
        if (viewFindViewById3.hasOnClickListeners() && !this.mIsNonBlockable) {
            i = 0;
        }
        viewFindViewById3.setVisibility(i);
        View viewFindViewById4 = findViewById(R.id.done);
        viewFindViewById4.setOnClickListener(this.mOnDone);
        viewFindViewById4.setAccessibilityDelegate(this.mGutsContainer.getAccessibilityDelegate());
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public int getActualHeight() {
        return getHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public View getContentView() {
        return this;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean handleCloseControls(boolean z, boolean z2) {
        return false;
    }

    @VisibleForTesting
    public boolean isAnimating() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean needsFalsingProtection() {
        return true;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final void onFinishedClosing() {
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
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean willBeRemoved() {
        return false;
    }
}
