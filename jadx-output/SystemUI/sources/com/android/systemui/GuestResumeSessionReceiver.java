package com.android.systemui;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.UserInfo;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.UserHandle;
import android.view.MotionEvent;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.GuestResetOrExitSessionReceiver;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.qs.QSUserSwitcherEvent;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class GuestResumeSessionReceiver {

    @VisibleForTesting
    public static final String SETTING_GUEST_HAS_LOGGED_IN = "systemui.guest_has_logged_in";
    public final GuestSessionNotification mGuestSessionNotification;
    public final Executor mMainExecutor;

    @VisibleForTesting
    public AlertDialog mNewSessionDialog;
    public final GuestResetOrExitSessionReceiver.ResetSessionDialogFactory mResetSessionDialogFactory;
    public final SecureSettings mSecureSettings;

    @VisibleForTesting
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public class ResetSessionDialogDelegate implements SystemUIDialog.Delegate, DialogInterface.OnClickListener {

        @VisibleForTesting
        public static final int BUTTON_DONTWIPE = -1;

        @VisibleForTesting
        public static final int BUTTON_WIPE = -2;

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
            super.beforeCreate(dialog, bundle);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
            super.beforeDismiss(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
        public final SystemUIDialog createDialog() {
            int i = SystemUIDialog.$r8$clinit;
            throw null;
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            return super.dispatchTouchEvent(dialog, motionEvent);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
            return super.getBackAnimationSpec(function0);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
            return super.getHeight(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
            return super.getWidth(dialog);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            if (i == -2) {
                QSUserSwitcherEvent qSUserSwitcherEvent = QSUserSwitcherEvent.QS_USER_SWITCH;
                throw null;
            }
            if (i != -1) {
                return;
            }
            QSUserSwitcherEvent qSUserSwitcherEvent2 = QSUserSwitcherEvent.QS_USER_SWITCH;
            throw null;
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
            super.onConfigurationChanged(dialog, configuration);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onCreate(Dialog dialog, Bundle bundle) {
            super.onCreate(dialog, bundle);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
            super.onStart(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onStop(Dialog dialog) {
            super.onStop(dialog);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
            return super.onTouchEvent(dialog, motionEvent);
        }

        @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
        public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
            super.onWindowFocusChanged(dialog, z);
        }
    }

    public GuestResumeSessionReceiver(Executor executor, UserTracker userTracker, SecureSettings secureSettings, GuestSessionNotification guestSessionNotification, GuestResetOrExitSessionReceiver.ResetSessionDialogFactory resetSessionDialogFactory) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass1;
        this.mMainExecutor = executor;
        this.mUserTracker = userTracker;
        this.mSecureSettings = secureSettings;
        this.mGuestSessionNotification = guestSessionNotification;
        this.mResetSessionDialogFactory = resetSessionDialogFactory;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.GuestResumeSessionReceiver$1, reason: invalid class name */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ GuestResumeSessionReceiver this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            GuestResumeSessionReceiver guestResumeSessionReceiver = this.this$0;
            SecureSettings secureSettings = guestResumeSessionReceiver.mSecureSettings;
            AlertDialog alertDialog = guestResumeSessionReceiver.mNewSessionDialog;
            if (alertDialog != null && alertDialog.isShowing()) {
                guestResumeSessionReceiver.mNewSessionDialog.cancel();
                guestResumeSessionReceiver.mNewSessionDialog = null;
            }
            UserInfo userInfo = guestResumeSessionReceiver.mUserTracker.getUserInfo();
            if (userInfo.isGuest()) {
                int intForUser = secureSettings.getIntForUser(GuestResumeSessionReceiver.SETTING_GUEST_HAS_LOGGED_IN, 0, i);
                if (intForUser == 0) {
                    secureSettings.putIntForUser(GuestResumeSessionReceiver.SETTING_GUEST_HAS_LOGGED_IN, 1, i);
                    intForUser = 1;
                } else if (intForUser == 1) {
                    intForUser = 2;
                    secureSettings.putIntForUser(GuestResumeSessionReceiver.SETTING_GUEST_HAS_LOGGED_IN, 2, i);
                }
                GuestSessionNotification guestSessionNotification = guestResumeSessionReceiver.mGuestSessionNotification;
                boolean z = intForUser <= 1;
                guestSessionNotification.getClass();
                if (userInfo.isGuest()) {
                    boolean zIsEphemeral = userInfo.isEphemeral();
                    Context context2 = guestSessionNotification.mContext;
                    String string = zIsEphemeral ? context2.getString(R.string.guest_notification_ephemeral) : z ? context2.getString(R.string.guest_notification_non_ephemeral) : context2.getString(R.string.guest_notification_non_ephemeral_non_first_login);
                    Intent intent = new Intent("android.intent.action.GUEST_EXIT");
                    Intent intent2 = new Intent("android.settings.USER_SETTINGS");
                    Context context3 = guestSessionNotification.mContext;
                    UserHandle userHandle = UserHandle.SYSTEM;
                    PendingIntent broadcastAsUser = PendingIntent.getBroadcastAsUser(context3, 0, intent, 67108864, userHandle);
                    Notification.Builder contentIntent = new Notification.Builder(guestSessionNotification.mContext, "ALR").setSmallIcon(R.drawable.ic_account_circle).setContentTitle(guestSessionNotification.mContext.getString(R.string.guest_notification_session_active)).setContentText(string).setPriority(0).setOngoing(true).setContentIntent(PendingIntent.getActivityAsUser(guestSessionNotification.mContext, 0, intent2, 335544320, null, UserHandle.of(userInfo.id)));
                    if (!z) {
                        contentIntent.addAction(R.drawable.ic_sysbar_home, guestSessionNotification.mContext.getString(R.string.guest_reset_guest_confirm_button), PendingIntent.getBroadcastAsUser(guestSessionNotification.mContext, 0, new Intent("android.intent.action.GUEST_RESET"), 67108864, userHandle));
                    }
                    contentIntent.addAction(R.drawable.ic_sysbar_home, guestSessionNotification.mContext.getString(R.string.guest_exit_button), broadcastAsUser);
                    Bundle bundle = new Bundle();
                    bundle.putString("android.substName", guestSessionNotification.mContext.getString(R.string.guest_notification_app_name));
                    contentIntent.addExtras(bundle);
                    guestSessionNotification.mNotificationManager.notifyAsUser(null, 70, contentIntent.build(), UserHandle.of(userInfo.id));
                }
                if (intForUser > 1) {
                    SystemUIDialog systemUIDialogCreate = guestResumeSessionReceiver.mResetSessionDialogFactory.create(i);
                    guestResumeSessionReceiver.mNewSessionDialog = systemUIDialogCreate;
                    systemUIDialogCreate.show();
                }
            }
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}
