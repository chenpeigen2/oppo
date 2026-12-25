package com.oplus.systemui.notification.extbutton.mcs;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.heytap.mcs.extend.hangviews.GroupNotificationApi;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class McsExtButtonApiClient$bindMcsCallBack$2$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ GroupNotificationApi.ButtonInfo f$2;
    public /* synthetic */ GroupNotificationApi.ButtonInfo f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str = this.f$0;
        String str2 = this.f$1;
        return Fragment$5$$ExternalSyntheticOutline0.m(this.f$2.name, " btn2=", this.f$3.name, ExifInterface$$ExternalSyntheticOutline1.m("phase=aar.callback.onGroupButtonAdd groupExtButtonKey=", str, " title=", str2, " btn1="));
    }
}
