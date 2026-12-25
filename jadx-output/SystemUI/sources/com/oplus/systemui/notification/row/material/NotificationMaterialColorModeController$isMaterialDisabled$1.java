package com.oplus.systemui.notification.row.material;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class NotificationMaterialColorModeController$isMaterialDisabled$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        NotificationMaterialColorModeController$isMaterialDisabled$1 notificationMaterialColorModeController$isMaterialDisabled$1 = new NotificationMaterialColorModeController$isMaterialDisabled$1(3, (Continuation) obj3);
        notificationMaterialColorModeController$isMaterialDisabled$1.Z$0 = zBooleanValue;
        notificationMaterialColorModeController$isMaterialDisabled$1.Z$1 = zBooleanValue2;
        return notificationMaterialColorModeController$isMaterialDisabled$1.invokeSuspend(Unit.INSTANCE);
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
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sb = new StringBuilder("MaterialColorController-->");
            sb.append("Disable state changed: isSuperPowerSave: " + z + ", isThirdTheme=" + z2);
            Log.d("SystemUi--Notification", sb.toString());
        }
        return Boxing.boxBoolean(z || z2);
    }
}
