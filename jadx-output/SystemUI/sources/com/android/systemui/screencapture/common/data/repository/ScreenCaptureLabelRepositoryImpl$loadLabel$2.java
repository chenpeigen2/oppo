package com.android.systemui.screencapture.common.data.repository;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.os.UserHandle;
import android.util.Log;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureLabelRepositoryImpl$loadLabel$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $badged;
    final /* synthetic */ ComponentName $component;
    final /* synthetic */ int $userId;
    int label;
    final /* synthetic */ ScreenCaptureLabelRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureLabelRepositoryImpl$loadLabel$2(ScreenCaptureLabelRepositoryImpl screenCaptureLabelRepositoryImpl, ComponentName componentName, int i, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureLabelRepositoryImpl;
        this.$component = componentName;
        this.$userId = i;
        this.$badged = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureLabelRepositoryImpl$loadLabel$2(this.this$0, this.$component, this.$userId, this.$badged, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureLabelRepositoryImpl$loadLabel$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM10817constructorimpl;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        try {
            CharSequence applicationLabel = this.this$0.packageManager.getApplicationLabel(this.this$0.packageManager.getApplicationInfoAsUser(this.$component.getPackageName(), PackageManager.ApplicationInfoFlags.of(0L), this.$userId));
            if (this.$badged) {
                applicationLabel = this.this$0.packageManager.getUserBadgedLabel(applicationLabel, new UserHandle(this.$userId));
            }
            objM10817constructorimpl = Result.m10817constructorimpl(applicationLabel);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("ScreenCaptureLabelRepository", "Unable to get application info", e);
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(e));
        }
        return new Result(objM10817constructorimpl);
    }
}
