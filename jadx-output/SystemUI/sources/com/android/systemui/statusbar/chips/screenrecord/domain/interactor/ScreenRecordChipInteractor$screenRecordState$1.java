package com.android.systemui.statusbar.chips.screenrecord.domain.interactor;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.mediaprojection.data.model.MediaProjectionState;
import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import com.android.systemui.statusbar.chips.screenrecord.domain.model.ScreenRecordChipModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ScreenRecordChipInteractor$screenRecordState$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ScreenRecordChipInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordChipInteractor$screenRecordState$1(ScreenRecordChipInteractor screenRecordChipInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = screenRecordChipInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        ScreenRecordChipInteractor$screenRecordState$1 screenRecordChipInteractor$screenRecordState$1 = new ScreenRecordChipInteractor$screenRecordState$1(this.this$0, (Continuation) obj4);
        screenRecordChipInteractor$screenRecordState$1.L$0 = (ScreenRecordModel) obj;
        screenRecordChipInteractor$screenRecordState$1.L$1 = (MediaProjectionState) obj2;
        screenRecordChipInteractor$screenRecordState$1.Z$0 = zBooleanValue;
        return screenRecordChipInteractor$screenRecordState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Intent intent;
        ComponentName component;
        ScreenRecordModel screenRecordModel = (ScreenRecordModel) this.L$0;
        MediaProjectionState mediaProjectionState = (MediaProjectionState) this.L$1;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String packageName = null;
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z && (screenRecordModel instanceof ScreenRecordModel.Starting)) {
            LogBuffer logBuffer = this.this$0.logger;
            String str = ScreenRecordChipInteractor.TAG;
            LogLevel logLevel = LogLevel.INFO;
            final int i = 0;
            Function1 function1 = new Function1() { // from class: com.android.systemui.statusbar.chips.screenrecord.domain.interactor.ScreenRecordChipInteractor$screenRecordState$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    LogMessage logMessage = (LogMessage) obj2;
                    switch (i) {
                        case 0:
                            return "State: Recording(hostPackage=null, taskPackage=null) due to force-start";
                        case 1:
                            return "State: DoingNothing";
                        case 2:
                            return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "State: Starting(", ")");
                        default:
                            return CarZone$$ExternalSyntheticOutline0.m("State: Recording(hostPackage=", logMessage.getStr1(), ", taskPackage=", logMessage.getStr2(), ")");
                    }
                }
            };
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                logBuffer.commit(logBuffer.obtain(str, logLevel, function1, null));
            }
            return new ScreenRecordChipModel.Recording(null, null);
        }
        if (screenRecordModel instanceof ScreenRecordModel.DoingNothing) {
            LogBuffer logBuffer2 = this.this$0.logger;
            String str2 = ScreenRecordChipInteractor.TAG;
            LogLevel logLevel2 = LogLevel.INFO;
            final int i2 = 1;
            Function1 function12 = new Function1() { // from class: com.android.systemui.statusbar.chips.screenrecord.domain.interactor.ScreenRecordChipInteractor$screenRecordState$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    LogMessage logMessage = (LogMessage) obj2;
                    switch (i2) {
                        case 0:
                            return "State: Recording(hostPackage=null, taskPackage=null) due to force-start";
                        case 1:
                            return "State: DoingNothing";
                        case 2:
                            return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "State: Starting(", ")");
                        default:
                            return CarZone$$ExternalSyntheticOutline0.m("State: Recording(hostPackage=", logMessage.getStr1(), ", taskPackage=", logMessage.getStr2(), ")");
                    }
                }
            };
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                logBuffer2.commit(logBuffer2.obtain(str2, logLevel2, function12, null));
            }
            return ScreenRecordChipModel.DoingNothing.INSTANCE;
        }
        if (screenRecordModel instanceof ScreenRecordModel.Starting) {
            LogBuffer logBuffer3 = this.this$0.logger;
            String str3 = ScreenRecordChipInteractor.TAG;
            LogLevel logLevel3 = LogLevel.INFO;
            final int i3 = 2;
            Function1 function13 = new Function1() { // from class: com.android.systemui.statusbar.chips.screenrecord.domain.interactor.ScreenRecordChipInteractor$screenRecordState$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    LogMessage logMessage = (LogMessage) obj2;
                    switch (i3) {
                        case 0:
                            return "State: Recording(hostPackage=null, taskPackage=null) due to force-start";
                        case 1:
                            return "State: DoingNothing";
                        case 2:
                            return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "State: Starting(", ")");
                        default:
                            return CarZone$$ExternalSyntheticOutline0.m("State: Recording(hostPackage=", logMessage.getStr1(), ", taskPackage=", logMessage.getStr2(), ")");
                    }
                }
            };
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                LogMessage logMessageObtain = logBuffer3.obtain(str3, logLevel3, function13, null);
                logMessageObtain.setLong1(((ScreenRecordModel.Starting) screenRecordModel).getMillisUntilStarted());
                logBuffer3.commit(logMessageObtain);
            }
            return new ScreenRecordChipModel.Starting(((ScreenRecordModel.Starting) screenRecordModel).getMillisUntilStarted());
        }
        if (!(screenRecordModel instanceof ScreenRecordModel.Recording)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        ActivityManager.RunningTaskInfo task = mediaProjectionState instanceof MediaProjectionState.Projecting.SingleTask ? ((MediaProjectionState.Projecting.SingleTask) mediaProjectionState).getTask() : null;
        String hostPackage = mediaProjectionState instanceof MediaProjectionState.Projecting ? ((MediaProjectionState.Projecting) mediaProjectionState).getHostPackage() : null;
        LogBuffer logBuffer4 = this.this$0.logger;
        String str4 = ScreenRecordChipInteractor.TAG;
        LogLevel logLevel4 = LogLevel.INFO;
        final int i4 = 3;
        Function1 function14 = new Function1() { // from class: com.android.systemui.statusbar.chips.screenrecord.domain.interactor.ScreenRecordChipInteractor$screenRecordState$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                LogMessage logMessage = (LogMessage) obj2;
                switch (i4) {
                    case 0:
                        return "State: Recording(hostPackage=null, taskPackage=null) due to force-start";
                    case 1:
                        return "State: DoingNothing";
                    case 2:
                        return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(logMessage.getLong1(), "State: Starting(", ")");
                    default:
                        return CarZone$$ExternalSyntheticOutline0.m("State: Recording(hostPackage=", logMessage.getStr1(), ", taskPackage=", logMessage.getStr2(), ")");
                }
            }
        };
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain2 = logBuffer4.obtain(str4, logLevel4, function14, null);
            logMessageObtain2.setStr1(hostPackage);
            if (task != null && (intent = task.baseIntent) != null && (component = intent.getComponent()) != null) {
                packageName = component.getPackageName();
            }
            logMessageObtain2.setStr2(packageName);
            logBuffer4.commit(logMessageObtain2);
        }
        return new ScreenRecordChipModel.Recording(hostPackage, task);
    }
}
