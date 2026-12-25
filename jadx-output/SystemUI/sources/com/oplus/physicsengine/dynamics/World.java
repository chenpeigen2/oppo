package com.oplus.physicsengine.dynamics;

import com.oplus.physicsengine.common.Vector;
import com.oplus.physicsengine.dynamics.spring.Edge;
import com.oplus.physicsengine.dynamics.spring.Spring;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class World {
    public int mBodyCount;
    public Body mBodyList;
    public int mSpringCount;
    public Spring mSpringList;
    public Vector mVectorTemp;

    public final void destroySpring(Spring spring) {
        if (this.mSpringCount <= 0) {
            return;
        }
        Spring spring2 = spring.mPrev;
        if (spring2 != null) {
            spring2.mNext = spring.mNext;
        }
        Spring spring3 = spring.mNext;
        if (spring3 != null) {
            spring3.mPrev = spring2;
        }
        if (spring == this.mSpringList) {
            this.mSpringList = spring3;
        }
        Body bodyA = spring.getBodyA();
        Body bodyB = spring.getBodyB();
        Edge edge = spring.mEdgeA;
        Edge edge2 = edge.prev;
        if (edge2 != null) {
            edge2.next = edge.next;
        }
        Edge edge3 = edge.next;
        if (edge3 != null) {
            edge3.prev = edge2;
        }
        if (edge == bodyA.mEdgeList) {
            bodyA.mEdgeList = edge3;
        }
        edge.prev = null;
        edge.next = null;
        Edge edge4 = spring.mEdgeB;
        Edge edge5 = edge4.prev;
        if (edge5 != null) {
            edge5.next = edge4.next;
        }
        Edge edge6 = edge4.next;
        if (edge6 != null) {
            edge6.prev = edge5;
        }
        if (edge4 == bodyB.mEdgeList) {
            bodyB.mEdgeList = edge6;
        }
        edge4.prev = null;
        edge4.next = null;
        this.mSpringCount--;
    }

    public Vector getVectorTemp() {
        return this.mVectorTemp;
    }
}
