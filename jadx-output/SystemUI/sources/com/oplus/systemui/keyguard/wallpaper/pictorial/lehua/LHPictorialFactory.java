package com.oplus.systemui.keyguard.wallpaper.pictorial.lehua;

import android.content.pm.PackageManager;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.RmPictorialFactory;
import com.oplus.systemui.keyguard.wallpaper.pictorial.observer.FingerprintTipsBackgroundChange;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LHPictorialFactory extends RmPictorialFactory {
    public FingerprintTipsBackgroundChange mFingerprintTipsBackgroundChange;

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final void checkIsSupportSwipeLeft(PackageManager packageManager, String str, String str2) {
        LHPictorialFactory$$ExternalSyntheticLambda0 lHPictorialFactory$$ExternalSyntheticLambda0 = new LHPictorialFactory$$ExternalSyntheticLambda0();
        lHPictorialFactory$$ExternalSyntheticLambda0.f$0 = str;
        lHPictorialFactory$$ExternalSyntheticLambda0.f$1 = str2;
        lHPictorialFactory$$ExternalSyntheticLambda0.f$2 = packageManager;
        VarHandle.storeStoreFence();
        KeyguardThreadUtil.runOnWorkThread(lHPictorialFactory$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialBottomViewHelper newPictorialBottomViewHelper() {
        return new LHPictorialBottomViewHelper();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialBuriedHelper newPictorialBuriedHelper() {
        return new LHPictorialBuriedHelper();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialCursorHelper newPictorialCursorHelper() {
        return new LHPictorialCursorHelper();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialLoader newPictorialLoader() {
        LHPictorialLoader lHPictorialLoader = new LHPictorialLoader();
        lHPictorialLoader.TAG = "LHPictorialLoader";
        return lHPictorialLoader;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialMediatorHelper newPictorialMediatorHelper() {
        return new LHPictorialMediatorHelper();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialPreloadHelper newPictorialPreloadHelper() {
        LHPictorialPreloadHelper lHPictorialPreloadHelper = new LHPictorialPreloadHelper();
        lHPictorialPreloadHelper.mPreloadViewLoadSuccessed = false;
        lHPictorialPreloadHelper.mClickEntryClicked = false;
        return lHPictorialPreloadHelper;
    }
}
