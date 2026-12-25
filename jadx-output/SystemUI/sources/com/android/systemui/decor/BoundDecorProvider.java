package com.android.systemui.decor;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BoundDecorProvider extends DecorProvider {
    private final Lazy alignedBounds$delegate;

    public BoundDecorProvider() {
        BoundDecorProvider$$ExternalSyntheticLambda0 boundDecorProvider$$ExternalSyntheticLambda0 = new BoundDecorProvider$$ExternalSyntheticLambda0();
        boundDecorProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.alignedBounds$delegate = LazyKt__LazyJVMKt.lazy(boundDecorProvider$$ExternalSyntheticLambda0);
    }

    public static /* synthetic */ void getAlignedBound$annotations() {
    }

    public abstract int getAlignedBound();

    @Override // com.android.systemui.decor.DecorProvider
    public List<Integer> getAlignedBounds() {
        return (List) this.alignedBounds$delegate.getValue();
    }
}
