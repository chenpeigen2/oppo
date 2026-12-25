package com.android.systemui.media.controls.ui.controller;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.android.systemui.statusbar.policy.ConfigurationController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaCarouselController$configListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ MediaCarouselController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        MediaCarouselController mediaCarouselController = this.this$0;
        if (configuration == null) {
            return;
        }
        mediaCarouselController.ext.onConfigChanged();
        mediaCarouselController.setRtl(configuration.getLayoutDirection() == 1);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() throws Resources.NotFoundException {
        MediaCarouselController mediaCarouselController = this.this$0;
        mediaCarouselController.updatePlayers();
        mediaCarouselController.inflateSettingsButton();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLocaleListChanged() throws Resources.NotFoundException {
        MediaCarouselController mediaCarouselController = this.this$0;
        if (Intrinsics.areEqual(mediaCarouselController.carouselLocale, mediaCarouselController.context.getResources().getConfiguration().getLocales().get(0))) {
            return;
        }
        mediaCarouselController.carouselLocale = mediaCarouselController.context.getResources().getConfiguration().getLocales().get(0);
        mediaCarouselController.updatePlayers();
        mediaCarouselController.inflateSettingsButton();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        MediaCarouselController mediaCarouselController = this.this$0;
        mediaCarouselController.ext.refreshMediaCarousel();
        mediaCarouselController.inflateSettingsButton();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        MediaCarouselController mediaCarouselController = this.this$0;
        mediaCarouselController.ext.refreshMediaCarousel();
        mediaCarouselController.inflateSettingsButton();
    }
}
