package com.android.keyguard;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.systemui.R;
import com.android.systemui.plugins.FalsingManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode f$0;
    public /* synthetic */ KeyguardUserSwitcherAnchor f$1;
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode.AnonymousClass2 f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        KeyguardSecurityContainer.UserSwitcherViewMode userSwitcherViewMode = this.f$0;
        KeyguardUserSwitcherAnchor keyguardUserSwitcherAnchor = this.f$1;
        KeyguardSecurityContainer.UserSwitcherViewMode.AnonymousClass2 anonymousClass2 = this.f$2;
        if (userSwitcherViewMode.mFalsingManager.isFalseTap(1)) {
            return;
        }
        Context context = userSwitcherViewMode.mView.getContext();
        FalsingManager falsingManager = userSwitcherViewMode.mFalsingManager;
        KeyguardUserSwitcherPopupMenu keyguardUserSwitcherPopupMenu = new KeyguardUserSwitcherPopupMenu(context);
        keyguardUserSwitcherPopupMenu.mContext = context;
        keyguardUserSwitcherPopupMenu.mFalsingManager = falsingManager;
        keyguardUserSwitcherPopupMenu.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.bouncer_user_switcher_popup_bg, context.getTheme()));
        keyguardUserSwitcherPopupMenu.setModal(true);
        keyguardUserSwitcherPopupMenu.setOverlapAnchor(true);
        userSwitcherViewMode.mPopup = keyguardUserSwitcherPopupMenu;
        keyguardUserSwitcherPopupMenu.setAnchorView(keyguardUserSwitcherAnchor);
        userSwitcherViewMode.mPopup.setAdapter(anonymousClass2);
        KeyguardUserSwitcherPopupMenu keyguardUserSwitcherPopupMenu2 = userSwitcherViewMode.mPopup;
        KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda5 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda5 = new KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda5();
        keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda5.f$0 = userSwitcherViewMode;
        keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda5.f$1 = anonymousClass2;
        VarHandle.storeStoreFence();
        keyguardUserSwitcherPopupMenu2.setOnItemClickListener(keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda5);
        userSwitcherViewMode.mPopup.show();
    }
}
