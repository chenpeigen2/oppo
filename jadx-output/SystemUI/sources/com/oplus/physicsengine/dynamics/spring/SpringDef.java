package com.oplus.physicsengine.dynamics.spring;

import com.oplus.physicsengine.common.Vector;
import com.oplus.physicsengine.dynamics.Body;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SpringDef {
    public Body bodyA;
    public Body bodyB;
    public float dampingRatio;
    public float frequencyHz;
    public final Vector target;

    public SpringDef() {
        Vector vector = new Vector();
        this.target = vector;
        vector.mX = 0.0f;
        vector.mY = 0.0f;
        this.frequencyHz = 6.0f;
        this.dampingRatio = 0.8f;
    }

    public final String toString() {
        return "SpringDef{target=" + this.target + ", frequencyHz=" + this.frequencyHz + ", dampingRatio=" + this.dampingRatio + "}@" + hashCode();
    }
}
