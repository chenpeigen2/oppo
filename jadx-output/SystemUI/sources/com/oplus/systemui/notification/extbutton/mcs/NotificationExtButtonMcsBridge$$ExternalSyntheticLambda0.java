package com.oplus.systemui.notification.extbutton.mcs;

import android.service.notification.StatusBarNotification;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationExtButtonMcsBridge$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return SurfaceContainer$$ExternalSyntheticOutline0.m(((String) this.f$2).length(), " ", ExifInterface$$ExternalSyntheticOutline1.m("phase=bridge.onSilentDialogShow groupExtButtonKey=", this.f$0, " title=", (String) this.f$1, " contentLen="));
            case 1:
                String str = this.f$0;
                String str2 = (String) this.f$1;
                Map map = (Map) this.f$2;
                int size = map != null ? map.size() : -1;
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("phase=bridge.onMcsDataReport appId=", str, " eventId=", str2, " size=");
                sbM.append(size);
                return sbM.toString();
            default:
                StatusBarNotification statusBarNotification = (StatusBarNotification) this.f$1;
                String str3 = this.f$0;
                Throwable th = (Throwable) this.f$2;
                int userId = statusBarNotification.getUserId();
                String simpleName = th.getClass().getSimpleName();
                StringBuilder sbM2 = KeyguardLogger$$ExternalSyntheticOutline0.m(userId, "phase=localeRefresh.resolve result=fail user=", " pkg=", str3, " error=");
                sbM2.append(simpleName);
                return sbM2.toString();
        }
    }
}
