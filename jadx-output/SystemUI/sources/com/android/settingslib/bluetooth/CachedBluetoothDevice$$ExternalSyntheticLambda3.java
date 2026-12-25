package com.android.settingslib.bluetooth;

import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CachedBluetoothDevice$$ExternalSyntheticLambda3 implements Callable {
    public /* synthetic */ CachedBluetoothDevice f$0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        CachedBluetoothDevice cachedBluetoothDevice = this.f$0;
        if (BluetoothUtils.isAdvancedDetailsHeader(cachedBluetoothDevice.mDevice)) {
            String stringMetaData = BluetoothUtils.getStringMetaData(cachedBluetoothDevice.getDevice(), 5);
            Uri uri = stringMetaData == null ? null : Uri.parse(stringMetaData);
            if (uri != null && cachedBluetoothDevice.mDrawableCache.get(uri.toString()) == null) {
                cachedBluetoothDevice.mDrawableCache.put(uri.toString(), (BitmapDrawable) BluetoothUtils.getBtDrawableWithDescription(cachedBluetoothDevice.mContext, cachedBluetoothDevice).first);
            }
        }
        return null;
    }
}
