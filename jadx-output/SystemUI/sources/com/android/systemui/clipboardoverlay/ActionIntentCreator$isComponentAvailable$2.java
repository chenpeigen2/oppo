package com.android.systemui.clipboardoverlay;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ActionIntentCreator$isComponentAvailable$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ComponentName $component;
    int label;
    final /* synthetic */ ActionIntentCreator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionIntentCreator$isComponentAvailable$2(ActionIntentCreator actionIntentCreator, ComponentName componentName, Continuation continuation) {
        super(2, continuation);
        this.this$0 = actionIntentCreator;
        this.$component = componentName;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ActionIntentCreator$isComponentAvailable$2(this.this$0, this.$component, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ActionIntentCreator$isComponentAvailable$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ActivityInfo activityInfo = null;
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean z = false;
        try {
            ActivityInfo[] activityInfoArr = this.this$0.packageManager.getPackageInfo(this.$component.getPackageName(), 1).activities;
            if (activityInfoArr != null) {
                ComponentName componentName = this.$component;
                int length = activityInfoArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    ActivityInfo activityInfo2 = activityInfoArr[i];
                    if (Intrinsics.areEqual(activityInfo2.getComponentName().getClassName(), componentName.getClassName())) {
                        activityInfo = activityInfo2;
                        break;
                    }
                    i++;
                }
            }
            if (activityInfo != null) {
                z = true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return Boxing.boxBoolean(z);
    }
}
