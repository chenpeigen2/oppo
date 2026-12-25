package com.oplus.systemui.media.output.data;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DefaultOutputBluetoothDeviceIconProvider implements IOutputBluetoothDeviceIconProvider {
    @Override // com.oplus.systemui.media.output.data.IOutputBluetoothDeviceIconProvider
    public Drawable getDeviceIcon(Context context, BluetoothWrapper bluetoothWrapper) {
        return AppCompatResources.getDrawable(context, R.drawable.oplus_media_output_device_icon_default);
    }
}
