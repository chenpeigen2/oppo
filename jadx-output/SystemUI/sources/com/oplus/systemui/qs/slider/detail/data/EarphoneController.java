package com.oplus.systemui.qs.slider.detail.data;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.TileHandlerThread;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EarphoneController {
    public static final String ACTION = "com.oplus.melody.ACTION_FUN_PAGE";
    public static final String ACTIVITY_ID = "activity_id";
    public static final String ACTIVITY_ID_NOISE = "ear_detail";
    public static final String ACTIVITY_ID_SPATIAL = "spatial";
    public static final String COLUMN_ADDRESS = "address";
    public static final String COLUMN_EAR_LEFT = "ear_left";
    public static final String COLUMN_EAR_RIGHT = "ear_right";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_SUPPORTS = "supports";
    public static final String COLUMN_TYPE = "type";
    public static final Companion Companion = new Companion();
    public static final String DEVICE_ID = "device_id";
    public static final String DEVICE_NAME = "device_name";
    public static final String METHOD_NOISE = "melody_method_noise_reduction";
    public static final String METHOD_SPATIAL = "melody_method_spatial";
    public static final String METHOD_WEAR = "melody_method_control_wear";
    public static final String NOISE = "noise";
    public static final String SPATIAL = "spatial";
    public static final String TAG = "EarphoneController";
    public static final String URI_ACTIVE_DEVICE = "content://com.oplus.melody.provider.EarphoneControlProvider/melody_method_active_device";
    public static final String URI_EARPHONE = "content://com.oplus.melody.provider.EarphoneControlProvider";
    public static final String URI_NOISE = "content://com.oplus.melody.provider.EarphoneControlProvider/melody_method_noise_reduction";
    public static final String URI_SPATIAL = "content://com.oplus.melody.provider.EarphoneControlProvider/melody_method_spatial";
    public static final String URI_WEAR = "content://com.oplus.melody.provider.EarphoneControlProvider/melody_method_control_wear";
    private final MutableStateFlow _earState;
    private ActiveDevice activeDevice;
    private final LogBuffer buffer;
    private final Set<Callback> callbacks;
    private final EarphoneController$contentObserver$1 contentObserver;
    private final Context context;
    private final StateFlow earState;
    private final Handler handler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ActiveDevice {
        private final String address;
        private final String name;
        private final Map<String, List<Integer>> supportType;

        public ActiveDevice(String str, String str2, Map<String, List<Integer>> map) {
            this.name = str;
            this.address = str2;
            this.supportType = map;
        }

        public final String component1() {
            return this.name;
        }

        public final String component2() {
            return this.address;
        }

        public final Map<String, List<Integer>> component3() {
            return this.supportType;
        }

        public final ActiveDevice copy(String str, String str2, Map<String, List<Integer>> map) {
            return new ActiveDevice(str, str2, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!ActiveDevice.class.equals(obj != null ? obj.getClass() : null)) {
                return false;
            }
            ActiveDevice activeDevice = (ActiveDevice) obj;
            return Intrinsics.areEqual(this.name, activeDevice.name) && Intrinsics.areEqual(this.address, activeDevice.address);
        }

        public final String getAddress() {
            return this.address;
        }

        public final String getName() {
            return this.name;
        }

        public final Map<String, List<Integer>> getSupportType() {
            return this.supportType;
        }

        public final int hashCode() {
            return this.address.hashCode() + (this.name.hashCode() * 31);
        }

        public String toString() {
            String str = this.name;
            String str2 = this.address;
            Map<String, List<Integer>> map = this.supportType;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ActiveDevice(name=", str, ", address=", str2, ", supportType=");
            sbM.append(map);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        void onActiveDeviceChanged();

        default void onNoiseReductionTypeChanged() {
        }

        default void onSpatialAudioTypeChanged() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [com.oplus.systemui.qs.slider.detail.data.EarphoneController$contentObserver$1] */
    public EarphoneController(Context context, LogBuffer logBuffer) {
        this.context = context;
        this.buffer = logBuffer;
        final Handler handler = new Handler(TileHandlerThread.Companion.getInstance().getLooper());
        this.handler = handler;
        this.callbacks = new LinkedHashSet();
        this.contentObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.qs.slider.detail.data.EarphoneController$contentObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri, int i) {
                super.onChange(z, uri, i);
                EarphoneController earphoneController = this.this$0;
                int i2 = 65280 & i;
                if (i2 == 768) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        KeyguardService$$ExternalSyntheticOutline0.m(i, "onChange: ssp flags = ", "EarphoneController-->", "SystemUi--QuickSettings");
                    }
                    this.this$0.refreshActiveDevice();
                    this.this$0.refreshSupportType();
                    this.this$0.refreshWearState();
                    for (EarphoneController.Callback callback : this.this$0.callbacks) {
                        callback.onSpatialAudioTypeChanged();
                        callback.onNoiseReductionTypeChanged();
                    }
                    return;
                }
                if (i2 == 256) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        KeyguardService$$ExternalSyntheticOutline0.m(i, "onChange: onSpatialAudioTypeChanged flags = ", "EarphoneController-->", "SystemUi--QuickSettings");
                    }
                    Iterator it = this.this$0.callbacks.iterator();
                    while (it.hasNext()) {
                        ((EarphoneController.Callback) it.next()).onSpatialAudioTypeChanged();
                    }
                    return;
                }
                if (i2 == 512) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        KeyguardService$$ExternalSyntheticOutline0.m(i, "onChange: onNoiseReductionTypeChanged flags = ", "EarphoneController-->", "SystemUi--QuickSettings");
                    }
                    Iterator it2 = this.this$0.callbacks.iterator();
                    while (it2.hasNext()) {
                        ((EarphoneController.Callback) it2.next()).onNoiseReductionTypeChanged();
                    }
                    return;
                }
                if (i2 == 1280) {
                    int i3 = 0;
                    int i4 = (i2 != 1280 || (i & 16) == 0) ? 0 : 2;
                    if (i2 == 1280 && (i & 1) == 1) {
                        i3 = 1;
                    }
                    earphoneController._earState.setValue(Integer.valueOf(i4 | i3));
                    EarphoneController earphoneController2 = this.this$0;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                        Object value = earphoneController2.getEarState().getValue();
                        StringBuilder sb = new StringBuilder("onChange: wearChanged flats = ");
                        sb.append(i);
                        sb.append(", ");
                        sb.append(value);
                        sb.append(" ");
                        Log.d("SystemUi--QuickSettings", NotificationPanelViewController$$ExternalSyntheticOutline0.m(i4, i3, " ", "EarphoneController-->", sb));
                    }
                }
            }
        };
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this._earState = MutableStateFlow;
        this.earState = FlowKt.asStateFlow(MutableStateFlow);
    }

    private final void setActiveDevice(ActiveDevice activeDevice) {
        if (Intrinsics.areEqual(this.activeDevice, activeDevice)) {
            return;
        }
        observeWearState(this.activeDevice, 0);
        if (activeDevice != null) {
            observeWearState(activeDevice, 1);
        }
        this.activeDevice = activeDevice;
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((Callback) it.next()).onActiveDeviceChanged();
        }
    }

    public final ActiveDevice getActiveDevice() {
        return this.activeDevice;
    }

    public final StateFlow getEarState() {
        return this.earState;
    }

    public final int getNoiseReductionMode(String str) {
        return getType(1, str, URI_NOISE, NOISE);
    }

    public final int getSpatialAudioType(String str) {
        return getType(0, str, URI_SPATIAL, "spatial");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fb  */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getType(int r15, java.lang.String r16, java.lang.String r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.slider.detail.data.EarphoneController.getType(int, java.lang.String, java.lang.String, java.lang.String):int");
    }

    public final void observeWearState(ActiveDevice activeDevice, int i) {
        Object objM10817constructorimpl;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "observeWearState: type = ", "EarphoneController-->", "SystemUi--QuickSettings");
        }
        if (activeDevice == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Bundle bundle = new Bundle();
            bundle.putString(COLUMN_NAME, activeDevice.getName());
            bundle.putString(COLUMN_ADDRESS, activeDevice.getAddress());
            bundle.putInt("type", i);
            objM10817constructorimpl = Result.m10817constructorimpl(this.context.getContentResolver().call(Uri.parse(URI_EARPHONE), METHOD_WEAR, (String) null, bundle));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("observeWearState: e = ", thM10818exceptionOrNullimpl), null, 8);
        }
        Binder.restoreCallingIdentity(jClearCallingIdentity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012a  */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refreshActiveDevice() {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.slider.detail.data.EarphoneController.refreshActiveDevice():void");
    }

    public final void refreshSupportType() {
        String address;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "EarphoneController-->refreshSupportType: ");
        }
        ActiveDevice activeDevice = this.activeDevice;
        if (activeDevice == null || (address = activeDevice.getAddress()) == null) {
            return;
        }
        getSpatialAudioType(address);
        getNoiseReductionMode(address);
    }

    public final void refreshWearState() {
        Object objM10817constructorimpl;
        ActiveDevice activeDevice = this.activeDevice;
        if (activeDevice == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Cursor cursorQuery = this.context.getContentResolver().query(Uri.parse(URI_WEAR), null, COLUMN_ADDRESS, new String[]{activeDevice.getAddress()}, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        int columnIndex = cursorQuery.getColumnIndex(COLUMN_EAR_LEFT);
                        Integer numValueOf = cursorQuery.isNull(columnIndex) ? null : Integer.valueOf(cursorQuery.getInt(columnIndex));
                        int i = 1;
                        boolean z = numValueOf != null && numValueOf.intValue() == 1;
                        int columnIndex2 = cursorQuery.getColumnIndex(COLUMN_EAR_RIGHT);
                        Integer numValueOf2 = cursorQuery.isNull(columnIndex2) ? null : Integer.valueOf(cursorQuery.getInt(columnIndex2));
                        if (numValueOf2 == null || numValueOf2.intValue() != 1) {
                            i = 0;
                        }
                        int i2 = z ? 2 : 0;
                        this._earState.setValue(Integer.valueOf(i2 | i));
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                            Log.d("SystemUi--QuickSettings", "EarphoneController-->".concat("refreshWearState: earState = " + this.earState.getValue() + " " + i2 + " " + i));
                        }
                    }
                    CloseableKt.closeFinally(cursorQuery, null);
                } finally {
                }
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "EarphoneController-->refreshWearState: cursor = null");
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("refreshWearState: e = ", thM10818exceptionOrNullimpl), null, 8);
        }
        Binder.restoreCallingIdentity(jClearCallingIdentity);
    }

    public final void registerCallback(Callback callback) {
        Object objM10817constructorimpl;
        boolean zIsEmpty = this.callbacks.isEmpty();
        this.callbacks.add(callback);
        if (zIsEmpty) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "EarphoneController-->registerCallback: ");
            }
            try {
                this.context.getContentResolver().registerContentObserver(Uri.parse(URI_EARPHONE), false, this.contentObserver);
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                LogUtil.w$default(LogUtil.TAG_QS, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("registerCallback: error = ", thM10818exceptionOrNullimpl), null, 8);
            }
        }
    }

    public final void setNoiseReductionMode(ActiveDevice activeDevice, int i) {
        setType(activeDevice, i, METHOD_NOISE);
    }

    public final void setSpatialAudioType(ActiveDevice activeDevice, int i) {
        setType(activeDevice, i, METHOD_SPATIAL);
    }

    public final void setType(ActiveDevice activeDevice, int i, String str) {
        Object objM10817constructorimpl;
        if (activeDevice == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Bundle bundle = new Bundle();
            bundle.putString(COLUMN_NAME, activeDevice.getName());
            bundle.putString(COLUMN_ADDRESS, activeDevice.getAddress());
            bundle.putInt("type", i);
            ContentResolver contentResolver = this.context.getContentResolver();
            if (contentResolver != null) {
                contentResolver.call(Uri.parse(URI_EARPHONE), str, (String) null, bundle);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "EarphoneController-->".concat("setType: method = " + str + ", type = " + i));
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.w$default(LogUtil.TAG_QS, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("setType: e = ", thM10818exceptionOrNullimpl), null, 8);
        }
        Binder.restoreCallingIdentity(jClearCallingIdentity);
    }

    public final void unregisterCallback(Callback callback) {
        Object objM10817constructorimpl;
        this.callbacks.remove(callback);
        if (this.callbacks.isEmpty()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "EarphoneController-->unregisterCallback: ");
            }
            try {
                this.context.getContentResolver().unregisterContentObserver(this.contentObserver);
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                LogUtil.w$default(LogUtil.TAG_QS, TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("unregisterCallback: error = ", thM10818exceptionOrNullimpl), null, 8);
            }
            setActiveDevice(null);
        }
    }
}
