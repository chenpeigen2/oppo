package com.oplus.physicsengine.engine;

import android.content.Context;
import android.util.Log;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManager;
import androidx.collection.ArraySet;
import com.oplus.physicsengine.common.Compat;
import com.oplus.physicsengine.common.Debug;
import com.oplus.physicsengine.common.Vector;
import com.oplus.physicsengine.dynamics.Body;
import com.oplus.physicsengine.dynamics.World;
import com.oplus.physicsengine.dynamics.spring.Edge;
import com.oplus.physicsengine.dynamics.spring.Spring;
import com.oplus.physicsengine.engine.ChoreographerCompat;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PhysicalAnimator implements ChoreographerCompat.AnimationFrameCallback {
    public ArraySet mAllBehaviors;
    public HashMap mAnimationListeners;
    public ChoreographerCompat mChoreographer;
    public ArraySet mCurrentRunningBehaviors;
    public Body mGround;
    public boolean mIsAnimatorRunning;
    public boolean mIsCancel;
    public boolean mIsSteady;
    public HashMap mUpdateListeners;
    public World mWorld;

    public static PhysicalAnimator create(Context context) {
        PhysicalAnimator physicalAnimator = new PhysicalAnimator();
        physicalAnimator.mCurrentRunningBehaviors = new ArraySet(1);
        physicalAnimator.mAllBehaviors = new ArraySet(1);
        physicalAnimator.mIsSteady = true;
        physicalAnimator.mIsAnimatorRunning = false;
        physicalAnimator.mIsCancel = false;
        physicalAnimator.mChoreographer = null;
        ChoreographerCompat choreographerCompat = new ChoreographerCompat();
        ChoreographerCompat$$ExternalSyntheticLambda0 choreographerCompat$$ExternalSyntheticLambda0 = new ChoreographerCompat$$ExternalSyntheticLambda0();
        choreographerCompat$$ExternalSyntheticLambda0.f$0 = choreographerCompat;
        VarHandle.storeStoreFence();
        choreographerCompat.mChoreographerFrameCallback = choreographerCompat$$ExternalSyntheticLambda0;
        choreographerCompat.mFrameScheduled = false;
        choreographerCompat.mChoreographer = Choreographer.getInstance();
        physicalAnimator.mChoreographer = choreographerCompat;
        choreographerCompat.setFrameCallback(physicalAnimator);
        float f = (context.getResources().getDisplayMetrics().density * 55.0f) + 0.5f;
        Compat.sPhysicalSizeToPixelsRatio = f;
        Compat.sSteadyAccuracy = 0.1f / f;
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            Compat.sRefreshRate = 1.0f / defaultDisplay.getRefreshRate();
        }
        if (Debug.sDebug) {
            Debug.logD("initConfig : sPhysicalSizeToPixelsRatio =:" + Compat.sPhysicalSizeToPixelsRatio + ",sSteadyAccuracy =:" + Compat.sSteadyAccuracy + ",sRefreshRate =:" + Compat.sRefreshRate);
        }
        Vector vector = new Vector();
        World world = new World();
        world.mVectorTemp = vector;
        world.mBodyList = null;
        world.mSpringList = null;
        world.mBodyCount = 0;
        world.mSpringCount = 0;
        VarHandle.storeStoreFence();
        physicalAnimator.mWorld = world;
        physicalAnimator.mGround = physicalAnimator.createBody(new Vector(), 0, 5, 0.0f, 0.0f, "Ground");
        if (!Debug.sDebug) {
            VarHandle.storeStoreFence();
            return physicalAnimator;
        }
        Debug.logD("createWorld : " + physicalAnimator);
        VarHandle.storeStoreFence();
        return physicalAnimator;
    }

    public static void updateValue(BaseBehavior baseBehavior) {
        HashMap map = baseBehavior.mPropertyMap;
        if (map == null) {
            return;
        }
        for (FloatPropertyHolder floatPropertyHolder : map.values()) {
            if (floatPropertyHolder != null) {
                FloatValueHolder floatValueHolder = (FloatValueHolder) floatPropertyHolder;
                floatValueHolder.mValue = baseBehavior.mActiveUIItem.mTransform.x * floatValueHolder.mValueThreshold;
            }
        }
    }

    public final void addAnimationListener(BaseBehavior baseBehavior, AnimationListener animationListener) {
        if (this.mAnimationListeners == null) {
            this.mAnimationListeners = new HashMap(1);
        }
        this.mAnimationListeners.put(baseBehavior, animationListener);
    }

    public final void addAnimationUpdateListener(BaseBehavior baseBehavior, AnimationUpdateListener animationUpdateListener) {
        if (this.mUpdateListeners == null) {
            this.mUpdateListeners = new HashMap(1);
        }
        this.mUpdateListeners.put(baseBehavior, animationUpdateListener);
    }

    public final void addBehavior(BaseBehavior baseBehavior) {
        Object obj;
        Object obj2;
        ArraySet arraySet = this.mAllBehaviors;
        baseBehavior.mAnimator = this;
        baseBehavior.verifyBodyProperty();
        baseBehavior.linkGroundToSpring(baseBehavior.mAnimator.getGround());
        int i = 0;
        while (i < arraySet.getSize()) {
            BaseBehavior baseBehavior2 = (BaseBehavior) arraySet.getArray$collection()[i];
            if (baseBehavior2 != null && (obj = baseBehavior2.mTarget) != null && (obj2 = baseBehavior.mTarget) != null && obj == obj2 && baseBehavior2.getType() == baseBehavior.getType() && removeBehavior(baseBehavior2)) {
                i--;
            }
            i++;
        }
        arraySet.add(baseBehavior);
        if (Debug.sDebug) {
            Debug.logD("addBehavior behavior =:" + baseBehavior + ",mAllBehaviors.size =:" + arraySet.getSize());
        }
    }

    public final void cancel(String str) {
        HashMap map;
        AnimationListener animationListener;
        ArraySet arraySet = this.mCurrentRunningBehaviors;
        if (this.mIsCancel) {
            return;
        }
        if (Debug.sDebug) {
            Debug.logD("cancel with reason : ".concat(str));
        }
        for (int i = 0; i < arraySet.getSize(); i++) {
            BaseBehavior baseBehavior = (BaseBehavior) arraySet.getArray$collection()[i];
            if (baseBehavior != null && (map = this.mAnimationListeners) != null && (animationListener = (AnimationListener) map.get(baseBehavior)) != null) {
                animationListener.onAnimationCancel(baseBehavior);
            }
        }
        pause();
        this.mIsCancel = true;
    }

    public final Body createBody(Vector vector, int i, int i2, float f, float f2, String str) {
        World world = this.mWorld;
        world.getClass();
        Body body = new Body(vector, i, i2, f, f2);
        body.setTag(str);
        body.mPrev = null;
        Body body2 = world.mBodyList;
        body.mNext = body2;
        if (body2 != null) {
            body2.mPrev = body;
        }
        world.mBodyList = body;
        world.mBodyCount++;
        if (Debug.sDebug) {
            for (Body body3 = body; body3 != null; body3 = body3.mNext) {
                Debug.logD("world has body ====>>> " + body3);
            }
        }
        return body;
    }

    public final boolean destroyBody(Body body) {
        if (body == null) {
            return false;
        }
        World world = this.mWorld;
        if (world.mBodyCount > 0) {
            Edge edge = body.mEdgeList;
            while (edge != null) {
                Edge edge2 = edge.next;
                Spring spring = edge.spring;
                if (spring != null) {
                    world.destroySpring(spring);
                }
                body.mEdgeList = edge2;
                edge = edge2;
            }
            body.mEdgeList = null;
            Body body2 = body.mPrev;
            if (body2 != null) {
                body2.mNext = body.mNext;
            }
            Body body3 = body.mNext;
            if (body3 != null) {
                body3.mPrev = body2;
            }
            if (body == world.mBodyList) {
                world.mBodyList = body3;
            }
            world.mBodyCount--;
        }
        return true;
    }

    public Body getGround() {
        return this.mGround;
    }

    public final void pause() {
        if (this.mIsAnimatorRunning) {
            ChoreographerCompat choreographerCompat = this.mChoreographer;
            if (choreographerCompat.mFrameScheduled) {
                if (Debug.sDebugFrame) {
                    Log.d("PhysicsWorld-Frame", "unScheduleNextFrame ----------------------- ");
                }
                choreographerCompat.mChoreographer.removeFrameCallback(choreographerCompat.mChoreographerFrameCallback);
                choreographerCompat.mFrameScheduled = false;
            }
            this.mIsAnimatorRunning = false;
        }
    }

    public final boolean removeBehavior(BaseBehavior baseBehavior) {
        if (baseBehavior == null) {
            return false;
        }
        boolean zRemove = this.mAllBehaviors.remove(baseBehavior);
        if (Debug.sDebug) {
            Debug.logD("removeBehavior behavior =:" + baseBehavior + ",removed =:" + zRemove);
        }
        if (zRemove) {
            baseBehavior.onRemove();
        }
        return zRemove;
    }

    public void setDebugMode(Boolean bool) {
        Debug.setDebugMode(bool.booleanValue());
    }

    public final void addAnimationListener(AnimationListener animationListener, BaseBehavior... baseBehaviorArr) {
        for (BaseBehavior baseBehavior : baseBehaviorArr) {
            addAnimationListener(baseBehavior, animationListener);
        }
    }

    public final void addAnimationUpdateListener(AnimationUpdateListener animationUpdateListener, BaseBehavior... baseBehaviorArr) {
        for (BaseBehavior baseBehavior : baseBehaviorArr) {
            addAnimationUpdateListener(baseBehavior, animationUpdateListener);
        }
    }
}
