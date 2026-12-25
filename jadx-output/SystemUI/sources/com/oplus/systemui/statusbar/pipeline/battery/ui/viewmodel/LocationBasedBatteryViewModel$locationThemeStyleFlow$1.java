package com.oplus.systemui.statusbar.pipeline.battery.ui.viewmodel;

import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.pipeline.battery.data.model.BatteryThemeModel;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class LocationBasedBatteryViewModel$locationThemeStyleFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LocationBasedBatteryViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationBasedBatteryViewModel$locationThemeStyleFlow$1(LocationBasedBatteryViewModel locationBasedBatteryViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = locationBasedBatteryViewModel;
    }

    public static final void invokeSuspend$sendThemeStyle(LocationBasedBatteryViewModel locationBasedBatteryViewModel, ProducerScope producerScope, String str) {
        BatteryThemeModel themeStyleFromContext = locationBasedBatteryViewModel.readThemeStyleFromContext();
        String str2 = locationBasedBatteryViewModel.logTag;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str2, LogUtil.SEPARATOR);
            sbM16m.append(str + " location theme: " + themeStyleFromContext);
            Log.d("SystemUi--Statusbar", sbM16m.toString());
        }
        producerScope.mo11133trySendJP2dKIU(themeStyleFromContext);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LocationBasedBatteryViewModel$locationThemeStyleFlow$1 locationBasedBatteryViewModel$locationThemeStyleFlow$1 = new LocationBasedBatteryViewModel$locationThemeStyleFlow$1(this.this$0, continuation);
        locationBasedBatteryViewModel$locationThemeStyleFlow$1.L$0 = obj;
        return locationBasedBatteryViewModel$locationThemeStyleFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationBasedBatteryViewModel$locationThemeStyleFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LocationBasedBatteryViewModel locationBasedBatteryViewModel = this.this$0;
            LocationBasedBatteryViewModel$locationThemeStyleFlow$1$listener$1 locationBasedBatteryViewModel$locationThemeStyleFlow$1$listener$1 = new LocationBasedBatteryViewModel$locationThemeStyleFlow$1$listener$1();
            locationBasedBatteryViewModel$locationThemeStyleFlow$1$listener$1.this$0 = locationBasedBatteryViewModel;
            locationBasedBatteryViewModel$locationThemeStyleFlow$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            locationBasedBatteryViewModel.configurationController.addCallback(locationBasedBatteryViewModel$locationThemeStyleFlow$1$listener$1);
            invokeSuspend$sendThemeStyle(this.this$0, producerScope, "init");
            LocationBasedBatteryViewModel locationBasedBatteryViewModel2 = this.this$0;
            LocationBasedBatteryViewModel$locationThemeStyleFlow$1$$ExternalSyntheticLambda0 locationBasedBatteryViewModel$locationThemeStyleFlow$1$$ExternalSyntheticLambda0 = new LocationBasedBatteryViewModel$locationThemeStyleFlow$1$$ExternalSyntheticLambda0();
            locationBasedBatteryViewModel$locationThemeStyleFlow$1$$ExternalSyntheticLambda0.f$0 = locationBasedBatteryViewModel2;
            locationBasedBatteryViewModel$locationThemeStyleFlow$1$$ExternalSyntheticLambda0.f$1 = locationBasedBatteryViewModel$locationThemeStyleFlow$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(locationBasedBatteryViewModel$locationThemeStyleFlow$1$listener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, locationBasedBatteryViewModel$locationThemeStyleFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
