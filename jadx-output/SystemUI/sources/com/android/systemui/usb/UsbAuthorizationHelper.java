package com.android.systemui.usb;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.hardware.usb.IUsbManager;
import android.hardware.usb.UsbDevice;
import android.os.Build;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.android.internal.app.AlertController;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.util.settings.GlobalSettings;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.function.BiConsumer;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UsbAuthorizationHelper {
    public static final Companion Companion = new Companion();
    public static final String EXTRA_UNTRUSTED = "untrusted";
    private final BroadcastDispatcher broadcastDispatcher;
    private UsbDetachReceiver detachReceiver;
    private final String hostDeviceName;
    private String lastMessageText;
    private final Activity parentActivity;
    private final ArrayMap<String, UsbDevice> pendingDevices = new ArrayMap<>();
    private final Resources resources;
    public boolean responseSent;
    private final GlobalSettings settings;
    public boolean untrusted;
    private final AlertUpdater updater;
    private final IUsbManager usbService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        UsbAuthorizationHelper create(AlertUpdater alertUpdater, Activity activity);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UsbDetachReceiver extends BroadcastReceiver {
        public UsbDetachReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            UsbAuthorizationHelper.this.handleDetachBroadcasts(intent);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.usb.UsbAuthorizationHelper$sendResponse$1, reason: invalid class name */
    public final class AnonymousClass1 implements BiConsumer {
        public /* synthetic */ int $status;
        public /* synthetic */ UsbAuthorizationHelper this$0;

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            UsbDevice usbDevice = (UsbDevice) obj2;
            UsbAuthorizationHelper usbAuthorizationHelper = this.this$0;
            usbDevice.getClass();
            UsbAuthorizationHelper.access$setAuthorizationResponse(usbAuthorizationHelper, usbDevice, this.$status);
        }
    }

    public UsbAuthorizationHelper(Resources resources, IUsbManager iUsbManager, GlobalSettings globalSettings, BroadcastDispatcher broadcastDispatcher, AlertUpdater alertUpdater, Activity activity) {
        this.resources = resources;
        this.usbService = iUsbManager;
        this.settings = globalSettings;
        this.broadcastDispatcher = broadcastDispatcher;
        this.updater = alertUpdater;
        this.parentActivity = activity;
        String string = globalSettings.getString(EarphoneController.DEVICE_NAME);
        this.hostDeviceName = string == null ? Build.MODEL : string;
    }

    public static final void access$setAuthorizationResponse(UsbAuthorizationHelper usbAuthorizationHelper, UsbDevice usbDevice, int i) {
        Log.d("UsbAuthorizationHelper", "Sending response for " + usbDevice.getDeviceName() + " = " + i);
        try {
            IUsbManager iUsbManager = usbAuthorizationHelper.usbService;
            if (iUsbManager != null) {
                iUsbManager.setAuthorizationResponse(usbDevice, i, true);
            }
        } catch (RemoteException e) {
            Log.e("UsbAuthorizationHelper", "IUsbService connection failed", e);
        }
    }

    public final void complete() {
        if (!this.responseSent) {
            sendResponse(0);
        }
        UsbDetachReceiver usbDetachReceiver = this.detachReceiver;
        if (usbDetachReceiver != null) {
            this.broadcastDispatcher.unregisterReceiver(usbDetachReceiver);
            this.detachReceiver = null;
        }
    }

    public final String getLastMessageText() {
        return this.lastMessageText;
    }

    public final String getProductNameString(UsbDevice usbDevice) {
        String productName = usbDevice.getProductName();
        return (productName == null || StringsKt__StringsKt.isBlank(productName)) ? this.resources.getString(R.string.usb_authorization_unknown_device, Integer.valueOf(usbDevice.getVendorId()), Integer.valueOf(usbDevice.getProductId())) : productName;
    }

    public final void handleDetachBroadcasts(Intent intent) {
        UsbDevice usbDevice;
        if (!"android.hardware.usb.action.USB_DEVICE_DETACHED".equals(intent.getAction()) || (usbDevice = (UsbDevice) intent.getParcelableExtra("device", UsbDevice.class)) == null || this.pendingDevices.remove(usbDevice.getDeviceName()) == null) {
            return;
        }
        Log.d("UsbAuthorizationHelper", "Detach device: " + usbDevice.getDeviceName() + ", remaining = " + this.pendingDevices.size());
        if (this.pendingDevices.size() > 0) {
            ((UsbAuthorizationActivity) this.updater).updateAlert();
        } else {
            this.parentActivity.finish();
        }
    }

    public final void newDeviceIntent(Intent intent) {
        UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device", UsbDevice.class);
        if (usbDevice == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Device missing from intent");
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra(EXTRA_UNTRUSTED, false);
        this.untrusted = this.untrusted || booleanExtra;
        this.pendingDevices.put(usbDevice.getDeviceName(), usbDevice);
        if (this.detachReceiver == null) {
            UsbDetachReceiver usbDetachReceiver = new UsbDetachReceiver();
            this.detachReceiver = usbDetachReceiver;
            BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, usbDetachReceiver, new IntentFilter("android.hardware.usb.action.USB_DEVICE_DETACHED"), null, null, 0, 60);
        }
        Log.d("UsbAuthorizationHelper", "New device added: " + usbDevice.getDeviceName() + ", untrusted = " + booleanExtra);
    }

    public final void sendResponse(int i) {
        ArrayMap<String, UsbDevice> arrayMap = this.pendingDevices;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$status = i;
        VarHandle.storeStoreFence();
        arrayMap.forEach(anonymousClass1);
        this.responseSent = true;
    }

    public final void setAlertParams(AlertController.AlertParams alertParams, DialogInterface.OnClickListener onClickListener) {
        String string;
        View viewInflate = LayoutInflater.from(this.parentActivity).inflate(R.layout.usb_auth_dialog_content, (ViewGroup) null);
        boolean z = this.untrusted;
        ArrayMap<String, UsbDevice> arrayMap = this.pendingDevices;
        if (z) {
            int size = arrayMap.size();
            Resources resources = this.resources;
            string = size > 1 ? resources.getString(R.string.usb_authorization_message_multi_untrusted, this.hostDeviceName) : resources.getString(R.string.usb_authorization_message_untrusted, this.hostDeviceName);
        } else {
            int size2 = arrayMap.size();
            Resources resources2 = this.resources;
            string = size2 > 1 ? resources2.getString(R.string.usb_authorization_message_multi, this.hostDeviceName) : resources2.getString(R.string.usb_authorization_message, this.hostDeviceName);
        }
        this.lastMessageText = string;
        ((TextView) viewInflate.findViewById(R.id.message)).setText(this.lastMessageText);
        ListView listView = (ListView) viewInflate.findViewById(R.id.device_list);
        Activity activity = this.parentActivity;
        Collection<UsbDevice> collectionValues = this.pendingDevices.values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        for (UsbDevice usbDevice : collectionValues) {
            usbDevice.getClass();
            arrayList.add(getProductNameString(usbDevice));
        }
        listView.setAdapter((ListAdapter) new ArrayAdapter(activity, android.R.layout.simple_list_item_1, arrayList.toArray(new String[0])));
        listView.setChoiceMode(0);
        setListViewHeight(listView);
        alertParams.mView = viewInflate;
        alertParams.mIconId = android.R.drawable.textfield_multiline_disabled_holo_dark;
        alertParams.mTitle = this.resources.getString(this.pendingDevices.size() > 1 ? R.string.usb_authorization_title_multi : R.string.usb_authorization_title);
        alertParams.mPositiveButtonText = this.resources.getString(R.string.usb_authorization_allow);
        alertParams.mNegativeButtonText = this.resources.getString(R.string.usb_authorization_deny);
        alertParams.mPositiveButtonListener = onClickListener;
        alertParams.mNegativeButtonListener = onClickListener;
    }

    public final void setLastMessageText(String str) {
        this.lastMessageText = str;
    }

    public final void setListViewHeight(ListView listView) {
        int i = (int) (48.0f * this.resources.getDisplayMetrics().density);
        int paddingBottom = listView.getPaddingBottom() + listView.getPaddingTop();
        int size = this.pendingDevices.size() <= 3 ? this.pendingDevices.size() : 3;
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = (size * i) + paddingBottom;
        listView.setLayoutParams(layoutParams);
    }
}
