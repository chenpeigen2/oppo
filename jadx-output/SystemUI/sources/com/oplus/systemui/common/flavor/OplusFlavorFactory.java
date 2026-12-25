package com.oplus.systemui.common.flavor;

import android.content.Context;
import com.oplus.charge.viewmodel.IOplusChargeAnimController;
import com.oplus.systemui.common.flavor.minicapsule.MiniCapsuleManager;
import com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialFactory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusFlavorFactory {
    private final Lazy miniCapsuleManager$delegate;
    private final Lazy palmUnlockController$delegate;

    public OplusFlavorFactory() {
        final int i = 0;
        this.miniCapsuleManager$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.common.flavor.OplusFlavorFactory$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new MiniCapsuleManager();
                    default:
                        return new PalmUnlockController();
                }
            }
        });
        final int i2 = 1;
        this.palmUnlockController$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.systemui.common.flavor.OplusFlavorFactory$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new MiniCapsuleManager();
                    default:
                        return new PalmUnlockController();
                }
            }
        });
    }

    public IOplusChargeAnimController getIOpluCharingHelper() {
        return null;
    }

    public MiniCapsuleManager getMiniCapsuleManager() {
        return (MiniCapsuleManager) this.miniCapsuleManager$delegate.getValue();
    }

    public PalmUnlockController getPalmUnlockController() {
        return (PalmUnlockController) this.palmUnlockController$delegate.getValue();
    }

    public PictorialFactory getPictorialFactory(int i) {
        return new OplusPictorialFactory();
    }

    public void init(Context context) {
    }
}
