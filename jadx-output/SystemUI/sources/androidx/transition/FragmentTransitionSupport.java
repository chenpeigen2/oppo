package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.CancellationSignal;
import androidx.fragment.app.DefaultSpecialEffectsController$$ExternalSyntheticLambda0;
import androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransitionImpl;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class FragmentTransitionSupport extends FragmentTransitionImpl {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.transition.FragmentTransitionSupport$1, reason: invalid class name */
    public final class AnonymousClass1 extends Transition.EpicenterCallback {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Rect val$epicenter;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.transition.Transition.EpicenterCallback
        public final Rect onGetEpicenter() {
            switch (this.$r8$classId) {
                case 0:
                    break;
                default:
                    if (!this.val$epicenter.isEmpty()) {
                        break;
                    }
                    break;
            }
            return this.val$epicenter;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.transition.FragmentTransitionSupport$2, reason: invalid class name */
    public final class AnonymousClass2 implements Transition.TransitionListener {
        public /* synthetic */ ArrayList val$exitingViews;
        public /* synthetic */ View val$fragmentView;

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionCancel(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.val$fragmentView.setVisibility(8);
            int size = this.val$exitingViews.size();
            for (int i = 0; i < size; i++) {
                ((View) this.val$exitingViews.get(i)).setVisibility(0);
            }
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionPause() {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionResume() {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionStart(Transition transition) {
            transition.removeListener(this);
            transition.addListener(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.transition.FragmentTransitionSupport$3, reason: invalid class name */
    public final class AnonymousClass3 extends TransitionListenerAdapter {
        public /* synthetic */ FragmentTransitionSupport this$0;
        public /* synthetic */ Object val$enterTransition;
        public /* synthetic */ ArrayList val$enteringViews;
        public /* synthetic */ Object val$sharedElementTransition;
        public /* synthetic */ ArrayList val$sharedElementsIn;

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public final void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public final void onTransitionStart(Transition transition) {
            FragmentTransitionSupport fragmentTransitionSupport = this.this$0;
            Object obj = this.val$enterTransition;
            if (obj != null) {
                fragmentTransitionSupport.replaceTargets(obj, this.val$enteringViews, null);
            }
            Object obj2 = this.val$sharedElementTransition;
            if (obj2 != null) {
                fragmentTransitionSupport.replaceTargets(obj2, this.val$sharedElementsIn, null);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.transition.FragmentTransitionSupport$4, reason: invalid class name */
    public final class AnonymousClass4 implements Transition.TransitionListener {
        public /* synthetic */ Runnable val$transitionCompleteRunnable;

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionCancel(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionEnd(Transition transition) {
            this.val$transitionCompleteRunnable.run();
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionPause() {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionResume() {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionStart(Transition transition) {
        }
    }

    public static boolean hasSimpleTarget(Transition transition) {
        return (FragmentTransitionImpl.isNullOrEmpty(transition.getTargetIds()) && FragmentTransitionImpl.isNullOrEmpty(transition.getTargetNames()) && FragmentTransitionImpl.isNullOrEmpty(transition.getTargetTypes())) ? false : true;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void addTarget(View view, Object obj) {
        ((Transition) obj).addTarget(view);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void addTargets(ArrayList arrayList, Object obj) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                addTargets(arrayList, transitionSet.getTransitionAt(i));
                i++;
            }
            return;
        }
        if (hasSimpleTarget(transition) || !FragmentTransitionImpl.isNullOrEmpty(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            transition.addTarget((View) arrayList.get(i));
            i++;
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void animateToEnd(Object obj) {
        Transition.SeekController seekController = (Transition.SeekController) ((TransitionSeekController) obj);
        if (seekController.mIsReady) {
            seekController.ensureAnimation$1();
            seekController.mSpringAnimation.animateToFinalPosition(seekController.getDurationMillis() + 1);
        } else {
            seekController.mOnReady = 1;
            seekController.mResetToStartState = null;
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void animateToStart(Object obj, DefaultSpecialEffectsController$$ExternalSyntheticLambda0 defaultSpecialEffectsController$$ExternalSyntheticLambda0) {
        Transition.SeekController seekController = (Transition.SeekController) ((TransitionSeekController) obj);
        seekController.mResetToStartState = defaultSpecialEffectsController$$ExternalSyntheticLambda0;
        if (!seekController.mIsReady) {
            seekController.mOnReady = 2;
        } else {
            seekController.ensureAnimation$1();
            seekController.mSpringAnimation.animateToFinalPosition(0.0f);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void beginDelayedTransition(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final boolean canHandle(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final Object cloneTransition(Object obj) {
        if (obj != null) {
            return ((Transition) obj).mo4802clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final Object controlDelayedTransition(ViewGroup viewGroup, Object obj) {
        Transition transition = (Transition) obj;
        ArrayList arrayList = TransitionManager.sPendingTransitions;
        if (!arrayList.contains(viewGroup) && viewGroup.isLaidOut()) {
            if (transition.isSeekingSupported()) {
                arrayList.add(viewGroup);
                Transition transitionClone = transition.mo4802clone();
                TransitionSet transitionSet = new TransitionSet();
                transitionSet.addTransition(transitionClone);
                TransitionManager.sceneChangeSetup(viewGroup, transitionSet);
                viewGroup.setTag(R.id.transition_current_scene, null);
                TransitionManager.MultiListener multiListener = new TransitionManager.MultiListener();
                multiListener.mTransition = transitionSet;
                multiListener.mSceneRoot = viewGroup;
                viewGroup.addOnAttachStateChangeListener(multiListener);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(multiListener);
                viewGroup.invalidate();
                return transitionSet.createSeekController();
            }
            Path$$ExternalSyntheticBUOutline0.m("The Transition must support seeking.");
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final boolean isSeekingSupported(Object obj) {
        boolean zIsSeekingSupported = ((Transition) obj).isSeekingSupported();
        if (!zIsSeekingSupported) {
            Objects.toString(obj);
        }
        return zIsSeekingSupported;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final Object mergeTransitionsInSequence(Object obj, Object obj2, Object obj3) {
        Transition ordering = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (ordering != null && transition != null) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(ordering);
            transitionSet.addTransition(transition);
            ordering = transitionSet.setOrdering(1);
        } else if (ordering == null) {
            ordering = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return ordering;
        }
        TransitionSet transitionSet2 = new TransitionSet();
        if (ordering != null) {
            transitionSet2.addTransition(ordering);
        }
        transitionSet2.addTransition(transition2);
        return transitionSet2;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final Object mergeTransitionsTogether(Object obj, Object obj2) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        transitionSet.addTransition((Transition) obj2);
        return transitionSet;
    }

    public final void replaceTargets(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                replaceTargets(transitionSet.getTransitionAt(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (hasSimpleTarget(transition)) {
            return;
        }
        List<View> targets = transition.getTargets();
        if (targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                transition.addTarget((View) arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                transition.removeTarget((View) arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void scheduleHideFragmentView(Object obj, View view, ArrayList arrayList) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.val$fragmentView = view;
        anonymousClass2.val$exitingViews = arrayList;
        VarHandle.storeStoreFence();
        ((Transition) obj).addListener(anonymousClass2);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void scheduleRemoveTargets(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.val$enterTransition = obj2;
        anonymousClass3.val$enteringViews = arrayList;
        anonymousClass3.val$sharedElementTransition = obj3;
        anonymousClass3.val$sharedElementsIn = arrayList2;
        VarHandle.storeStoreFence();
        ((Transition) obj).addListener(anonymousClass3);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void setCurrentPlayTime(Object obj, float f) {
        TransitionSeekController transitionSeekController = (TransitionSeekController) obj;
        if (((Transition.SeekController) transitionSeekController).mIsReady) {
            Transition.SeekController seekController = (Transition.SeekController) transitionSeekController;
            long durationMillis = (long) (f * seekController.getDurationMillis());
            if (durationMillis == 0) {
                durationMillis = 1;
            }
            if (durationMillis == seekController.getDurationMillis()) {
                durationMillis = seekController.getDurationMillis() - 1;
            }
            seekController.setCurrentPlayTimeMillis(durationMillis);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void setEpicenter(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            FragmentTransitionImpl.getBoundsOnScreen(rect, view);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.val$epicenter = rect;
            VarHandle.storeStoreFence();
            ((Transition) obj).setEpicenterCallback(anonymousClass1);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void setListenerForTransitionEnd(Object obj, CancellationSignal cancellationSignal, DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0 defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0, Runnable runnable) {
        Transition transition = (Transition) obj;
        FragmentTransitionSupport$$ExternalSyntheticLambda0 fragmentTransitionSupport$$ExternalSyntheticLambda0 = new FragmentTransitionSupport$$ExternalSyntheticLambda0();
        fragmentTransitionSupport$$ExternalSyntheticLambda0.f$0 = defaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0;
        fragmentTransitionSupport$$ExternalSyntheticLambda0.f$1 = transition;
        fragmentTransitionSupport$$ExternalSyntheticLambda0.f$2 = runnable;
        VarHandle.storeStoreFence();
        cancellationSignal.setOnCancelListener(fragmentTransitionSupport$$ExternalSyntheticLambda0);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.val$transitionCompleteRunnable = runnable;
        VarHandle.storeStoreFence();
        transition.addListener(anonymousClass4);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void setSharedElementTargets(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            FragmentTransitionImpl.bfsAddViewChildren((View) arrayList.get(i), targets);
        }
        targets.add(view);
        arrayList.add(view);
        addTargets(arrayList, transitionSet);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void swapSharedElementTargets(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            replaceTargets(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final Object wrapTransitionInSet(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final boolean isSeekingSupported() {
        return true;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void setEpicenter(Object obj, Rect rect) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.val$epicenter = rect;
        VarHandle.storeStoreFence();
        ((Transition) obj).setEpicenterCallback(anonymousClass1);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public final void setListenerForTransitionEnd(Fragment fragment, Object obj, CancellationSignal cancellationSignal, Runnable runnable) {
        setListenerForTransitionEnd(obj, cancellationSignal, (DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0) null, runnable);
    }
}
