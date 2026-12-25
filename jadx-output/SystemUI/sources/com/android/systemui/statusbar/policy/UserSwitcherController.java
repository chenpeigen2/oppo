package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.user.UserSwitchDialogController$DialogShower;
import com.android.systemui.user.data.source.UserRecord;
import com.android.systemui.user.domain.interactor.GuestUserInteractor;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import com.android.systemui.user.legacyhelper.ui.LegacyUserUiHelper;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserSwitcherController {
    public static final Companion Companion = new Companion();
    private final ActivityStarter activityStarter;
    private final Context applicationContext;
    private final Map<UserSwitchCallback, UserSwitcherInteractor.UserCallback> callbackCompatMap;
    private final Lazy guestUserInteractor$delegate;
    private final dagger.Lazy guestUserInteractorLazy;
    private final Lazy keyguardInteractor$delegate;
    private final dagger.Lazy keyguardInteractorLazy;
    private final Lazy mUserSwitcherInteractor$delegate;
    private final dagger.Lazy userSwitcherInteractorLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void setSelectableAlpha(View view) {
            view.setAlpha(view.isEnabled() ? 1.0f : 0.38f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface UserSwitchCallback {
        void onUserSwitched();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.UserSwitcherController$addAdapter$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements UserSwitcherInteractor.UserCallback {
        public /* synthetic */ WeakReference $adapter;

        @Override // com.android.systemui.user.domain.interactor.UserSwitcherInteractor.UserCallback
        public final boolean isEvictable() {
            return this.$adapter.get() == null;
        }

        @Override // com.android.systemui.user.domain.interactor.UserSwitcherInteractor.UserCallback
        public final void onUserStateChanged() {
            BaseUserSwitcherAdapter baseUserSwitcherAdapter = (BaseUserSwitcherAdapter) this.$adapter.get();
            if (baseUserSwitcherAdapter != null) {
                baseUserSwitcherAdapter.notifyDataSetChanged();
            }
        }
    }

    public static GuestUserInteractor $r8$lambda$J8gFd0n7QtgwYPbmIKP3D0LvYyk(UserSwitcherController userSwitcherController) {
        return (GuestUserInteractor) userSwitcherController.guestUserInteractorLazy.get();
    }

    public static KeyguardInteractor $r8$lambda$Y5X70EQ3wxFMGa7oNRm8w_OiKd4(UserSwitcherController userSwitcherController) {
        return (KeyguardInteractor) userSwitcherController.keyguardInteractorLazy.get();
    }

    public static UserSwitcherInteractor $r8$lambda$iInTuAGxUVIb38DSSezMAmvmw5k(UserSwitcherController userSwitcherController) {
        return (UserSwitcherInteractor) userSwitcherController.userSwitcherInteractorLazy.get();
    }

    public UserSwitcherController(Context context, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, ActivityStarter activityStarter) {
        this.applicationContext = context;
        this.userSwitcherInteractorLazy = lazy;
        this.guestUserInteractorLazy = lazy2;
        this.keyguardInteractorLazy = lazy3;
        this.activityStarter = activityStarter;
        UserSwitcherController$$ExternalSyntheticLambda0 userSwitcherController$$ExternalSyntheticLambda0 = new UserSwitcherController$$ExternalSyntheticLambda0(0);
        userSwitcherController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUserSwitcherInteractor$delegate = LazyKt__LazyJVMKt.lazy(userSwitcherController$$ExternalSyntheticLambda0);
        UserSwitcherController$$ExternalSyntheticLambda0 userSwitcherController$$ExternalSyntheticLambda02 = new UserSwitcherController$$ExternalSyntheticLambda0(1);
        userSwitcherController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.guestUserInteractor$delegate = LazyKt__LazyJVMKt.lazy(userSwitcherController$$ExternalSyntheticLambda02);
        UserSwitcherController$$ExternalSyntheticLambda0 userSwitcherController$$ExternalSyntheticLambda03 = new UserSwitcherController$$ExternalSyntheticLambda0(2);
        userSwitcherController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardInteractor$delegate = LazyKt__LazyJVMKt.lazy(userSwitcherController$$ExternalSyntheticLambda03);
        this.callbackCompatMap = new LinkedHashMap();
    }

    private final GuestUserInteractor getGuestUserInteractor() {
        return (GuestUserInteractor) this.guestUserInteractor$delegate.getValue();
    }

    private final KeyguardInteractor getKeyguardInteractor() {
        return (KeyguardInteractor) this.keyguardInteractor$delegate.getValue();
    }

    private final UserSwitcherInteractor getMUserSwitcherInteractor() {
        return (UserSwitcherInteractor) this.mUserSwitcherInteractor$delegate.getValue();
    }

    public static final void setSelectableAlpha(View view) {
        Companion.setSelectableAlpha(view);
    }

    public final void addAdapter(WeakReference<BaseUserSwitcherAdapter> weakReference) {
        UserSwitcherInteractor mUserSwitcherInteractor = getMUserSwitcherInteractor();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$adapter = weakReference;
        VarHandle.storeStoreFence();
        mUserSwitcherInteractor.addCallback(anonymousClass1);
    }

    public final void addUserSwitchCallback(UserSwitchCallback userSwitchCallback) {
        UserSwitcherController$addUserSwitchCallback$interactorCallback$1 userSwitcherController$addUserSwitchCallback$interactorCallback$1 = new UserSwitcherController$addUserSwitchCallback$interactorCallback$1();
        userSwitcherController$addUserSwitchCallback$interactorCallback$1.$callback = userSwitchCallback;
        VarHandle.storeStoreFence();
        this.callbackCompatMap.put(userSwitchCallback, userSwitcherController$addUserSwitchCallback$interactorCallback$1);
        getMUserSwitcherInteractor().addCallback(userSwitcherController$addUserSwitchCallback$interactorCallback$1);
    }

    public final void dump(PrintWriter printWriter, String[] strArr) {
        getMUserSwitcherInteractor().dump(printWriter);
    }

    public final void exitGuestUser(int i, boolean z) {
        getMUserSwitcherInteractor().exitGuestUser(i, -10000, z);
    }

    public final String getCurrentUserName() {
        UserRecord currentUserRecord = getCurrentUserRecord();
        if (currentUserRecord != null) {
            return LegacyUserUiHelper.getUserRecordName(this.applicationContext, currentUserRecord, getMUserSwitcherInteractor().isGuestUserAutoCreated, getMUserSwitcherInteractor().isGuestUserResetting, false);
        }
        return null;
    }

    public final UserRecord getCurrentUserRecord() {
        return (UserRecord) getMUserSwitcherInteractor().getSelectedUserRecord().getValue();
    }

    public final ArrayList<UserRecord> getUsers() {
        return (ArrayList) getMUserSwitcherInteractor().getUserRecords().getValue();
    }

    public final boolean isGuestUserAutoCreated() {
        return getMUserSwitcherInteractor().isGuestUserAutoCreated;
    }

    public final boolean isGuestUserResetting() {
        return getMUserSwitcherInteractor().isGuestUserResetting;
    }

    public final boolean isKeyguardShowing() {
        return getKeyguardInteractor().isKeyguardCurrentlyShowing();
    }

    public final boolean isUserSwitcherEnabled() {
        return getMUserSwitcherInteractor().isUserSwitcherEnabled();
    }

    public final void onUserListItemClicked(UserRecord userRecord, UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower) {
        getMUserSwitcherInteractor().onRecordSelected(userRecord, userSwitchDialogController$DialogShower);
    }

    public final void onUserSelected(int i, UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower) {
        getMUserSwitcherInteractor().selectUser(i, userSwitchDialogController$DialogShower);
    }

    public final void refreshUsers() {
        getMUserSwitcherInteractor().refreshUsers();
    }

    public final void removeGuestUser(int i) {
        getMUserSwitcherInteractor().removeGuestUser(i);
    }

    public final void removeUserSwitchCallback(UserSwitchCallback userSwitchCallback) {
        UserSwitcherInteractor.UserCallback userCallbackRemove = this.callbackCompatMap.remove(userSwitchCallback);
        if (userCallbackRemove != null) {
            getMUserSwitcherInteractor().removeCallback(userCallbackRemove);
        }
    }

    public final void schedulePostBootGuestCreation() {
        getGuestUserInteractor().onDeviceBootCompleted();
    }

    public final void startActivity(Intent intent) {
        this.activityStarter.startActivity(intent, true);
    }
}
