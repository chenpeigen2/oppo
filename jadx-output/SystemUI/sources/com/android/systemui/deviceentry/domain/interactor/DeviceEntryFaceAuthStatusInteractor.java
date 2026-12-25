package com.android.systemui.deviceentry.domain.interactor;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.biometrics.FaceHelpMessageDebouncer;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryFaceAuthStatusInteractor {
    private final CoroutineScope applicationScope;
    private final Lazy authenticationStatus$delegate;
    private Set<Integer> faceAcquiredInfoIgnoreList;
    private final FaceHelpMessageDebouncer faceHelpMessageDebouncer = new FaceHelpMessageDebouncer(0.0f, 200, 200, 4);
    private final Resources resources;

    public DeviceEntryFaceAuthStatusInteractor(dagger.Lazy lazy, Resources resources, CoroutineScope coroutineScope) {
        this.resources = resources;
        this.applicationScope = coroutineScope;
        this.faceAcquiredInfoIgnoreList = (Set) Arrays.stream(resources.getIntArray(R.array.config_face_acquire_device_entry_ignorelist)).boxed().collect(Collectors.toSet());
        DeviceEntryFaceAuthStatusInteractor$$ExternalSyntheticLambda0 deviceEntryFaceAuthStatusInteractor$$ExternalSyntheticLambda0 = new DeviceEntryFaceAuthStatusInteractor$$ExternalSyntheticLambda0();
        deviceEntryFaceAuthStatusInteractor$$ExternalSyntheticLambda0.f$0 = lazy;
        deviceEntryFaceAuthStatusInteractor$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.authenticationStatus$delegate = LazyKt__LazyJVMKt.lazy(deviceEntryFaceAuthStatusInteractor$$ExternalSyntheticLambda0);
    }

    public final StateFlow getAuthenticationStatus() {
        return (StateFlow) this.authenticationStatus$delegate.getValue();
    }
}
