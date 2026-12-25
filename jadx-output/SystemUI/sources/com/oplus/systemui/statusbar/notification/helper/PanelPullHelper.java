package com.oplus.systemui.statusbar.notification.helper;

import android.content.Context;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import com.oplus.systemui.scene.OplusSceneModeObserver;
import com.oplus.systemui.security.SecurityLockModeManager;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguardImpl;
import com.oplus.systemui.statusbar.observer.PanelPullEnableObserver;
import com.oplus.systemui.statusbar.observer.StatusBarExpandableObserver;
import com.oplusos.systemui.common.observer.FocusModeSettingsObserver;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.utils.Util;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PanelPullHelper {
    public final Context mContext;
    public Lazy mNotificationDependOnKeyguard;
    public final PanelPullEnableObserver mPanelEnableStateObserver;
    public SecurityLockModeManager mSecurityLockModeManager;
    public Lazy mStatusBar;

    public PanelPullHelper(Context context) {
        PanelPullEnableObserver panelPullEnableObserver = new PanelPullEnableObserver();
        this.mPanelEnableStateObserver = panelPullEnableObserver;
        this.mContext = context;
        panelPullEnableObserver.registerForUserSwitch(context, false);
        panelPullEnableObserver.setDisablePullStatusBar(AbsSettingsValueProxy.getSystemIntValue(context, "oplus_customize_status_bar_enable_when_lock", 1) == 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean getDisablePullStatusBarOnShade() {
        /*
            r9 = this;
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isFeaturesDisplaying()
            java.lang.String r1 = "Notification--PanelEnabledHelper"
            java.lang.String r2 = "Notification"
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L32
            android.content.Context r0 = r9.mContext
            android.content.ContentResolver r0 = r0.getContentResolver()
            java.lang.String r5 = "user_setup_complete"
            r6 = -2
            int r0 = android.provider.Settings.Secure.getIntForUser(r0, r5, r4, r6)
            if (r0 == 0) goto L23
            r0 = r3
            goto L24
        L23:
            r0 = r4
        L24:
            if (r0 != 0) goto L32
            boolean r9 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r9 == 0) goto L6b
            java.lang.String r9 = "Notification-isUserSetup:"
            com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(r9, r2, r1, r0)
            return r3
        L32:
            com.oplus.systemui.statusbar.observer.PanelPullEnableObserver r0 = r9.mPanelEnableStateObserver
            boolean r0 = r0.mDisablePullStatusBar
            dagger.Lazy r5 = r9.mNotificationDependOnKeyguard
            java.lang.Object r5 = r5.get()
            com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard r5 = (com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard) r5
            com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguardImpl r5 = (com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguardImpl) r5
            boolean r5 = r5.isKeyguardSecure()
            dagger.Lazy r9 = r9.mNotificationDependOnKeyguard
            java.lang.Object r9 = r9.get()
            com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard r9 = (com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard) r9
            com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguardImpl r9 = (com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguardImpl) r9
            boolean r9 = r9.hasSecurityKeyguard()
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r6 == 0) goto L65
            java.lang.String r6 = ",mStatusBar.isKeyguardSecure():"
            java.lang.String r7 = ",hasKeyguardView:"
            java.lang.String r8 = "Notification--getDisablePullStatusBar:"
            java.lang.StringBuilder r6 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r8, r6, r7, r0, r5)
            com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0.m(r2, r1, r6, r9)
        L65:
            if (r0 == 0) goto L6c
            if (r5 == 0) goto L6c
            if (r9 == 0) goto L6c
        L6b:
            return r3
        L6c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.helper.PanelPullHelper.getDisablePullStatusBarOnShade():boolean");
    }

    public final boolean getDisablePullStatusBar(Boolean bool) {
        if (!((NotificationDependOnKeyguardImpl) ((NotificationDependOnKeyguard) this.mNotificationDependOnKeyguard.get())).isKeyguardShowing()) {
            return false;
        }
        if ((bool.booleanValue() || !getDisablePullStatusBarOnShade()) && !StatusBarExpandableObserver.getInstance().mIsStatusBarExpandDisableMode && !FocusModeSettingsObserver.getsInstance().mIsFocusMode && !Util.isChildrenOrStudyCenterMode()) {
            LockDeadUtil.INSTANCE.getClass();
            if (!LockDeadUtil.isLockDeadState && this.mSecurityLockModeManager.securityLockMode != 1 && !OplusSceneModeObserver.Companion.getInstance(this.mContext).isInBrickMode) {
                return false;
            }
        }
        return true;
    }
}
