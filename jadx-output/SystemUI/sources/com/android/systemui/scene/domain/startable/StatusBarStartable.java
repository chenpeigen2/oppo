package com.android.systemui.scene.domain.startable;

import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.CoreStartable;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.deviceconfig.domain.interactor.DeviceConfigInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.systemui.navigation.domain.interactor.NavigationInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarStartable implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StatusBarStartable";
    private final Context applicationContext;
    private final CoroutineScope applicationScope;
    private final AuthenticationInteractor authenticationInteractor;
    private final CoroutineDispatcher backgroundDispatcher;
    private final DeviceConfigInteractor deviceConfigInteractor;
    private final DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final IBinder disableToken = new Binder();
    private final NavigationInteractor navigationInteractor;
    private final KeyguardOcclusionInteractor occlusionInteractor;
    private final PowerInteractor powerInteractor;
    private final SceneInteractor sceneInteractor;
    private final SelectedUserInteractor selectedUserInteractor;
    private final IStatusBarService statusBarService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.domain.startable.StatusBarStartable$onBootCompleted$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StatusBarStartable.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            try {
                StatusBarStartable.this.statusBarService.disableForUser(0, StatusBarStartable.this.disableToken, StatusBarStartable.this.applicationContext.getPackageName(), StatusBarStartable.this.selectedUserInteractor.getSelectedUserId());
            } catch (RemoteException e) {
                Log.d(StatusBarStartable.TAG, "Failed to clear flags", e);
            }
            return Unit.INSTANCE;
        }
    }

    public StatusBarStartable(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Context context, SelectedUserInteractor selectedUserInteractor, SceneInteractor sceneInteractor, DeviceEntryInteractor deviceEntryInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, DeviceConfigInteractor deviceConfigInteractor, NavigationInteractor navigationInteractor, AuthenticationInteractor authenticationInteractor, PowerInteractor powerInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, IStatusBarService iStatusBarService) {
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.applicationContext = context;
        this.selectedUserInteractor = selectedUserInteractor;
        this.sceneInteractor = sceneInteractor;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.occlusionInteractor = keyguardOcclusionInteractor;
        this.deviceConfigInteractor = deviceConfigInteractor;
        this.navigationInteractor = navigationInteractor;
        this.authenticationInteractor = authenticationInteractor;
        this.powerInteractor = powerInteractor;
        this.deviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.statusBarService = iStatusBarService;
    }

    @Override // com.android.systemui.CoreStartable
    public final void onBootCompleted() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.backgroundDispatcher, null, new AnonymousClass1(null), 5);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
