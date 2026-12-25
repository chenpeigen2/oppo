package com.oplus.glcomponent.gl.data;

import android.opengl.GLES20;
import android.opengl.GLES30;
import com.oplus.glcomponent.gl.utils.Disposable;
import com.oplus.glcomponent.utils.Debugger;
import com.oplus.glcomponent.utils.GLTool;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IndexVertexArray implements Disposable {
    private final int mIndexBufferId;
    private final int mVertexArrayId;
    private final int mVertexBufferId;

    public IndexVertexArray(int i, Buffer buffer, int i2, Buffer buffer2) {
        int iGlGenBuffer;
        String strCheckGlError;
        int[] iArr = new int[1];
        int i3 = 0;
        GLES30.glGenVertexArrays(1, iArr, 0);
        int i4 = iArr[0];
        this.mVertexArrayId = i4;
        if (i4 == 0) {
            Debugger.INSTANCE.e("can not create array objects");
            iGlGenBuffer = 0;
        } else {
            iGlGenBuffer = GLTool.INSTANCE.glGenBuffer();
            if (iGlGenBuffer == 0) {
                Debugger.INSTANCE.e("can not create vertex buffer objects");
            } else {
                GLES20.glBindBuffer(34962, iGlGenBuffer);
                GLES20.glBufferData(34962, i * 4, buffer, 35048);
                GLES20.glBindBuffer(34962, 0);
            }
        }
        this.mVertexBufferId = iGlGenBuffer;
        if (i4 == 0) {
            Debugger.INSTANCE.e("can not create array objects");
        } else {
            int iGlGenBuffer2 = GLTool.INSTANCE.glGenBuffer();
            if (iGlGenBuffer2 == 0) {
                Debugger.INSTANCE.e("can not create vertex buffer objects");
            } else {
                GLES20.glBindBuffer(34963, iGlGenBuffer2);
                GLES20.glBufferData(34963, i2 * 2, buffer2, 35048);
                GLES20.glBindBuffer(34963, 0);
            }
            i3 = iGlGenBuffer2;
        }
        this.mIndexBufferId = i3;
        Debugger debugger = Debugger.INSTANCE;
        if (!debugger.isDevelopMode() || (strCheckGlError = debugger.checkGlError()) == null) {
            return;
        }
        debugger.printTrace(Intrinsics.stringPlus(strCheckGlError, "create vertexArray error: "));
    }

    public final void afterDraw() {
        GLES20.glBindBuffer(34963, 0);
        GLES30.glBindVertexArray(0);
    }

    public final void beforeDraw() {
        GLES30.glBindVertexArray(this.mVertexArrayId);
        GLES20.glBindBuffer(34963, this.mIndexBufferId);
    }

    public final void disableVertexAttribute(int i) {
        GLES20.glDisableVertexAttribArray(i);
    }

    @Override // com.oplus.glcomponent.gl.utils.Disposable
    public void dispose() {
        GLES20.glDeleteBuffers(1, new int[]{this.mVertexBufferId}, 0);
        GLES30.glDeleteVertexArrays(1, new int[]{this.mVertexArrayId}, 0);
    }

    public final void setAttribute(int i, int i2, int i3, int i4) {
        GLES30.glBindVertexArray(this.mVertexArrayId);
        GLES20.glBindBuffer(34962, this.mVertexBufferId);
        GLES20.glEnableVertexAttribArray(i);
        GLES20.glVertexAttribPointer(i, i2, 5126, false, i4 * 4, i3 * 4);
        GLES20.glBindBuffer(34962, 0);
        GLES30.glBindVertexArray(0);
    }

    public final void updateData(int i, int i2, float[] fArr, int i3, short[] sArr) {
        GLES20.glBindBuffer(34962, this.mVertexBufferId);
        Buffer bufferGlMapBufferRange = GLES30.glMapBufferRange(34962, i * 4, i2 * 4, 10);
        if (bufferGlMapBufferRange != null) {
            ByteBuffer byteBuffer = (ByteBuffer) bufferGlMapBufferRange;
            byteBuffer.order(ByteOrder.nativeOrder());
            byteBuffer.asFloatBuffer().put(fArr).position(0);
        }
        GLES30.glUnmapBuffer(34962);
        GLES20.glBindBuffer(34962, 0);
        GLES20.glBindBuffer(34963, this.mIndexBufferId);
        Buffer bufferGlMapBufferRange2 = GLES30.glMapBufferRange(34963, i * 2, i3 * 2, 10);
        if (bufferGlMapBufferRange2 != null) {
            ByteBuffer byteBuffer2 = (ByteBuffer) bufferGlMapBufferRange2;
            byteBuffer2.order(ByteOrder.nativeOrder());
            byteBuffer2.asShortBuffer().put(sArr).position(0);
        }
        GLES30.glUnmapBuffer(34963);
        GLES20.glBindBuffer(34963, 0);
    }
}
