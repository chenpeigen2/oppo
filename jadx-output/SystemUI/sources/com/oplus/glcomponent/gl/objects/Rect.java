package com.oplus.glcomponent.gl.objects;

import android.opengl.GLES20;
import com.oplus.glcomponent.gl.data.VertexArray;
import com.oplus.glcomponent.gl.utils.Disposable;
import com.oplus.glcomponent.math.Vector2;
import com.oplus.glcomponent.math.Vector3;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class Rect implements Disposable {
    public static final Companion Companion = new Companion(null);
    private static final int POSITION_COMPONENT_COUNT = 3;
    private static final String TAG = "Rect";
    private static final int TEXTURE_COOR_COMPONENT_COUNT = 2;
    private static final int TOTAL_COMPONENT_COUNT = 5;
    private VertexArray mVertexArray;

    /* JADX WARN: Illegal instructions before constructor call */
    public Rect(boolean z, float f, float f2, Vector3 vector3, Vector2 vector2) {
        float[] fArr;
        if (z) {
            float f3 = (-f) / 2.0f;
            float f4 = f2 / 2.0f;
            float f5 = f / 2.0f;
            float f6 = (-f2) / 2.0f;
            fArr = new float[]{vector3.getX() + f3, vector3.getY() + f4, vector3.getZ(), vector2.x + 0.0f, vector2.y + 0.0f, vector3.getX() + f5, vector3.getY() + f4, vector3.getZ(), vector2.x + 1.0f, vector2.y + 0.0f, vector3.getX() + f3, vector3.getY() + f6, vector3.getZ(), vector2.x + 0.0f, vector2.y + 1.0f, vector3.getX() + f5, vector3.getY() + f6, vector3.getZ(), vector2.x + 1.0f, vector2.y + 1.0f};
        } else {
            float f7 = (-f) / 2.0f;
            float f8 = f2 / 2.0f;
            float f9 = f / 2.0f;
            float f10 = (-f2) / 2.0f;
            fArr = new float[]{vector3.getX() + f7, vector3.getY() + f8, vector3.getZ(), vector2.x + 0.0f, vector2.y + 1.0f, vector3.getX() + f9, vector3.getY() + f8, vector3.getZ(), vector2.x + 1.0f, vector2.y + 1.0f, vector3.getX() + f7, vector3.getY() + f10, vector3.getZ(), vector2.x + 0.0f, vector2.y + 0.0f, vector3.getX() + f9, vector3.getY() + f10, vector3.getZ(), vector2.x + 1.0f, vector2.y + 0.0f};
        }
        this(fArr);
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

    public /* synthetic */ Rect(boolean z, float f, float f2, Vector3 vector3, Vector2 vector2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? 2.0f : f, (i & 4) != 0 ? -2.0f : f2, (i & 8) != 0 ? new Vector3(0.0f, 0.0f, 0.0f) : vector3, (i & 16) != 0 ? new Vector2(0.0f, 0.0f) : vector2);
    }

    public Rect(float[] fArr) {
        this.mVertexArray = new VertexArray(fArr.length, ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).position(0));
    }
}
