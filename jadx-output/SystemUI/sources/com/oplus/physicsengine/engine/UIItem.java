package com.oplus.physicsengine.engine;

import com.oplus.physicsengine.common.Vector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class UIItem {
    public final Object mTarget;
    public final Transform mTransform;
    public float mWidth = 0.0f;
    public float mHeight = 0.0f;
    public final Vector mMoveTarget = new Vector();
    public final Vector mStartPosition = new Vector();
    public final Vector mStartScale = new Vector(1.0f, 1.0f);
    public final Vector mStartVelocity = new Vector();

    public UIItem(Object obj) {
        Transform transform = new Transform();
        transform.x = 0.0f;
        transform.y = 0.0f;
        transform.scaleX = 1.0f;
        transform.scaleY = 1.0f;
        this.mTransform = transform;
        this.mTarget = obj;
    }

    public Transform getTransform() {
        return this.mTransform;
    }

    public void setTransformScale(float f) {
        Transform transform = this.mTransform;
        transform.scaleX = f;
        transform.scaleY = f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UIItem{mTarget=");
        sb.append(this.mTarget);
        sb.append(", size=( ");
        sb.append(this.mWidth);
        sb.append(",");
        sb.append(this.mHeight);
        sb.append("), startPos =:");
        sb.append(this.mStartPosition);
        sb.append(", startVel =:");
        Vector vector = this.mStartVelocity;
        sb.append(vector);
        sb.append(", mMoveTarget =:");
        sb.append(this.mMoveTarget);
        sb.append(", mStartScale =:");
        sb.append(this.mStartScale);
        sb.append(", mStartVelocity =:");
        sb.append(vector);
        sb.append(", mTransform =:");
        sb.append(this.mTransform);
        sb.append("}@");
        sb.append(hashCode());
        return sb.toString();
    }
}
