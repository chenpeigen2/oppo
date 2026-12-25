package com.oplus.glcomponent.gl.objects;

import com.oplus.glcomponent.gl.data.VertexArray;
import com.oplus.glcomponent.gl.program.ShaderProgram;
import com.oplus.glcomponent.gl.utils.Disposable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class BaseGLObject implements Disposable {
    public VertexArray mVertexArray;

    public abstract void bindAttribute(ShaderProgram shaderProgram);

    @Override // com.oplus.glcomponent.gl.utils.Disposable
    public void dispose() {
        getMVertexArray().dispose();
    }

    public final VertexArray getMVertexArray() {
        VertexArray vertexArray = this.mVertexArray;
        if (vertexArray != null) {
            return vertexArray;
        }
        return null;
    }

    public final void setMVertexArray(VertexArray vertexArray) {
        this.mVertexArray = vertexArray;
    }
}
