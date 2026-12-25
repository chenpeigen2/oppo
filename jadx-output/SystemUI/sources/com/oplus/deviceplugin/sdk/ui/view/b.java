package com.oplus.deviceplugin.sdk.ui.view;

import android.graphics.Bitmap;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.deviceplugin.sdk.entity.ImageState;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class b extends SuspendLambda implements Function2 {
    public final /* synthetic */ d a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Bitmap c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, String str, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.a = dVar;
        this.b = str;
        this.c = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.a, this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        d dVar = this.a;
        String str = this.b;
        int i = d.$r8$clinit;
        boolean zA = dVar.a(str);
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("DeviceCardView", KeyguardLogger$$ExternalSyntheticOutline0.m("canSetImage for deviceId=", this.b, " returned ", zA));
        this.a.i.setVisibility(0);
        if (zA) {
            pluginLog.i("DeviceCardView", Fragment$5$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("deviceIcon dimensions: width=", this.a.i.getWidth(), this.a.i.getHeight(), ", height=", ", Bitmap dimensions: width="), this.c.getWidth(), this.c.getHeight(), ", height="));
            this.a.i.setImageBitmap(this.c);
            this.a.f = ImageState.SUCCESS;
        } else {
            pluginLog.i("DeviceCardView", "Bitmap not set for deviceId=" + this.b + " because canSetImage returned false");
        }
        return Unit.INSTANCE;
    }
}
