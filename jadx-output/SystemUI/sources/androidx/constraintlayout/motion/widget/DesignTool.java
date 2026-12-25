package androidx.constraintlayout.motion.widget;

import android.content.res.Resources;
import android.util.Pair;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DesignTool {
    public String mLastEndState;
    public int mLastEndStateId;
    public String mLastStartState;
    public int mLastStartStateId;
    public MotionLayout mMotionLayout;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map.put(Pair.create(4, 4), "layout_constraintBottom_toBottomOf");
        map.put(Pair.create(4, 3), "layout_constraintBottom_toTopOf");
        map.put(Pair.create(3, 4), "layout_constraintTop_toBottomOf");
        map.put(Pair.create(3, 3), "layout_constraintTop_toTopOf");
        map.put(Pair.create(6, 6), "layout_constraintStart_toStartOf");
        map.put(Pair.create(6, 7), "layout_constraintStart_toEndOf");
        map.put(Pair.create(7, 6), "layout_constraintEnd_toStartOf");
        map.put(Pair.create(7, 7), "layout_constraintEnd_toEndOf");
        map.put(Pair.create(1, 1), "layout_constraintLeft_toLeftOf");
        map.put(Pair.create(1, 2), "layout_constraintLeft_toRightOf");
        map.put(Pair.create(2, 2), "layout_constraintRight_toRightOf");
        map.put(Pair.create(2, 1), "layout_constraintRight_toLeftOf");
        map.put(Pair.create(5, 5), "layout_constraintBaseline_toBaselineOf");
        map2.put("layout_constraintBottom_toBottomOf", "layout_marginBottom");
        map2.put("layout_constraintBottom_toTopOf", "layout_marginBottom");
        map2.put("layout_constraintTop_toBottomOf", "layout_marginTop");
        map2.put("layout_constraintTop_toTopOf", "layout_marginTop");
        map2.put("layout_constraintStart_toStartOf", "layout_marginStart");
        map2.put("layout_constraintStart_toEndOf", "layout_marginStart");
        map2.put("layout_constraintEnd_toStartOf", "layout_marginEnd");
        map2.put("layout_constraintEnd_toEndOf", "layout_marginEnd");
        map2.put("layout_constraintLeft_toLeftOf", "layout_marginLeft");
        map2.put("layout_constraintLeft_toRightOf", "layout_marginLeft");
        map2.put("layout_constraintRight_toRightOf", "layout_marginRight");
        map2.put("layout_constraintRight_toLeftOf", "layout_marginRight");
    }

    public String getEndState() {
        MotionLayout motionLayout = this.mMotionLayout;
        int endState = motionLayout.getEndState();
        if (this.mLastEndStateId == endState) {
            return this.mLastEndState;
        }
        MotionScene motionScene = motionLayout.mScene;
        String strLookUpConstraintName = motionScene == null ? null : motionScene.lookUpConstraintName(endState);
        if (strLookUpConstraintName != null) {
            this.mLastEndState = strLookUpConstraintName;
            this.mLastEndStateId = endState;
        }
        return strLookUpConstraintName;
    }

    public float getProgress() {
        return this.mMotionLayout.getProgress();
    }

    public String getStartState() {
        MotionLayout motionLayout = this.mMotionLayout;
        int startState = motionLayout.getStartState();
        if (this.mLastStartStateId == startState) {
            return this.mLastStartState;
        }
        MotionScene motionScene = motionLayout.mScene;
        String strLookUpConstraintName = motionScene == null ? null : motionScene.lookUpConstraintName(startState);
        if (strLookUpConstraintName != null) {
            this.mLastStartState = strLookUpConstraintName;
            this.mLastStartStateId = startState;
        }
        MotionScene motionScene2 = motionLayout.mScene;
        if (motionScene2 == null) {
            return null;
        }
        return motionScene2.lookUpConstraintName(startState);
    }

    public String getState() {
        if (this.mLastStartState != null && this.mLastEndState != null) {
            float progress = getProgress();
            if (progress <= 0.01f) {
                return this.mLastStartState;
            }
            if (progress >= 0.99f) {
                return this.mLastEndState;
            }
        }
        return this.mLastStartState;
    }

    public long getTransitionTimeMs() {
        return this.mMotionLayout.getTransitionTimeMs();
    }

    public void setState(String str) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        Integer num;
        MotionLayout motionLayout = this.mMotionLayout;
        if (str == null) {
            str = "motion_base";
        }
        if (Objects.equals(this.mLastStartState, str)) {
            return;
        }
        this.mLastStartState = str;
        this.mLastEndState = null;
        if (motionLayout.mScene == null) {
            motionLayout.mScene = null;
        }
        MotionScene motionScene = motionLayout.mScene;
        int iIntValue = 0;
        if (motionScene != null && (num = (Integer) motionScene.mConstraintSetIdMap.get(str)) != null) {
            iIntValue = num.intValue();
        }
        this.mLastStartStateId = iIntValue;
        if (iIntValue != 0) {
            if (iIntValue == motionLayout.getStartState()) {
                motionLayout.setProgress(0.0f);
            } else if (iIntValue == motionLayout.getEndState()) {
                motionLayout.setProgress(1.0f);
            } else {
                motionLayout.transitionToState(iIntValue);
                motionLayout.setProgress(1.0f);
            }
        }
        motionLayout.requestLayout();
    }

    public void setToolPosition(float f) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        MotionLayout motionLayout = this.mMotionLayout;
        if (motionLayout.mScene == null) {
            motionLayout.mScene = null;
        }
        motionLayout.setProgress(f);
        motionLayout.evaluate(true);
        motionLayout.requestLayout();
        motionLayout.invalidate();
    }
}
