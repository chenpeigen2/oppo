package com.oplus.deviceplugin.sdk.ui.adapter;

import android.content.Intent;
import android.net.Uri;
import com.oplus.deviceplugin.sdk.entity.ClickEvent;
import com.oplus.deviceplugin.sdk.entity.ClickParam;
import com.oplus.deviceplugin.sdk.entity.DeviceType;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class g$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ PanelDevice f$0;
    public /* synthetic */ g f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Object objM10817constructorimpl;
        Intent intentPutExtra;
        PanelDevice panelDevice = this.f$0;
        g gVar = this.f$1;
        for (ClickEvent clickEvent : panelDevice.getClickEvents()) {
            String type = clickEvent.getType();
            if (Intrinsics.areEqual(type, "activity")) {
                Intent intent = new Intent(clickEvent.getAction());
                intent.setPackage(clickEvent.getPackageName());
                intent.setFlags(clickEvent.getFlags());
                if (!StringsKt__StringsKt.isBlank(clickEvent.getDataUri())) {
                    intent.setData(Uri.parse(clickEvent.getDataUri()));
                }
                List<ClickParam> params = clickEvent.getParams();
                PluginLog.INSTANCE.i("ItemClickProcessor", "parseActivityParams: params=" + params);
                Iterator<T> it = params.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ClickParam clickParam = (ClickParam) it.next();
                        try {
                            int i = e.a[clickParam.getFormat().ordinal()];
                            if (i == 1) {
                                intentPutExtra = intent.putExtra(clickParam.getKey(), Integer.parseInt(clickParam.getValue()));
                            } else if (i == 2) {
                                intentPutExtra = intent.putExtra(clickParam.getKey(), clickParam.getValue());
                            } else {
                                if (i != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                intentPutExtra = intent.putExtra(clickParam.getKey(), Boolean.parseBoolean(clickParam.getValue()));
                            }
                            objM10817constructorimpl = Result.m10817constructorimpl(intentPutExtra);
                        } catch (Throwable th) {
                            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                        if (thM10818exceptionOrNullimpl != null) {
                            PluginLog.INSTANCE.e("ItemClickProcessor", "parse activity params error:" + thM10818exceptionOrNullimpl.getMessage());
                        }
                    } else {
                        PluginLog.INSTANCE.i("ItemClickProcessor", "handleClickEvent: activity");
                        if (panelDevice.getDeviceType() == DeviceType.BTDEVICE) {
                            intent.putExtra("device_connect_state", panelDevice.getDeviceState() != 1 ? 0 : 2);
                            intent.putExtra("device_secondary_type", panelDevice.getSecondaryDeviceType());
                        }
                        PluginUtils.startActivitySafe(gVar.a, intent);
                    }
                }
            } else if (Intrinsics.areEqual(type, "provider")) {
                BuildersKt.launch$default(gVar.c, null, null, new f(gVar, clickEvent, null), 3);
            } else {
                PluginLog.INSTANCE.w("ItemClickProcessor", "Don't define this event type:" + clickEvent.getType());
            }
        }
    }
}
