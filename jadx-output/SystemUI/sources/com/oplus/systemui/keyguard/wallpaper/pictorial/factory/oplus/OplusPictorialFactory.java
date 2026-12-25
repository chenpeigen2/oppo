package com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus;

import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPictorialFactory extends PictorialFactory {
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialBottomViewHelper newPictorialBottomViewHelper() {
        OplusPictorialBottomViewHelper oplusPictorialBottomViewHelper = new OplusPictorialBottomViewHelper();
        oplusPictorialBottomViewHelper.mIsVerticalLayout = true;
        return oplusPictorialBottomViewHelper;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialBuriedHelper newPictorialBuriedHelper() {
        return new OplusPictorialBuriedHelper();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialCursorHelper newPictorialCursorHelper() {
        return new OplusPictorialCursorHelper();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialLoader newPictorialLoader() {
        return new OplusPictorialLoader();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialMediatorHelper newPictorialMediatorHelper() {
        return new OplusPictorialMediatorHelper();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialPreloadHelper newPictorialPreloadHelper() {
        return new OplusPictorialPreloadHelper();
    }
}
