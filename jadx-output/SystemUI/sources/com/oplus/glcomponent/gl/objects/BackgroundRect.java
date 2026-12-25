package com.oplus.glcomponent.gl.objects;

import com.oplus.glcomponent.gl.program.ShaderProgram;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BackgroundRect extends Rect {
    public BackgroundRect(boolean z) {
        super(z, 0.0f, 0.0f, null, null, 30, null);
    }

    public final void bindAttributeAndDraw(ShaderProgram shaderProgram) {
        bindAttribute(shaderProgram.getAttributeLocation(ShaderProgram.POSITION_ATTRIBUTE), shaderProgram.getAttributeLocation(ShaderProgram.TEXCOORD_ATTRIBUTE));
        draw();
        unbindAttribute(shaderProgram.getAttributeLocation(ShaderProgram.POSITION_ATTRIBUTE), shaderProgram.getAttributeLocation(ShaderProgram.TEXCOORD_ATTRIBUTE));
    }
}
