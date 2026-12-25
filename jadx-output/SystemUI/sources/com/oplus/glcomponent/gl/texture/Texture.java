package com.oplus.glcomponent.gl.texture;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.oplus.glcomponent.gl.texture.texturedata.BitmapTextureData;
import com.oplus.glcomponent.gl.texture.texturedata.FileTextureData;
import com.oplus.glcomponent.gl.texture.texturedata.TextureData;
import com.oplus.glcomponent.utils.GLTool;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Texture extends GLTexture {
    private TextureData mData;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum TextureFilter {
        Nearest(9728),
        Linear(9729),
        MipMap(9987),
        MipMapNearestNearest(9984),
        MipMapLinearNearest(9985),
        MipMapNearestLinear(9986),
        MipMapLinearLinear(9987);

        private final int gLEnum;

        TextureFilter(int i) {
            this.gLEnum = i;
        }

        public final int getGLEnum() {
            return this.gLEnum;
        }

        public final boolean isMipMap() {
            int i = this.gLEnum;
            return (i == 9728 || i == 9729) ? false : true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum TextureWrap {
        MirroredRepeat(33648),
        ClampToEdge(33071),
        Repeat(10497);

        private final int gLEnum;

        TextureWrap(int i) {
            this.gLEnum = i;
        }

        public final int getGLEnum() {
            return this.gLEnum;
        }
    }

    public Texture(TextureData textureData) {
        this(3553, GLTool.INSTANCE.glGenTexture(), textureData);
    }

    private final void load(TextureData textureData) {
        this.mData = textureData;
        if (textureData != null && !textureData.isPrepared()) {
            textureData.prepare();
        }
        bind();
        GLTexture.uploadImageData(3553, textureData);
        unsafeSetFilter(getMMinFilter(), getMMagFilter(), true);
        unsafeSetWrap(getMUWrap(), getMVWrap(), true);
        GLES20.glBindTexture(getMTarget(), 0);
    }

    @Override // com.oplus.glcomponent.gl.texture.GLTexture, com.oplus.glcomponent.gl.utils.Disposable
    public void dispose() {
        TextureData textureData = this.mData;
        if (textureData != null) {
            textureData.dispose();
        }
        delete();
    }

    public final void draw(Bitmap bitmap, int i, int i2) {
        bind();
        GLUtils.texSubImage2D(getMTarget(), 0, i, i2, bitmap);
    }

    @Override // com.oplus.glcomponent.gl.texture.GLTexture
    public int getDepth() {
        return 0;
    }

    @Override // com.oplus.glcomponent.gl.texture.GLTexture
    public int getHeight() {
        TextureData textureData = this.mData;
        if (textureData == null) {
            return 0;
        }
        return textureData.getHeight();
    }

    public final TextureData getTextureData() {
        return this.mData;
    }

    @Override // com.oplus.glcomponent.gl.texture.GLTexture
    public int getWidth() {
        TextureData textureData = this.mData;
        if (textureData == null) {
            return 0;
        }
        return textureData.getWidth();
    }

    @Override // com.oplus.glcomponent.gl.texture.GLTexture
    public void reload() {
        setHandle(GLTool.INSTANCE.glGenTexture());
        load(this.mData);
    }

    public String toString() {
        TextureData textureData = this.mData;
        return textureData instanceof FileTextureData ? String.valueOf(textureData) : super.toString();
    }

    public Texture(int i, int i2, TextureData textureData) {
        super(i, i2);
        load(textureData);
    }

    public /* synthetic */ Texture(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }

    public Texture(String str, boolean z) {
        this(TextureData.Factory.INSTANCE.loadFromFile(str, z));
    }

    public Texture(Bitmap bitmap) {
        this(new BitmapTextureData(bitmap, false, false));
    }

    public Texture(Bitmap bitmap, boolean z) {
        this(new BitmapTextureData(bitmap, z, false));
    }

    public Texture(String str) {
        this(str, false, 2, null);
    }

    public Texture(int i, TextureData textureData) {
        this(i, GLTool.INSTANCE.glGenTexture(), textureData);
    }
}
