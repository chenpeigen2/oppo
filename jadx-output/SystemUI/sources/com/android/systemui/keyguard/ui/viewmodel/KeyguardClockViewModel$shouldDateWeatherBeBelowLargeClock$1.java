package com.android.systemui.keyguard.ui.viewmodel;

import android.content.res.Configuration;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ KeyguardClockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1(KeyguardClockViewModel keyguardClockViewModel, Continuation continuation) {
        super(4, continuation);
        this.this$0 = keyguardClockViewModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1 keyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1 = new KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1(this.this$0, (Continuation) obj4);
        keyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1.Z$0 = zBooleanValue;
        keyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1.L$0 = (Configuration) obj2;
        keyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1.L$1 = (ClockController) obj3;
        return keyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        Configuration configuration = (Configuration) this.L$0;
        ClockController clockController = (ClockController) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int i = configuration.screenWidthDp;
        float f = configuration.fontScale;
        boolean z2 = !KeyguardClockViewModel.access$isFontAndDisplaySizeBreaking(this.this$0, clockController, i, f, z);
        LogBuffer logBuffer = this.this$0.largeClockLogBuffer;
        LogLevel logLevel = LogLevel.INFO;
        KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0 keyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0 = new KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(KeyguardClockViewModel.TAG, logLevel, keyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0, null);
            logMessageObtain.setInt1(i);
            logMessageObtain.setDouble1(f);
            logMessageObtain.setBool1(z2);
            logBuffer.commit(logMessageObtain);
        }
        return Boxing.boxBoolean(z2);
    }
}
