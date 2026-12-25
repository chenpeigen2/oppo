package com.oplus.systemui.common.flavor;

import android.content.Context;
import android.util.Log;
import com.oplus.keyguard.folder.OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0;
import com.oplus.systemui.common.flavor.minicapsule.MiniCapsuleManager;
import com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialFactory;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusFlavorManager extends OplusFlavorFactory {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusFlavorManager";
    private final Lazy flavorCustomizeFactoryLazy;
    private final kotlin.Lazy flavorFactory$delegate;
    private final Lazy flavorOneFactoryLazy;
    private final kotlin.Lazy miniCapsuleManager$delegate;
    private final kotlin.Lazy palmUnlockController$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusFlavorManager(Lazy lazy, Lazy lazy2) {
        this.flavorOneFactoryLazy = lazy;
        this.flavorCustomizeFactoryLazy = lazy2;
        OplusFlavorManager$$ExternalSyntheticLambda0 oplusFlavorManager$$ExternalSyntheticLambda0 = new OplusFlavorManager$$ExternalSyntheticLambda0(0);
        oplusFlavorManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.flavorFactory$delegate = LazyKt__LazyJVMKt.lazy(oplusFlavorManager$$ExternalSyntheticLambda0);
        OplusFlavorManager$$ExternalSyntheticLambda0 oplusFlavorManager$$ExternalSyntheticLambda02 = new OplusFlavorManager$$ExternalSyntheticLambda0(1);
        oplusFlavorManager$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.miniCapsuleManager$delegate = LazyKt__LazyJVMKt.lazy(oplusFlavorManager$$ExternalSyntheticLambda02);
        OplusFlavorManager$$ExternalSyntheticLambda0 oplusFlavorManager$$ExternalSyntheticLambda03 = new OplusFlavorManager$$ExternalSyntheticLambda0(2);
        oplusFlavorManager$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.palmUnlockController$delegate = LazyKt__LazyJVMKt.lazy(oplusFlavorManager$$ExternalSyntheticLambda03);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OplusFlavorFactory getFactory() {
        Object obj;
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isFlavorOneDevice()) {
            obj = this.flavorOneFactoryLazy.get();
        } else {
            KeyguardFeatureOption.INSTANCE.getClass();
            obj = KeyguardFeatureOption.isSupportOplusGLPictorial ? this.flavorCustomizeFactoryLazy.get() : null;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            OplusBouncerLocationController$clickListener$1$$ExternalSyntheticOutline0.m("getFactory = ", obj, "OplusFlavorManager-->", "SystemUi--Common");
        }
        OplusFlavorFactory oplusFlavorFactory = (OplusFlavorFactory) obj;
        return oplusFlavorFactory == null ? new OplusFlavorFactory() : oplusFlavorFactory;
    }

    private final OplusFlavorFactory getFlavorFactory() {
        return (OplusFlavorFactory) this.flavorFactory$delegate.getValue();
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
        return getFlavorFactory().getPictorialFactory(i);
    }

    @Override // com.oplus.systemui.common.flavor.OplusFlavorFactory
    public void init(Context context) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "OplusFlavorManager-->".concat("init() called , flavorFactory = " + getFlavorFactory()));
        }
        getFlavorFactory().init(context);
    }
}
