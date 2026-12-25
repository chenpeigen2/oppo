package com.oplus.glcomponent.gl.framebuffer;

import android.opengl.GLES30;
import com.oplus.glcomponent.gl.data.PixelFormat;
import com.oplus.glcomponent.gl.texture.GLTexture;
import com.oplus.glcomponent.gl.texture.Texture;
import com.oplus.glcomponent.gl.texture.texturedata.TextureData;
import com.oplus.glcomponent.gl.utils.Disposable;
import com.oplus.glcomponent.utils.Debugger;
import com.oplus.glcomponent.utils.GLTool;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FrameBuffer implements Disposable {
    public static final Companion Companion = new Companion(null);
    private static final int DEFAULT_FBO_HANDLE = 0;
    private static final String TAG = "FrameBuffer";
    private GLFrameBufferBuilder mBufferBuilder;
    private int mDepthBufferHandle;
    private int mDepthStencilPackedBufferHandle;
    private int mFBOHandle;
    private boolean mHasDepthStencilPackedBuffer;
    private boolean mIsMRT;
    private int mStencilBufferHandle;
    private ArrayList<Texture> mTextureAttachments;

    public FrameBuffer(PixelFormat pixelFormat, int i, int i2, boolean z, boolean z2) {
        this.mDepthBufferHandle = -1;
        this.mStencilBufferHandle = -1;
        this.mTextureAttachments = new ArrayList<>();
        FrameBufferBuilder frameBufferBuilder = new FrameBufferBuilder(i, i2);
        frameBufferBuilder.addBasicColorTextureAttachment(pixelFormat);
        if (z) {
            frameBufferBuilder.addBasicDepthRenderBuffer();
        }
        if (z2) {
            frameBufferBuilder.addBasicStencilRenderBuffer();
        }
        this.mBufferBuilder = frameBufferBuilder;
        build();
    }

    private final void attachFrameBufferColorTexture(Texture texture) {
        GLES30.glFramebufferTexture2D(36160, 36064, 3553, texture.getHandle(), 0);
    }

    private final void build() {
        int i;
        GLTool gLTool = GLTool.INSTANCE;
        int iGlGenFramebuffer = gLTool.glGenFramebuffer();
        this.mFBOHandle = iGlGenFramebuffer;
        GLES30.glBindFramebuffer(36160, iGlGenFramebuffer);
        GLFrameBufferBuilder gLFrameBufferBuilder = this.mBufferBuilder;
        if (gLFrameBufferBuilder == null) {
            return;
        }
        int width = gLFrameBufferBuilder.getWidth();
        int height = gLFrameBufferBuilder.getHeight();
        if (gLFrameBufferBuilder.getHasDepthRenderBuffer()) {
            int iGlGenRenderbuffer = gLTool.glGenRenderbuffer();
            this.mDepthBufferHandle = iGlGenRenderbuffer;
            GLES30.glBindRenderbuffer(36161, iGlGenRenderbuffer);
            FrameBufferRenderBufferAttachmentSpec depthRenderBufferSpec = gLFrameBufferBuilder.getDepthRenderBufferSpec();
            depthRenderBufferSpec.getClass();
            GLES30.glRenderbufferStorage(36161, depthRenderBufferSpec.getInternalFormat(), width, height);
        }
        if (gLFrameBufferBuilder.getHasStencilRenderBuffer()) {
            int iGlGenRenderbuffer2 = gLTool.glGenRenderbuffer();
            this.mStencilBufferHandle = iGlGenRenderbuffer2;
            GLES30.glBindRenderbuffer(36161, iGlGenRenderbuffer2);
            FrameBufferRenderBufferAttachmentSpec stencilRenderBufferSpec = gLFrameBufferBuilder.getStencilRenderBufferSpec();
            stencilRenderBufferSpec.getClass();
            GLES30.glRenderbufferStorage(36161, stencilRenderBufferSpec.getInternalFormat(), width, height);
        }
        if (gLFrameBufferBuilder.getHasPackedStencilDepthRenderBuffer()) {
            int iGlGenRenderbuffer3 = gLTool.glGenRenderbuffer();
            this.mDepthStencilPackedBufferHandle = iGlGenRenderbuffer3;
            GLES30.glBindRenderbuffer(36161, iGlGenRenderbuffer3);
            FrameBufferRenderBufferAttachmentSpec packedStencilDepthRenderBufferSpec = gLFrameBufferBuilder.getPackedStencilDepthRenderBufferSpec();
            packedStencilDepthRenderBufferSpec.getClass();
            GLES30.glRenderbufferStorage(36161, packedStencilDepthRenderBufferSpec.getInternalFormat(), width, height);
        }
        boolean z = gLFrameBufferBuilder.getTextureAttachmentSpecs().size() > 1;
        this.mIsMRT = z;
        if (z) {
            ArrayList<FrameBufferTextureAttachmentSpec> textureAttachmentSpecs = gLFrameBufferBuilder.getTextureAttachmentSpecs();
            int size = textureAttachmentSpecs.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                FrameBufferTextureAttachmentSpec frameBufferTextureAttachmentSpec = textureAttachmentSpecs.get(i2);
                i2++;
                FrameBufferTextureAttachmentSpec frameBufferTextureAttachmentSpec2 = frameBufferTextureAttachmentSpec;
                Texture textureCreateTexture = createTexture(frameBufferTextureAttachmentSpec2);
                this.mTextureAttachments.add(textureCreateTexture);
                if (frameBufferTextureAttachmentSpec2.isColorTexture()) {
                    GLES30.glFramebufferTexture2D(36160, i + 36064, 3553, textureCreateTexture.getHandle(), 0);
                    i++;
                } else if (frameBufferTextureAttachmentSpec2.isDepth()) {
                    GLES30.glFramebufferTexture2D(36160, 36096, 3553, textureCreateTexture.getHandle(), 0);
                } else if (frameBufferTextureAttachmentSpec2.isStencil()) {
                    GLES30.glFramebufferTexture2D(36160, 36128, 3553, textureCreateTexture.getHandle(), 0);
                }
            }
        } else {
            Texture textureCreateTexture2 = createTexture((FrameBufferTextureAttachmentSpec) CollectionsKt___CollectionsKt.first((List) gLFrameBufferBuilder.getTextureAttachmentSpecs()));
            this.mTextureAttachments.add(textureCreateTexture2);
            GLES30.glBindTexture(textureCreateTexture2.getMTarget(), textureCreateTexture2.getHandle());
            i = 0;
        }
        if (this.mIsMRT) {
            int[] iArr = new int[i];
            if (i > 0) {
                int i3 = 0;
                while (true) {
                    int i4 = i3 + 1;
                    iArr[i3] = i3 + 36064;
                    if (i4 >= i) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
            }
            GLES30.glDrawBuffers(i, iArr, 0);
        } else {
            attachFrameBufferColorTexture((Texture) CollectionsKt___CollectionsKt.first((List) this.mTextureAttachments));
        }
        if (gLFrameBufferBuilder.getHasDepthRenderBuffer()) {
            GLES30.glFramebufferRenderbuffer(36160, 36096, 36161, this.mDepthBufferHandle);
        }
        if (gLFrameBufferBuilder.getHasStencilRenderBuffer()) {
            GLES30.glFramebufferRenderbuffer(36160, 36128, 36161, this.mStencilBufferHandle);
        }
        if (gLFrameBufferBuilder.getHasPackedStencilDepthRenderBuffer()) {
            GLES30.glFramebufferRenderbuffer(36160, 33306, 36161, this.mDepthStencilPackedBufferHandle);
        }
        GLES30.glBindRenderbuffer(36161, 0);
        ArrayList<Texture> arrayList = this.mTextureAttachments;
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Texture texture = arrayList.get(i5);
            i5++;
            GLES30.glBindTexture(texture.getMTarget(), 0);
        }
        int iGlCheckFramebufferStatus = GLES30.glCheckFramebufferStatus(36160);
        GLES30.glBindFramebuffer(36160, 0);
        if (iGlCheckFramebufferStatus != 36053) {
            ArrayList<Texture> arrayList2 = this.mTextureAttachments;
            int size3 = arrayList2.size();
            int i6 = 0;
            while (i6 < size3) {
                Texture texture2 = arrayList2.get(i6);
                i6++;
                disposeColorTexture(texture2);
            }
            if (this.mHasDepthStencilPackedBuffer) {
                GLTool.INSTANCE.glDeleteBuffer(this.mDepthStencilPackedBufferHandle);
            } else {
                if (gLFrameBufferBuilder.getHasDepthRenderBuffer()) {
                    GLTool.INSTANCE.glDeleteRenderbuffer(this.mDepthBufferHandle);
                }
                if (gLFrameBufferBuilder.getHasStencilRenderBuffer()) {
                    GLTool.INSTANCE.glDeleteRenderbuffer(this.mStencilBufferHandle);
                }
            }
            GLTool.INSTANCE.glDeleteFramebuffer(this.mFBOHandle);
            if (!(iGlCheckFramebufferStatus != 36054)) {
                Path$$ExternalSyntheticBUOutline0.m$1("Frame buffer couldn't be constructed: incomplete attachment");
                return;
            }
            if (!(iGlCheckFramebufferStatus != 36057)) {
                Path$$ExternalSyntheticBUOutline0.m$1("Frame buffer couldn't be constructed: incomplete dimensions");
                return;
            }
            if (!(iGlCheckFramebufferStatus != 36055)) {
                Path$$ExternalSyntheticBUOutline0.m$1("Frame buffer couldn't be constructed: missing attachment");
                return;
            }
            if (iGlCheckFramebufferStatus != 36061) {
                Path$$ExternalSyntheticBUOutline0.m$1(Intrinsics.stringPlus(Integer.valueOf(iGlCheckFramebufferStatus), "Frame buffer couldn't be constructed: unknown error "));
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("Frame buffer couldn't be constructed: unsupported combination of formats");
            }
        }
    }

    private final Texture createTexture(FrameBufferTextureAttachmentSpec frameBufferTextureAttachmentSpec) {
        Texture texture = new Texture(TextureData.Factory.INSTANCE.createWithFormat(frameBufferTextureAttachmentSpec.format, getWidth(), getHeight()));
        Texture.TextureFilter textureFilter = Texture.TextureFilter.Linear;
        texture.setFilter(textureFilter, textureFilter);
        Texture.TextureWrap textureWrap = Texture.TextureWrap.ClampToEdge;
        texture.setWrap(textureWrap, textureWrap);
        return texture;
    }

    private final void destroy() {
        ArrayList<Texture> arrayList = this.mTextureAttachments;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Texture texture = arrayList.get(i);
            i++;
            disposeColorTexture(texture);
        }
        if (this.mHasDepthStencilPackedBuffer) {
            GLTool.INSTANCE.glDeleteRenderbuffer(this.mDepthStencilPackedBufferHandle);
        } else {
            GLFrameBufferBuilder gLFrameBufferBuilder = this.mBufferBuilder;
            if (gLFrameBufferBuilder != null) {
                if (gLFrameBufferBuilder.getHasDepthRenderBuffer()) {
                    GLTool.INSTANCE.glDeleteRenderbuffer(this.mDepthBufferHandle);
                }
                if (gLFrameBufferBuilder.getHasStencilRenderBuffer()) {
                    GLTool.INSTANCE.glDeleteRenderbuffer(this.mStencilBufferHandle);
                }
            }
        }
        GLTool.INSTANCE.glDeleteFramebuffer(this.mFBOHandle);
    }

    private final void disposeColorTexture(GLTexture gLTexture) {
        gLTexture.dispose();
    }

    public final void begin() {
        Unit unit;
        GLES30.glBindFramebuffer(36160, this.mFBOHandle);
        GLFrameBufferBuilder gLFrameBufferBuilder = this.mBufferBuilder;
        if (gLFrameBufferBuilder == null) {
            unit = null;
        } else {
            GLES30.glViewport(0, 0, gLFrameBufferBuilder.getWidth(), gLFrameBufferBuilder.getHeight());
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            Debugger.INSTANCE.e(TAG, "bind() error BufferBuilder is null!!");
        }
    }

    @Override // com.oplus.glcomponent.gl.utils.Disposable
    public void dispose() {
        destroy();
    }

    public final void end(int i, int i2, int i3, int i4) {
        GLES30.glBindFramebuffer(36160, 0);
        GLES30.glViewport(i, i2, i3, i4);
    }

    public final Texture getColorBufferTexture() {
        return (Texture) CollectionsKt___CollectionsKt.first((List) this.mTextureAttachments);
    }

    public final int getHeight() {
        GLFrameBufferBuilder gLFrameBufferBuilder = this.mBufferBuilder;
        if (gLFrameBufferBuilder == null) {
            return 0;
        }
        return gLFrameBufferBuilder.getHeight();
    }

    public final int getWidth() {
        GLFrameBufferBuilder gLFrameBufferBuilder = this.mBufferBuilder;
        if (gLFrameBufferBuilder == null) {
            return 0;
        }
        return gLFrameBufferBuilder.getWidth();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ FrameBuffer(PixelFormat pixelFormat, int i, int i2, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(pixelFormat, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    public FrameBuffer(GLFrameBufferBuilder gLFrameBufferBuilder) {
        this.mDepthBufferHandle = -1;
        this.mStencilBufferHandle = -1;
        this.mTextureAttachments = new ArrayList<>();
        this.mBufferBuilder = gLFrameBufferBuilder;
        build();
    }
}
