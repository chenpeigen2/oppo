package com.oplus.flexibletask.animation;

import android.animation.AnimationHandler;
import android.util.Log;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler$$ExternalSyntheticLambda19;
import com.oplus.animation.FloatPropertyCompat;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class MultiSpringAnimation implements AnimationHandler.AnimationFrameCallback {
    public static final int EXCHANGE_FULL_TO_FLEXIBLE_ANIMATION_TYPE = 4;
    public static final int EXCHANGE_MAXIMIZED_ANIMATION_TYPE = 2;
    public static final int NORMAL_MAXIMIZED_ANIMATION_TYPE = 1;
    private static final String TAG = "MultiDynamicAnimation";
    private AnimationHandler mAnimationHandler;
    private boolean mCancelRequest;
    private final ArrayList<OnMultiAnimationEndListener> mEndListeners;
    private boolean mEndRequest;
    public volatile boolean mIsAbort;
    private long mLastFrameTime;
    private final ArrayList<OnMultiAnimationLogicEndListener> mLogicEndListeners;
    private boolean mNotifyLogicEnd;
    private final ArrayList<OplusSpringHolder> mOplusSpringHolders;
    private boolean mRunning;
    private boolean mStartCalLogic;
    private final ArrayList<OnMultiAnimationStartListener> mStartListeners;
    private int mType;
    private final ArrayList<OnMultiAnimationUpdateListener> mUpdateListeners;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnMultiAnimationEndListener {
        void onAnimationEnd(MultiSpringAnimation multiSpringAnimation, boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnMultiAnimationLogicEndListener {
        void onAnimationLogicEnd(MultiSpringAnimation multiSpringAnimation, boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnMultiAnimationStartListener {
        void onAnimationStart(MultiSpringAnimation multiSpringAnimation);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnMultiAnimationUpdateListener {
        void onAnimationUpdate(MultiSpringAnimation multiSpringAnimation);
    }

    public MultiSpringAnimation(int i) {
        this.mOplusSpringHolders = new ArrayList<>();
        this.mStartListeners = new ArrayList<>();
        this.mEndListeners = new ArrayList<>();
        this.mUpdateListeners = new ArrayList<>();
        this.mLogicEndListeners = new ArrayList<>();
        this.mRunning = false;
        this.mEndRequest = false;
        this.mCancelRequest = false;
        this.mLastFrameTime = 0L;
        this.mAnimationHandler = null;
        this.mStartCalLogic = false;
        this.mNotifyLogicEnd = false;
        this.mType = 0;
        this.mIsAbort = false;
        this.mType = i;
    }

    private void applyToAllAnimations(Consumer<OplusSpringHolder> consumer) {
        ArrayList<OplusSpringHolder> arrayList = this.mOplusSpringHolders;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            OplusSpringHolder oplusSpringHolder = arrayList.get(i);
            i++;
            OplusSpringHolder oplusSpringHolder2 = oplusSpringHolder;
            if (oplusSpringHolder2 != null) {
                consumer.accept(oplusSpringHolder2);
            }
        }
    }

    private void endAnimationInternal(boolean z) {
        int i = 0;
        this.mRunning = false;
        getAnimationHandler().removeCallback(this);
        this.mLastFrameTime = 0L;
        for (int i2 = 0; i2 < this.mEndListeners.size(); i2++) {
            if (this.mEndListeners.get(i2) != null) {
                this.mEndListeners.get(i2).onAnimationEnd(this, z);
            }
        }
        MultiSpringAnimation$$ExternalSyntheticLambda3 multiSpringAnimation$$ExternalSyntheticLambda3 = new MultiSpringAnimation$$ExternalSyntheticLambda3(i);
        multiSpringAnimation$$ExternalSyntheticLambda3.f$0 = z;
        VarHandle.storeStoreFence();
        applyToAllAnimations(multiSpringAnimation$$ExternalSyntheticLambda3);
        removeNullEntries(this.mEndListeners);
    }

    private AnimationHandler getAnimationHandler() {
        AnimationHandler animationHandler = this.mAnimationHandler;
        return animationHandler == null ? AnimationHandler.getInstance() : animationHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doAnimationFrame$0(long j, boolean z, boolean[] zArr, boolean[] zArr2, OplusSpringHolder oplusSpringHolder) {
        boolean zUpdateValueAndVelocity = oplusSpringHolder.updateValueAndVelocity(j, z);
        boolean z2 = this.mStartCalLogic && oplusSpringHolder.isLogicEnd();
        if (oplusSpringHolder.isPrimaryProperty() && !z2) {
            zArr[0] = false;
        }
        if (z || zUpdateValueAndVelocity) {
            return;
        }
        zArr2[0] = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setPropertyValue$1(OplusSpringHolder oplusSpringHolder) {
        FloatPropertyCompat floatPropertyCompat = oplusSpringHolder.mProperty;
        if (floatPropertyCompat == null) {
            return;
        }
        floatPropertyCompat.setValue(oplusSpringHolder.mTarget, oplusSpringHolder.mValue);
    }

    private void logicEndAnimationInternal(boolean z) {
        int i = 0;
        while (true) {
            int size = this.mLogicEndListeners.size();
            ArrayList<OnMultiAnimationLogicEndListener> arrayList = this.mLogicEndListeners;
            if (i >= size) {
                removeNullEntries(arrayList);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    this.mLogicEndListeners.get(i).onAnimationLogicEnd(this, z);
                }
                i++;
            }
        }
    }

    private static <T> void removeEntry(ArrayList<T> arrayList, T t) {
        int iIndexOf = arrayList.indexOf(t);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    private static <T> void removeNullEntries(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    private void startAnimationInternal() {
        if (this.mRunning) {
            return;
        }
        this.mRunning = true;
        getAnimationHandler().addAnimationFrameCallback(this, 0L);
        for (int i = 0; i < this.mStartListeners.size(); i++) {
            if (this.mStartListeners.get(i) != null) {
                this.mStartListeners.get(i).onAnimationStart(this);
            }
        }
        applyToAllAnimations(new MultiSpringAnimation$$ExternalSyntheticLambda0(0));
    }

    public void addEndListener(OnMultiAnimationEndListener onMultiAnimationEndListener) {
        if (this.mEndListeners.contains(onMultiAnimationEndListener)) {
            return;
        }
        this.mEndListeners.add(onMultiAnimationEndListener);
    }

    public void addLogicEndListener(OnMultiAnimationLogicEndListener onMultiAnimationLogicEndListener) {
        if (this.mLogicEndListeners.contains(onMultiAnimationLogicEndListener)) {
            return;
        }
        this.mLogicEndListeners.add(onMultiAnimationLogicEndListener);
    }

    public void addSpringHolder(OplusSpringHolder oplusSpringHolder) {
        if (oplusSpringHolder == null || this.mOplusSpringHolders.contains(oplusSpringHolder)) {
            return;
        }
        this.mOplusSpringHolders.add(oplusSpringHolder);
    }

    public void addStartListener(OnMultiAnimationStartListener onMultiAnimationStartListener) {
        if (this.mStartListeners.contains(onMultiAnimationStartListener)) {
            return;
        }
        this.mStartListeners.add(onMultiAnimationStartListener);
    }

    public void addUpdateListener(OnMultiAnimationUpdateListener onMultiAnimationUpdateListener) {
        if (isRunning()) {
            Log.w(TAG, "Error: Update listeners must be added before the animation.");
        } else {
            if (this.mUpdateListeners.contains(onMultiAnimationUpdateListener)) {
                return;
            }
            this.mUpdateListeners.add(onMultiAnimationUpdateListener);
        }
    }

    public void cancel() {
        if (this.mRunning) {
            this.mCancelRequest = true;
        }
    }

    public boolean doAnimationFrame(long j) {
        long j2 = this.mLastFrameTime;
        if (j2 == 0) {
            this.mLastFrameTime = j;
            setPropertyValue();
            return false;
        }
        this.mLastFrameTime = j;
        boolean[] zArr = {true};
        boolean[] zArr2 = {true};
        boolean zIsEnd = isEnd();
        MultiSpringAnimation$$ExternalSyntheticLambda1 multiSpringAnimation$$ExternalSyntheticLambda1 = new MultiSpringAnimation$$ExternalSyntheticLambda1();
        multiSpringAnimation$$ExternalSyntheticLambda1.f$0 = this;
        multiSpringAnimation$$ExternalSyntheticLambda1.f$1 = j - j2;
        multiSpringAnimation$$ExternalSyntheticLambda1.f$2 = zIsEnd;
        multiSpringAnimation$$ExternalSyntheticLambda1.f$3 = zArr2;
        multiSpringAnimation$$ExternalSyntheticLambda1.f$4 = zArr;
        VarHandle.storeStoreFence();
        applyToAllAnimations(multiSpringAnimation$$ExternalSyntheticLambda1);
        boolean z = this.mCancelRequest;
        if (zIsEnd) {
            this.mEndRequest = false;
            this.mCancelRequest = false;
        }
        setPropertyValue();
        if (zArr2[0] && !this.mNotifyLogicEnd) {
            this.mNotifyLogicEnd = true;
            logicEndAnimationInternal(z);
        }
        if (zArr[0]) {
            endAnimationInternal(z);
        }
        return zArr[0];
    }

    public ArrayList<OplusSpringHolder> getOplusSpringHolders() {
        return this.mOplusSpringHolders;
    }

    public int getType() {
        return this.mType;
    }

    public boolean isEnd() {
        return this.mEndRequest || this.mCancelRequest;
    }

    public boolean isLogicEnd() {
        return this.mOplusSpringHolders.stream().allMatch(new MultiSpringAnimation$$ExternalSyntheticLambda2());
    }

    public boolean isRunning() {
        return this.mRunning;
    }

    public void removeEndListener(OnMultiAnimationEndListener onMultiAnimationEndListener) {
        removeEntry(this.mEndListeners, onMultiAnimationEndListener);
    }

    public void removeLogicEndListener(OnMultiAnimationLogicEndListener onMultiAnimationLogicEndListener) {
        removeEntry(this.mLogicEndListeners, onMultiAnimationLogicEndListener);
    }

    public void removeUpdateListener(OnMultiAnimationUpdateListener onMultiAnimationUpdateListener) {
        removeEntry(this.mUpdateListeners, onMultiAnimationUpdateListener);
    }

    public void setPropertyValue() {
        applyToAllAnimations(new MultiSpringAnimation$$ExternalSyntheticLambda0(1));
        int i = 0;
        while (true) {
            int size = this.mUpdateListeners.size();
            ArrayList<OnMultiAnimationUpdateListener> arrayList = this.mUpdateListeners;
            if (i >= size) {
                removeNullEntries(arrayList);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    this.mUpdateListeners.get(i).onAnimationUpdate(this);
                }
                i++;
            }
        }
    }

    public void setStartCalLogic(boolean z) {
        this.mStartCalLogic = z;
        this.mNotifyLogicEnd = false;
        MultiSpringAnimation$$ExternalSyntheticLambda3 multiSpringAnimation$$ExternalSyntheticLambda3 = new MultiSpringAnimation$$ExternalSyntheticLambda3(1);
        multiSpringAnimation$$ExternalSyntheticLambda3.f$0 = z;
        VarHandle.storeStoreFence();
        applyToAllAnimations(multiSpringAnimation$$ExternalSyntheticLambda3);
    }

    public void skipToEnd() {
        if (this.mRunning) {
            this.mEndRequest = true;
        }
    }

    public void start() {
        applyToAllAnimations(new FlexibleTaskTransitionHandler$$ExternalSyntheticLambda19());
        if (this.mRunning) {
            return;
        }
        startAnimationInternal();
    }

    public MultiSpringAnimation() {
        this.mOplusSpringHolders = new ArrayList<>();
        this.mStartListeners = new ArrayList<>();
        this.mEndListeners = new ArrayList<>();
        this.mUpdateListeners = new ArrayList<>();
        this.mLogicEndListeners = new ArrayList<>();
        this.mRunning = false;
        this.mEndRequest = false;
        this.mCancelRequest = false;
        this.mLastFrameTime = 0L;
        this.mAnimationHandler = null;
        this.mStartCalLogic = false;
        this.mNotifyLogicEnd = false;
        this.mType = 0;
        this.mIsAbort = false;
    }
}
