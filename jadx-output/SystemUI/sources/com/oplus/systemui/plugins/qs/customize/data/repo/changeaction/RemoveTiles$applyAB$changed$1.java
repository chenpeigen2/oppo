package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RemoveTiles$applyAB$changed$1 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RemoveTiles this$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
        }
        return this.this$0.getTileSpecs().contains(((TileConfig) obj).getTileSpec());
    }
}
