package androidx.fragment.app;

import android.util.Log;
import androidx.activity.BackEventCompat;
import androidx.activity.OnBackPressedCallback;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FragmentManagerImpl extends FragmentManager {
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.fragment.app.FragmentManager$1] */
    public FragmentManagerImpl() {
        this.mPendingActions = new ArrayList();
        FragmentStore fragmentStore = new FragmentStore();
        fragmentStore.mAdded = new ArrayList();
        fragmentStore.mActive = new HashMap();
        fragmentStore.mSavedState = new HashMap();
        VarHandle.storeStoreFence();
        this.mFragmentStore = fragmentStore;
        this.mBackStack = new ArrayList();
        FragmentLayoutInflaterFactory fragmentLayoutInflaterFactory = new FragmentLayoutInflaterFactory();
        fragmentLayoutInflaterFactory.mFragmentManager = this;
        VarHandle.storeStoreFence();
        this.mLayoutInflaterFactory = fragmentLayoutInflaterFactory;
        this.mTransitioningOp = null;
        this.mHandlingTransitioningOp = false;
        this.mOnBackPressedCallback = new OnBackPressedCallback() { // from class: androidx.fragment.app.FragmentManager.1
            public AnonymousClass1() {
                super(false);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackCancelled() {
                boolean zIsLoggingEnabled = FragmentManager.isLoggingEnabled(3);
                FragmentManagerImpl fragmentManagerImpl = this.this$0;
                if (zIsLoggingEnabled) {
                    Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + fragmentManagerImpl);
                }
                if (FragmentManager.isLoggingEnabled(3)) {
                    Log.d("FragmentManager", "cancelBackStackTransition for transition " + fragmentManagerImpl.mTransitioningOp);
                }
                BackStackRecord backStackRecord = fragmentManagerImpl.mTransitioningOp;
                if (backStackRecord != null) {
                    backStackRecord.mCommitted = false;
                    backStackRecord.collapseOps();
                    BackStackRecord backStackRecord2 = fragmentManagerImpl.mTransitioningOp;
                    FragmentManager$$ExternalSyntheticLambda5 fragmentManager$$ExternalSyntheticLambda5 = new FragmentManager$$ExternalSyntheticLambda5();
                    fragmentManager$$ExternalSyntheticLambda5.f$0 = fragmentManagerImpl;
                    VarHandle.storeStoreFence();
                    if (backStackRecord2.mCommitRunnables == null) {
                        backStackRecord2.mCommitRunnables = new ArrayList();
                    }
                    backStackRecord2.mCommitRunnables.add(fragmentManager$$ExternalSyntheticLambda5);
                    fragmentManagerImpl.mTransitioningOp.commit();
                    fragmentManagerImpl.mHandlingTransitioningOp = true;
                    fragmentManagerImpl.execPendingActions(true);
                    fragmentManagerImpl.forcePostponedTransactions();
                    fragmentManagerImpl.mHandlingTransitioningOp = false;
                    fragmentManagerImpl.mTransitioningOp = null;
                }
            }

            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackPressed() {
                boolean zIsLoggingEnabled = FragmentManager.isLoggingEnabled(3);
                FragmentManagerImpl fragmentManagerImpl = this.this$0;
                if (zIsLoggingEnabled) {
                    Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + fragmentManagerImpl);
                }
                AnonymousClass1 anonymousClass1 = fragmentManagerImpl.mOnBackPressedCallback;
                fragmentManagerImpl.mHandlingTransitioningOp = true;
                fragmentManagerImpl.execPendingActions(true);
                int i = 0;
                fragmentManagerImpl.mHandlingTransitioningOp = false;
                if (fragmentManagerImpl.mTransitioningOp == null) {
                    if (anonymousClass1.isEnabled) {
                        if (FragmentManager.isLoggingEnabled(3)) {
                            Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                        }
                        fragmentManagerImpl.popBackStackImmediate();
                        return;
                    } else {
                        if (FragmentManager.isLoggingEnabled(3)) {
                            Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                        }
                        fragmentManagerImpl.mOnBackPressedDispatcher.onBackPressed();
                        return;
                    }
                }
                if (!fragmentManagerImpl.mBackStackChangeListeners.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(FragmentManager.fragmentsFromRecord(fragmentManagerImpl.mTransitioningOp));
                    ArrayList arrayList = fragmentManagerImpl.mBackStackChangeListeners;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj != null) {
                            Status$$ExternalSyntheticBUOutline0.m();
                            return;
                        }
                        Iterator it = linkedHashSet.iterator();
                        if (it.hasNext()) {
                            throw null;
                        }
                    }
                }
                ArrayList arrayList2 = fragmentManagerImpl.mTransitioningOp.mOps;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    Fragment fragment = ((FragmentTransaction.Op) obj2).mFragment;
                    if (fragment != null) {
                        fragment.mTransitioning = false;
                    }
                }
                Iterator it2 = ((HashSet) fragmentManagerImpl.collectChangedControllers(new ArrayList(Collections.singletonList(fragmentManagerImpl.mTransitioningOp)), 0, 1)).iterator();
                while (it2.hasNext()) {
                    ((SpecialEffectsController) it2.next()).completeBack();
                }
                ArrayList arrayList3 = fragmentManagerImpl.mTransitioningOp.mOps;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    Fragment fragment2 = ((FragmentTransaction.Op) obj3).mFragment;
                    if (fragment2 != null && fragment2.mContainer == null) {
                        fragmentManagerImpl.createOrGetFragmentStateManager(fragment2).moveToExpectedState();
                    }
                }
                fragmentManagerImpl.mTransitioningOp = null;
                fragmentManagerImpl.updateOnBackPressedCallbackEnabled();
                if (FragmentManager.isLoggingEnabled(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + anonymousClass1.isEnabled + " for  FragmentManager " + fragmentManagerImpl);
                }
            }

            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackProgressed(BackEventCompat backEventCompat) {
                boolean zIsLoggingEnabled = FragmentManager.isLoggingEnabled(2);
                FragmentManagerImpl fragmentManagerImpl = this.this$0;
                if (zIsLoggingEnabled) {
                    Objects.toString(fragmentManagerImpl);
                }
                if (fragmentManagerImpl.mTransitioningOp != null) {
                    Iterator it = ((HashSet) fragmentManagerImpl.collectChangedControllers(new ArrayList(Collections.singletonList(fragmentManagerImpl.mTransitioningOp)), 0, 1)).iterator();
                    while (it.hasNext()) {
                        ((SpecialEffectsController) it.next()).processProgress(backEventCompat);
                    }
                    Iterator it2 = fragmentManagerImpl.mBackStackChangeListeners.iterator();
                    if (it2.hasNext()) {
                        throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it2);
                    }
                }
            }

            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackStarted(BackEventCompat backEventCompat) {
                boolean zIsLoggingEnabled = FragmentManager.isLoggingEnabled(3);
                FragmentManagerImpl fragmentManagerImpl = this.this$0;
                if (zIsLoggingEnabled) {
                    Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + fragmentManagerImpl);
                }
                fragmentManagerImpl.endAnimatingAwayFragments();
                PrepareBackStackTransitionState prepareBackStackTransitionState = new PrepareBackStackTransitionState();
                prepareBackStackTransitionState.this$0 = fragmentManagerImpl;
                VarHandle.storeStoreFence();
                fragmentManagerImpl.enqueueAction(prepareBackStackTransitionState, false);
            }
        };
        this.mBackStackIndex = new AtomicInteger();
        this.mBackStackStates = Collections.synchronizedMap(new HashMap());
        this.mResults = Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        this.mBackStackChangeListeners = new ArrayList();
        this.mLifecycleCallbacksDispatcher = new FragmentLifecycleCallbacksDispatcher(this);
        this.mOnAttachListeners = new CopyOnWriteArrayList();
        FragmentManager$$ExternalSyntheticLambda0 fragmentManager$$ExternalSyntheticLambda0 = new FragmentManager$$ExternalSyntheticLambda0(0);
        fragmentManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnConfigurationChangedListener = fragmentManager$$ExternalSyntheticLambda0;
        FragmentManager$$ExternalSyntheticLambda0 fragmentManager$$ExternalSyntheticLambda02 = new FragmentManager$$ExternalSyntheticLambda0(1);
        fragmentManager$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnTrimMemoryListener = fragmentManager$$ExternalSyntheticLambda02;
        FragmentManager$$ExternalSyntheticLambda0 fragmentManager$$ExternalSyntheticLambda03 = new FragmentManager$$ExternalSyntheticLambda0(2);
        fragmentManager$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnMultiWindowModeChangedListener = fragmentManager$$ExternalSyntheticLambda03;
        FragmentManager$$ExternalSyntheticLambda0 fragmentManager$$ExternalSyntheticLambda04 = new FragmentManager$$ExternalSyntheticLambda0(3);
        fragmentManager$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnPictureInPictureModeChangedListener = fragmentManager$$ExternalSyntheticLambda04;
        FragmentManager.AnonymousClass2 anonymousClass2 = new FragmentManager.AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMenuProvider = anonymousClass2;
        this.mCurState = -1;
        this.mFragmentFactory = null;
        FragmentManager.AnonymousClass3 anonymousClass3 = new FragmentManager.AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHostFragmentFactory = anonymousClass3;
        this.mSpecialEffectsControllerFactory = null;
        this.mDefaultSpecialEffectsControllerFactory = new FragmentManager.AnonymousClass4();
        this.mLaunchedFragments = new ArrayDeque();
        FragmentManager.AnonymousClass5 anonymousClass5 = new FragmentManager.AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mExecCommit = anonymousClass5;
    }
}
