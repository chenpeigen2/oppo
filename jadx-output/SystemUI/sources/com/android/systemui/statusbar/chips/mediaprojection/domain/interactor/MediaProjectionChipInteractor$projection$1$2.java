package com.android.systemui.statusbar.chips.mediaprojection.domain.interactor;

import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel.CastToOtherDeviceChipViewModel;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaProjectionChipInteractor$projection$1$2 implements Function1 {
    public static final MediaProjectionChipInteractor$projection$1$2 INSTANCE = new MediaProjectionChipInteractor$projection$1$2(0);
    public static final MediaProjectionChipInteractor$projection$1$2 INSTANCE$1 = new MediaProjectionChipInteractor$projection$1$2(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaProjectionChipInteractor$projection$1$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return "State: NotProjecting";
            default:
                LogMessage logMessage = (LogMessage) obj;
                return FontRequest$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("State: Projecting(receiver=", logMessage.getBool1() ? CastToOtherDeviceChipViewModel.KEY : ShareToAppChipViewModel.KEY, " contentType=", logMessage.getBool2() ? "Screen" : "Audio", " hostPackage="), logMessage.getStr1(), " hostDevice=", logMessage.getStr2(), ")");
        }
    }
}
