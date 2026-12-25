package com.oplus.systemui.statusbar.corner;

import com.android.systemui.R;
import com.android.systemui.decor.DecorProvider;
import com.android.systemui.decor.DecorProviderFactory;
import com.android.systemui.decor.RoundedCornerResDelegate;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusRoundedCornerDecorProviderFactory implements DecorProviderFactory {
    private final RoundedCornerResDelegate roundedCornerResDelegate;

    public OplusRoundedCornerDecorProviderFactory(RoundedCornerResDelegate roundedCornerResDelegate) {
        this.roundedCornerResDelegate = roundedCornerResDelegate;
    }

    @Override // com.android.systemui.decor.DecorProviderFactory
    public boolean getHasProviders() {
        RoundedCornerResDelegate roundedCornerResDelegate = this.roundedCornerResDelegate;
        return roundedCornerResDelegate.getHasTop() || roundedCornerResDelegate.getHasBottom();
    }

    @Override // com.android.systemui.decor.DecorProviderFactory
    public List<DecorProvider> getProviders() {
        boolean hasTop = this.roundedCornerResDelegate.getHasTop();
        boolean hasBottom = this.roundedCornerResDelegate.getHasBottom();
        return (hasTop && hasBottom) ? CollectionsKt__CollectionsKt.listOf((Object[]) new OplusRoundedCornerDecorProviderImpl[]{new OplusRoundedCornerDecorProviderImpl(R.id.rounded_corner_top_left, 1, 0, this.roundedCornerResDelegate), new OplusRoundedCornerDecorProviderImpl(R.id.rounded_corner_top_right, 1, 2, this.roundedCornerResDelegate), new OplusRoundedCornerDecorProviderImpl(R.id.rounded_corner_bottom_left, 3, 0, this.roundedCornerResDelegate), new OplusRoundedCornerDecorProviderImpl(R.id.rounded_corner_bottom_right, 3, 2, this.roundedCornerResDelegate)}) : hasTop ? CollectionsKt__CollectionsKt.listOf((Object[]) new OplusRoundedCornerDecorProviderImpl[]{new OplusRoundedCornerDecorProviderImpl(R.id.rounded_corner_top_left, 1, 0, this.roundedCornerResDelegate), new OplusRoundedCornerDecorProviderImpl(R.id.rounded_corner_top_right, 1, 2, this.roundedCornerResDelegate)}) : hasBottom ? CollectionsKt__CollectionsKt.listOf((Object[]) new OplusRoundedCornerDecorProviderImpl[]{new OplusRoundedCornerDecorProviderImpl(R.id.rounded_corner_bottom_left, 3, 0, this.roundedCornerResDelegate), new OplusRoundedCornerDecorProviderImpl(R.id.rounded_corner_bottom_right, 3, 2, this.roundedCornerResDelegate)}) : CollectionsKt__CollectionsKt.emptyList();
    }
}
