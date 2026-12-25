package com.android.systemui.statusbar.notification.stack;

import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewState$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ ViewState f$0;
    public /* synthetic */ View f$1;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        ViewState viewState = this.f$0;
        View view = this.f$1;
        if (z) {
            return;
        }
        view.setTag(R.id.is_clicked_heads_up_tag, null);
        viewState.onYTranslationAnimationFinished(view);
    }
}
