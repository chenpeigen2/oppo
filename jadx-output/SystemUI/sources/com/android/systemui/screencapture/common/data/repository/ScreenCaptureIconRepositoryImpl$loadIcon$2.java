package com.android.systemui.screencapture.common.data.repository;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import androidx.core.graphics.drawable.DrawableKt;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.PackageManagerWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureIconRepositoryImpl$loadIcon$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $badged;
    final /* synthetic */ ComponentName $component;
    final /* synthetic */ int $userId;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ ScreenCaptureIconRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureIconRepositoryImpl$loadIcon$2(ScreenCaptureIconRepositoryImpl screenCaptureIconRepositoryImpl, ComponentName componentName, int i, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureIconRepositoryImpl;
        this.$component = componentName;
        this.$userId = i;
        this.$badged = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureIconRepositoryImpl$loadIcon$2(this.this$0, this.$component, this.$userId, this.$badged, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureIconRepositoryImpl$loadIcon$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM10817constructorimpl;
        Drawable drawableLoadIcon;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ActivityInfo activityInfo = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PackageManagerWrapper packageManagerWrapper = this.this$0.packageManagerWrapper;
            ComponentName componentName = this.$component;
            int i2 = this.$userId;
            packageManagerWrapper.getClass();
            try {
                activityInfo = PackageManagerWrapper.mIPackageManager.getActivityInfo(componentName, 128L, i2);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            if (activityInfo == null || (drawableLoadIcon = activityInfo.loadIcon(this.this$0.packageManager)) == null) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(new IllegalStateException(KeyguardLogger$$ExternalSyntheticOutline0.m("Could not find icon for ", this.$component.flattenToString(), ", user ", this.$userId))));
                return new Result(objM10817constructorimpl);
            }
            boolean z = this.$badged;
            ScreenCaptureIconRepositoryImpl screenCaptureIconRepositoryImpl = this.this$0;
            int i3 = this.$userId;
            if (z) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(drawableLoadIcon);
                this.I$0 = 0;
                this.label = 1;
                obj = BuildersKt.withContext(screenCaptureIconRepositoryImpl.bgContext, new ScreenCaptureIconRepositoryImpl$badgeIcon$2(i3, drawableLoadIcon, screenCaptureIconRepositoryImpl, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objM10817constructorimpl = Result.m10817constructorimpl(DrawableKt.toBitmap$default(drawableLoadIcon, 0, 0, 7));
            return new Result(objM10817constructorimpl);
        }
        if (i != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        drawableLoadIcon = (Drawable) obj;
        objM10817constructorimpl = Result.m10817constructorimpl(DrawableKt.toBitmap$default(drawableLoadIcon, 0, 0, 7));
        return new Result(objM10817constructorimpl);
    }
}
