package com.oplus.systemui.media.output.data;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.media.AudioManager;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.BluetoothController;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl;
import com.oplus.bluetooth.OplusA2dpSharingManager;
import com.oplus.bluetooth.OplusA2dpSharingStateCallback;
import com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OutputAudioSharingRepository {
    public static final Companion Companion = new Companion();
    private static final String PROPERTY_AUDIO_SHARING = "ro.oplus.audio.support.audio_sharing";
    private static final String TAG = "OutputAudioSharingRepository";
    private final MutableStateFlow _audioSharingAvailable;
    private final MutableStateFlow _audioSharingState;
    private final MutableStateFlow _audioSharingTemporary;
    private final Lazy audioManager$delegate;
    private final StateFlow audioSharingAvailable;
    private final StateFlow audioSharingState;
    private final StateFlow audioSharingTemporary;
    private final Executor bgExecutor;
    private final BluetoothController bluetoothController;
    private final OutputBluetoothScanner bluetoothScanner;
    public boolean bluetoothState;
    private final Context context;
    private final Lazy isAudioSharingSupport$delegate;
    public boolean isBluetoothConnected;
    public volatile boolean isPhoneModeRegistered;
    public volatile boolean isStateCallbackRegistered;
    private volatile OplusMediaOutputSwitchingPage.OnDataChangeListener listener;
    private final Executor mainExecutor;
    private final AudioManager.OnModeChangedListener modeListener;
    private OplusA2dpSharingManager oplusA2dpSharingManager;
    public volatile int phoneMode;
    public boolean scanBluetoothDevice;
    private final StateFlow scannedDevices;
    private WeakReference<Consumer<Boolean>> sharingCallback;
    private final OutputAudioSharingRepository$stateCallback$1 stateCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.output.data.OutputAudioSharingRepository$1, reason: invalid class name */
    public final class AnonymousClass1 implements BluetoothController.Callback {
        public /* synthetic */ OutputAudioSharingRepository this$0;

        @Override // com.android.systemui.statusbar.policy.BluetoothController.Callback
        public final void onBluetoothDevicesChanged() {
        }

        @Override // com.android.systemui.statusbar.policy.BluetoothController.Callback
        public final void onBluetoothStateChange(boolean z) {
            this.this$0.setBluetoothState(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.output.data.OutputAudioSharingRepository$startSharing$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20911 implements Runnable {
        public /* synthetic */ Object $device;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OutputAudioSharingRepository this$0;

        public /* synthetic */ RunnableC20911(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = 0;
            switch (this.$r8$classId) {
                case 0:
                    OplusA2dpSharingManager oplusA2dpSharingManager = this.this$0.getOplusA2dpSharingManager();
                    boolean zStartSharing = oplusA2dpSharingManager != null ? oplusA2dpSharingManager.startSharing((BluetoothDevice) this.$device, 2) : false;
                    LogUtil.i$default(LogUtil.TAG_QS, OutputAudioSharingRepository.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("startSharing: startSharing = ", zStartSharing), null, 8);
                    if (!zStartSharing) {
                        OutputAudioSharingRepository.access$onSharingCallback(this.this$0, false);
                        break;
                    }
                    break;
                default:
                    int mode = this.this$0.getAudioManager().getMode();
                    if (this.this$0.isPhoneModeRegistered) {
                        this.this$0.phoneMode = mode;
                        this.this$0.checkAudioSharingAvailable();
                        OplusMediaOutputSwitchingPage.OnDataChangeListener listener = this.this$0.getListener();
                        if (listener != null) {
                            OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage = ((OplusMediaOutputSwitchingPage.AnonymousClass2) listener).this$0;
                            OplusMediaOutputSwitchingPage.AnonymousClass2.AnonymousClass1 anonymousClass1 = new OplusMediaOutputSwitchingPage.AnonymousClass2.AnonymousClass1(i);
                            anonymousClass1.this$0 = oplusMediaOutputSwitchingPage;
                            VarHandle.storeStoreFence();
                            SystemUIThreadUtil.runOnUiThread(anonymousClass1);
                        }
                        Function0 function0 = (Function0) this.$device;
                        if (function0 != null) {
                            Executor executor = this.this$0.mainExecutor;
                            OutputAudioSharingRepository$registerStateCallback$1 outputAudioSharingRepository$registerStateCallback$1 = new OutputAudioSharingRepository$registerStateCallback$1(4);
                            outputAudioSharingRepository$registerStateCallback$1.this$0 = function0;
                            VarHandle.storeStoreFence();
                            executor.execute(outputAudioSharingRepository$registerStateCallback$1);
                            break;
                        }
                    }
                    break;
            }
        }
    }

    /* renamed from: $r8$lambda$nYCPHz3sMWITQO-gw0qxjmkY0VU, reason: not valid java name */
    public static AudioManager m10271$r8$lambda$nYCPHz3sMWITQOgw0qxjmkY0VU(OutputAudioSharingRepository outputAudioSharingRepository) {
        return (AudioManager) outputAudioSharingRepository.context.getSystemService("audio");
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [com.oplus.systemui.media.output.data.OutputAudioSharingRepository$stateCallback$1] */
    public OutputAudioSharingRepository(Context context, OutputBluetoothScanner outputBluetoothScanner, Executor executor, Executor executor2, BluetoothController bluetoothController) {
        this.context = context;
        this.bluetoothScanner = outputBluetoothScanner;
        this.bgExecutor = executor;
        this.mainExecutor = executor2;
        this.bluetoothController = bluetoothController;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._audioSharingState = MutableStateFlow;
        this.audioSharingState = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._audioSharingTemporary = MutableStateFlow2;
        this.audioSharingTemporary = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._audioSharingAvailable = MutableStateFlow3;
        this.audioSharingAvailable = FlowKt.asStateFlow(MutableStateFlow3);
        this.isAudioSharingSupport$delegate = LazyKt__LazyJVMKt.lazy(new OutputAudioSharingRepository$$ExternalSyntheticLambda0());
        OutputAudioSharingRepository$$ExternalSyntheticLambda1 outputAudioSharingRepository$$ExternalSyntheticLambda1 = new OutputAudioSharingRepository$$ExternalSyntheticLambda1();
        outputAudioSharingRepository$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.audioManager$delegate = LazyKt__LazyJVMKt.lazy(outputAudioSharingRepository$$ExternalSyntheticLambda1);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ((BluetoothControllerImpl) bluetoothController).addCallback(anonymousClass1);
        this.stateCallback = new OplusA2dpSharingStateCallback() { // from class: com.oplus.systemui.media.output.data.OutputAudioSharingRepository$stateCallback$1
            public final void onSharingStarted(int i, int i2, int i3, BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
                boolean z = i == 0;
                boolean z2 = i3 == 2;
                this.this$0._audioSharingTemporary.setValue(Boolean.valueOf(z2));
                this.this$0._audioSharingState.setValue(Boolean.valueOf(z));
                StringBuilder sb = new StringBuilder("onSharingStarted: status = ");
                sb.append(i);
                sb.append(", errCode = ");
                RectList$$ExternalSyntheticOutline0.m(i2, i3, ", sharingType = ", ", primary = ", sb);
                sb.append(bluetoothDevice);
                sb.append(", secondary = ");
                sb.append(bluetoothDevice2);
                sb.append(" , inAudioSharing = ");
                LogUtil.i$default(LogUtil.TAG_QS, "OutputAudioSharingRepository", KeyguardLogger$$ExternalSyntheticOutline0.m(sb, z, " inAudioSharingTemporary = ", z2), null, 8);
                Executor executor3 = this.this$0.bgExecutor;
                OutputAudioSharingRepository outputAudioSharingRepository = this.this$0;
                OutputAudioSharingRepository$onSharingCallback$1 outputAudioSharingRepository$onSharingCallback$1 = new OutputAudioSharingRepository$onSharingCallback$1(1);
                outputAudioSharingRepository$onSharingCallback$1.this$0 = outputAudioSharingRepository;
                outputAudioSharingRepository$onSharingCallback$1.$result = z;
                VarHandle.storeStoreFence();
                executor3.execute(outputAudioSharingRepository$onSharingCallback$1);
                this.this$0.checkAudioSharingAvailable();
            }

            public final void onSharingStopped(int i, int i2, int i3, BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onSharingStopped: status = ", i, i2, ", errCode = ", ", sharingType = ");
                sbM.append(i3);
                sbM.append(", primary = ");
                sbM.append(bluetoothDevice);
                sbM.append(", secondary = ");
                sbM.append(bluetoothDevice2);
                LogUtil.i$default(LogUtil.TAG_QS, "OutputAudioSharingRepository", sbM.toString(), null, 8);
                this.this$0._audioSharingState.setValue(Boolean.FALSE);
                Executor executor3 = this.this$0.bgExecutor;
                OutputAudioSharingRepository outputAudioSharingRepository = this.this$0;
                OutputAudioSharingRepository$registerStateCallback$1 outputAudioSharingRepository$registerStateCallback$1 = new OutputAudioSharingRepository$registerStateCallback$1(2);
                outputAudioSharingRepository$registerStateCallback$1.this$0 = outputAudioSharingRepository;
                VarHandle.storeStoreFence();
                executor3.execute(outputAudioSharingRepository$registerStateCallback$1);
                this.this$0.checkAudioSharingAvailable();
            }
        };
        this.scannedDevices = outputBluetoothScanner.getDevices();
        OutputAudioSharingRepository$modeListener$1 outputAudioSharingRepository$modeListener$1 = new OutputAudioSharingRepository$modeListener$1();
        outputAudioSharingRepository$modeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.modeListener = outputAudioSharingRepository$modeListener$1;
    }

    public static final void access$onSharingCallback(OutputAudioSharingRepository outputAudioSharingRepository, boolean z) {
        Executor executor = outputAudioSharingRepository.mainExecutor;
        OutputAudioSharingRepository$onSharingCallback$1 outputAudioSharingRepository$onSharingCallback$1 = new OutputAudioSharingRepository$onSharingCallback$1(0);
        outputAudioSharingRepository$onSharingCallback$1.this$0 = outputAudioSharingRepository;
        outputAudioSharingRepository$onSharingCallback$1.$result = z;
        VarHandle.storeStoreFence();
        executor.execute(outputAudioSharingRepository$onSharingCallback$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioManager getAudioManager() {
        return (AudioManager) this.audioManager$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OplusA2dpSharingManager getOplusA2dpSharingManager() {
        if (this.oplusA2dpSharingManager == null) {
            this.oplusA2dpSharingManager = OplusA2dpSharingManager.getOplusA2dpSharingManager();
        }
        return this.oplusA2dpSharingManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBluetoothState(boolean z) {
        int i = 0;
        boolean z2 = this.bluetoothState != z;
        this.bluetoothState = z;
        if (!z) {
            if (z2) {
                Executor executor = this.bgExecutor;
                OutputAudioSharingRepository$registerStateCallback$1 outputAudioSharingRepository$registerStateCallback$1 = new OutputAudioSharingRepository$registerStateCallback$1(3);
                outputAudioSharingRepository$registerStateCallback$1.this$0 = this;
                VarHandle.storeStoreFence();
                executor.execute(outputAudioSharingRepository$registerStateCallback$1);
                return;
            }
            return;
        }
        if (z2 || !this.isStateCallbackRegistered) {
            Executor executor2 = this.bgExecutor;
            OutputAudioSharingRepository$registerStateCallback$1 outputAudioSharingRepository$registerStateCallback$12 = new OutputAudioSharingRepository$registerStateCallback$1(i);
            outputAudioSharingRepository$registerStateCallback$12.this$0 = this;
            VarHandle.storeStoreFence();
            executor2.execute(outputAudioSharingRepository$registerStateCallback$12);
        }
    }

    public final void addOnPhoneModeChangedListener(OplusMediaOutputSwitchingPage.OnDataChangeListener onDataChangeListener, Function0 function0) {
        if (this.isPhoneModeRegistered) {
            return;
        }
        this.listener = onDataChangeListener;
        this.isPhoneModeRegistered = true;
        getAudioManager().addOnModeChangedListener(this.bgExecutor, this.modeListener);
        Executor executor = this.bgExecutor;
        RunnableC20911 runnableC20911 = new RunnableC20911(1);
        runnableC20911.this$0 = this;
        runnableC20911.$device = function0;
        VarHandle.storeStoreFence();
        executor.execute(runnableC20911);
    }

    public final void checkAudioSharingAvailable() {
        Executor executor = this.bgExecutor;
        OutputAudioSharingRepository$registerStateCallback$1 outputAudioSharingRepository$registerStateCallback$1 = new OutputAudioSharingRepository$registerStateCallback$1(1);
        outputAudioSharingRepository$registerStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(outputAudioSharingRepository$registerStateCallback$1);
    }

    public final void clearSharingCallback(Consumer<Boolean> consumer) {
        if (consumer != null) {
            WeakReference<Consumer<Boolean>> weakReference = this.sharingCallback;
            if ((weakReference != null ? weakReference.get() : null) != consumer) {
                return;
            }
        }
        this.sharingCallback = null;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "clearSharingCallback", null, 8);
    }

    public final StateFlow getAudioSharingAvailable() {
        return this.audioSharingAvailable;
    }

    public final StateFlow getAudioSharingState() {
        return this.audioSharingState;
    }

    public final StateFlow getAudioSharingTemporary() {
        return this.audioSharingTemporary;
    }

    public final OplusMediaOutputSwitchingPage.OnDataChangeListener getListener() {
        return this.listener;
    }

    public final int getPhoneMode() {
        return this.phoneMode;
    }

    public final boolean getScanBluetoothDevice() {
        return this.scanBluetoothDevice;
    }

    public final StateFlow getScannedDevices() {
        return this.scannedDevices;
    }

    public final boolean isAudioSharingSupport() {
        return ((Boolean) this.isAudioSharingSupport$delegate.getValue()).booleanValue();
    }

    public final void removeOnPhoneModeChangedListener() {
        if (this.isPhoneModeRegistered) {
            this.isPhoneModeRegistered = false;
            this.listener = null;
            getAudioManager().removeOnModeChangedListener(this.modeListener);
        }
    }

    public final void setBluetoothConnected(boolean z) {
        if (this.isBluetoothConnected != z) {
            this.isBluetoothConnected = z;
            checkAudioSharingAvailable();
        }
    }

    public final void setListener(OplusMediaOutputSwitchingPage.OnDataChangeListener onDataChangeListener) {
        this.listener = onDataChangeListener;
    }

    public final void setScanBluetoothDevice(boolean z) {
        this.scanBluetoothDevice = z;
        this.bluetoothScanner.setScan(z);
    }

    public final void startSharing(BluetoothDevice bluetoothDevice, Consumer<Boolean> consumer) {
        this.sharingCallback = new WeakReference<>(consumer);
        Executor executor = this.bgExecutor;
        RunnableC20911 runnableC20911 = new RunnableC20911(0);
        runnableC20911.this$0 = this;
        runnableC20911.$device = bluetoothDevice;
        VarHandle.storeStoreFence();
        executor.execute(runnableC20911);
    }
}
