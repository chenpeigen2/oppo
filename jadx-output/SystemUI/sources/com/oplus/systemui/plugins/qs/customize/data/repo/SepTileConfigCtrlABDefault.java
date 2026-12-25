package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.android.systemui.plugins.qs.TileSpecOperate;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.MoveTile;
import com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.RemoveTiles;
import com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.ReplaceTiles;
import com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.SwapTile;
import com.oplusos.systemui.common.model.Loc;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepTileConfigCtrlABDefault implements ISepTileConfigCtrlAB {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SepTileConfigCtrlABDefault";
    private final MutableSharedFlow changeEvents;
    private final SepStaticTileConfigRepository staticTileConfigRepo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigCtrlABDefault$setTiles$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SepTileConfigCtrlABDefault.this.setTiles(null, this);
        }
    }

    public SepTileConfigCtrlABDefault(MutableSharedFlow mutableSharedFlow, SepStaticTileConfigRepository sepStaticTileConfigRepository) {
        this.changeEvents = mutableSharedFlow;
        this.staticTileConfigRepo = sepStaticTileConfigRepository;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object moveTile(List<String> list, int i, Loc loc, boolean z, Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new MoveTile(list, i, loc, z), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object operateTiles(List<? extends TileSpecOperate> list, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object prependDefault(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object reconcileRestore(String str, boolean z, Set<String> set, Set<String> set2, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object removeTiles(Collection<String> collection, Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new RemoveTiles(collection, false), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object restoreTileConfig(List<TileConfig> list, List<TileConfig> list2, boolean z, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object setTileConfigs(List<TileConfig> list, List<TileConfig> list2, Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new ReplaceTiles(list, list2), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0162, code lost:
    
        if (r0.emit(r2, r3) == r4) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0121 -> B:34:0x0127). Please report as a decompilation issue!!! */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object setTiles(java.util.List<java.lang.String> r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigCtrlABDefault.setTiles(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.ISepTileConfigCtrlAB
    public Object swapTile(String str, String str2, boolean z, Continuation continuation) {
        Object objEmit = this.changeEvents.emit(new SwapTile(str, str2, z), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
