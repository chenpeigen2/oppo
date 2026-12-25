package com.android.systemui.keyguard.domain.interactor;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.CoreStartable;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.deviceconfig.domain.interactor.DeviceConfigInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.navigation.domain.interactor.NavigationInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import kotlin.Pair;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarDisableFlagsInteractor implements CoreStartable {
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context context;
    private final DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor;
    private final ProcessWrapper processWrapper;
    private final CoroutineScope scope;
    private final IStatusBarService statusBarService;
    private final IBinder disableToken = new Binder();
    private final Flow disableFlagsForUserId = FlowKt.flowOf(new Pair(0, 0));

    public StatusBarDisableFlagsInteractor(CoroutineScope coroutineScope, Context context, CoroutineDispatcher coroutineDispatcher, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, IStatusBarService iStatusBarService, ProcessWrapper processWrapper, KeyguardTransitionInteractor keyguardTransitionInteractor, SelectedUserInteractor selectedUserInteractor, DeviceConfigInteractor deviceConfigInteractor, NavigationInteractor navigationInteractor, AuthenticationInteractor authenticationInteractor, PowerInteractor powerInteractor) {
        this.scope = coroutineScope;
        this.context = context;
        this.backgroundDispatcher = coroutineDispatcher;
        this.deviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.statusBarService = iStatusBarService;
        this.processWrapper = processWrapper;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
