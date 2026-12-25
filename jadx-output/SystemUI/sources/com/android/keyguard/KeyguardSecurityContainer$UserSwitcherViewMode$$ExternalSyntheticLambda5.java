package com.android.keyguard;

import android.view.View;
import android.widget.AdapterView;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.systemui.R;
import com.android.systemui.user.data.source.UserRecord;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda5 implements AdapterView.OnItemClickListener {
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode f$0;
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode.AnonymousClass2 f$1;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        KeyguardSecurityContainer.UserSwitcherViewMode userSwitcherViewMode = this.f$0;
        KeyguardSecurityContainer.UserSwitcherViewMode.AnonymousClass2 anonymousClass2 = this.f$1;
        if (userSwitcherViewMode.mFalsingManager.isFalseTap(1) || !view.isEnabled() || userSwitcherViewMode.mPopup == null) {
            return;
        }
        UserRecord item = anonymousClass2.getItem(i - 1);
        if (item.isManageUsers || item.isAddSupervisedUser) {
            KeyguardSecurityContainerController keyguardSecurityContainerController = userSwitcherViewMode.mUserSwitcherCallback.f$0;
            String string = keyguardSecurityContainerController.getContext().getString(R.string.keyguard_unlock_to_continue);
            keyguardSecurityContainerController.showMessage(string, null, true);
            keyguardSecurityContainerController.mBouncerMessageInteractor.setUnlockToContinueMessage(string);
        }
        if (!item.isCurrent) {
            anonymousClass2.onUserListItemClicked(item);
        }
        userSwitcherViewMode.mPopup.dismiss();
        userSwitcherViewMode.mPopup = null;
    }
}
