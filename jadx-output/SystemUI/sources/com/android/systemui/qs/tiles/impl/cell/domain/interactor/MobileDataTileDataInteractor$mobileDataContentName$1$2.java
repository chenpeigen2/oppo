package com.android.systemui.qs.tiles.impl.cell.domain.interactor;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class MobileDataTileDataInteractor$mobileDataContentName$1$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ MobileIconInteractor $it;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ MobileDataTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileDataTileDataInteractor$mobileDataContentName$1$2(MobileDataTileDataInteractor mobileDataTileDataInteractor, MobileIconInteractor mobileIconInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = mobileDataTileDataInteractor;
        this.$it = mobileIconInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MobileDataTileDataInteractor$mobileDataContentName$1$2 mobileDataTileDataInteractor$mobileDataContentName$1$2 = new MobileDataTileDataInteractor$mobileDataContentName$1$2(this.this$0, this.$it, (Continuation) obj3);
        mobileDataTileDataInteractor$mobileDataContentName$1$2.Z$0 = zBooleanValue;
        mobileDataTileDataInteractor$mobileDataContentName$1$2.L$0 = (NetworkTypeIconModel) obj2;
        return mobileDataTileDataInteractor$mobileDataContentName$1$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        NetworkTypeIconModel networkTypeIconModel = (NetworkTypeIconModel) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Context mobileContextForSub = this.this$0.mobileContextProvider.getMobileContextForSub(this.$it.getSubscriptionId(), this.this$0.context);
        MobileDataTileDataInteractor mobileDataTileDataInteractor = this.this$0;
        int contentDescription = networkTypeIconModel.getContentDescription();
        mobileDataTileDataInteractor.getClass();
        String string = contentDescription != 0 ? mobileContextForSub.getString(contentDescription) : null;
        if (!z) {
            return string;
        }
        String string2 = mobileContextForSub.getString(R.string.data_connection_roaming);
        return string != null ? mobileContextForSub.getString(R.string.mobile_data_text_format, string2, string) : string2;
    }
}
