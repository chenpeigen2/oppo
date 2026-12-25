package com.oplus.systemui.statusbar.notification.dependence;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.utils.KeyguardUtils;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationDependOnKeyguardImpl implements NotificationDependOnKeyguard {
    private final Lazy clockAlpha$delegate;
    private final dagger.Lazy keyguardStateController;
    private final dagger.Lazy notificationDependOnCommon;
    private final dagger.Lazy oplusKeyguardBottomAreaViewModel;
    private final dagger.Lazy oplusKeyguardClockViewModel;
    private final Lazy oplusKeyguardDependencyEx$delegate = LazyKt__LazyJVMKt.lazy(new NotificationDependOnKeyguardImpl$$ExternalSyntheticLambda0());
    private final Lazy shortcutButtonAlpha$delegate;
    private final dagger.Lazy statusBarKeyguardViewManager;

    public NotificationDependOnKeyguardImpl(dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, dagger.Lazy lazy4, dagger.Lazy lazy5) {
        this.oplusKeyguardClockViewModel = lazy;
        this.oplusKeyguardBottomAreaViewModel = lazy2;
        this.statusBarKeyguardViewManager = lazy3;
        this.keyguardStateController = lazy4;
        this.notificationDependOnCommon = lazy5;
        NotificationDependOnKeyguardImpl$$ExternalSyntheticLambda1 notificationDependOnKeyguardImpl$$ExternalSyntheticLambda1 = new NotificationDependOnKeyguardImpl$$ExternalSyntheticLambda1(0);
        notificationDependOnKeyguardImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.clockAlpha$delegate = LazyKt__LazyJVMKt.lazy(notificationDependOnKeyguardImpl$$ExternalSyntheticLambda1);
        NotificationDependOnKeyguardImpl$$ExternalSyntheticLambda1 notificationDependOnKeyguardImpl$$ExternalSyntheticLambda12 = new NotificationDependOnKeyguardImpl$$ExternalSyntheticLambda1(1);
        notificationDependOnKeyguardImpl$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.shortcutButtonAlpha$delegate = LazyKt__LazyJVMKt.lazy(notificationDependOnKeyguardImpl$$ExternalSyntheticLambda12);
    }

    private final OplusKeyguardDependencyEx getOplusKeyguardDependencyEx() {
        return (OplusKeyguardDependencyEx) this.oplusKeyguardDependencyEx$delegate.getValue();
    }

    @Override // com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard
    public Flow getClockAlpha() {
        return (Flow) this.clockAlpha$delegate.getValue();
    }

    @Override // com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard
    public Flow getShortcutButtonAlpha() {
        return (Flow) this.shortcutButtonAlpha$delegate.getValue();
    }

    @Override // com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard
    public int getWallpaperType() {
        return -1;
    }

    public final boolean hasSecurityKeyguard() {
        KeyguardStateController keyguardStateController = (KeyguardStateController) this.keyguardStateController.get();
        return ((KeyguardStateControllerImpl) keyguardStateController).mSecure && !((KeyguardStateControllerImpl) keyguardStateController).mCanDismissLockScreen;
    }

    @Override // com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard
    public boolean isDefaultKeyguardInSettings(Context context) {
        String stringForUser = Settings.System.getStringForUser(context.getContentResolver(), KeyguardUtils.OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG, ((NotificationDependOnCommon) this.notificationDependOnCommon.get()).getCurrentUser());
        if (TextUtils.isEmpty(stringForUser) || "com.android.systemui".equals(stringForUser)) {
            return true;
        }
        KeyguardUtils.Companion.isCustomLockStyle(context);
        return false;
    }

    public final boolean isKeyguardSecure() {
        return ((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManager.get()).isSecure();
    }

    public final boolean isKeyguardShowing() {
        return ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mShowing;
    }
}
