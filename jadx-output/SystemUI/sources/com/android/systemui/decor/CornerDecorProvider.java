package com.android.systemui.decor;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class CornerDecorProvider extends DecorProvider {
    private final Lazy alignedBounds$delegate;

    public CornerDecorProvider() {
        CornerDecorProvider$$ExternalSyntheticLambda0 cornerDecorProvider$$ExternalSyntheticLambda0 = new CornerDecorProvider$$ExternalSyntheticLambda0();
        cornerDecorProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.alignedBounds$delegate = LazyKt__LazyJVMKt.lazy(cornerDecorProvider$$ExternalSyntheticLambda0);
    }

    public static /* synthetic */ void getAlignedBound1$annotations() {
    }

    public static /* synthetic */ void getAlignedBound2$annotations() {
    }

    public abstract int getAlignedBound1();

    public abstract int getAlignedBound2();

    @Override // com.android.systemui.decor.DecorProvider
    public List<Integer> getAlignedBounds() {
        return (List) this.alignedBounds$delegate.getValue();
    }
}
