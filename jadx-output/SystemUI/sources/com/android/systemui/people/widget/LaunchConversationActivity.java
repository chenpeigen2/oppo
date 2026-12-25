package com.android.systemui.people.widget;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Bundle;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.os.UserManager;
import android.text.TextUtils;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.app.UnlaunchableAppActivity;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.android.systemui.people.PeopleSpaceUtils;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.wmshell.BubblesManager;
import com.android.wm.shell.bubbles.Bubble;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class LaunchConversationActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Executor mBgExecutor;
    public Bubble mBubble;
    public final Optional mBubblesManagerOptional;
    public final CommandQueue mCommandQueue;
    public final CommonNotifCollection mCommonNotifCollection;
    public NotificationEntry mEntryToBubble;
    public IStatusBarService mIStatusBarService;
    public boolean mIsForTesting;
    public final UiEventLogger mUiEventLogger = new UiEventLoggerImpl();
    public final UserManager mUserManager;
    public final NotificationVisibilityProvider mVisibilityProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.people.widget.LaunchConversationActivity$1, reason: invalid class name */
    public final class AnonymousClass1 implements CommandQueue.Callbacks {
        public /* synthetic */ LaunchConversationActivity this$0;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void appTransitionFinished(int i) {
            LaunchConversationActivity launchConversationActivity = this.this$0;
            if (launchConversationActivity.mBubblesManagerOptional.isPresent()) {
                if (launchConversationActivity.mBubble != null) {
                    BubblesManager bubblesManager = (BubblesManager) launchConversationActivity.mBubblesManagerOptional.get();
                    bubblesManager.mBubbles.expandStackAndSelectBubble(launchConversationActivity.mBubble);
                } else if (launchConversationActivity.mEntryToBubble != null) {
                    BubblesManager bubblesManager2 = (BubblesManager) launchConversationActivity.mBubblesManagerOptional.get();
                    bubblesManager2.mBubbles.expandStackAndSelectBubble(bubblesManager2.notifToBubbleEntry(launchConversationActivity.mEntryToBubble));
                }
            }
            launchConversationActivity.mCommandQueue.removeCallback((CommandQueue.Callbacks) this);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
            super.setBiometricContextListener(iBiometricContextListener);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
            super.setQsTiles(strArr);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
            super.setSplitscreenFocus(z);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
            super.setTopAppHidesStatusBar(z);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
            super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
        }
    }

    public LaunchConversationActivity(NotificationVisibilityProvider notificationVisibilityProvider, CommonNotifCollection commonNotifCollection, Optional<BubblesManager> optional, UserManager userManager, CommandQueue commandQueue, Executor executor) {
        this.mVisibilityProvider = notificationVisibilityProvider;
        this.mCommonNotifCollection = commonNotifCollection;
        this.mBubblesManagerOptional = optional;
        this.mUserManager = userManager;
        this.mCommandQueue = commandQueue;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass1);
        this.mBgExecutor = executor;
    }

    public final void clearNotificationIfPresent(String str, UserHandle userHandle, String str2) {
        CommonNotifCollection commonNotifCollection;
        NotificationEntry entry;
        if (TextUtils.isEmpty(str) || this.mIStatusBarService == null || (commonNotifCollection = this.mCommonNotifCollection) == null || (entry = commonNotifCollection.getEntry(str)) == null || entry.getRanking() == null) {
            return;
        }
        NotificationVisibility notificationVisibilityObtain = this.mVisibilityProvider.obtain(entry, true);
        int i = notificationVisibilityObtain.rank;
        Executor executor = this.mBgExecutor;
        LaunchConversationActivity$$ExternalSyntheticLambda0 launchConversationActivity$$ExternalSyntheticLambda0 = new LaunchConversationActivity$$ExternalSyntheticLambda0();
        launchConversationActivity$$ExternalSyntheticLambda0.f$0 = this;
        launchConversationActivity$$ExternalSyntheticLambda0.f$1 = str2;
        launchConversationActivity$$ExternalSyntheticLambda0.f$2 = userHandle;
        launchConversationActivity$$ExternalSyntheticLambda0.f$3 = str;
        launchConversationActivity$$ExternalSyntheticLambda0.f$4 = notificationVisibilityObtain;
        VarHandle.storeStoreFence();
        executor.execute(launchConversationActivity$$ExternalSyntheticLambda0);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        if (!this.mIsForTesting) {
            super.onCreate(bundle);
        }
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("extra_tile_id");
        String stringExtra2 = intent.getStringExtra("extra_package_name");
        UserHandle userHandle = (UserHandle) intent.getParcelableExtra("extra_user_handle");
        String stringExtra3 = intent.getStringExtra("extra_notification_key");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.mUiEventLogger.log(PeopleSpaceUtils.PeopleSpaceWidgetEvent.PEOPLE_SPACE_WIDGET_CLICKED);
            try {
                if (this.mUserManager.isQuietModeEnabled(userHandle)) {
                    getApplicationContext().startActivity(UnlaunchableAppActivity.createInQuietModeDialogIntent(userHandle.getIdentifier()));
                    finish();
                    return;
                }
                if (this.mBubblesManagerOptional.isPresent()) {
                    this.mBubble = ((BubblesManager) this.mBubblesManagerOptional.get()).mBubbles.getBubbleWithShortcutId(stringExtra);
                    NotificationEntry entry = stringExtra3 != null ? this.mCommonNotifCollection.getEntry(stringExtra3) : null;
                    if (this.mBubble != null || (entry != null && entry.mRanking.canBubble())) {
                        this.mEntryToBubble = entry;
                        finish();
                        return;
                    }
                }
                if (this.mIStatusBarService == null) {
                    this.mIStatusBarService = IStatusBarService.Stub.asInterface(ServiceManager.getService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR));
                }
                clearNotificationIfPresent(stringExtra3, userHandle, stringExtra2);
                ((LauncherApps) getApplicationContext().getSystemService(LauncherApps.class)).startShortcut(stringExtra2, stringExtra, null, null, userHandle);
            } catch (Exception e) {
                PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("Exception launching shortcut:", "PeopleSpaceLaunchConv", e);
            }
        }
        finish();
    }

    @VisibleForTesting
    public void setIsForTesting(boolean z, IStatusBarService iStatusBarService) {
        this.mIsForTesting = z;
        this.mIStatusBarService = iStatusBarService;
    }
}
