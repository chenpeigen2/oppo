package com.oplus.physicsengine.engine;

import android.view.View;
import androidx.collection.ArraySet;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.physicsengine.common.Compat;
import com.oplus.physicsengine.common.Debug;
import com.oplus.physicsengine.common.Mat22;
import com.oplus.physicsengine.common.Vector;
import com.oplus.physicsengine.dynamics.Body;
import com.oplus.physicsengine.dynamics.World;
import com.oplus.physicsengine.dynamics.spring.Edge;
import com.oplus.physicsengine.dynamics.spring.Spring;
import com.oplus.physicsengine.dynamics.spring.SpringDef;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class BaseBehavior {
    public UIItem mActiveUIItem;
    public Body mPropertyBody;
    public HashMap mPropertyMap;
    public SpringDef mSpringDef;
    public Runnable mStopAction;
    public Object mTarget;
    public float mValueThreshold = 1.0f;
    public boolean mIsSpringApplied = false;
    public boolean mIsStarted = false;
    public boolean mHasCustomStartVelocity = false;
    public FloatPropertyHolder mFirstProperty = null;
    public PhysicalAnimator mAnimator = null;
    public Spring mSpring = null;

    public void applySizeChanged(float f, float f2) {
        if (Debug.sDebug) {
            Debug.logD("applySizeChanged : width =:" + f + ",height =:" + f2);
        }
        UIItem uIItem = this.mActiveUIItem;
        if (uIItem != null) {
            uIItem.mWidth = f;
            uIItem.mHeight = f2;
        }
        Body body = this.mPropertyBody;
        if (body != null) {
            float f3 = Compat.sPhysicalSizeToPixelsRatio;
            body.setSize(f / f3, f2 / f3);
            this.mPropertyBody.updateActiveRect(this);
        }
    }

    public final Body copyBodyFromPropertyBody(String str, Body body) {
        Body body2 = this.mPropertyBody;
        if (body == null) {
            Vector vector = body2.mOriginPosition;
            int type = body2.getType();
            int property = this.mPropertyBody.getProperty();
            Body body3 = this.mPropertyBody;
            body = this.mAnimator.createBody(vector, type, property, body3.mWidth, body3.mHeight, str);
        } else {
            body.setSize(body2.mWidth, body2.mHeight);
        }
        body.setLinearVelocity(this.mPropertyBody.getLinearVelocity());
        body.setAwake(false);
        return body;
    }

    public final Spring createSpring(SpringDef springDef, Body body) {
        if (springDef != null) {
            Vector vector = springDef.target;
            if (body != null) {
                vector.set(body.getWorldCenter());
                World world = this.mAnimator.mWorld;
                Vector vectorTemp = world.getVectorTemp();
                Spring spring = new Spring();
                spring.mPrev = null;
                spring.mNext = null;
                spring.mBeta = 0.0f;
                spring.mGamma = 0.0f;
                Vector vector2 = new Vector();
                spring.mLocalAnchor = vector2;
                spring.mPositionCenter = new Vector();
                Vector vector3 = new Vector();
                spring.mTarget = vector3;
                spring.mImpulse = new Vector();
                Mat22 mat22 = new Mat22();
                mat22.ex = new Vector();
                mat22.ey = new Vector();
                VarHandle.storeStoreFence();
                spring.mMass = mat22;
                spring.mImpulseTemp = vectorTemp;
                spring.mBodyA = springDef.bodyA;
                Body body2 = springDef.bodyB;
                spring.mBodyB = body2;
                spring.mIsSolved = false;
                Edge edge = new Edge();
                spring.mEdgeA = edge;
                Edge edge2 = new Edge();
                spring.mEdgeB = edge2;
                if (springDef.frequencyHz >= 0.0f && springDef.dampingRatio >= 0.0f) {
                    vector3.set(vector);
                    vector2.set(vector3).subLocal(body2.getPosition());
                    spring.mMaxForce = Float.MAX_VALUE;
                    spring.mFrequencyHz = springDef.frequencyHz;
                    spring.mDampingRatio = springDef.dampingRatio;
                }
                VarHandle.storeStoreFence();
                spring.mPrev = null;
                Spring spring2 = world.mSpringList;
                spring.mNext = spring2;
                if (spring2 != null) {
                    spring2.mPrev = spring;
                }
                world.mSpringList = spring;
                world.mSpringCount++;
                edge.spring = spring;
                edge.other = spring.getBodyB();
                edge.prev = null;
                edge.next = spring.getBodyA().mEdgeList;
                if (spring.getBodyA().mEdgeList != null) {
                    spring.getBodyA().mEdgeList.prev = edge;
                }
                spring.getBodyA().mEdgeList = edge;
                edge2.spring = spring;
                edge2.other = spring.getBodyA();
                edge2.prev = null;
                edge2.next = spring.getBodyB().mEdgeList;
                if (spring.getBodyB().mEdgeList != null) {
                    spring.getBodyB().mEdgeList.prev = edge2;
                }
                spring.getBodyB().mEdgeList = edge2;
                return spring;
            }
        }
        return null;
    }

    public void dispatchChanging() {
        UIItem uIItem = this.mActiveUIItem;
        float f = (this.mPropertyBody.getPosition().mX - this.mPropertyBody.getHookPosition().mX) * Compat.sPhysicalSizeToPixelsRatio;
        float f2 = (this.mPropertyBody.getPosition().mY - this.mPropertyBody.getHookPosition().mY) * Compat.sPhysicalSizeToPixelsRatio;
        Transform transform = uIItem.mTransform;
        transform.x = f;
        transform.y = f2;
    }

    public Object getAnimatedValue() {
        FloatPropertyHolder floatPropertyHolder = this.mFirstProperty;
        if (floatPropertyHolder == null) {
            if (getTransform() != null) {
                return Float.valueOf(getTransform().x);
            }
            return null;
        }
        FloatValueHolder floatValueHolder = (FloatValueHolder) floatPropertyHolder;
        floatValueHolder.getClass();
        return Float.valueOf(floatValueHolder.mValue);
    }

    public Vector getMoverTarget() {
        UIItem uIItem = this.mActiveUIItem;
        if (uIItem == null) {
            return null;
        }
        return uIItem.mMoveTarget;
    }

    public Body getPropertyBody() {
        return this.mPropertyBody;
    }

    public float getPropertyBodyLinearDamping() {
        Body body = this.mPropertyBody;
        if (body != null) {
            return body.getLinearDamping();
        }
        return -1.0f;
    }

    public Vector getPropertyBodyVelocity() {
        Body body = this.mPropertyBody;
        return body != null ? body.getLinearVelocity() : new Vector();
    }

    public Transform getTransform() {
        UIItem uIItem = this.mActiveUIItem;
        if (uIItem != null) {
            return uIItem.getTransform();
        }
        return null;
    }

    public abstract int getType();

    public abstract boolean isSteady();

    public abstract void linkGroundToSpring(Body body);

    public abstract void moveToStartValue();

    public abstract void onPropertyBodyCreated();

    public void onRemove() {
        if (Debug.sDebug) {
            Debug.logD("onRemove mIsStarted =:" + this.mIsStarted + ",this =:" + this);
        }
        this.mStopAction = null;
        stopBehavior();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends BaseBehavior> T setStartVelocity(float f) {
        if (getType() != 0) {
            this.mHasCustomStartVelocity = true;
            Vector vector = this.mActiveUIItem.mStartVelocity;
            vector.mX = f;
            vector.mY = 0.0f;
        }
        return this;
    }

    public void startBehavior() {
        AnimationListener animationListener;
        Object obj;
        Object obj2;
        Body body;
        Body body2;
        if (this.mIsStarted) {
            return;
        }
        updateStartVelocity();
        HashMap map = this.mPropertyMap;
        if (map == null) {
            UIItem uIItem = this.mActiveUIItem;
            float f = uIItem.getTransform().x;
            float f2 = this.mActiveUIItem.getTransform().y;
            Vector vector = uIItem.mStartPosition;
            vector.mX = f;
            vector.mY = f2;
        } else {
            for (FloatPropertyHolder floatPropertyHolder : map.values()) {
                if (floatPropertyHolder != null) {
                    UIItem uIItem2 = this.mActiveUIItem;
                    FloatValueHolder floatValueHolder = (FloatValueHolder) floatPropertyHolder;
                    if (!floatValueHolder.mIsStartValueSet) {
                        floatValueHolder.mStartValue = floatValueHolder.mValue;
                    }
                    uIItem2.mStartPosition.mX = floatValueHolder.mStartValue;
                }
            }
        }
        moveToStartValue();
        dispatchChanging();
        this.mAnimator.getClass();
        PhysicalAnimator.updateValue(this);
        PhysicalAnimator physicalAnimator = this.mAnimator;
        ArraySet arraySet = physicalAnimator.mCurrentRunningBehaviors;
        if (!physicalAnimator.mIsCancel && (!arraySet.contains(this) || !physicalAnimator.mIsAnimatorRunning)) {
            if (Debug.sDebug) {
                Debug.logD("startBehavior behavior =:" + this);
            }
            int i = 0;
            while (i < arraySet.getSize()) {
                BaseBehavior baseBehavior = (BaseBehavior) arraySet.getArray$collection()[i];
                if (baseBehavior != null && (obj = baseBehavior.mTarget) != null && (obj2 = this.mTarget) != null && obj == obj2 && (body = baseBehavior.mPropertyBody) != null && (body2 = this.mPropertyBody) != null && body == body2 && baseBehavior.stopBehavior()) {
                    i--;
                }
                i++;
            }
            arraySet.add(this);
            physicalAnimator.mIsSteady = false;
            if (!physicalAnimator.mIsAnimatorRunning) {
                physicalAnimator.mChoreographer.scheduleNextFrame();
                physicalAnimator.mIsAnimatorRunning = true;
            }
            HashMap map2 = physicalAnimator.mAnimationListeners;
            if (map2 != null && (animationListener = (AnimationListener) map2.get(this)) != null) {
                animationListener.onAnimationStart(this);
            }
        }
        this.mIsStarted = true;
    }

    public boolean stopBehavior() {
        AnimationListener animationListener;
        if (!this.mIsStarted) {
            return false;
        }
        if (getType() != 0) {
            this.mActiveUIItem.mStartVelocity.setZero();
        }
        PhysicalAnimator physicalAnimator = this.mAnimator;
        ArraySet arraySet = physicalAnimator.mCurrentRunningBehaviors;
        arraySet.remove(this);
        if (Debug.sDebug) {
            Debug.logD("stopBehavior behavior =:" + this + ",mCurrentRunningBehaviors.size() =:" + arraySet.getSize());
        }
        HashMap map = physicalAnimator.mAnimationListeners;
        if (map != null && (animationListener = (AnimationListener) map.get(this)) != null) {
            animationListener.onAnimationEnd(this);
        }
        this.mIsStarted = false;
        Runnable runnable = this.mStopAction;
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }

    public String toString() {
        return "BaseBehavior{type=" + getType() + ", mFirstProperty=" + this.mFirstProperty + ", mValueThreshold=" + this.mValueThreshold + ", mTarget=" + this.mTarget + ", mPropertyBody=" + this.mPropertyBody + ", mActiveUIItem=" + this.mActiveUIItem + ", mSpring=" + this.mSpring + ", mSpringDef=" + this.mSpringDef + ", mIsSpringApplied=" + this.mIsSpringApplied + ", mIsStarted=" + this.mIsStarted + ", mHasCustomStartVelocity=" + this.mHasCustomStartVelocity + "}@" + hashCode();
    }

    public void updateStartVelocity() {
        if (this.mHasCustomStartVelocity) {
            this.mHasCustomStartVelocity = false;
            Vector linearVelocity = this.mPropertyBody.getLinearVelocity();
            Vector vector = this.mActiveUIItem.mStartVelocity;
            float f = vector.mX;
            float f2 = Compat.sPhysicalSizeToPixelsRatio;
            float f3 = vector.mY / f2;
            linearVelocity.mX = f / f2;
            linearVelocity.mY = f3;
        }
    }

    public final void verifyBodyProperty() {
        UIItem uIItem;
        Body bodyCreateBody;
        Body body;
        Object obj;
        PhysicalAnimator physicalAnimator = this.mAnimator;
        if (physicalAnimator != null && this.mPropertyBody == null) {
            Object obj2 = this.mTarget;
            if (Debug.sDebug) {
                Debug.logD("getOrCreateUIItem : target =:" + obj2);
            }
            Iterator<Object> it = physicalAnimator.mAllBehaviors.iterator();
            while (true) {
                if (it.hasNext()) {
                    uIItem = ((BaseBehavior) it.next()).mActiveUIItem;
                    if (uIItem != null && (obj = uIItem.mTarget) != null && obj2 != null && obj == obj2) {
                        break;
                    }
                } else if (obj2 instanceof View) {
                    View view = (View) obj2;
                    uIItem = new UIItem(obj2);
                    float measuredWidth = view.getMeasuredWidth();
                    float measuredHeight = view.getMeasuredHeight();
                    uIItem.mWidth = measuredWidth;
                    uIItem.mHeight = measuredHeight;
                    float x = view.getX();
                    float y = view.getY();
                    Vector vector = uIItem.mStartPosition;
                    vector.mX = x;
                    vector.mY = y;
                    float scaleX = view.getScaleX();
                    float scaleY = view.getScaleY();
                    Vector vector2 = uIItem.mStartScale;
                    vector2.mX = scaleX;
                    vector2.mY = scaleY;
                } else if (obj2 instanceof UIItem) {
                    uIItem = (UIItem) obj2;
                } else {
                    uIItem = new UIItem(null);
                    uIItem.mWidth = 0.0f;
                    uIItem.mHeight = 0.0f;
                }
            }
            this.mActiveUIItem = uIItem;
            PhysicalAnimator physicalAnimator2 = this.mAnimator;
            FloatPropertyHolder floatPropertyHolder = this.mFirstProperty;
            int i = floatPropertyHolder != null ? floatPropertyHolder.mPropertyType : 1;
            if (Debug.sDebug) {
                physicalAnimator2.getClass();
                Debug.logD("getOrCreatePropertyBody : uiItem =:" + uIItem + ",propertyType =:" + i);
            }
            Iterator<Object> it2 = physicalAnimator2.mAllBehaviors.iterator();
            while (true) {
                if (it2.hasNext()) {
                    BaseBehavior baseBehavior = (BaseBehavior) it2.next();
                    UIItem uIItem2 = baseBehavior.mActiveUIItem;
                    if (uIItem2 != null && uIItem2 == uIItem && (body = baseBehavior.mPropertyBody) != null && body.getProperty() == i) {
                        bodyCreateBody = baseBehavior.mPropertyBody;
                        break;
                    }
                } else {
                    Vector vectorTemp = physicalAnimator2.mWorld.getVectorTemp();
                    Vector vector3 = uIItem.mStartPosition;
                    float f = vector3.mX;
                    float f2 = Compat.sPhysicalSizeToPixelsRatio;
                    float f3 = vector3.mY / f2;
                    vectorTemp.mX = f / f2;
                    vectorTemp.mY = f3;
                    bodyCreateBody = physicalAnimator2.createBody(vectorTemp, 1, i, uIItem.mWidth / f2, uIItem.mHeight / f2, i != 1 ? i != 2 ? i != 3 ? i != 4 ? "custom" : "alpha" : "rotation" : SurfaceAnimValueHolder.PROPERTY_SCALE : ItemInfo.KEY_POSITION);
                    bodyCreateBody.mLinearVelocity.setZero();
                    bodyCreateBody.setAwake(true);
                }
            }
            this.mPropertyBody = bodyCreateBody;
            onPropertyBodyCreated();
            if (Debug.sDebug) {
                Debug.logD("verifyBodyProperty : mActiveUIItem =:" + this.mActiveUIItem + ",mPropertyBody =:" + this.mPropertyBody + ",this =:" + this);
            }
        }
    }

    public final void withProperty(FloatPropertyHolder... floatPropertyHolderArr) {
        for (FloatPropertyHolder floatPropertyHolder : floatPropertyHolderArr) {
            if (this.mPropertyMap == null) {
                this.mPropertyMap = new HashMap(1);
            }
            if (this.mFirstProperty == null) {
                this.mFirstProperty = floatPropertyHolder;
                verifyBodyProperty();
            }
            this.mPropertyMap.put(floatPropertyHolder.mPropertyName, floatPropertyHolder);
            float f = this.mValueThreshold;
            float f2 = floatPropertyHolder.mValueThreshold;
            if (f >= f2) {
                f = f2;
            }
            this.mValueThreshold = f;
        }
    }
}
