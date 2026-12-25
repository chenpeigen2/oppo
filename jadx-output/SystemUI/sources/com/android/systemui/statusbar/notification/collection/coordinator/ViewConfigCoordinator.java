package com.android.systemui.statusbar.notification.collection.coordinator;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfigurationAddon;
import android.os.Trace;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.widget.MessagingGroup;
import com.android.internal.widget.MessagingMessage;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ViewConfigCoordinator implements Coordinator, ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ViewConfigCoordinator";
    private final ColorUpdateLogger colorUpdateLogger;
    private final Context context;
    public int isLastDarkMode;
    public int lastThemeChangeSeq;
    private final ConfigurationController mConfigurationController;
    public boolean mDispatchUiModeChangeOnUserSwitched;
    private final NotificationGutsManager mGutsManager;
    public boolean mIsSwitchingUser;
    private final ViewConfigCoordinator$mKeyguardUpdateCallback$1 mKeyguardUpdateCallback;
    private final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public int mLastFlipFont;
    private final NotificationLockscreenUserManager mLockscreenUserManager;
    private NotifPipeline mPipeline;
    public boolean mReinflateNotificationsOnUserSwitched;
    private final ViewConfigCoordinator$mUserChangedListener$1 mUserChangedListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public ViewConfigCoordinator(ConfigurationController configurationController, NotificationLockscreenUserManager notificationLockscreenUserManager, NotificationGutsManager notificationGutsManager, KeyguardUpdateMonitor keyguardUpdateMonitor, ColorUpdateLogger colorUpdateLogger, Context context) {
        this.mConfigurationController = configurationController;
        this.mLockscreenUserManager = notificationLockscreenUserManager;
        this.mGutsManager = notificationGutsManager;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.colorUpdateLogger = colorUpdateLogger;
        this.context = context;
        this.isLastDarkMode = context.getResources().getConfiguration().uiMode & 48;
        this.lastThemeChangeSeq = OplusBaseConfigurationAddon.getThemeChanged(context.getResources().getConfiguration());
        ViewConfigCoordinator$mKeyguardUpdateCallback$1 viewConfigCoordinator$mKeyguardUpdateCallback$1 = new ViewConfigCoordinator$mKeyguardUpdateCallback$1();
        viewConfigCoordinator$mKeyguardUpdateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateCallback = viewConfigCoordinator$mKeyguardUpdateCallback$1;
        ViewConfigCoordinator$mUserChangedListener$1 viewConfigCoordinator$mUserChangedListener$1 = new ViewConfigCoordinator$mUserChangedListener$1();
        viewConfigCoordinator$mUserChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedListener = viewConfigCoordinator$mUserChangedListener$1;
    }

    public static final void access$applyChangesOnUserSwitched(ViewConfigCoordinator viewConfigCoordinator) {
        ColorUpdateLogger colorUpdateLogger = viewConfigCoordinator.colorUpdateLogger;
        int i = ColorUpdateLogger.$r8$clinit;
        colorUpdateLogger.logEvent("VCC.applyChangesOnUserSwitched()", null);
        if (viewConfigCoordinator.mReinflateNotificationsOnUserSwitched) {
            viewConfigCoordinator.updateNotificationsOnDensityOrFontScaleChanged();
            viewConfigCoordinator.mReinflateNotificationsOnUserSwitched = false;
        }
        if (viewConfigCoordinator.mDispatchUiModeChangeOnUserSwitched) {
            viewConfigCoordinator.updateNotificationsOnUiModeChanged(true);
            viewConfigCoordinator.mDispatchUiModeChangeOnUserSwitched = false;
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        this.mPipeline = notifPipeline;
        ((NotificationLockscreenUserManagerImpl) this.mLockscreenUserManager).addUserChangedListener(this.mUserChangedListener);
        this.mConfigurationController.addCallback(this);
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateCallback);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        ColorUpdateLogger colorUpdateLogger = this.colorUpdateLogger;
        int i = ColorUpdateLogger.$r8$clinit;
        colorUpdateLogger.logTriggerEvent("VCC.onDensityOrFontScaleChanged()", null);
        MessagingMessage.dropCache();
        MessagingGroup.dropCache();
        if (this.mIsSwitchingUser) {
            this.mReinflateNotificationsOnUserSwitched = true;
        } else {
            updateNotificationsOnDensityOrFontScaleChanged();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onFontChanged(Configuration configuration) {
        Collection<NotificationEntry> allNotifs;
        Collection<NotificationEntry> allNotifs2;
        int flipFont = OplusBaseConfigurationAddon.getFlipFont(configuration);
        if (flipFont != this.mLastFlipFont) {
            this.mLastFlipFont = flipFont;
            NotifPipeline notifPipeline = this.mPipeline;
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "updateNotificationsOnFontChanged size: " + ((notifPipeline == null || (allNotifs2 = notifPipeline.getAllNotifs()) == null) ? null : Integer.valueOf(allNotifs2.size())), null, 8);
            NotifPipeline notifPipeline2 = this.mPipeline;
            if (notifPipeline2 == null || (allNotifs = notifPipeline2.getAllNotifs()) == null) {
                return;
            }
            Iterator<T> it = allNotifs.iterator();
            while (it.hasNext()) {
                ExpandableNotificationRow row = ((NotificationEntry) it.next()).getRow();
                if (row != null) {
                    row.reInflateViews();
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onFontWeightChanged() {
        Collection<NotificationEntry> allNotifs;
        Collection<NotificationEntry> allNotifs2;
        NotifPipeline notifPipeline = this.mPipeline;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "onConfigChanged font weight : " + ((notifPipeline == null || (allNotifs2 = notifPipeline.getAllNotifs()) == null) ? null : Integer.valueOf(allNotifs2.size())), null, 8);
        NotifPipeline notifPipeline2 = this.mPipeline;
        if (notifPipeline2 == null || (allNotifs = notifPipeline2.getAllNotifs()) == null) {
            return;
        }
        Iterator<T> it = allNotifs.iterator();
        while (it.hasNext()) {
            ExpandableNotificationRow row = ((NotificationEntry) it.next()).getRow();
            if (row != null) {
                row.reInflateViews();
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        ColorUpdateLogger colorUpdateLogger = this.colorUpdateLogger;
        int i = ColorUpdateLogger.$r8$clinit;
        colorUpdateLogger.logTriggerEvent("VCC.onThemeChanged()", null);
        int themeChanged = OplusBaseConfigurationAddon.getThemeChanged(this.context.getResources().getConfiguration());
        int i2 = this.lastThemeChangeSeq;
        if (i2 != themeChanged) {
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(i2, themeChanged, "onThemeChanged seq: ", " -> "), null, 8);
            this.lastThemeChangeSeq = themeChanged;
            onDensityOrFontScaleChanged();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        ColorUpdateLogger colorUpdateLogger = this.colorUpdateLogger;
        int i = ColorUpdateLogger.$r8$clinit;
        colorUpdateLogger.logTriggerEvent("VCC.onUiModeChanged()", null);
        if (this.mIsSwitchingUser) {
            this.mDispatchUiModeChangeOnUserSwitched = true;
            return;
        }
        int i2 = this.context.getResources().getConfiguration().uiMode & 48;
        if (i2 != this.isLastDarkMode) {
            this.isLastDarkMode = i2;
            updateNotificationsOnUiModeChanged(false);
        }
    }

    public final void updateNotificationsOnDensityOrFontScaleChanged() {
        Collection<BundleEntry> allBundles;
        Collection<NotificationEntry> allNotifs;
        ColorUpdateLogger colorUpdateLogger = this.colorUpdateLogger;
        int i = ColorUpdateLogger.$r8$clinit;
        colorUpdateLogger.logEvent("VCC.updateNotificationsOnDensityOrFontScaleChanged()", null);
        NotifPipeline notifPipeline = this.mPipeline;
        if (notifPipeline != null && (allNotifs = notifPipeline.getAllNotifs()) != null) {
            Iterator<T> it = allNotifs.iterator();
            while (it.hasNext()) {
                ExpandableNotificationRow expandableNotificationRow = ((NotificationEntry) it.next()).row;
                if (expandableNotificationRow != null) {
                    expandableNotificationRow.onDensityOrFontScaleChanged();
                }
            }
        }
        NotifPipeline notifPipeline2 = this.mPipeline;
        if (notifPipeline2 != null && (allBundles = notifPipeline2.getAllBundles()) != null) {
            Iterator<T> it2 = allBundles.iterator();
            while (it2.hasNext()) {
                ((BundleEntry) it2.next()).onDensityOrFontScaleChanged();
            }
        }
        NotificationGutsManager notificationGutsManager = this.mGutsManager;
        NotificationGuts notificationGuts = notificationGutsManager.mNotificationGutsExposed;
        if (notificationGuts != null) {
            notificationGuts.removeCallbacks(notificationGutsManager.mOpenRunnable);
            notificationGutsManager.mNotificationGutsExposed.closeControls(-1, -1, false, false);
        }
    }

    public final void updateNotificationsOnUiModeChanged(boolean z) {
        this.colorUpdateLogger.logEvent("VCC.updateNotificationsOnUiModeChanged()", "mode=" + this.mConfigurationController.getNightModeName());
        String str = Trace.isTagEnabled(4096L) ? "updateNotifOnUiModeChanged" : null;
        boolean z2 = str != null;
        if (z2) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            NotificationStackScrollLayout notificationStackScrollLayout = (NotificationStackScrollLayout) ((NotificationStackScrollLayoutExt) DependencyEx.sDependency.getDependency(NotificationStackScrollLayoutExt.class)).getView();
            if (notificationStackScrollLayout != null) {
                ViewConfigCoordinator$updateNotificationsOnUiModeChanged$2$1 viewConfigCoordinator$updateNotificationsOnUiModeChanged$2$1 = new ViewConfigCoordinator$updateNotificationsOnUiModeChanged$2$1();
                viewConfigCoordinator$updateNotificationsOnUiModeChanged$2$1.$notifyChange = z;
                viewConfigCoordinator$updateNotificationsOnUiModeChanged$2$1.this$0 = this;
                VarHandle.storeStoreFence();
                notificationStackScrollLayout.post(viewConfigCoordinator$updateNotificationsOnUiModeChanged$2$1);
            }
        } finally {
            if (z2) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
