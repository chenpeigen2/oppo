package com.android.systemui.screenrecord.data.repository;

import com.android.systemui.screenrecord.ScreenRecordLegacyUxControllerImpl;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenRecordRepositoryImpl$screenRecordState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ScreenRecordRepositoryImpl f$0;
    public /* synthetic */ ScreenRecordRepositoryImpl$screenRecordState$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScreenRecordRepositoryImpl screenRecordRepositoryImpl = this.f$0;
        ScreenRecordRepositoryImpl$screenRecordState$1$callback$1 screenRecordRepositoryImpl$screenRecordState$1$callback$1 = this.f$1;
        ScreenRecordLegacyUxControllerImpl screenRecordLegacyUxControllerImpl = (ScreenRecordLegacyUxControllerImpl) screenRecordRepositoryImpl.screenRecordUxController;
        screenRecordLegacyUxControllerImpl.getClass();
        screenRecordLegacyUxControllerImpl.removeCallback((ScreenRecordUxController.StateChangeCallback) screenRecordRepositoryImpl$screenRecordState$1$callback$1);
        return Unit.INSTANCE;
    }
}
