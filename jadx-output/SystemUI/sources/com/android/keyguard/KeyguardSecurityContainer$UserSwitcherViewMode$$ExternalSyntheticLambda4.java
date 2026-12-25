package com.android.keyguard;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode f$0;
    public /* synthetic */ Drawable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardSecurityContainer.UserSwitcherViewMode userSwitcherViewMode = this.f$0;
        Drawable drawable = this.f$1;
        ImageView imageView = (ImageView) userSwitcherViewMode.mView.findViewById(R.id.user_icon);
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }
}
