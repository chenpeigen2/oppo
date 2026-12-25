package com.android.systemui.selectiontoolbar.app.ui;

import android.view.ViewGroup;
import android.view.animation.Animation;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteSelectionToolbar$createOverflowAnimationListener$1 implements Animation.AnimationListener {
    public /* synthetic */ RemoteSelectionToolbar this$0;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ViewGroup viewGroup = this.this$0.contentContainer;
        RemoteSelectionToolbar remoteSelectionToolbar = this.this$0;
        RemoteSelectionToolbar$sam$java_lang_Runnable$0 remoteSelectionToolbar$sam$java_lang_Runnable$0 = new RemoteSelectionToolbar$sam$java_lang_Runnable$0(1);
        remoteSelectionToolbar$sam$java_lang_Runnable$0.function = remoteSelectionToolbar;
        VarHandle.storeStoreFence();
        viewGroup.post(remoteSelectionToolbar$sam$java_lang_Runnable$0);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        this.this$0.overflowButton.setEnabled(false);
        this.this$0.mainPanel.setVisibility(0);
        this.this$0.overflowPanel.setVisibility(0);
    }
}
