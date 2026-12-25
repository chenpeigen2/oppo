package com.oplus.systemui.qs.pipeline.domain.interactor;

import com.android.systemui.common.shared.model.PackageChangeModel;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class SysInlineServiceRepository$init$2$1$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SysInlineServiceRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SysInlineServiceRepository$init$2$1$1(SysInlineServiceRepository sysInlineServiceRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = sysInlineServiceRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SysInlineServiceRepository$init$2$1$1 sysInlineServiceRepository$init$2$1$1 = new SysInlineServiceRepository$init$2$1$1(this.this$0, continuation);
        sysInlineServiceRepository$init$2$1$1.L$0 = obj;
        return sysInlineServiceRepository$init$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SysInlineServiceRepository$init$2$1$1) create((PackageChangeModel.UpdateFinished) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PackageChangeModel.UpdateFinished updateFinished = (PackageChangeModel.UpdateFinished) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Iterable<TileSpec> iterable = (Iterable) this.this$0.currentCustomTileSpecs.get();
        SysInlineServiceRepository sysInlineServiceRepository = this.this$0;
        for (TileSpec tileSpec : iterable) {
            if (StringsKt__StringsKt.contains((CharSequence) tileSpec.getSpec(), (CharSequence) updateFinished.getPackageName(), false)) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("packageChanged spec: ", tileSpec.getSpec(), "SysInlineServiceRepository-->", "SystemUi--QuickSettings");
                }
                sysInlineServiceRepository.customTileEx.updateTileServiceConfig(tileSpec.getSpec());
            }
        }
        return Unit.INSTANCE;
    }
}
