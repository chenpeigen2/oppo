package com.oplus.glcomponent.gl.texture.texturedata;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import com.oplus.glcomponent.gl.texture.texturedata.TextureData;
import com.oplus.glcomponent.utils.Debugger;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HwBufferTextureData implements TextureData {
    private final HardwareBuffer hwBuffer;

    public HwBufferTextureData(HardwareBuffer hardwareBuffer) {
        this.hwBuffer = hardwareBuffer;
    }

    private final native void nativeDispose();

    private final native boolean nativeTexImage2D(HardwareBuffer hardwareBuffer);

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public Bitmap consumeBitmap() {
        return null;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public void consumeCustomData(int i) {
        if (nativeTexImage2D(this.hwBuffer)) {
            return;
        }
        a$$ExternalSyntheticBUOutline0.m(Intrinsics.stringPlus(Debugger.INSTANCE.checkGlError(), "tex image data error: "));
    }

    @Override // com.oplus.glcomponent.gl.utils.Disposable
    public void dispose() {
        if (!this.hwBuffer.isClosed()) {
            this.hwBuffer.close();
        }
        nativeDispose();
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public boolean disposeBitmap() {
        return false;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public int getHeight() {
        return this.hwBuffer.getHeight();
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public TextureData.TextureDataType getType() {
        return TextureData.TextureDataType.CUSTOM;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public int getWidth() {
        return this.hwBuffer.getWidth();
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public boolean isPrepared() {
        return true;
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public void prepare() {
    }

    @Override // com.oplus.glcomponent.gl.texture.texturedata.TextureData
    public boolean useMipMaps() {
        return false;
    }
}
