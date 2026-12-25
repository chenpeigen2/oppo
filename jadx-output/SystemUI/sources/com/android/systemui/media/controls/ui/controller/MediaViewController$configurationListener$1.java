package com.android.systemui.media.controls.ui.controller;

import android.content.res.Configuration;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.animation.TransitionLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaViewController$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public int lastOrientation;
    public /* synthetic */ MediaViewController this$0;

    public final int getLastOrientation() {
        return this.lastOrientation;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        if (configuration != null) {
            MediaViewController mediaViewController = this.this$0;
            TransitionLayout transitionLayout = mediaViewController.transitionLayout;
            if (transitionLayout == null || transitionLayout.getRawLayoutDirection() != configuration.getLayoutDirection()) {
                TransitionLayout transitionLayout2 = mediaViewController.transitionLayout;
                if (transitionLayout2 != null) {
                    transitionLayout2.setLayoutDirection(configuration.getLayoutDirection());
                }
                mediaViewController.refreshState();
            }
            int i = configuration.orientation;
            if (this.lastOrientation != i) {
                this.lastOrientation = i;
                mediaViewController.setBackgroundHeights(mediaViewController.context.getResources().getDimensionPixelSize(R.dimen.qs_media_session_height_expanded));
            }
            mediaViewController.refreshState();
        }
    }

    public final void setLastOrientation(int i) {
        this.lastOrientation = i;
    }
}
