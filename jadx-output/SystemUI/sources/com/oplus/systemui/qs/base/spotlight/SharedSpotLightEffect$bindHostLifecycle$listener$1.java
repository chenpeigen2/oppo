package com.oplus.systemui.qs.base.spotlight;

import android.view.View;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SharedSpotLightEffect$bindHostLifecycle$listener$1 implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        SharedSpotLightEffect.detach(view, "detach");
        view.removeOnAttachStateChangeListener(this);
        view.setTag(R.id.tag_spotlight_attach_listener, null);
    }
}
