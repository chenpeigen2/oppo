package com.oplus.systemui.keyguard.wallpaper.pictorial.glance;

import android.util.Pair;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.RmPictorialFactory;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GLPictorialFactory extends RmPictorialFactory {
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialBottomViewHelper newPictorialBottomViewHelper() {
        return new GLPictorialBottomViewHelper();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialBuriedHelper newPictorialBuriedHelper() {
        return GLPictorialBuriedHelper.getInstance();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialCursorHelper newPictorialCursorHelper() {
        return new GLPictorialCursorHelper();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialLoader newPictorialLoader() {
        GLPictorialLoader gLPictorialLoader = new GLPictorialLoader();
        gLPictorialLoader.mCoverInfoList = new ArrayList();
        gLPictorialLoader.mDrawableCache = new Pair(null, null);
        return gLPictorialLoader;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialMediatorHelper newPictorialMediatorHelper() {
        return new GLPictorialMediatorHelper();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialPreloadHelper newPictorialPreloadHelper() {
        GLPictorialPreloadHelper gLPictorialPreloadHelper = new GLPictorialPreloadHelper();
        gLPictorialPreloadHelper.mPreloadViewLoadSuccessed = false;
        gLPictorialPreloadHelper.mClickEntryClicked = false;
        return gLPictorialPreloadHelper;
    }
}
