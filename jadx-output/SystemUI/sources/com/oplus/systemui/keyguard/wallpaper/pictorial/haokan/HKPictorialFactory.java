package com.oplus.systemui.keyguard.wallpaper.pictorial.haokan;

import android.util.Pair;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialGuideEntity;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBottomViewHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialBuriedHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialCursorHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialMediatorHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.RmPictorialFactory;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HKPictorialFactory extends RmPictorialFactory {
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialBottomViewHelper newPictorialBottomViewHelper() {
        HKPictorialBottomViewHelper hKPictorialBottomViewHelper = new HKPictorialBottomViewHelper();
        hKPictorialBottomViewHelper.mGuideInfo = PictorialGuideEntity.NULL;
        return hKPictorialBottomViewHelper;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialBuriedHelper newPictorialBuriedHelper() {
        return HKPictorialBuriedHelper.getInstance();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialCursorHelper newPictorialCursorHelper() {
        return new HKPictorialCursorHelper();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialLoader newPictorialLoader() {
        HKPictorialLoader hKPictorialLoader = new HKPictorialLoader();
        hKPictorialLoader.mCoverInfoList = new ArrayList();
        hKPictorialLoader.mLockScreenNextDrawableCache = new Pair(null, null);
        hKPictorialLoader.mPreloadNextDrawableCache = new Pair(null, null);
        hKPictorialLoader.mEnable = true;
        hKPictorialLoader.mUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
        hKPictorialLoader.mPictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        VarHandle.storeStoreFence();
        return hKPictorialLoader;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialMediatorHelper newPictorialMediatorHelper() {
        return new HKPictorialMediatorHelper();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory
    public final PictorialPreloadHelper newPictorialPreloadHelper() {
        HKPictorialPreloadHelper hKPictorialPreloadHelper = new HKPictorialPreloadHelper();
        hKPictorialPreloadHelper.mClickEntryClicked = false;
        return hKPictorialPreloadHelper;
    }
}
