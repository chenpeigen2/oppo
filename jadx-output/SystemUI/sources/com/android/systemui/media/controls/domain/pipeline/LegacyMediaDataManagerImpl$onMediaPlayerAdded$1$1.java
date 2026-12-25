package com.android.systemui.media.controls.domain.pipeline;

import android.service.notification.StatusBarNotification;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.media.MediaDataExtKt;
import com.android.systemui.media.controls.shared.model.MediaData;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LegacyMediaDataManagerImpl$onMediaPlayerAdded$1$1 implements Callable {
    public /* synthetic */ String $key;
    public /* synthetic */ String $oldKey;
    public /* synthetic */ Object $packageName;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LegacyMediaDataManagerImpl$onMediaPlayerAdded$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$r8$classId) {
            case 0:
                String str = this.$key;
                String str2 = this.$oldKey;
                String str3 = (String) this.$packageName;
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("normal: onMediaPlayerAdded media --key=", str, ",oldKey=", str2, " pkg=");
                sbM.append(str3);
                return sbM.toString();
            case 1:
                String str4 = this.$key;
                String str5 = this.$oldKey;
                StatusBarNotification statusBarNotification = (StatusBarNotification) this.$packageName;
                StringBuilder sbM2 = ExifInterface$$ExternalSyntheticOutline1.m("loadMediaDataWithLoader isSameMediaData: key = ", str4, ", oldKey=", str5, ", sbn=");
                sbM2.append(statusBarNotification);
                return sbM2.toString();
            case 2:
                String str6 = this.$key;
                String str7 = this.$oldKey;
                String strPrintInfo = MediaDataExtKt.printInfo((MediaData) this.$packageName, true);
                StringBuilder sbM3 = ExifInterface$$ExternalSyntheticOutline1.m("normal: notifyMediaDataLoaded: key = ", str6, ", oldKey=", str7, ", info=");
                sbM3.append(strPrintInfo);
                return sbM3.toString();
            default:
                return "normal: onNotificationAdded media --key=" + this.$key + " ,oldKey=" + ((Ref$ObjectRef) this.$packageName).element + ", mediaSessionKey=" + this.$oldKey;
        }
    }
}
