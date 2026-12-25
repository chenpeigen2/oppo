package com.android.systemui.bluetooth.qsdialog;

import android.content.Intent;
import android.os.Bundle;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceItemActionInteractorImpl implements DeviceItemActionInteractor {

    @Deprecated
    public static final String ACTION_BLUETOOTH_DEVICE_DETAILS = "com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS";
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String EXTRA_SHOW_FRAGMENT_ARGUMENTS = ":settings:show_fragment_args";
    private final CoroutineDispatcher backgroundDispatcher;
    private final UiEventLogger uiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractorImpl$onActionIconClick$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ DeviceItem $deviceItem;
        final /* synthetic */ Function1 $onIntent;
        int label;
        final /* synthetic */ DeviceItemActionInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DeviceItem deviceItem, DeviceItemActionInteractorImpl deviceItemActionInteractorImpl, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$deviceItem = deviceItem;
            this.this$0 = deviceItemActionInteractorImpl;
            this.$onIntent = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$deviceItem, this.this$0, this.$onIntent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CachedBluetoothDevice cachedBluetoothDevice = this.$deviceItem.getCachedBluetoothDevice();
            DeviceItem deviceItem = this.$deviceItem;
            DeviceItemActionInteractorImpl deviceItemActionInteractorImpl = this.this$0;
            Function1 function1 = this.$onIntent;
            int iOrdinal = deviceItem.getType().ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1 || iOrdinal == 2) {
                    Regex$$ExternalSyntheticBUOutline0.m(deviceItem.getType(), "Invalid device type: ");
                    return null;
                }
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
            }
            deviceItemActionInteractorImpl.uiEventLogger.log(BluetoothTileDialogUiEvent.DEVICE_GEAR_CLICKED);
            Intent intent = new Intent("com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS");
            Bundle bundle = new Bundle();
            bundle.putString("device_address", deviceItem.getCachedBluetoothDevice().getAddress());
            intent.putExtra(":settings:show_fragment_args", bundle);
            function1.invoke(intent);
            return cachedBluetoothDevice;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractorImpl$onClick$2, reason: invalid class name and case insensitive filesystem */
    final class C12422 extends SuspendLambda implements Function2 {
        final /* synthetic */ DeviceItem $deviceItem;
        int label;
        final /* synthetic */ DeviceItemActionInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12422(DeviceItem deviceItem, DeviceItemActionInteractorImpl deviceItemActionInteractorImpl, Continuation continuation) {
            super(2, continuation);
            this.$deviceItem = deviceItem;
            this.this$0 = deviceItemActionInteractorImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C12422(this.$deviceItem, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12422) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CachedBluetoothDevice cachedBluetoothDevice = this.$deviceItem.getCachedBluetoothDevice();
            DeviceItem deviceItem = this.$deviceItem;
            DeviceItemActionInteractorImpl deviceItemActionInteractorImpl = this.this$0;
            int iOrdinal = deviceItem.getType().ordinal();
            if (iOrdinal == 0) {
                cachedBluetoothDevice.disconnect();
                deviceItemActionInteractorImpl.uiEventLogger.log(BluetoothTileDialogUiEvent.ACTIVE_DEVICE_DISCONNECT);
                return cachedBluetoothDevice;
            }
            if (iOrdinal != 1 && iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal == 4) {
                        cachedBluetoothDevice.disconnect();
                        deviceItemActionInteractorImpl.uiEventLogger.log(BluetoothTileDialogUiEvent.CONNECTED_OTHER_DEVICE_DISCONNECT);
                        return cachedBluetoothDevice;
                    }
                    if (iOrdinal != 5) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    cachedBluetoothDevice.connect$1();
                    deviceItemActionInteractorImpl.uiEventLogger.log(BluetoothTileDialogUiEvent.SAVED_DEVICE_CONNECT);
                    return cachedBluetoothDevice;
                }
                cachedBluetoothDevice.setActive();
                deviceItemActionInteractorImpl.uiEventLogger.log(BluetoothTileDialogUiEvent.CONNECTED_DEVICE_SET_ACTIVE);
            }
            return cachedBluetoothDevice;
        }
    }

    public DeviceItemActionInteractorImpl(CoroutineDispatcher coroutineDispatcher, UiEventLogger uiEventLogger) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.uiEventLogger = uiEventLogger;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor
    public Object onActionIconClick(DeviceItem deviceItem, Function1 function1, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(deviceItem, this, function1, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor
    public Object onClick(DeviceItem deviceItem, SystemUIDialog systemUIDialog, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C12422(deviceItem, this, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
