package com.android.systemui.volume.panel.component.mediainput.data.repository;

import com.android.settingslib.media.InputRouteManager;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MediaInputComponentRepositoryImpl$currentInputDevice$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MediaInputComponentRepositoryImpl f$0;
    public /* synthetic */ MediaInputComponentRepositoryImpl$currentInputDevice$1$inputDeviceCallback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaInputComponentRepositoryImpl mediaInputComponentRepositoryImpl = this.f$0;
        MediaInputComponentRepositoryImpl$currentInputDevice$1$inputDeviceCallback$1 mediaInputComponentRepositoryImpl$currentInputDevice$1$inputDeviceCallback$1 = this.f$1;
        InputRouteManager inputRouteManager = mediaInputComponentRepositoryImpl.inputRouteManager;
        synchronized (inputRouteManager.mCallbackLock) {
            ((CopyOnWriteArrayList) inputRouteManager.mCallbacks).remove(mediaInputComponentRepositoryImpl$currentInputDevice$1$inputDeviceCallback$1);
        }
        return Unit.INSTANCE;
    }
}
