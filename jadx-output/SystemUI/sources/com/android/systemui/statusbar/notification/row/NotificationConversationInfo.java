package com.android.systemui.statusbar.notification.row;

import android.animation.TimeInterpolator;
import android.app.INotificationManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.UserHandle;
import android.os.UserManager;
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
import android.widget.RemoteViews;
import android.widget.TextView;
import androidx.slice.Slice$$ExternalSyntheticBUOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.Utils;
import com.android.settingslib.notification.ConversationIconFactory;
import com.android.systemui.R;
import com.android.systemui.people.widget.PeopleSpaceWidgetManager;
import com.android.systemui.people.widget.PeopleSpaceWidgetPinnedReceiver;
import com.android.systemui.people.widget.PeopleSpaceWidgetProvider;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.notification.NotificationChannelHelper;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.wmshell.BubblesManager;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class NotificationConversationInfo extends LinearLayout implements NotificationGuts.GutsContent {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int mActualHeight;
    public int mAppBubble;
    public String mAppName;
    public int mAppUid;
    public Handler mBgHandler;
    public Notification.BubbleMetadata mBubbleMetadata;
    public Optional mBubblesManagerOptional;
    public TextView mDefaultDescriptionView;
    public String mDelegatePkg;
    public EntryAdapter mEntryAdapter;
    public NotificationGutsManager$$ExternalSyntheticLambda3 mFeedbackClickListener;
    public NotificationGuts mGutsContainer;
    public INotificationManager mINotificationManager;
    public ConversationIconFactory mIconFactory;
    public boolean mIsDeviceProvisioned;
    public Handler mMainHandler;
    public NotificationChannel mNotificationChannel;
    public final NotificationConversationInfo$$ExternalSyntheticLambda0 mOnDefaultClick;
    public final NotificationConversationInfo$$ExternalSyntheticLambda0 mOnDone;
    public final NotificationConversationInfo$$ExternalSyntheticLambda0 mOnFavoriteClick;
    public final NotificationConversationInfo$$ExternalSyntheticLambda0 mOnMuteClick;
    public NotificationGutsManager$$ExternalSyntheticLambda2 mOnSettingsClickListener;
    public String mPackageName;
    public PeopleSpaceWidgetManager mPeopleSpaceWidgetManager;
    public PackageManager mPm;
    public boolean mPressedApply;
    public TextView mPriorityDescriptionView;
    public NotificationListenerService.Ranking mRanking;
    public StatusBarNotification mSbn;
    public int mSelectedAction;
    public ShadeController mShadeController;
    public ShortcutInfo mShortcutInfo;
    public TextView mSilentDescriptionView;

    @VisibleForTesting
    boolean mSkipPost;
    public UserManager mUm;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UpdateChannelRunnable implements Runnable {
        public int mAction;
        public String mAppPkg;
        public int mAppUid;
        public NotificationChannel mChannelToUpdate;
        public INotificationManager mINotificationManager;
        public /* synthetic */ NotificationConversationInfo this$0;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (!this.mChannelToUpdate.isConversation()) {
                    Context context = this.this$0.getContext();
                    INotificationManager iNotificationManager = this.mINotificationManager;
                    NotificationConversationInfo notificationConversationInfo = this.this$0;
                    this.mChannelToUpdate = NotificationChannelHelper.createConversationChannelIfNeeded(context, iNotificationManager, notificationConversationInfo.mRanking, notificationConversationInfo.mSbn, this.mChannelToUpdate);
                }
                int i = this.mAction;
                if (i == 0) {
                    NotificationChannel notificationChannel = this.mChannelToUpdate;
                    notificationChannel.setImportance(Math.max(notificationChannel.getOriginalImportance(), 3));
                    if (this.mChannelToUpdate.isImportantConversation()) {
                        this.mChannelToUpdate.setImportantConversation(false);
                        this.mChannelToUpdate.setAllowBubbles(false);
                    }
                } else if (i == 2) {
                    int i2 = 1;
                    this.mChannelToUpdate.setImportantConversation(true);
                    if (this.mChannelToUpdate.isImportantConversation()) {
                        this.mChannelToUpdate.setAllowBubbles(true);
                        if (this.this$0.mAppBubble == 0) {
                            this.mINotificationManager.setBubblesAllowed(this.mAppPkg, this.mAppUid, 2);
                        }
                        if (this.this$0.mBubblesManagerOptional.isPresent()) {
                            NotificationConversationInfo notificationConversationInfo2 = this.this$0;
                            NotificationConversationInfo$$ExternalSyntheticLambda5 notificationConversationInfo$$ExternalSyntheticLambda5 = new NotificationConversationInfo$$ExternalSyntheticLambda5(i2);
                            notificationConversationInfo$$ExternalSyntheticLambda5.f$0 = this;
                            VarHandle.storeStoreFence();
                            notificationConversationInfo2.post(notificationConversationInfo$$ExternalSyntheticLambda5);
                        }
                    }
                    NotificationChannel notificationChannel2 = this.mChannelToUpdate;
                    notificationChannel2.setImportance(Math.max(notificationChannel2.getOriginalImportance(), 3));
                } else if (i == 4) {
                    if (this.mChannelToUpdate.getImportance() == -1000 || this.mChannelToUpdate.getImportance() >= 3) {
                        this.mChannelToUpdate.setImportance(2);
                    }
                    if (this.mChannelToUpdate.isImportantConversation()) {
                        this.mChannelToUpdate.setImportantConversation(false);
                        this.mChannelToUpdate.setAllowBubbles(false);
                    }
                }
                this.mINotificationManager.updateNotificationChannelForPackage(this.mAppPkg, this.mAppUid, this.mChannelToUpdate);
            } catch (RemoteException e) {
                Log.e("ConversationGuts", "Unable to update notification channel", e);
            }
        }
    }

    /* renamed from: $r8$lambda$a0BkpDYM8drUHqbRaBo-Tyos9t0, reason: not valid java name */
    public static void m6753$r8$lambda$a0BkpDYM8drUHqbRaBoTyos9t0(NotificationConversationInfo notificationConversationInfo, View view) {
        notificationConversationInfo.mPressedApply = true;
        if (notificationConversationInfo.mSelectedAction == 2 && notificationConversationInfo.getPriority() != notificationConversationInfo.mSelectedAction) {
            notificationConversationInfo.mShadeController.animateCollapseShade(0);
            if (notificationConversationInfo.mUm.isSameProfileGroup(0, notificationConversationInfo.mSbn.getNormalizedUserId())) {
                PeopleSpaceWidgetManager peopleSpaceWidgetManager = notificationConversationInfo.mPeopleSpaceWidgetManager;
                ShortcutInfo shortcutInfo = notificationConversationInfo.mShortcutInfo;
                Bundle bundle = new Bundle();
                if (!peopleSpaceWidgetManager.mAppWidgetManagerOptional.isEmpty()) {
                    RemoteViews preview = peopleSpaceWidgetManager.getPreview(shortcutInfo.getId(), shortcutInfo.getUserHandle(), shortcutInfo.getPackage(), bundle);
                    if (preview == null) {
                        Log.w("PeopleSpaceWidgetMgr", "Skipping pinning widget: no tile for shortcutId: " + shortcutInfo.getId());
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelable("appWidgetPreview", preview);
                        Context context = peopleSpaceWidgetManager.mContext;
                        int i = PeopleSpaceWidgetPinnedReceiver.$r8$clinit;
                        Intent intentAddFlags = new Intent(context, (Class<?>) PeopleSpaceWidgetPinnedReceiver.class).addFlags(268435456);
                        intentAddFlags.putExtra("android.intent.extra.shortcut.ID", shortcutInfo.getId());
                        intentAddFlags.putExtra("android.intent.extra.USER_ID", shortcutInfo.getUserId());
                        intentAddFlags.putExtra("android.intent.extra.PACKAGE_NAME", shortcutInfo.getPackage());
                        ((AppWidgetManager) peopleSpaceWidgetManager.mAppWidgetManagerOptional.get()).requestPinAppWidget(new ComponentName(peopleSpaceWidgetManager.mContext, (Class<?>) PeopleSpaceWidgetProvider.class), bundle2, PendingIntent.getBroadcast(context, 0, intentAddFlags, 167772160));
                    }
                }
            }
        }
        notificationConversationInfo.mGutsContainer.closeControls(view, true);
    }

    public NotificationConversationInfo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSelectedAction = -1;
        this.mSkipPost = false;
        NotificationConversationInfo$$ExternalSyntheticLambda0 notificationConversationInfo$$ExternalSyntheticLambda0 = new NotificationConversationInfo$$ExternalSyntheticLambda0(0);
        notificationConversationInfo$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnFavoriteClick = notificationConversationInfo$$ExternalSyntheticLambda0;
        NotificationConversationInfo$$ExternalSyntheticLambda0 notificationConversationInfo$$ExternalSyntheticLambda02 = new NotificationConversationInfo$$ExternalSyntheticLambda0(1);
        notificationConversationInfo$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnDefaultClick = notificationConversationInfo$$ExternalSyntheticLambda02;
        NotificationConversationInfo$$ExternalSyntheticLambda0 notificationConversationInfo$$ExternalSyntheticLambda03 = new NotificationConversationInfo$$ExternalSyntheticLambda0(2);
        notificationConversationInfo$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnMuteClick = notificationConversationInfo$$ExternalSyntheticLambda03;
        NotificationConversationInfo$$ExternalSyntheticLambda0 notificationConversationInfo$$ExternalSyntheticLambda04 = new NotificationConversationInfo$$ExternalSyntheticLambda0(3);
        notificationConversationInfo$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnDone = notificationConversationInfo$$ExternalSyntheticLambda04;
    }

    private int getPriority() {
        if (this.mNotificationChannel.getImportance() > 2 || this.mNotificationChannel.getImportance() <= -1000) {
            return this.mNotificationChannel.isImportantConversation() ? 2 : 0;
        }
        return 4;
    }

    private View.OnClickListener getSettingsOnClickListener() {
        int i = this.mAppUid;
        if (i < 0 || this.mOnSettingsClickListener == null || !this.mIsDeviceProvisioned) {
            return null;
        }
        NotificationConversationInfo$$ExternalSyntheticLambda4 notificationConversationInfo$$ExternalSyntheticLambda4 = new NotificationConversationInfo$$ExternalSyntheticLambda4();
        notificationConversationInfo$$ExternalSyntheticLambda4.f$0 = this;
        notificationConversationInfo$$ExternalSyntheticLambda4.f$1 = i;
        VarHandle.storeStoreFence();
        return notificationConversationInfo$$ExternalSyntheticLambda4;
    }

    public final void bindIcon(boolean z) {
        Drawable defaultActivityIcon;
        ConversationIconFactory conversationIconFactory = this.mIconFactory;
        Drawable shortcutIconDrawable = conversationIconFactory.mLauncherApps.getShortcutIconDrawable(this.mShortcutInfo, conversationIconFactory.fullResIconDpi);
        if (shortcutIconDrawable == null) {
            shortcutIconDrawable = ((LinearLayout) this).mContext.getDrawable(R.drawable.ic_person).mutate();
            shortcutIconDrawable.setTint(((LinearLayout) this).mContext.getColor(android.R.color.profile_badge_2));
        }
        ((ImageView) findViewById(R.id.conversation_icon)).setImageDrawable(shortcutIconDrawable);
        ImageView imageView = (ImageView) findViewById(R.id.conversation_icon_badge_icon);
        ConversationIconFactory conversationIconFactory2 = this.mIconFactory;
        String str = this.mPackageName;
        int userId = UserHandle.getUserId(this.mSbn.getUid());
        conversationIconFactory2.getClass();
        try {
            defaultActivityIcon = Utils.getBadgedIcon(conversationIconFactory2.context, conversationIconFactory2.mPackageManager.getApplicationInfoAsUser(str, 128, userId));
        } catch (PackageManager.NameNotFoundException unused) {
            defaultActivityIcon = conversationIconFactory2.mPackageManager.getDefaultActivityIcon();
        }
        imageView.setImageDrawable(defaultActivityIcon);
        findViewById(R.id.conversation_icon_badge_ring).setVisibility(z ? 0 : 8);
    }

    public final void bindNotification(PackageManager packageManager, UserManager userManager, PeopleSpaceWidgetManager peopleSpaceWidgetManager, INotificationManager iNotificationManager, String str, EntryAdapter entryAdapter, NotificationListenerService.Ranking ranking, StatusBarNotification statusBarNotification, NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda2, NotificationGutsManager$$ExternalSyntheticLambda3 notificationGutsManager$$ExternalSyntheticLambda3, ConversationIconFactory conversationIconFactory, boolean z, Handler handler, Handler handler2, Optional optional, ShadeController shadeController, boolean z2, View.OnClickListener onClickListener) {
        this.mINotificationManager = iNotificationManager;
        this.mPeopleSpaceWidgetManager = peopleSpaceWidgetManager;
        this.mPackageName = str;
        this.mSbn = statusBarNotification;
        this.mRanking = ranking;
        this.mEntryAdapter = entryAdapter;
        this.mPm = packageManager;
        this.mUm = userManager;
        this.mAppName = str;
        this.mOnSettingsClickListener = notificationGutsManager$$ExternalSyntheticLambda2;
        this.mNotificationChannel = ranking.getChannel();
        this.mAppUid = this.mSbn.getUid();
        this.mDelegatePkg = this.mSbn.getOpPkg();
        this.mIsDeviceProvisioned = z;
        this.mIconFactory = conversationIconFactory;
        this.mBubbleMetadata = statusBarNotification.getNotification().getBubbleMetadata();
        this.mBubblesManagerOptional = optional;
        this.mShadeController = shadeController;
        this.mMainHandler = handler;
        this.mBgHandler = handler2;
        ShortcutInfo conversationShortcutInfo = ranking.getConversationShortcutInfo();
        this.mShortcutInfo = conversationShortcutInfo;
        this.mFeedbackClickListener = notificationGutsManager$$ExternalSyntheticLambda3;
        if (conversationShortcutInfo == null) {
            Path$$ExternalSyntheticBUOutline0.m("Does not have required information");
            return;
        }
        try {
            this.mAppBubble = this.mINotificationManager.getBubblePreferenceForPackage(this.mPackageName, this.mAppUid);
        } catch (RemoteException e) {
            Log.e("ConversationGuts", "can't reach OS", e);
            this.mAppBubble = 2;
        }
        ((TextView) findViewById(R.id.parent_channel_name)).setText(NotificationChannelHelper.getName(this.mRanking, this.mSbn));
        NotificationChannel notificationChannel = this.mNotificationChannel;
        CharSequence name = null;
        if (notificationChannel != null && notificationChannel.getGroup() != null) {
            try {
                NotificationChannelGroup notificationChannelGroupForPackage = this.mINotificationManager.getNotificationChannelGroupForPackage(this.mNotificationChannel.getGroup(), this.mPackageName, this.mAppUid);
                if (notificationChannelGroupForPackage != null) {
                    name = notificationChannelGroupForPackage.getName();
                }
            } catch (RemoteException unused) {
            }
        }
        TextView textView = (TextView) findViewById(R.id.group_name);
        if (name != null) {
            textView.setText(name);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        ApplicationInfo applicationInfo = (ApplicationInfo) this.mSbn.getNotification().extras.getParcelable("android.appInfo", ApplicationInfo.class);
        if (applicationInfo != null) {
            try {
                this.mAppName = String.valueOf(this.mPm.getApplicationLabel(applicationInfo));
            } catch (Exception unused2) {
            }
        }
        ((TextView) findViewById(R.id.pkg_name)).setText(this.mAppName);
        bindIcon(this.mNotificationChannel.isImportantConversation());
        this.mPriorityDescriptionView = (TextView) findViewById(R.id.priority_summary);
        if (this.mBubbleMetadata != null && BubblesManager.areBubblesEnabled(((LinearLayout) this).mContext, this.mSbn.getUser()) && willBypassDnd()) {
            this.mPriorityDescriptionView.setText(R.string.notification_channel_summary_priority_all);
        } else if (this.mBubbleMetadata == null || !BubblesManager.areBubblesEnabled(((LinearLayout) this).mContext, this.mSbn.getUser())) {
            boolean zWillBypassDnd = willBypassDnd();
            TextView textView2 = this.mPriorityDescriptionView;
            if (zWillBypassDnd) {
                textView2.setText(R.string.notification_channel_summary_priority_dnd);
            } else {
                textView2.setText(R.string.notification_channel_summary_priority_baseline);
            }
        } else {
            this.mPriorityDescriptionView.setText(R.string.notification_channel_summary_priority_bubble);
        }
        TextView textView3 = (TextView) findViewById(R.id.delegate_name);
        if (TextUtils.equals(this.mPackageName, this.mDelegatePkg)) {
            textView3.setVisibility(8);
        } else {
            textView3.setVisibility(0);
        }
        TextView textView4 = (TextView) findViewById(R.id.default_summary);
        if (this.mAppBubble == 1 && BubblesManager.areBubblesEnabled(((LinearLayout) this).mContext, this.mSbn.getUser())) {
            textView4.setText(getResources().getString(R.string.notification_channel_summary_default_with_bubbles, this.mAppName));
        } else {
            textView4.setText(getResources().getString(R.string.notification_channel_summary_default));
        }
        findViewById(R.id.priority).setOnClickListener(this.mOnFavoriteClick);
        findViewById(R.id.default_behavior).setOnClickListener(this.mOnDefaultClick);
        findViewById(R.id.silence).setOnClickListener(this.mOnMuteClick);
        View viewFindViewById = findViewById(R.id.info);
        viewFindViewById.setOnClickListener(getSettingsOnClickListener());
        viewFindViewById.setVisibility(viewFindViewById.hasOnClickListeners() ? 0 : 8);
        View viewFindViewById2 = findViewById(R.id.feedback);
        Intent assistantFeedbackIntent = NotificationInfo.getAssistantFeedbackIntent(this.mINotificationManager, this.mPm, this.mSbn.getKey(), this.mRanking);
        if (assistantFeedbackIntent == null) {
            viewFindViewById2.setVisibility(8);
        } else {
            viewFindViewById2.setVisibility(0);
            NotificationConversationInfo$$ExternalSyntheticLambda9 notificationConversationInfo$$ExternalSyntheticLambda9 = new NotificationConversationInfo$$ExternalSyntheticLambda9();
            notificationConversationInfo$$ExternalSyntheticLambda9.f$0 = this;
            notificationConversationInfo$$ExternalSyntheticLambda9.f$1 = assistantFeedbackIntent;
            VarHandle.storeStoreFence();
            viewFindViewById2.setOnClickListener(notificationConversationInfo$$ExternalSyntheticLambda9);
        }
        int priority = this.mSelectedAction;
        if (priority == -1) {
            priority = getPriority();
        }
        updateToggleActions(priority, false);
        View viewFindViewById3 = findViewById(R.id.inline_dismiss);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(onClickListener);
            viewFindViewById3.setVisibility((viewFindViewById3.hasOnClickListeners() && z2) ? 0 : 8);
        }
        View viewFindViewById4 = findViewById(R.id.done);
        viewFindViewById4.setOnClickListener(this.mOnDone);
        viewFindViewById4.setAccessibilityDelegate(this.mGutsContainer.getAccessibilityDelegate());
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public int getActualHeight() {
        return this.mActualHeight;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public View getContentView() {
        return this;
    }

    public int getSelectedAction() {
        return this.mSelectedAction;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean handleCloseControls(boolean z, boolean z2) {
        int i;
        int i2 = 0;
        if (z && (i = this.mSelectedAction) > -1) {
            Handler handler = this.mBgHandler;
            INotificationManager iNotificationManager = this.mINotificationManager;
            String str = this.mPackageName;
            int i3 = this.mAppUid;
            NotificationChannel notificationChannel = this.mNotificationChannel;
            UpdateChannelRunnable updateChannelRunnable = new UpdateChannelRunnable();
            updateChannelRunnable.this$0 = this;
            updateChannelRunnable.mINotificationManager = iNotificationManager;
            updateChannelRunnable.mAppPkg = str;
            updateChannelRunnable.mAppUid = i3;
            updateChannelRunnable.mChannelToUpdate = notificationChannel;
            updateChannelRunnable.mAction = i;
            VarHandle.storeStoreFence();
            handler.post(updateChannelRunnable);
            this.mEntryAdapter.markForUserTriggeredMovement(true);
            Handler handler2 = this.mMainHandler;
            NotificationConversationInfo$$ExternalSyntheticLambda5 notificationConversationInfo$$ExternalSyntheticLambda5 = new NotificationConversationInfo$$ExternalSyntheticLambda5(i2);
            notificationConversationInfo$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            handler2.postDelayed(notificationConversationInfo$$ExternalSyntheticLambda5, 360L);
        }
        this.mSelectedAction = -1;
        this.mPressedApply = false;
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
        this.mDefaultDescriptionView = (TextView) findViewById(R.id.default_summary);
        this.mSilentDescriptionView = (TextView) findViewById(R.id.silence_summary);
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

    @VisibleForTesting
    public void setSelectedAction(int i) {
        if (this.mSelectedAction == i) {
            return;
        }
        this.mSelectedAction = i;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean shouldBeSavedOnClose() {
        return this.mPressedApply;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateToggleActions(int i, boolean z) {
        char c = 1;
        int i2 = 2;
        int i3 = 0;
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
        View viewFindViewById = findViewById(R.id.priority);
        View viewFindViewById2 = findViewById(R.id.default_behavior);
        View viewFindViewById3 = findViewById(R.id.silence);
        if (i == 0) {
            this.mDefaultDescriptionView.setVisibility(0);
            this.mSilentDescriptionView.setVisibility(8);
            this.mPriorityDescriptionView.setVisibility(8);
            NotificationConversationInfo$$ExternalSyntheticLambda6 notificationConversationInfo$$ExternalSyntheticLambda6 = new NotificationConversationInfo$$ExternalSyntheticLambda6(i2);
            notificationConversationInfo$$ExternalSyntheticLambda6.f$0 = viewFindViewById;
            notificationConversationInfo$$ExternalSyntheticLambda6.f$1 = viewFindViewById2;
            notificationConversationInfo$$ExternalSyntheticLambda6.f$2 = viewFindViewById3;
            VarHandle.storeStoreFence();
            post(notificationConversationInfo$$ExternalSyntheticLambda6);
        } else if (i == 2) {
            this.mPriorityDescriptionView.setVisibility(0);
            this.mDefaultDescriptionView.setVisibility(8);
            this.mSilentDescriptionView.setVisibility(8);
            NotificationConversationInfo$$ExternalSyntheticLambda6 notificationConversationInfo$$ExternalSyntheticLambda62 = new NotificationConversationInfo$$ExternalSyntheticLambda6(i3);
            notificationConversationInfo$$ExternalSyntheticLambda62.f$0 = viewFindViewById;
            notificationConversationInfo$$ExternalSyntheticLambda62.f$1 = viewFindViewById2;
            notificationConversationInfo$$ExternalSyntheticLambda62.f$2 = viewFindViewById3;
            VarHandle.storeStoreFence();
            post(notificationConversationInfo$$ExternalSyntheticLambda62);
        } else {
            if (i != 4) {
                Slice$$ExternalSyntheticBUOutline0.m(this.mSelectedAction, "Unrecognized behavior: ");
                return;
            }
            this.mSilentDescriptionView.setVisibility(0);
            this.mDefaultDescriptionView.setVisibility(8);
            this.mPriorityDescriptionView.setVisibility(8);
            NotificationConversationInfo$$ExternalSyntheticLambda6 notificationConversationInfo$$ExternalSyntheticLambda63 = new NotificationConversationInfo$$ExternalSyntheticLambda6(c == true ? 1 : 0);
            notificationConversationInfo$$ExternalSyntheticLambda63.f$0 = viewFindViewById;
            notificationConversationInfo$$ExternalSyntheticLambda63.f$1 = viewFindViewById2;
            notificationConversationInfo$$ExternalSyntheticLambda63.f$2 = viewFindViewById3;
            VarHandle.storeStoreFence();
            post(notificationConversationInfo$$ExternalSyntheticLambda63);
        }
        ((TextView) findViewById(R.id.done)).setText((getPriority() != i) != false ? R.string.inline_ok_button : R.string.inline_done_button);
        bindIcon(i == 2);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean willBeRemoved() {
        return false;
    }

    public final boolean willBypassDnd() {
        try {
            int i = this.mINotificationManager.getConsolidatedNotificationPolicy().priorityConversationSenders;
            return i == 2 || i == 1;
        } catch (RemoteException e) {
            Log.e("ConversationGuts", "Could not check conversation senders", e);
            return false;
        }
    }
}
