package com.android.systemui.user.domain.model;

import android.content.Context;
import android.os.UserHandle;
import android.view.View;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.user.UserSwitchDialogController$DialogShower;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ShowDialogRequestModel {
    private final Context context;
    private final UserSwitchDialogController$DialogShower dialogShower;
    private final Expandable expandable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShowAddUserDialog extends ShowDialogRequestModel {
        private final UserSwitchDialogController$DialogShower dialogShower;
        private Function0 dismissDialog;
        public final boolean isKeyguardShowing;
        public final boolean showEphemeralMessage;
        private final UserHandle userHandle;

        public ShowAddUserDialog(UserHandle userHandle, boolean z, boolean z2, UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower, Function0 function0) {
            super(6, userSwitchDialogController$DialogShower);
            this.userHandle = userHandle;
            this.isKeyguardShowing = z;
            this.showEphemeralMessage = z2;
            this.dialogShower = userSwitchDialogController$DialogShower;
            this.dismissDialog = function0;
        }

        public final UserHandle component1() {
            return this.userHandle;
        }

        public final UserSwitchDialogController$DialogShower component4() {
            return this.dialogShower;
        }

        public final Function0 component5() {
            return this.dismissDialog;
        }

        public final ShowAddUserDialog copy(UserHandle userHandle, boolean z, boolean z2, UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower, Function0 function0) {
            return new ShowAddUserDialog(userHandle, z, z2, userSwitchDialogController$DialogShower, function0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowAddUserDialog)) {
                return false;
            }
            ShowAddUserDialog showAddUserDialog = (ShowAddUserDialog) obj;
            return Intrinsics.areEqual(this.userHandle, showAddUserDialog.userHandle) && this.isKeyguardShowing == showAddUserDialog.isKeyguardShowing && this.showEphemeralMessage == showAddUserDialog.showEphemeralMessage && Intrinsics.areEqual(this.dialogShower, showAddUserDialog.dialogShower) && Intrinsics.areEqual(this.dismissDialog, showAddUserDialog.dismissDialog);
        }

        @Override // com.android.systemui.user.domain.model.ShowDialogRequestModel
        public UserSwitchDialogController$DialogShower getDialogShower() {
            return this.dialogShower;
        }

        public final Function0 getDismissDialog() {
            return this.dismissDialog;
        }

        public final boolean getShowEphemeralMessage() {
            return this.showEphemeralMessage;
        }

        public final UserHandle getUserHandle() {
            return this.userHandle;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.userHandle.hashCode() * 31, 31, this.isKeyguardShowing), 31, this.showEphemeralMessage);
            UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower = this.dialogShower;
            return this.dismissDialog.hashCode() + ((iM + (userSwitchDialogController$DialogShower == null ? 0 : userSwitchDialogController$DialogShower.hashCode())) * 31);
        }

        public final void setDismissDialog(Function0 function0) {
            this.dismissDialog = function0;
        }

        public String toString() {
            return "ShowAddUserDialog(userHandle=" + this.userHandle + ", isKeyguardShowing=" + this.isKeyguardShowing + ", showEphemeralMessage=" + this.showEphemeralMessage + ", dialogShower=" + this.dialogShower + ", dismissDialog=" + this.dismissDialog + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShowExitGuestDialog extends ShowDialogRequestModel {
        private final UserSwitchDialogController$DialogShower dialogShower;
        private Function0 dismissDialog;
        public final int guestUserId;
        public final boolean isGuestEphemeral;
        public final boolean isKeyguardShowing;
        private final Function3 onExitGuestUser;
        public final int targetUserId;

        public ShowExitGuestDialog(int i, int i2, boolean z, boolean z2, Function3 function3, UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower, Function0 function0) {
            super(6, userSwitchDialogController$DialogShower);
            this.guestUserId = i;
            this.targetUserId = i2;
            this.isGuestEphemeral = z;
            this.isKeyguardShowing = z2;
            this.onExitGuestUser = function3;
            this.dialogShower = userSwitchDialogController$DialogShower;
            this.dismissDialog = function0;
        }

        public final Function3 component5() {
            return this.onExitGuestUser;
        }

        public final UserSwitchDialogController$DialogShower component6() {
            return this.dialogShower;
        }

        public final Function0 component7() {
            return this.dismissDialog;
        }

        public final ShowExitGuestDialog copy(int i, int i2, boolean z, boolean z2, Function3 function3, UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower, Function0 function0) {
            return new ShowExitGuestDialog(i, i2, z, z2, function3, userSwitchDialogController$DialogShower, function0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowExitGuestDialog)) {
                return false;
            }
            ShowExitGuestDialog showExitGuestDialog = (ShowExitGuestDialog) obj;
            return this.guestUserId == showExitGuestDialog.guestUserId && this.targetUserId == showExitGuestDialog.targetUserId && this.isGuestEphemeral == showExitGuestDialog.isGuestEphemeral && this.isKeyguardShowing == showExitGuestDialog.isKeyguardShowing && Intrinsics.areEqual(this.onExitGuestUser, showExitGuestDialog.onExitGuestUser) && Intrinsics.areEqual(this.dialogShower, showExitGuestDialog.dialogShower) && Intrinsics.areEqual(this.dismissDialog, showExitGuestDialog.dismissDialog);
        }

        @Override // com.android.systemui.user.domain.model.ShowDialogRequestModel
        public UserSwitchDialogController$DialogShower getDialogShower() {
            return this.dialogShower;
        }

        public final Function0 getDismissDialog() {
            return this.dismissDialog;
        }

        public final int getGuestUserId() {
            return this.guestUserId;
        }

        public final Function3 getOnExitGuestUser() {
            return this.onExitGuestUser;
        }

        public final int getTargetUserId() {
            return this.targetUserId;
        }

        public final int hashCode() {
            int iHashCode = (this.onExitGuestUser.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.targetUserId, Integer.hashCode(this.guestUserId) * 31, 31), 31, this.isGuestEphemeral), 31, this.isKeyguardShowing)) * 31;
            UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower = this.dialogShower;
            return this.dismissDialog.hashCode() + ((iHashCode + (userSwitchDialogController$DialogShower == null ? 0 : userSwitchDialogController$DialogShower.hashCode())) * 31);
        }

        public final void setDismissDialog(Function0 function0) {
            this.dismissDialog = function0;
        }

        public String toString() {
            Function3 function3 = this.onExitGuestUser;
            UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower = this.dialogShower;
            Function0 function0 = this.dismissDialog;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("ShowExitGuestDialog(guestUserId=", this.guestUserId, this.targetUserId, ", targetUserId=", ", isGuestEphemeral=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isKeyguardShowing=", ", onExitGuestUser=", sbM, this.isGuestEphemeral, this.isKeyguardShowing);
            sbM.append(function3);
            sbM.append(", dialogShower=");
            sbM.append(userSwitchDialogController$DialogShower);
            sbM.append(", dismissDialog=");
            sbM.append(function0);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShowUserCreationDialog extends ShowDialogRequestModel {
        public final boolean isGuest;

        public ShowUserCreationDialog(boolean z) {
            super(7, null);
            this.isGuest = z;
        }

        public final ShowUserCreationDialog copy(boolean z) {
            return new ShowUserCreationDialog(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ShowUserCreationDialog) && this.isGuest == ((ShowUserCreationDialog) obj).isGuest;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isGuest);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("ShowUserCreationDialog(isGuest=", ")", this.isGuest);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShowUserSwitcherDialog extends ShowDialogRequestModel {
        private final Context context;
        private final Expandable expandable;
        private final View view;

        public ShowUserSwitcherDialog(Expandable expandable, Context context, View view) {
            super(7, null);
            this.expandable = expandable;
            this.context = context;
            this.view = view;
        }

        public final Expandable component1() {
            return this.expandable;
        }

        public final Context component2() {
            return this.context;
        }

        public final View component3() {
            return this.view;
        }

        public final ShowUserSwitcherDialog copy(Expandable expandable, Context context, View view) {
            return new ShowUserSwitcherDialog(expandable, context, view);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowUserSwitcherDialog)) {
                return false;
            }
            ShowUserSwitcherDialog showUserSwitcherDialog = (ShowUserSwitcherDialog) obj;
            return Intrinsics.areEqual(this.expandable, showUserSwitcherDialog.expandable) && Intrinsics.areEqual(this.context, showUserSwitcherDialog.context) && Intrinsics.areEqual(this.view, showUserSwitcherDialog.view);
        }

        @Override // com.android.systemui.user.domain.model.ShowDialogRequestModel
        public Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.user.domain.model.ShowDialogRequestModel
        public Expandable getExpandable() {
            return this.expandable;
        }

        public final View getView() {
            return this.view;
        }

        public final int hashCode() {
            Expandable expandable = this.expandable;
            int iHashCode = (expandable == null ? 0 : expandable.hashCode()) * 31;
            Context context = this.context;
            int iHashCode2 = (iHashCode + (context == null ? 0 : context.hashCode())) * 31;
            View view = this.view;
            return iHashCode2 + (view != null ? view.hashCode() : 0);
        }

        public String toString() {
            return "ShowUserSwitcherDialog(expandable=" + this.expandable + ", context=" + this.context + ", view=" + this.view + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShowUserSwitcherFullscreenDialog extends ShowDialogRequestModel {
        private final Context context;
        private final Expandable expandable;

        public ShowUserSwitcherFullscreenDialog(Expandable expandable, Context context) {
            super(7, null);
            this.expandable = expandable;
            this.context = context;
        }

        public final Expandable component1() {
            return this.expandable;
        }

        public final Context component2() {
            return this.context;
        }

        public final ShowUserSwitcherFullscreenDialog copy(Expandable expandable, Context context) {
            return new ShowUserSwitcherFullscreenDialog(expandable, context);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowUserSwitcherFullscreenDialog)) {
                return false;
            }
            ShowUserSwitcherFullscreenDialog showUserSwitcherFullscreenDialog = (ShowUserSwitcherFullscreenDialog) obj;
            return Intrinsics.areEqual(this.expandable, showUserSwitcherFullscreenDialog.expandable) && Intrinsics.areEqual(this.context, showUserSwitcherFullscreenDialog.context);
        }

        @Override // com.android.systemui.user.domain.model.ShowDialogRequestModel
        public Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.user.domain.model.ShowDialogRequestModel
        public Expandable getExpandable() {
            return this.expandable;
        }

        public final int hashCode() {
            Expandable expandable = this.expandable;
            int iHashCode = (expandable == null ? 0 : expandable.hashCode()) * 31;
            Context context = this.context;
            return iHashCode + (context != null ? context.hashCode() : 0);
        }

        public String toString() {
            return "ShowUserSwitcherFullscreenDialog(expandable=" + this.expandable + ", context=" + this.context + ")";
        }
    }

    public ShowDialogRequestModel(int i, UserSwitchDialogController$DialogShower userSwitchDialogController$DialogShower) {
        this.dialogShower = (i & 1) != 0 ? null : userSwitchDialogController$DialogShower;
        this.expandable = null;
        this.context = null;
    }

    public Context getContext() {
        return this.context;
    }

    public UserSwitchDialogController$DialogShower getDialogShower() {
        return this.dialogShower;
    }

    public Expandable getExpandable() {
        return this.expandable;
    }
}
