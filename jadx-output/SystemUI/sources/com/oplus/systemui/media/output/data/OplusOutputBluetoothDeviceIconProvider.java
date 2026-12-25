package com.oplus.systemui.media.output.data;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusOutputBluetoothDeviceIconProvider implements IOutputBluetoothDeviceIconProvider {
    private static final String ADDRESS = "address";
    public static final String AUTHORITIES = "content://com.oplus.melody.providers.MelodyProvider";
    public static final String CONTROL_RESOURCE = "control_resource";
    public static final Companion Companion = new Companion();
    private static final String KEY_URI = "uri";
    private static final String METHOD = "pick_equipment_image";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.oplus.systemui.media.output.data.IOutputBluetoothDeviceIconProvider
    public Drawable getDeviceIcon(Context context, BluetoothWrapper bluetoothWrapper) {
        Object objM10817constructorimpl;
        Uri uri;
        try {
            Bundle bundle = new Bundle();
            bundle.putString("address", bluetoothWrapper.getDevice().getAddress());
            ContentResolver contentResolver = context.getContentResolver();
            Bundle bundleCall = contentResolver.call(Uri.parse(AUTHORITIES), METHOD, (String) null, bundle);
            String string = bundleCall != null ? bundleCall.getString(KEY_URI) : null;
            Drawable drawableDecodeDrawable = (string == null || (uri = Uri.parse(string)) == null) ? null : ImageDecoder.decodeDrawable(ImageDecoder.createSource(contentResolver, uri, context.getResources()), OplusOutputBluetoothDeviceIconProvider$getDeviceIcon$drawable$1$drawable$1$1.INSTANCE);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OutputBluetoothDeviceIconProvider-->".concat("getDeviceIcon: iconUri = " + string + ", drawable = " + drawableDecodeDrawable));
            }
            objM10817constructorimpl = Result.m10817constructorimpl(drawableDecodeDrawable);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.i$default(LogUtil.TAG_QS, "OutputBluetoothDeviceIconProvider", RowInflaterTask$$ExternalSyntheticOutline0.m("getDeviceIcon: error = ", thM10818exceptionOrNullimpl), null, 8);
        }
        return (Drawable) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
    }
}
