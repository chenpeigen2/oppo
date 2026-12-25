package com.oplus.systemui.media.output.data;

import android.graphics.ImageDecoder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AppleOutputBluetoothDeviceIconProvider$getDeviceIcon$drawable$1$drawable$1$1 implements ImageDecoder.OnHeaderDecodedListener {
    public static final AppleOutputBluetoothDeviceIconProvider$getDeviceIcon$drawable$1$drawable$1$1 INSTANCE = new AppleOutputBluetoothDeviceIconProvider$getDeviceIcon$drawable$1$drawable$1$1();

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        imageDecoder.setAllocator(1);
    }
}
