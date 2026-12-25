package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.oplus.systemui.plugins.qs.customize.data.algorithm.LandscapeInputData;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.LocationAlgManager;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigMapperRepository;
import java.util.Collection;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class SepTileConfigMapperRepository$initFlow$2$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SepTileConfigMapperRepository$initFlow$2$2 sepTileConfigMapperRepository$initFlow$2$2 = new SepTileConfigMapperRepository$initFlow$2$2(3, (Continuation) obj3);
        sepTileConfigMapperRepository$initFlow$2$2.L$0 = (SepTileConfigMapperRepository.TileConfigAndGrid) obj;
        sepTileConfigMapperRepository$initFlow$2$2.L$1 = (GridInfoEntity) obj2;
        return sepTileConfigMapperRepository$initFlow$2$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SepTileConfigMapperRepository.TileConfigAndGrid tileConfigAndGrid = (SepTileConfigMapperRepository.TileConfigAndGrid) this.L$0;
        GridInfoEntity gridInfoEntity = (GridInfoEntity) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        return new Pair(LocationAlgManager.INSTANCE.startLocationAlgorithm(LocationAlgManager.ACTION_LAND_MAP, new LandscapeInputData(CollectionsKt___CollectionsKt.toMutableList((Collection) tileConfigAndGrid.getTileConfig().getFirst()), tileConfigAndGrid.getGridInfo(), gridInfoEntity)), tileConfigAndGrid.getTileConfig().getSecond());
    }
}
