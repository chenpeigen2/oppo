package com.oplus.systemui.keyguard.wallpaper;

import android.content.Context;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusWallpaperColorManager$addCallback$2$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ OplusWallpaperColorManagerCallback $callback;
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusWallpaperColorManager$addCallback$2$2(Context context, OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
        this.$callback = oplusWallpaperColorManagerCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusWallpaperColorManager$addCallback$2$2(this.$context, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusWallpaperColorManager$addCallback$2$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            int displayId = OplusWallpaperColorManager.INSTANCE.getDisplayId();
            OplusWallpaperColorManagerCallback oplusWallpaperColorManagerCallback = this.$callback;
            Context context2 = this.$context;
            OplusWallpaperColorManager$addCallback$2$2$$ExternalSyntheticLambda0 oplusWallpaperColorManager$addCallback$2$2$$ExternalSyntheticLambda0 = new OplusWallpaperColorManager$addCallback$2$2$$ExternalSyntheticLambda0();
            oplusWallpaperColorManager$addCallback$2$2$$ExternalSyntheticLambda0.f$0 = oplusWallpaperColorManagerCallback;
            oplusWallpaperColorManager$addCallback$2$2$$ExternalSyntheticLambda0.f$1 = context2;
            VarHandle.storeStoreFence();
            OplusWallpaperBitmapUtil.readBitmap$default(context, displayId, false, oplusWallpaperColorManager$addCallback$2$2$$ExternalSyntheticLambda0, 44);
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            OplusWallpaperColorManager$addCallback$2$2$isRebootStart$1 oplusWallpaperColorManager$addCallback$2$2$isRebootStart$1 = new OplusWallpaperColorManager$addCallback$2$2$isRebootStart$1(2, null);
            this.label = 1;
            obj = BuildersKt.withContext(immediate, oplusWallpaperColorManager$addCallback$2$2$isRebootStart$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "WallpaperColorManager-->reboot clearBitmapCache");
            }
            OplusWallpaperBitmapUtil.INSTANCE.getClass();
            OplusWallpaperBitmapUtil.clearBitmapCache();
        }
        return Unit.INSTANCE;
    }
}
