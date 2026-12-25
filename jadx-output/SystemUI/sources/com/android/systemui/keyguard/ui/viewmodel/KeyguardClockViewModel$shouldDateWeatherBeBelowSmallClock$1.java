package com.android.systemui.keyguard.ui.viewmodel;

import android.content.res.Configuration;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.oplus.onehanded.OneHandedConstant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class KeyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1 extends SuspendLambda implements Function6 {
    final /* synthetic */ KeyguardClockInteractor $keyguardClockInteractor;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;
    final /* synthetic */ KeyguardClockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1(KeyguardClockInteractor keyguardClockInteractor, KeyguardClockViewModel keyguardClockViewModel, Continuation continuation) {
        super(6, continuation);
        this.$keyguardClockInteractor = keyguardClockInteractor;
        this.this$0 = keyguardClockViewModel;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
        KeyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1 keyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1 = new KeyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1(this.$keyguardClockInteractor, this.this$0, (Continuation) obj6);
        keyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1.Z$0 = zBooleanValue;
        keyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1.Z$1 = zBooleanValue2;
        keyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1.L$0 = (Configuration) obj3;
        keyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1.L$1 = (ClockController) obj4;
        keyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1.Z$2 = zBooleanValue3;
        return keyguardClockViewModel$shouldDateWeatherBeBelowSmallClock$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        Configuration configuration = (Configuration) this.L$0;
        ClockController clockController = (ClockController) this.L$1;
        boolean z3 = this.Z$2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean z4 = configuration.getLayoutDirection() == 1;
        if (z || z4 || z3) {
            return Boxing.boxBoolean(true);
        }
        Float currentClockFontAxesWidth = this.$keyguardClockInteractor.getCurrentClockFontAxesWidth();
        if (currentClockFontAxesWidth != null) {
            KeyguardClockViewModel keyguardClockViewModel = this.this$0;
            if (currentClockFontAxesWidth.floatValue() >= 110.0f) {
                LogBuffer logBuffer = keyguardClockViewModel.smallClockLogBuffer;
                LogLevel logLevel = LogLevel.INFO;
                KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0 keyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0 = new KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0(1);
                LogBuffer.Companion.getClass();
                if (!LogBuffer.isLogBufferDisabled) {
                    LogMessage logMessageObtain = logBuffer.obtain(KeyguardClockViewModel.TAG, logLevel, keyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0, null);
                    logMessageObtain.setInt1(OneHandedConstant.ARROW_BITMAP_WIDTH);
                    logBuffer.commit(logMessageObtain);
                }
                return Boxing.boxBoolean(true);
            }
        }
        int i = configuration.screenWidthDp;
        float f = configuration.fontScale;
        boolean zAccess$isFontAndDisplaySizeBreaking = KeyguardClockViewModel.access$isFontAndDisplaySizeBreaking(this.this$0, clockController, i, f, z2);
        LogBuffer logBuffer2 = this.this$0.smallClockLogBuffer;
        LogLevel logLevel2 = LogLevel.INFO;
        KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0 keyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda02 = new KeyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain2 = logBuffer2.obtain(KeyguardClockViewModel.TAG, logLevel2, keyguardClockViewModel$shouldDateWeatherBeBelowLargeClock$1$$ExternalSyntheticLambda02, null);
            logMessageObtain2.setInt1(i);
            logMessageObtain2.setDouble1(f);
            logMessageObtain2.setBool1(zAccess$isFontAndDisplaySizeBreaking);
            logMessageObtain2.setBool2(!z2);
            logBuffer2.commit(logMessageObtain2);
        }
        return Boxing.boxBoolean(zAccess$isFontAndDisplaySizeBreaking);
    }
}
