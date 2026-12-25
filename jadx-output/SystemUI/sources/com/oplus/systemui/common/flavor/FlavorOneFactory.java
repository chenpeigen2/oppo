package com.oplus.systemui.common.flavor;

import android.content.Context;
import com.oplus.systemui.common.flavor.minicapsule.MiniCapsuleManager;
import com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialFactory;
import com.oplus.systemui.keyguard.wallpaper.pictorial.glance.GLPictorialFactory;
import com.oplus.systemui.keyguard.wallpaper.pictorial.haokan.HKPictorialFactory;
import com.oplus.systemui.keyguard.wallpaper.pictorial.lehua.LHPictorialFactory;
import com.oplus.systemui.keyguard.wallpaper.pictorial.observer.FingerprintTipsBackgroundChange;
import com.oplus.systemui.keyguard.wallpaper.pictorial.taboola.TbPictorialFactory;
import com.oplus.systemui.shade.ShadeExpansionHelperImpl;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlavorOneFactory extends OplusFlavorFactory {
    public static final Companion Companion = new Companion();
    public static final String TAG = "FlavorOneFactory";
    private final Lazy flavorPalmUnlockControllerLazy;
    private final kotlin.Lazy miniCapsuleManager$delegate = LazyKt__LazyJVMKt.lazy(new FlavorOneFactory$$ExternalSyntheticLambda0());
    private final kotlin.Lazy palmUnlockController$delegate;
    private final kotlin.Lazy shadeExpansionHelper$delegate;
    private final Lazy shadeExpansionHelperImplLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static PalmUnlockController $r8$lambda$2733qsSpCuwNB8UTKoZnVB4I_kc(FlavorOneFactory flavorOneFactory) {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (!FlavorOneFeatureOption.isSupportPalmUnlock()) {
            return new PalmUnlockController();
        }
        Object obj = flavorOneFactory.flavorPalmUnlockControllerLazy.get();
        obj.getClass();
        return (PalmUnlockController) obj;
    }

    public static ShadeExpansionHelperImpl $r8$lambda$y9V1YVWiAqMkhLEr1PTVqPX7nYU(FlavorOneFactory flavorOneFactory) {
        if (FlavorOneFeatureOption.INSTANCE.isSmartButtonSupport()) {
            return (ShadeExpansionHelperImpl) flavorOneFactory.shadeExpansionHelperImplLazy.get();
        }
        return null;
    }

    public FlavorOneFactory(Lazy lazy, Lazy lazy2) {
        this.shadeExpansionHelperImplLazy = lazy;
        this.flavorPalmUnlockControllerLazy = lazy2;
        FlavorOneFactory$$ExternalSyntheticLambda1 flavorOneFactory$$ExternalSyntheticLambda1 = new FlavorOneFactory$$ExternalSyntheticLambda1(0);
        flavorOneFactory$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.palmUnlockController$delegate = LazyKt__LazyJVMKt.lazy(flavorOneFactory$$ExternalSyntheticLambda1);
        FlavorOneFactory$$ExternalSyntheticLambda1 flavorOneFactory$$ExternalSyntheticLambda12 = new FlavorOneFactory$$ExternalSyntheticLambda1(1);
        flavorOneFactory$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.shadeExpansionHelper$delegate = LazyKt__LazyJVMKt.lazy(flavorOneFactory$$ExternalSyntheticLambda12);
    }

    private final ShadeExpansionHelperImpl getShadeExpansionHelper() {
        return (ShadeExpansionHelperImpl) this.shadeExpansionHelper$delegate.getValue();
    }

    @Override // com.oplus.systemui.common.flavor.OplusFlavorFactory
    public MiniCapsuleManager getMiniCapsuleManager() {
        return (MiniCapsuleManager) this.miniCapsuleManager$delegate.getValue();
    }

    @Override // com.oplus.systemui.common.flavor.OplusFlavorFactory
    public PalmUnlockController getPalmUnlockController() {
        return (PalmUnlockController) this.palmUnlockController$delegate.getValue();
    }

    @Override // com.oplus.systemui.common.flavor.OplusFlavorFactory
    public PictorialFactory getPictorialFactory(int i) {
        if (i == 0) {
            FlavorOneFeatureOption.INSTANCE.getClass();
            if (FlavorOneFeatureOption.isFlavorOneDeviceExp()) {
                LHPictorialFactory lHPictorialFactory = new LHPictorialFactory();
                if (lHPictorialFactory.mFingerprintTipsBackgroundChange == null) {
                    lHPictorialFactory.mFingerprintTipsBackgroundChange = new FingerprintTipsBackgroundChange();
                }
                return lHPictorialFactory;
            }
            new OplusPictorialFactory();
        } else {
            if (i == 1) {
                return new GLPictorialFactory();
            }
            if (i == 2) {
                return new HKPictorialFactory();
            }
            if (i == 3) {
                return new TbPictorialFactory();
            }
        }
        return new OplusPictorialFactory();
    }

    @Override // com.oplus.systemui.common.flavor.OplusFlavorFactory
    public void init(Context context) {
        getMiniCapsuleManager().onCreate(context);
        ShadeExpansionHelperImpl shadeExpansionHelper = getShadeExpansionHelper();
        if (shadeExpansionHelper != null) {
            shadeExpansionHelper.init();
        }
        getPalmUnlockController().getClass();
    }
}
