package com.android.systemui.wallpapers.ui.presentation;

import android.app.Presentation;
import android.view.Display;
import com.android.keyguard.ConnectedDisplayConstraintLayoutKeyguardPresentation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardWallpaperPresentationFactory implements WallpaperPresentationFactory {
    private final ConnectedDisplayConstraintLayoutKeyguardPresentation.Factory presentationFactory;

    public KeyguardWallpaperPresentationFactory(ConnectedDisplayConstraintLayoutKeyguardPresentation.Factory factory) {
        this.presentationFactory = factory;
    }

    @Override // com.android.systemui.wallpapers.ui.presentation.WallpaperPresentationFactory
    public Presentation create(Display display) {
        return this.presentationFactory.create(display);
    }
}
