package com.oplus.deviceplugin.sdk.presenter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.oplus.deviceplugin.sdk.entity.PanelInfo;
import com.oplus.deviceplugin.sdk.entity.PanelState;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplus.systemui.media.output.data.AppleOutputBluetoothDeviceIconProvider;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class l {
    public final Context a;
    public final Context b;
    public final com.oplus.deviceplugin.sdk.port.a c;
    public final CoroutineScope d;
    public final int e;
    public final com.oplus.deviceplugin.sdk.data.k f;
    public PanelInfo g;
    public com.oplus.deviceplugin.sdk.port.b h;
    public final int i;
    public final Uri j;
    public volatile int k;
    public final AtomicBoolean l;
    public final d m;
    public final e n;

    public l(Context context, Context context2, com.oplus.deviceplugin.sdk.port.a aVar, CoroutineScope coroutineScope, int i) {
        com.oplus.deviceplugin.sdk.data.k kVar = new com.oplus.deviceplugin.sdk.data.k();
        this.a = context;
        this.b = context2;
        this.c = aVar;
        this.d = coroutineScope;
        this.e = i;
        this.f = kVar;
        this.g = new PanelInfo(PanelState.INIT, CollectionsKt__CollectionsKt.emptyList());
        this.i = i == 1 ? 2 : 1;
        this.j = Uri.parse(AppleOutputBluetoothDeviceIconProvider.AUTHORITIES).buildUpon().appendPath("plugin_device").build();
        this.k = 3;
        this.l = new AtomicBoolean(false);
        this.m = new d(this);
        this.n = new e(this);
    }

    public static final Unit a(l lVar) {
        Object objM10817constructorimpl;
        String json = PluginUtils.toJson(lVar.g);
        if (json != null) {
            com.oplus.deviceplugin.sdk.port.a aVar = lVar.c;
            String str = lVar.e == 0 ? "classic_file" : "separate_file";
            com.oplus.deviceplugin.sdk.data.a aVar2 = (com.oplus.deviceplugin.sdk.data.a) aVar;
            aVar2.getClass();
            try {
                aVar2.a.getSharedPreferences(str, 0).edit().putString("device_info", json).apply();
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                PluginLog.INSTANCE.e("DataInterfaceImp", "putSpString error, key:device_info, msg:" + thM10818exceptionOrNullimpl.getMessage());
            }
            Unit unit = Unit.INSTANCE;
            if (unit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return unit;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplus.deviceplugin.sdk.entity.PanelInfo b() {
        /*
            r6 = this;
            com.oplus.deviceplugin.sdk.entity.PanelInfo r0 = r6.g
            com.oplus.deviceplugin.sdk.entity.PanelState r0 = r0.getPanelState()
            com.oplus.deviceplugin.sdk.entity.PanelState r1 = com.oplus.deviceplugin.sdk.entity.PanelState.INIT
            if (r0 != r1) goto Lcf
            int r0 = r6.e
            if (r0 != 0) goto L11
            java.lang.String r0 = "classic_file"
            goto L14
        L11:
            java.lang.String r0 = "separate_file"
        L14:
            com.oplus.deviceplugin.sdk.port.a r1 = r6.c
            com.oplus.deviceplugin.sdk.data.a r1 = (com.oplus.deviceplugin.sdk.data.a) r1
            r1.getClass()
            java.lang.String r2 = "device_info"
            java.lang.String r3 = ""
            android.content.Context r1 = r1.a     // Catch: java.lang.Throwable -> L32
            r4 = 0
            android.content.SharedPreferences r0 = r1.getSharedPreferences(r0, r4)     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = r0.getString(r2, r3)     // Catch: java.lang.Throwable -> L32
            if (r0 != 0) goto L2d
            r0 = r3
        L2d:
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)     // Catch: java.lang.Throwable -> L32
            goto L3b
        L32:
            r0 = move-exception
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m10817constructorimpl(r0)
        L3b:
            java.lang.Throwable r1 = kotlin.Result.m10818exceptionOrNullimpl(r0)
            if (r1 == 0) goto L5a
            com.oplus.deviceplugin.sdk.utils.PluginLog r2 = com.oplus.deviceplugin.sdk.utils.PluginLog.INSTANCE
            java.lang.String r1 = r1.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "getSpString error, key:device_info, msg:"
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            java.lang.String r4 = "DataInterfaceImp"
            r2.e(r4, r1)
        L5a:
            boolean r1 = r0 instanceof kotlin.Result.Failure
            if (r1 == 0) goto L5f
            goto L60
        L5f:
            r3 = r0
        L60:
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = "DevicePanelPresenter"
            r1 = 0
            if (r3 == 0) goto Lb5
            boolean r2 = kotlin.text.StringsKt__StringsKt.isBlank(r3)
            if (r2 == 0) goto L6e
            goto Lb5
        L6e:
            com.google.gson.GsonBuilder r2 = new com.google.gson.GsonBuilder     // Catch: java.lang.Exception -> L8b com.google.gson.JsonSyntaxException -> L8d
            r2.<init>()     // Catch: java.lang.Exception -> L8b com.google.gson.JsonSyntaxException -> L8d
            com.google.gson.ToNumberPolicy r4 = com.google.gson.ToNumberPolicy.LONG_OR_DOUBLE     // Catch: java.lang.Exception -> L8b com.google.gson.JsonSyntaxException -> L8d
            com.google.gson.GsonBuilder r2 = r2.setObjectToNumberStrategy(r4)     // Catch: java.lang.Exception -> L8b com.google.gson.JsonSyntaxException -> L8d
            com.google.gson.Gson r2 = r2.create()     // Catch: java.lang.Exception -> L8b com.google.gson.JsonSyntaxException -> L8d
            com.oplus.deviceplugin.sdk.presenter.a r4 = new com.oplus.deviceplugin.sdk.presenter.a     // Catch: java.lang.Exception -> L8b com.google.gson.JsonSyntaxException -> L8d
            r4.<init>()     // Catch: java.lang.Exception -> L8b com.google.gson.JsonSyntaxException -> L8d
            java.lang.reflect.Type r4 = r4.getType()     // Catch: java.lang.Exception -> L8b com.google.gson.JsonSyntaxException -> L8d
            java.lang.Object r1 = r2.fromJson(r3, r4)     // Catch: java.lang.Exception -> L8b com.google.gson.JsonSyntaxException -> L8d
            goto Lb5
        L8b:
            r2 = move-exception
            goto L8f
        L8d:
            r2 = move-exception
            goto La4
        L8f:
            com.oplus.deviceplugin.sdk.utils.PluginLog r3 = com.oplus.deviceplugin.sdk.utils.PluginLog.INSTANCE
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "toObject failed -> "
            r4.<init>(r5)
            r4.append(r2)
        L9c:
            java.lang.String r2 = r4.toString()
            r3.e(r0, r2)
            goto Lb5
        La4:
            com.oplus.deviceplugin.sdk.utils.PluginLog r3 = com.oplus.deviceplugin.sdk.utils.PluginLog.INSTANCE
            java.lang.String r2 = r2.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "error:"
            r4.<init>(r5)
            r4.append(r2)
            goto L9c
        Lb5:
            com.oplus.deviceplugin.sdk.entity.PanelInfo r1 = (com.oplus.deviceplugin.sdk.entity.PanelInfo) r1
            com.oplus.deviceplugin.sdk.utils.PluginLog r2 = com.oplus.deviceplugin.sdk.utils.PluginLog.INSTANCE
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "spPanelInfo:"
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            r2.i(r0, r3)
            if (r1 == 0) goto Lcf
            r6.g = r1
        Lcf:
            com.oplus.deviceplugin.sdk.entity.PanelInfo r6 = r6.g
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.presenter.l.b():com.oplus.deviceplugin.sdk.entity.PanelInfo");
    }

    public final void d() {
        PluginLog.INSTANCE.i("DevicePanelPresenter", "to device home activity");
        Intent intent = new Intent("com.oplus.mydevices.ACTION_DEVICE_CARD_HOME_ACTIVITY");
        intent.setPackage("com.heytap.mydevices");
        intent.setFlags(805306368);
        intent.putExtra("event_enter_from", 1);
        PluginUtils.unlockSecurityOrCollapsePanelsBeforeStartActivity(this.a, intent);
    }

    public final void a(int i) {
        PluginLog.INSTANCE.d("DevicePanelPresenter", TextFieldBuffer$$ExternalSyntheticOutline0.m(this.k, i, "setRequestedPanelDeviceCount: old=", " new="));
        boolean z = i > this.k;
        this.k = i;
        if (z) {
            b(1);
        }
    }

    public final void b(int i) {
        boolean z = this.i == 1 && i == 1;
        if (!z || this.l.compareAndSet(false, true)) {
            BuildersKt.launch$default(this.d, null, null, new k(this, i, z, null), 3);
            return;
        }
        PluginLog.INSTANCE.d("DevicePanelPresenter", "updatePanelInfo skip in-flight order=" + i);
    }
}
