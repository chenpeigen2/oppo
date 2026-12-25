package com.oplus.glcomponent.gl.objects;

import android.opengl.GLES20;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.glcomponent.gl.data.VertexArray;
import com.oplus.glcomponent.gl.utils.Disposable;
import com.oplus.glcomponent.math.Vector3;
import com.oplus.glcomponent.math.Vector4;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class AtlasRect implements Disposable {
    public static final Companion Companion = new Companion(null);
    private static final int POSITION_COMPONENT_COUNT = 3;
    private static final int TEXTURE_COOR_COMPONENT_COUNT = 2;
    private static final int TOTAL_COMPONENT_COUNT = 5;
    private boolean mAnti;
    private float mHeight;
    private Vector4 mTextureOffset;
    private VertexArray mVertexArray;
    private Vector3 mVertexOffset;
    private float mWidth;

    public AtlasRect(boolean z, float f, float f2, Vector3 vector3, Vector4 vector4) {
        this.mAnti = z;
        float f3 = z ? f : f2;
        this.mWidth = f3;
        this.mHeight = z ? f2 : f;
        this.mVertexOffset = vector3;
        this.mTextureOffset = vector4;
        float[] fArr = z ? new float[]{vector3.getX() + ((-f3) / 2.0f), vector3.getY() + (this.mHeight / 2.0f), vector3.getZ(), vector4.getX(), vector4.getY(), vector3.getX() + (this.mWidth / 2.0f), vector3.getY() + (this.mHeight / 2.0f), vector3.getZ(), vector4.getZ(), vector4.getY(), vector3.getX() + ((-this.mWidth) / 2.0f), vector3.getY() + ((-this.mHeight) / 2.0f), vector3.getZ(), vector4.getX(), vector4.getW(), vector3.getX() + (this.mWidth / 2.0f), vector3.getY() + ((-this.mHeight) / 2.0f), vector3.getZ(), vector4.getZ(), vector4.getW()} : new float[]{vector3.getX() + ((-f3) / 2.0f), vector3.getY() + (this.mHeight / 2.0f), vector3.getZ(), vector4.getX(), vector4.getW(), vector3.getX() + (this.mWidth / 2.0f), vector3.getY() + (this.mHeight / 2.0f), vector3.getZ(), vector4.getX(), vector4.getY(), vector3.getX() + ((-this.mWidth) / 2.0f), vector3.getY() + ((-this.mHeight) / 2.0f), vector3.getZ(), vector4.getZ(), vector4.getW(), vector3.getX() + (this.mWidth / 2.0f), vector3.getY() + ((-this.mHeight) / 2.0f), vector3.getZ(), vector4.getZ(), vector4.getY()};
        this.mVertexArray = new VertexArray(fArr.length, ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).position(0));
    }

    public static /* synthetic */ void updateData$default(AtlasRect atlasRect, boolean z, float f, float f2, Vector4 vector4, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: updateData");
            return;
        }
        if ((i & 1) != 0) {
            z = true;
        }
        atlasRect.updateData(z, f, f2, vector4);
    }

    public final void bindAttribute(int i, int i2) {
        if (i != -1) {
            this.mVertexArray.setAttribute(i, 3, 0, 5);
        }
        if (i2 != -1) {
            this.mVertexArray.setAttribute(i2, 2, 3, 5);
        }
    }

    @Override // com.oplus.glcomponent.gl.utils.Disposable
    public void dispose() {
        this.mVertexArray.dispose();
    }

    public void draw() {
        this.mVertexArray.beforeDraw();
        GLES20.glDrawArrays(5, 0, 4);
        this.mVertexArray.afterDraw();
    }

    public final void unbindAttribute(int i, int i2) {
        if (i != -1) {
            this.mVertexArray.disableVertexAttribute(i);
        }
        if (i2 != -1) {
            this.mVertexArray.disableVertexAttribute(i2);
        }
    }

    public final void updateData(boolean z, float f, float f2, Vector4 vector4) {
        this.mAnti = z;
        float f3 = z ? f : f2;
        this.mWidth = f3;
        this.mHeight = z ? f2 : f;
        this.mTextureOffset = vector4;
        Vector3 vector3 = this.mVertexOffset;
        float[] fArr = z ? new float[]{vector3.getX() + ((-f3) / 2.0f), this.mVertexOffset.getY() + (this.mHeight / 2.0f), this.mVertexOffset.getZ(), vector4.getX(), vector4.getY(), this.mVertexOffset.getX() + (this.mWidth / 2.0f), this.mVertexOffset.getY() + (this.mHeight / 2.0f), this.mVertexOffset.getZ(), vector4.getZ(), vector4.getY(), this.mVertexOffset.getX() + ((-this.mWidth) / 2.0f), this.mVertexOffset.getY() + ((-this.mHeight) / 2.0f), this.mVertexOffset.getZ(), vector4.getX(), vector4.getW(), this.mVertexOffset.getX() + (this.mWidth / 2.0f), this.mVertexOffset.getY() + ((-this.mHeight) / 2.0f), this.mVertexOffset.getZ(), vector4.getZ(), vector4.getW()} : new float[]{vector3.getX() + ((-f3) / 2.0f), this.mVertexOffset.getY() + (this.mHeight / 2.0f), this.mVertexOffset.getZ(), vector4.getX(), vector4.getW(), this.mVertexOffset.getX() + (this.mWidth / 2.0f), this.mVertexOffset.getY() + (this.mHeight / 2.0f), this.mVertexOffset.getZ(), vector4.getX(), vector4.getY(), this.mVertexOffset.getX() + ((-this.mWidth) / 2.0f), this.mVertexOffset.getY() + ((-this.mHeight) / 2.0f), this.mVertexOffset.getZ(), vector4.getZ(), vector4.getW(), this.mVertexOffset.getX() + (this.mWidth / 2.0f), this.mVertexOffset.getY() + ((-this.mHeight) / 2.0f), this.mVertexOffset.getZ(), vector4.getZ(), vector4.getY()};
        this.mVertexArray.updateData(0, fArr.length, ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).position(0));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void bindAttribute(int i, int i2, int i3, int i4) {
        this.mVertexArray.setAttribute(i, i2, i3, i4);
    }

    public AtlasRect() {
        this(false, 0.0f, 0.0f, null, null, 31, null);
    }

    public /* synthetic */ AtlasRect(boolean z, float f, float f2, Vector3 vector3, Vector4 vector4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? 2.0f : f, (i & 4) != 0 ? -2.0f : f2, (i & 8) != 0 ? new Vector3(0.0f, 0.0f, 0.0f) : vector3, (i & 16) != 0 ? new Vector4(0.0f, 0.0f, 0.0f, 0.0f) : vector4);
    }
}
