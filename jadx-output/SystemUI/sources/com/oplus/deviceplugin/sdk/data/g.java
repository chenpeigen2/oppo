package com.oplus.deviceplugin.sdk.data;

import android.os.Bundle;
import com.android.systemui.R;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.deviceplugin.sdk.entity.ImageState;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.entity.PanelStyle;
import com.oplus.deviceplugin.sdk.ui.adapter.n;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class g extends SuspendLambda implements Function2 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ PanelDevice c;
    public final /* synthetic */ com.oplus.deviceplugin.sdk.port.d d;
    public final /* synthetic */ i e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(PanelDevice panelDevice, com.oplus.deviceplugin.sdk.ui.view.a aVar, i iVar, Continuation continuation) {
        super(2, continuation);
        this.c = panelDevice;
        this.d = aVar;
        this.e = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        g gVar = new g(this.c, (com.oplus.deviceplugin.sdk.ui.view.a) this.d, this.e, continuation);
        gVar.b = obj;
        return gVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred deferred;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.b;
            Bundle bundleBuildDefaultBundle = PluginUtils.buildDefaultBundle(1);
            PanelDevice panelDevice = this.c;
            i iVar = this.e;
            bundleBuildDefaultBundle.putString(AFConstants.EXTRA_DEVICE_ID, panelDevice.getDeviceId());
            bundleBuildDefaultBundle.putString("iconUri", panelDevice.getIconUri());
            n nVar = iVar.b;
            PluginLog.INSTANCE.i("UiAdapter", "getDeviceIconSize");
            bundleBuildDefaultBundle.putInt("iconSize", nVar.b.getResources().getDimensionPixelSize(PanelStyle.Companion.isGenericStyle((PanelStyle) nVar.d.getValue()) ? R.dimen.item_icon_size : R.dimen.flat_item_icon_size));
            Deferred deferredAsync$default = BuildersKt.async$default(coroutineScope, Dispatchers.getIO(), 2, new e(this.e, bundleBuildDefaultBundle, null));
            f fVar = new f(deferredAsync$default, null);
            this.b = deferredAsync$default;
            this.a = 1;
            Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(1000L, fVar, this);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            deferred = deferredAsync$default;
            obj = objWithTimeoutOrNull;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            deferred = (Deferred) this.b;
            ResultKt.throwOnFailure(obj);
        }
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            PluginLog.INSTANCE.w("ImageLoader", this.c.getMaskName() + " get icon timeout after 1000ms");
            ((com.oplus.deviceplugin.sdk.ui.view.a) this.d).a(this.c.getDeviceId(), ImageState.FETCH_FAILED);
            deferred.invokeOnCompletion(new d(this.e, this.c, deferred, (com.oplus.deviceplugin.sdk.ui.view.a) this.d));
        } else {
            this.e.a(this.c, bundle, (com.oplus.deviceplugin.sdk.ui.view.a) this.d);
        }
        return Unit.INSTANCE;
    }
}
