package com.android.systemui.qs.tiles.impl.wifi.domain.interactor;

import com.android.systemui.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class WifiTileDataInteractor$notConnectedDescriptionFlow$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ WifiTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiTileDataInteractor$notConnectedDescriptionFlow$1(WifiTileDataInteractor wifiTileDataInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = wifiTileDataInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        WifiTileDataInteractor$notConnectedDescriptionFlow$1 wifiTileDataInteractor$notConnectedDescriptionFlow$1 = new WifiTileDataInteractor$notConnectedDescriptionFlow$1(this.this$0, (Continuation) obj3);
        wifiTileDataInteractor$notConnectedDescriptionFlow$1.Z$0 = zBooleanValue;
        wifiTileDataInteractor$notConnectedDescriptionFlow$1.Z$1 = zBooleanValue2;
        return wifiTileDataInteractor$notConnectedDescriptionFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z2) {
            return this.this$0.context.getString(R.string.status_bar_airplane);
        }
        WifiTileDataInteractor wifiTileDataInteractor = this.this$0;
        return z ? wifiTileDataInteractor.context.getString(R.string.quick_settings_networks_available) : wifiTileDataInteractor.context.getString(R.string.quick_settings_networks_unavailable);
    }
}
