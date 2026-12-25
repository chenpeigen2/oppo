package com.oplus.physicsengine.engine;

import android.graphics.RectF;
import com.oplus.physicsengine.common.Compat;
import com.oplus.physicsengine.common.Debug;
import com.oplus.physicsengine.common.Vector;
import com.oplus.physicsengine.dynamics.Body;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FlingBehavior extends ConstraintBehavior {
    public float mCustomLinearDamping;
    public boolean mHasSetVelocity;
    public float mOriginLinearDamping;

    public FlingBehavior(RectF rectF, int i) {
        super(rectF, i);
        this.mOriginLinearDamping = 0.0f;
        this.mCustomLinearDamping = 0.0f;
        this.mHasSetVelocity = false;
    }

    @Override // com.oplus.physicsengine.engine.ConstraintBehavior, com.oplus.physicsengine.engine.BaseBehavior
    public int getType() {
        return 2;
    }

    public void setActiveFrame(RectF rectF) {
        super.setConstraintRect(rectF);
    }

    public FlingBehavior setLinearDamping(float f) {
        this.mCustomLinearDamping = f;
        return this;
    }

    public final void start(float f) {
        if (Debug.sDebug) {
            Debug.logD("FlingBehavior : Fling : start : xVel =:" + f + ",yVel =:0.0");
        }
        this.mHasSetVelocity = true;
        Vector linearVelocity = this.mPropertyBody.getLinearVelocity();
        float f2 = Compat.sPhysicalSizeToPixelsRatio;
        linearVelocity.mX = f / f2;
        linearVelocity.mY = 0.0f / f2;
        start();
        this.mHasSetVelocity = false;
    }

    @Override // com.oplus.physicsengine.engine.ConstraintBehavior, com.oplus.physicsengine.engine.BaseBehavior
    public final boolean stopBehavior() {
        float f = this.mOriginLinearDamping;
        if (f != 0.0f) {
            this.mPropertyBody.setLinearDamping(f);
            Body body = this.mAssistBody;
            if (body != null) {
                body.setLinearDamping(this.mOriginLinearDamping);
            }
        }
        return super.stopBehavior();
    }

    @Override // com.oplus.physicsengine.engine.BaseBehavior
    public final void updateStartVelocity() {
        if (this.mHasSetVelocity) {
            return;
        }
        super.updateStartVelocity();
    }

    public FlingBehavior(float f, int i) {
        this(new RectF(0.0f, 0.0f, f, f), i);
    }

    public final void start() {
        super.startBehavior();
        float f = this.mCustomLinearDamping;
        if (f != 0.0f) {
            Body body = this.mPropertyBody;
            this.mOriginLinearDamping = body.mLinearDamping;
            body.setLinearDamping(f);
            Body body2 = this.mAssistBody;
            if (body2 != null) {
                body2.setLinearDamping(this.mCustomLinearDamping);
            }
        }
    }
}
