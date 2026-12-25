package androidx.constraintlayout.motion.widget;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.SharedValues;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ViewTransitionController {
    public ArrayList mAnimations;
    public MotionLayout mMotionLayout;
    public HashSet mRelatedViews;
    public ArrayList mRemoveList;
    public String mTAG;
    public ArrayList mViewTransitions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.constraintlayout.motion.widget.ViewTransitionController$1, reason: invalid class name */
    public final class AnonymousClass1 {
    }

    public static void listenForSharedVariable(ViewTransition viewTransition) {
        viewTransition.getSharedValueID();
        viewTransition.getSharedValue();
        SharedValues sharedValues = ConstraintLayout.getSharedValues();
        int sharedValueID = viewTransition.getSharedValueID();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        HashSet hashSet = (HashSet) sharedValues.mValuesListeners.get(Integer.valueOf(sharedValueID));
        if (hashSet == null) {
            hashSet = new HashSet();
            sharedValues.mValuesListeners.put(Integer.valueOf(sharedValueID), hashSet);
        }
        hashSet.add(new WeakReference(anonymousClass1));
    }
}
