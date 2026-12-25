package com.oplus.systemui.media.output.data;

import android.content.Context;
import android.database.ContentObserver;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OutputBluetoothDeviceIconController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OutputBluetoothDeviceIconController";
    private final MutableSharedFlow _deviceBitmap;
    private final CoroutineScope bgScope;
    private final Context context;
    private final SharedFlow deviceBitmap;
    private final Lazy deviceIconProviders$delegate = LazyKt__LazyJVMKt.lazy(new OutputBluetoothDeviceIconController$$ExternalSyntheticLambda0());
    private final Handler handler;
    private final OutputBluetoothDeviceIconController$oplusObserver$1 oplusObserver;
    private final ConcurrentHashMap<String, BluetoothWrapper> pendingOplusDevice;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.output.data.OutputBluetoothDeviceIconController$getDeviceIcon$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ BluetoothWrapper $device;
        public /* synthetic */ OutputBluetoothDeviceIconController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.onDeviceIconGet(this.this$0.getDeviceIconInternal(0, this.$device), this.$device);
        }
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [com.oplus.systemui.media.output.data.OutputBluetoothDeviceIconController$oplusObserver$1] */
    public OutputBluetoothDeviceIconController(Context context, CoroutineScope coroutineScope) {
        this.context = context;
        this.bgScope = coroutineScope;
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2);
        this._deviceBitmap = mutableSharedFlowMutableSharedFlow$default;
        this.deviceBitmap = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.pendingOplusDevice = new ConcurrentHashMap<>();
        final Handler handler = new Handler(Looper.getMainLooper());
        this.handler = handler;
        this.oplusObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.media.output.data.OutputBluetoothDeviceIconController$oplusObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                BuildersKt.launch$default(this.this$0.bgScope, null, null, new OutputBluetoothDeviceIconController$oplusObserver$1$onChange$1(this.this$0, null), 3);
            }
        };
    }

    private final Map<Integer, IOutputBluetoothDeviceIconProvider> getDeviceIconProviders() {
        return (Map) this.deviceIconProviders$delegate.getValue();
    }

    public final SharedFlow getDeviceBitmap() {
        return this.deviceBitmap;
    }

    public final void getDeviceIcon(BluetoothWrapper bluetoothWrapper) {
        int type = bluetoothWrapper.getType();
        Drawable deviceIconInternal = getDeviceIconInternal(type, bluetoothWrapper);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OutputBluetoothDeviceIconController-->".concat("getDeviceIcon: type = " + type + ", drawable = " + deviceIconInternal));
        }
        if (deviceIconInternal != null) {
            onDeviceIconGet(deviceIconInternal, bluetoothWrapper);
            return;
        }
        if (type == 1) {
            this.pendingOplusDevice.put(bluetoothWrapper.getDevice().getAddress(), bluetoothWrapper);
        }
        Handler handler = this.handler;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$device = bluetoothWrapper;
        VarHandle.storeStoreFence();
        handler.postDelayed(anonymousClass2, 6000L);
    }

    public final Drawable getDeviceIconInternal(int i, BluetoothWrapper bluetoothWrapper) {
        IOutputBluetoothDeviceIconProvider iOutputBluetoothDeviceIconProvider = getDeviceIconProviders().get(Integer.valueOf(i));
        if (iOutputBluetoothDeviceIconProvider != null) {
            return iOutputBluetoothDeviceIconProvider.getDeviceIcon(this.context, bluetoothWrapper);
        }
        return null;
    }

    public final void onDeviceIconGet(Drawable drawable, BluetoothWrapper bluetoothWrapper) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OutputBluetoothDeviceIconController-->".concat("onDeviceIconGet: type = " + bluetoothWrapper.getType() + ", device = " + bluetoothWrapper.getDevice()));
        }
        String address = bluetoothWrapper.getDevice().getAddress();
        bluetoothWrapper.setIcon(drawable);
        this._deviceBitmap.tryEmit(bluetoothWrapper);
        this.pendingOplusDevice.remove(address, bluetoothWrapper);
    }

    public final void release() {
        this.pendingOplusDevice.clear();
        try {
            this.context.getContentResolver().unregisterContentObserver(this.oplusObserver);
            Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void startObserver() {
        try {
            this.context.getContentResolver().registerContentObserver(Uri.parse(OplusOutputBluetoothDeviceIconProvider.AUTHORITIES).buildUpon().appendPath(OplusOutputBluetoothDeviceIconProvider.CONTROL_RESOURCE).build(), true, this.oplusObserver);
            Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
    }
}
