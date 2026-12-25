package com.android.systemui.user.ui.dialog;

import android.app.Dialog;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.user.UserSwitcherFullscreenDialogDelegate;
import com.android.systemui.user.ui.dialog.AddUserDialogDelegate;
import com.android.systemui.user.ui.dialog.ExitGuestDialogDelegate;
import com.android.systemui.user.ui.dialog.UserSwitchDialogDelegate;
import dagger.Lazy;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserSwitcherDialogCoordinator implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String INTERACTION_JANK_ADD_NEW_USER_TAG = "add_new_user";
    private static final String INTERACTION_JANK_EXIT_GUEST_MODE_TAG = "exit_guest_mode";
    private final AddUserDialogDelegate.Factory addUserDialogDelegateFactory;
    private final Lazy applicationScope;
    private Dialog currentDialog;
    private final Lazy dialogTransitionAnimator;
    private final Lazy displayPropertiesRepository;
    private final ExitGuestDialogDelegate.Factory exitGuestDialogDelegateFactory;
    private final Lazy interactor;
    private final Lazy shadeDialogContextInteractor;
    private final UserSwitchDialogDelegate.Factory userSwitchDialogDelegateFactory;
    private final UserSwitcherFullscreenDialogDelegate.Factory userSwitcherFullscreenDialogDelegateFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public UserSwitcherDialogCoordinator(Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, AddUserDialogDelegate.Factory factory, ExitGuestDialogDelegate.Factory factory2, UserSwitchDialogDelegate.Factory factory3, UserSwitcherFullscreenDialogDelegate.Factory factory4) {
        this.applicationScope = lazy;
        this.dialogTransitionAnimator = lazy2;
        this.interactor = lazy3;
        this.shadeDialogContextInteractor = lazy4;
        this.displayPropertiesRepository = lazy5;
        this.addUserDialogDelegateFactory = factory;
        this.exitGuestDialogDelegateFactory = factory2;
        this.userSwitchDialogDelegateFactory = factory3;
        this.userSwitcherFullscreenDialogDelegateFactory = factory4;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default((CoroutineScope) this.applicationScope.get(), null, null, null, new UserSwitcherDialogCoordinator$startHandlingDialogShowRequests$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default((CoroutineScope) this.applicationScope.get(), null, null, null, new UserSwitcherDialogCoordinator$startHandlingDialogDismissRequests$1(this, null), 7);
    }
}
