package com.oplus.systemui.notification.row;

import android.view.View;
import com.oplus.posteffect.drawable.MetaBallBlurDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class NotificationMenuRowProvider {
    public abstract int provideCardActualHeight();

    public abstract MetaBallBlurDrawable provideCardMetaBallDrawable();

    public abstract View provideCardRowAsView();

    public abstract float provideCardTranslationX();

    public abstract int provideCardWidth();
}
