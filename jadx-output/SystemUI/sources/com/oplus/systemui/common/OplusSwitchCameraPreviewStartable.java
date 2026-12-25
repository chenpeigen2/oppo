package com.oplus.systemui.common;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcel;
import android.os.SystemClock;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.shade.data.repository.ShadeConfigRepository;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.android.systemui.util.LargeScreenUtils;
import com.oplus.app.OplusAppSwitchConfig;
import com.oplus.app.OplusAppSwitchManager;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplus.uifirst.OplusUIFirstManager;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSwitchCameraPreviewStartable implements CoreStartable {
    private static final String CAMERA_CALL_ARG = "bindBinder";
    private static final String CAMERA_CALL_METHOD_PAUSE = "notifyPausePreview";
    private static final String CAMERA_CALL_METHOD_RESUME = "notifyResumePreview";
    private static final String CAMERA_PACKAGE_NAME = "com.oplus.camera";
    private static final String CAMERA_PROVIDER_URI = "com.oplus.camera.entry";
    private static final String KEY_CAMERA_BINDER_DESCRIPTOR = "key_camera_binder_descriptor";
    private static final String KEY_CAMERA_BINDER_PAUSE_PREVIEW = "key_camera_binder_pause_preview";
    private static final String KEY_CAMERA_BINDER_RESUME_PREVIEW = "key_camera_binder_resume_preview";
    private static final String KEY_CAMERA_BINDER_TO_LAUNCH = "key_camera_binder_to_launch";
    private static final String KEY_SCENE = "key_scene";
    private static final String KEY_TIME_STAMP = "key_timestamp";
    private static final String TAG = "OplusSwitchCameraPreviewStartable";
    private final MutableStateFlow _isCameraActivityTop;
    private final MutableStateFlow _isShowMirror;
    private final MutableStateFlow _keyguardVisible;
    private final OplusSwitchCameraPreviewStartable$appSwitchObserver$1 appSwitchObserver;
    private final CoroutineScope applicationScope;
    private Bundle bundle;
    private IBinder cameraBinder;
    private String cameraBinderDescriptor;
    private final Context context;
    private final IBinder.DeathRecipient deathRecipient;
    public boolean hasCalledPreviewStatusFalse;
    private final StateFlow isCameraActivityTop;
    private final StateFlow isShowMirror;
    private final OplusSwitchCameraPreviewStartable$keyguardCallback$1 keyguardCallback;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final StateFlow keyguardVisible;
    private final Handler mainHandler;
    public volatile boolean needSkipUpdateStatus;
    public int registerRetryCount;
    private Runnable registerRetryRunnable;
    private final ShadeAnimationInteractor shadeAnimationInteractor;
    private final ShadeConfigRepository shadeConfigRepository;
    private final ShadeInteractor shadeInteractor;
    public static final Companion Companion = new Companion();
    private static final List<String> PACKAGE_CONFIG_LIST = CollectionsKt__CollectionsJVMKt.listOf("com.oplus.camera");
    private static final String CAMERA_ACTIVITY_NAME = "com.oplus.camera.Camera";
    private static final List<String> ACTIVITY_CONFIG_LIST = CollectionsKt__CollectionsJVMKt.listOf(CAMERA_ACTIVITY_NAME);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.common.OplusSwitchCameraPreviewStartable$registerCameraPreviewWatcher$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusSwitchCameraPreviewStartable this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.registerRetryCount++;
                    boolean zUnregisterAppSwitchObserver = OplusAppSwitchManager.getInstance().unregisterAppSwitchObserver(this.this$0.context, this.this$0.appSwitchObserver);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        OplusLockIconView$$ExternalSyntheticOutline0.m("unregister app switch observer result:", "OplusSwitchCameraPreviewStartable-->", "SystemUi--QuickSettings", zUnregisterAppSwitchObserver);
                    }
                    this.this$0.registerCameraPreviewWatcher();
                    break;
                default:
                    this.this$0.needSkipUpdateStatus = false;
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.common.OplusSwitchCameraPreviewStartable$start$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.common.OplusSwitchCameraPreviewStartable$start$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ OplusSwitchCameraPreviewStartable this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                OplusSwitchCameraPreviewStartable oplusSwitchCameraPreviewStartable = this.this$0;
                if (oplusSwitchCameraPreviewStartable.getNeedSkipUpdateStatus()) {
                    LogUtil.i$default(LogUtil.TAG_QS, OplusSwitchCameraPreviewStartable.TAG, "need skip update camera preview status for KeyguardGoingAway", null, 8);
                    return Unit.INSTANCE;
                }
                OplusSwitchCameraPreviewStartable.updateCameraPreviewStatusInSubThread$default(oplusSwitchCameraPreviewStartable, !zBooleanValue, ((Boolean) oplusSwitchCameraPreviewStartable.isShowMirror.getValue()).booleanValue() ? 3 : 1);
                oplusSwitchCameraPreviewStartable.hasCalledPreviewStatusFalse = zBooleanValue;
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusSwitchCameraPreviewStartable.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow[] flowArr = {OplusSwitchCameraPreviewStartable.this.isCameraActivityTop, OplusSwitchCameraPreviewStartable.this.keyguardVisible, OplusSwitchCameraPreviewStartable.this.shadeInteractor.isAnyFullyExpanded(), OplusSwitchCameraPreviewStartable.this.shadeInteractor.getQsExpansion(), OplusSwitchCameraPreviewStartable.this.shadeConfigRepository.getLegacyUseSplitShade(), OplusSwitchCameraPreviewStartable.this.shadeInteractor.getSeparateQsExpansion(), OplusSwitchCameraPreviewStartable.this.shadeAnimationInteractor.isQsLaunchingActivity(), OplusSwitchCameraPreviewStartable.this.isShowMirror};
                OplusSwitchCameraPreviewStartable$start$1$invokeSuspend$$inlined$combine$1 oplusSwitchCameraPreviewStartable$start$1$invokeSuspend$$inlined$combine$1 = new OplusSwitchCameraPreviewStartable$start$1$invokeSuspend$$inlined$combine$1();
                oplusSwitchCameraPreviewStartable$start$1$invokeSuspend$$inlined$combine$1.$flows$inlined = flowArr;
                VarHandle.storeStoreFence();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(oplusSwitchCameraPreviewStartable$start$1$invokeSuspend$$inlined$combine$1);
                OplusSwitchCameraPreviewStartable oplusSwitchCameraPreviewStartable = OplusSwitchCameraPreviewStartable.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = oplusSwitchCameraPreviewStartable;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDistinctUntilChanged.collect(anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public OplusSwitchCameraPreviewStartable(Context context, CoroutineScope coroutineScope, ShadeInteractor shadeInteractor, ShadeAnimationInteractor shadeAnimationInteractor, KeyguardUpdateMonitor keyguardUpdateMonitor, ShadeConfigRepository shadeConfigRepository, Handler handler) {
        this.context = context;
        this.applicationScope = coroutineScope;
        this.shadeInteractor = shadeInteractor;
        this.shadeAnimationInteractor = shadeAnimationInteractor;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.shadeConfigRepository = shadeConfigRepository;
        this.mainHandler = handler;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isCameraActivityTop = MutableStateFlow;
        this.isCameraActivityTop = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._keyguardVisible = MutableStateFlow2;
        this.keyguardVisible = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._isShowMirror = MutableStateFlow3;
        this.isShowMirror = FlowKt.asStateFlow(MutableStateFlow3);
        OplusSwitchCameraPreviewStartable$deathRecipient$1 oplusSwitchCameraPreviewStartable$deathRecipient$1 = new OplusSwitchCameraPreviewStartable$deathRecipient$1();
        oplusSwitchCameraPreviewStartable$deathRecipient$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.deathRecipient = oplusSwitchCameraPreviewStartable$deathRecipient$1;
        OplusSwitchCameraPreviewStartable$appSwitchObserver$1 oplusSwitchCameraPreviewStartable$appSwitchObserver$1 = new OplusSwitchCameraPreviewStartable$appSwitchObserver$1();
        oplusSwitchCameraPreviewStartable$appSwitchObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.appSwitchObserver = oplusSwitchCameraPreviewStartable$appSwitchObserver$1;
        OplusSwitchCameraPreviewStartable$keyguardCallback$1 oplusSwitchCameraPreviewStartable$keyguardCallback$1 = new OplusSwitchCameraPreviewStartable$keyguardCallback$1();
        oplusSwitchCameraPreviewStartable$keyguardCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardCallback = oplusSwitchCameraPreviewStartable$keyguardCallback$1;
    }

    public static void updateCameraPreviewStatusInSubThread$default(OplusSwitchCameraPreviewStartable oplusSwitchCameraPreviewStartable, boolean z, int i) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        oplusSwitchCameraPreviewStartable.getClass();
        OplusSysUiSchedMgr.Companion companion = OplusSysUiSchedMgr.Companion;
        companion.getInstance().requestSysResource(OplusSysUiSchedMgr.UafSceneEvent.CAMERA_PAUSE_OR_RESUME);
        Handler backgroundHandler = companion.getInstance().getBackgroundHandler();
        OplusSwitchCameraPreviewStartable$updateCameraPreviewStatusInSubThread$1 oplusSwitchCameraPreviewStartable$updateCameraPreviewStatusInSubThread$1 = new OplusSwitchCameraPreviewStartable$updateCameraPreviewStatusInSubThread$1();
        oplusSwitchCameraPreviewStartable$updateCameraPreviewStatusInSubThread$1.this$0 = oplusSwitchCameraPreviewStartable;
        oplusSwitchCameraPreviewStartable$updateCameraPreviewStatusInSubThread$1.$enable = z;
        oplusSwitchCameraPreviewStartable$updateCameraPreviewStatusInSubThread$1.$scene = i;
        oplusSwitchCameraPreviewStartable$updateCameraPreviewStatusInSubThread$1.$timestamp = jUptimeMillis;
        VarHandle.storeStoreFence();
        backgroundHandler.post(oplusSwitchCameraPreviewStartable$updateCameraPreviewStatusInSubThread$1);
    }

    public final void disableCameraPreview() {
        if (NavBarUtils.screenPinningActive && NavBarUtils.isVirtualKeyMode()) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "disableCameraPreview: screenPinningActive", null, 8);
            return;
        }
        boolean zBooleanValue = ((Boolean) this.isCameraActivityTop.getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) this.keyguardVisible.getValue()).booleanValue();
        boolean zBooleanValue3 = ((Boolean) this.shadeInteractor.isAnyFullyExpanded().getValue()).booleanValue();
        float fFloatValue = ((Number) this.shadeInteractor.getQsExpansion().getValue()).floatValue();
        boolean zShouldUseSplitNotificationShade = LargeScreenUtils.shouldUseSplitNotificationShade(this.context.getResources());
        float fFloatValue2 = ((Number) this.shadeInteractor.getSeparateQsExpansion().getValue()).floatValue();
        boolean zBooleanValue4 = ((Boolean) this.shadeAnimationInteractor.isQsLaunchingActivity().getValue()).booleanValue();
        if (!zBooleanValue || zBooleanValue2 || zBooleanValue3) {
            return;
        }
        if (zShouldUseSplitNotificationShade || fFloatValue <= 0.0f) {
            if (fFloatValue2 < 1.0f || zBooleanValue4) {
                updateCameraPreviewStatusInSubThread$default(this, false, 2);
            }
        }
    }

    public final boolean getHasCalledPreviewStatusFalse() {
        return this.hasCalledPreviewStatusFalse;
    }

    public final boolean getNeedSkipUpdateStatus() {
        return this.needSkipUpdateStatus;
    }

    public final void notifyCamera(int i, int i2, boolean z, long j) {
        Object objM10817constructorimpl;
        Parcel parcelObtain = Parcel.obtain();
        try {
            String str = this.cameraBinderDescriptor;
            if (str == null) {
                str = "";
            }
            parcelObtain.writeInterfaceToken(str);
            parcelObtain.writeLong(j);
            if (!z) {
                parcelObtain.writeInt(i2);
            }
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "notify camera " + i, null, 8);
            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
            IBinder iBinder = this.cameraBinder;
            if (iBinder != null) {
                iBinder.transact(i, parcelObtain, null, 1);
            }
            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        parcelObtain.recycle();
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return;
        }
        LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("notify camera exception = ", thM10818exceptionOrNullimpl), null, 8);
    }

    public final void registerCameraPreviewWatcher() {
        Runnable runnable;
        OplusAppSwitchConfig oplusAppSwitchConfig = new OplusAppSwitchConfig();
        oplusAppSwitchConfig.addAppConfig(2, PACKAGE_CONFIG_LIST);
        oplusAppSwitchConfig.addAppConfig(1, ACTIVITY_CONFIG_LIST);
        boolean zRegisterAppSwitchObserver = OplusAppSwitchManager.getInstance().registerAppSwitchObserver(this.context, this.appSwitchObserver, oplusAppSwitchConfig);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("register app switch observer result:", "OplusSwitchCameraPreviewStartable-->", "SystemUi--QuickSettings", zRegisterAppSwitchObserver);
        }
        if (zRegisterAppSwitchObserver || this.registerRetryCount >= 10) {
            if (!zRegisterAppSwitchObserver || (runnable = this.registerRetryRunnable) == null) {
                return;
            }
            this.mainHandler.removeCallbacks(runnable);
            return;
        }
        if (this.registerRetryRunnable == null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            this.registerRetryRunnable = anonymousClass2;
        }
        Runnable runnable2 = this.registerRetryRunnable;
        if (runnable2 != null) {
            this.mainHandler.removeCallbacks(runnable2);
            this.mainHandler.postDelayed(runnable2, 500L);
        }
    }

    public final void setIsShowMirror(boolean z) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("setIsShowMirror : show=", z), null, 8);
        this._isShowMirror.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        registerCameraPreviewWatcher();
        this.keyguardUpdateMonitor.registerCallback(this.keyguardCallback);
        if (ScrimUtil.isHighGaussianLevel(this.context)) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "High performance phone, no need to stop camera preview", null, 8);
        } else {
            BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(null), 3);
        }
    }

    public final void updateCameraPreviewStatus(int i, long j, boolean z) {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Object objM10817constructorimpl;
        Unit unit;
        Unit unit2 = null;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("updateCameraPreviewStatus, enable: ", z, ", scene:", i), null, 8);
        try {
            int i2 = 0;
            if (this.cameraBinder == null) {
                ContentResolver contentResolver = this.context.getContentResolver();
                if (contentResolver != null && (contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(CAMERA_PROVIDER_URI)) != null) {
                    String str = z ? CAMERA_CALL_METHOD_RESUME : CAMERA_CALL_METHOD_PAUSE;
                    Bundle bundle = new Bundle();
                    bundle.putLong(KEY_TIME_STAMP, j);
                    if (!z) {
                        bundle.putInt(KEY_SCENE, i);
                    }
                    Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(str, CAMERA_CALL_ARG, bundle);
                    this.bundle = bundleCall;
                    this.cameraBinder = bundleCall != null ? bundleCall.getBinder(KEY_CAMERA_BINDER_TO_LAUNCH) : null;
                    Bundle bundle2 = this.bundle;
                    this.cameraBinderDescriptor = bundle2 != null ? bundle2.getString(KEY_CAMERA_BINDER_DESCRIPTOR) : null;
                    try {
                        IBinder iBinder = this.cameraBinder;
                        if (iBinder != null) {
                            iBinder.linkToDeath(this.deathRecipient, 0);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        objM10817constructorimpl = Result.m10817constructorimpl(unit);
                    } catch (Throwable th) {
                        objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
                        LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, "Failed to link camera death recipient", null, 8);
                    }
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                    unit2 = Unit.INSTANCE;
                }
            } else {
                Bundle bundle3 = this.bundle;
                if (bundle3 != null) {
                    i2 = bundle3.getInt(z ? KEY_CAMERA_BINDER_RESUME_PREVIEW : KEY_CAMERA_BINDER_PAUSE_PREVIEW);
                }
                notifyCamera(i2, i, z, j);
                unit2 = Unit.INSTANCE;
            }
            Result.m10817constructorimpl(unit2);
        } catch (Throwable th2) {
            Result.m10817constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
