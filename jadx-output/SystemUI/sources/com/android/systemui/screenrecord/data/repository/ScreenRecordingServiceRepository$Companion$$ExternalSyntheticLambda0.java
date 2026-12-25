package com.android.systemui.screenrecord.data.repository;

import android.os.IBinder;
import com.android.systemui.screenrecord.service.IScreenRecordingService;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ScreenRecordingServiceRepository$Companion$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return IScreenRecordingService.Stub.asInterface((IBinder) obj2);
    }
}
