package com.android.keyguard;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.UserManager;
import com.android.internal.util.UserIcons;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.settingslib.drawable.CircleFramedDrawable;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0 f$2;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        Object defaultUserIcon;
        KeyguardSecurityContainer.UserSwitcherViewMode userSwitcherViewMode = this.f$0;
        int i = this.f$1;
        KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0 = this.f$2;
        Bitmap userIcon = UserManager.get(userSwitcherViewMode.mView.getContext()).getUserIcon(i);
        Resources resources = userSwitcherViewMode.mResources;
        if (userIcon != null) {
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bouncer_user_switcher_icon_size);
            defaultUserIcon = CircleFramedDrawable.getInstance(userSwitcherViewMode.mView.getContext(), Icon.scaleDownIfNecessary(userIcon, dimensionPixelSize, dimensionPixelSize));
        } else {
            defaultUserIcon = UserIcons.getDefaultUserIcon(resources, i, false);
        }
        keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0.accept(defaultUserIcon);
    }
}
