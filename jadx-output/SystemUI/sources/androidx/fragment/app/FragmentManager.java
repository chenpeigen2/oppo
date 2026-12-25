package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts$RequestMultiplePermissions;
import androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.content.OnConfigurationChangedProvider;
import androidx.core.content.OnTrimMemoryProvider;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManagerViewModel;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.recordissue.IssueRecordingState;
import com.google.gson.stream.JsonReader$$ExternalSyntheticBUOutline0;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FragmentManager {
    public ArrayList mBackStack;
    public ArrayList mBackStackChangeListeners;
    public AtomicInteger mBackStackIndex;
    public Map mBackStackStates;
    public FragmentContainer mContainer;
    public ArrayList mCreatedMenus;
    public int mCurState;
    public AnonymousClass4 mDefaultSpecialEffectsControllerFactory;
    public boolean mDestroyed;
    public AnonymousClass5 mExecCommit;
    public boolean mExecutingActions;
    public FragmentFactory mFragmentFactory;
    public FragmentStore mFragmentStore;
    public boolean mHandlingTransitioningOp;
    public boolean mHavePendingDeferredStart;
    public FragmentHostCallback mHost;
    public AnonymousClass3 mHostFragmentFactory;
    public ArrayDeque mLaunchedFragments;
    public FragmentLayoutInflaterFactory mLayoutInflaterFactory;
    public FragmentLifecycleCallbacksDispatcher mLifecycleCallbacksDispatcher;
    public AnonymousClass2 mMenuProvider;
    public boolean mNeedMenuInvalidate;
    public FragmentManagerViewModel mNonConfig;
    public CopyOnWriteArrayList mOnAttachListeners;
    public AnonymousClass1 mOnBackPressedCallback;
    public OnBackPressedDispatcher mOnBackPressedDispatcher;
    public FragmentManager$$ExternalSyntheticLambda0 mOnConfigurationChangedListener;
    public FragmentManager$$ExternalSyntheticLambda0 mOnMultiWindowModeChangedListener;
    public FragmentManager$$ExternalSyntheticLambda0 mOnPictureInPictureModeChangedListener;
    public FragmentManager$$ExternalSyntheticLambda0 mOnTrimMemoryListener;
    public Fragment mParent;
    public ArrayList mPendingActions;
    public Fragment mPrimaryNav;
    public ActivityResultLauncher mRequestPermissions;
    public Map mResults;
    public SpecialEffectsControllerFactory mSpecialEffectsControllerFactory;
    public ActivityResultLauncher mStartActivityForResult;
    public ActivityResultLauncher mStartIntentSenderForResult;
    public boolean mStateSaved;
    public boolean mStopped;
    public FragmentStrictMode.Policy mStrictModePolicy;
    public ArrayList mTmpAddedFragments;
    public ArrayList mTmpIsPop;
    public ArrayList mTmpRecords;
    public BackStackRecord mTransitioningOp;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.fragment.app.FragmentManager$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass2 implements MenuProvider {
        public /* synthetic */ FragmentManagerImpl this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.fragment.app.FragmentManager$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass3 extends FragmentFactory {
        public /* synthetic */ FragmentManagerImpl this$0;

        @Override // androidx.fragment.app.FragmentFactory
        public final Fragment instantiate(String str) {
            FragmentManagerImpl fragmentManagerImpl = this.this$0;
            FragmentHostCallback host = fragmentManagerImpl.getHost();
            Context context = fragmentManagerImpl.getHost().getContext();
            host.getClass();
            return Fragment.instantiate(context, str, null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.fragment.app.FragmentManager$4, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass4 implements SpecialEffectsControllerFactory {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.fragment.app.FragmentManager$5, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass5 implements Runnable {
        public /* synthetic */ FragmentManagerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.execPendingActions(true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.fragment.app.FragmentManager$7, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass7 implements FragmentOnAttachListener {
        public /* synthetic */ Fragment val$parent;

        @Override // androidx.fragment.app.FragmentOnAttachListener
        public final void onAttachFragment$1(Fragment fragment) {
            this.val$parent.onAttachFragment(fragment);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.fragment.app.FragmentManager$8, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass8 implements ActivityResultCallback {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ FragmentManager this$0;

        public /* synthetic */ AnonymousClass8(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    ActivityResult activityResult = (ActivityResult) obj;
                    FragmentManager fragmentManager = this.this$0;
                    LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) fragmentManager.mLaunchedFragments.pollLast();
                    if (launchedFragmentInfo == null) {
                        Log.w("FragmentManager", "No Activities were started for result for " + this);
                        break;
                    } else {
                        String str = launchedFragmentInfo.mWho;
                        int i = launchedFragmentInfo.mRequestCode;
                        Fragment fragmentFindFragmentByWho = fragmentManager.mFragmentStore.findFragmentByWho(str);
                        if (fragmentFindFragmentByWho == null) {
                            MotionLayout$$ExternalSyntheticOutline0.m("Activity result delivered for unknown Fragment ", str, "FragmentManager");
                            break;
                        } else {
                            fragmentFindFragmentByWho.onActivityResult(i, activityResult.getResultCode(), activityResult.getData());
                            break;
                        }
                    }
                case 1:
                    Map map = (Map) obj;
                    FragmentManager fragmentManager2 = this.this$0;
                    String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                    ArrayList arrayList = new ArrayList(map.values());
                    int[] iArr = new int[arrayList.size()];
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        iArr[i2] = ((Boolean) arrayList.get(i2)).booleanValue() ? 0 : -1;
                    }
                    LaunchedFragmentInfo launchedFragmentInfo2 = (LaunchedFragmentInfo) fragmentManager2.mLaunchedFragments.pollFirst();
                    if (launchedFragmentInfo2 == null) {
                        Log.w("FragmentManager", "No permissions were requested for " + this);
                        break;
                    } else {
                        String str2 = launchedFragmentInfo2.mWho;
                        int i3 = launchedFragmentInfo2.mRequestCode;
                        Fragment fragmentFindFragmentByWho2 = fragmentManager2.mFragmentStore.findFragmentByWho(str2);
                        if (fragmentFindFragmentByWho2 == null) {
                            MotionLayout$$ExternalSyntheticOutline0.m("Permission request result delivered for unknown Fragment ", str2, "FragmentManager");
                            break;
                        } else {
                            fragmentFindFragmentByWho2.onRequestPermissionsResult(i3, strArr, iArr);
                            break;
                        }
                    }
                default:
                    ActivityResult activityResult2 = (ActivityResult) obj;
                    FragmentManager fragmentManager3 = this.this$0;
                    LaunchedFragmentInfo launchedFragmentInfo3 = (LaunchedFragmentInfo) fragmentManager3.mLaunchedFragments.pollFirst();
                    if (launchedFragmentInfo3 == null) {
                        Log.w("FragmentManager", "No IntentSenders were started for " + this);
                        break;
                    } else {
                        String str3 = launchedFragmentInfo3.mWho;
                        int i4 = launchedFragmentInfo3.mRequestCode;
                        Fragment fragmentFindFragmentByWho3 = fragmentManager3.mFragmentStore.findFragmentByWho(str3);
                        if (fragmentFindFragmentByWho3 == null) {
                            MotionLayout$$ExternalSyntheticOutline0.m("Intent Sender result delivered for unknown Fragment ", str3, "FragmentManager");
                            break;
                        } else {
                            fragmentFindFragmentByWho3.onActivityResult(i4, activityResult2.getResultCode(), activityResult2.getData());
                            break;
                        }
                    }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface BackStackEntry {
        @Deprecated
        CharSequence getBreadCrumbShortTitle();

        @Deprecated
        int getBreadCrumbShortTitleRes();

        @Deprecated
        CharSequence getBreadCrumbTitle();

        @Deprecated
        int getBreadCrumbTitleRes();

        int getId();

        String getName();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class FragmentIntentSenderContract extends ActivityResultContract {
        @Override // androidx.activity.result.contract.ActivityResultContract
        public final Intent createIntent(Context context, Object obj) {
            Bundle bundleExtra;
            IntentSenderRequest intentSenderRequestBuild = (IntentSenderRequest) obj;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent fillInIntent = intentSenderRequestBuild.getFillInIntent();
            if (fillInIntent != null && (bundleExtra = fillInIntent.getBundleExtra(ActivityResultContracts$StartActivityForResult.EXTRA_ACTIVITY_OPTIONS_BUNDLE)) != null) {
                intent.putExtra(ActivityResultContracts$StartActivityForResult.EXTRA_ACTIVITY_OPTIONS_BUNDLE, bundleExtra);
                fillInIntent.removeExtra(ActivityResultContracts$StartActivityForResult.EXTRA_ACTIVITY_OPTIONS_BUNDLE);
                if (fillInIntent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequestBuild = new IntentSenderRequest.Builder(intentSenderRequestBuild.getIntentSender()).setFillInIntent(null).setFlags(intentSenderRequestBuild.getFlagsValues(), intentSenderRequestBuild.getFlagsMask()).build();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequestBuild);
            if (FragmentManager.isLoggingEnabled(2)) {
                intent.toString();
            }
            return intent;
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public final Object parseResult(int i, Intent intent) {
            return new ActivityResult(i, intent);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract class FragmentLifecycleCallbacks {
        public void onFragmentAttached(Fragment fragment) {
        }

        public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new AnonymousClass1();
        public int mRequestCode;
        public String mWho;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.fragment.app.FragmentManager$LaunchedFragmentInfo$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                LaunchedFragmentInfo launchedFragmentInfo = new LaunchedFragmentInfo();
                launchedFragmentInfo.mWho = parcel.readString();
                launchedFragmentInfo.mRequestCode = parcel.readInt();
                return launchedFragmentInfo;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new LaunchedFragmentInfo[i];
            }
        }

        public LaunchedFragmentInfo(String str, int i) {
            this.mWho = str;
            this.mRequestCode = i;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.mWho);
            parcel.writeInt(this.mRequestCode);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface OpGenerator {
        boolean generateOps(ArrayList arrayList, ArrayList arrayList2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class PopBackStackState implements OpGenerator {
        public int mId;
        public /* synthetic */ FragmentManager this$0;

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        public final boolean generateOps(ArrayList arrayList, ArrayList arrayList2) {
            int i = this.mId;
            FragmentManager fragmentManager = this.this$0;
            Fragment fragment = fragmentManager.mPrimaryNav;
            if (fragment == null || i >= 0 || !fragment.getChildFragmentManager().popBackStackImmediate(-1, 0)) {
                return fragmentManager.popBackStackState(arrayList, arrayList2, i, 1);
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class PrepareBackStackTransitionState implements OpGenerator {
        public /* synthetic */ FragmentManagerImpl this$0;

        @Override // androidx.fragment.app.FragmentManager.OpGenerator
        public final boolean generateOps(ArrayList arrayList, ArrayList arrayList2) {
            boolean zPopBackStackState;
            FragmentManagerImpl fragmentManagerImpl = this.this$0;
            if (FragmentManager.isLoggingEnabled(2)) {
                Objects.toString(fragmentManagerImpl.mPendingActions);
            }
            if (fragmentManagerImpl.mBackStack.isEmpty()) {
                Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
                zPopBackStackState = false;
            } else {
                BackStackRecord backStackRecord = (BackStackRecord) OpaqueKey$$ExternalSyntheticOutline0.m(fragmentManagerImpl.mBackStack, 1);
                fragmentManagerImpl.mTransitioningOp = backStackRecord;
                ArrayList arrayList3 = backStackRecord.mOps;
                int size = arrayList3.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList3.get(i);
                    i++;
                    Fragment fragment = ((FragmentTransaction.Op) obj).mFragment;
                    if (fragment != null) {
                        fragment.mTransitioning = true;
                    }
                }
                zPopBackStackState = fragmentManagerImpl.popBackStackState(arrayList, arrayList2, -1, 0);
            }
            if (!fragmentManagerImpl.mBackStackChangeListeners.isEmpty() && arrayList.size() > 0) {
                ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    linkedHashSet.addAll(FragmentManager.fragmentsFromRecord((BackStackRecord) obj2));
                }
                ArrayList arrayList4 = fragmentManagerImpl.mBackStackChangeListeners;
                int size3 = arrayList4.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj3 = arrayList4.get(i3);
                    i3++;
                    if (obj3 != null) {
                        Status$$ExternalSyntheticBUOutline0.m();
                        return false;
                    }
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        throw null;
                    }
                }
            }
            return zPopBackStackState;
        }
    }

    public static Set fragmentsFromRecord(BackStackRecord backStackRecord) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < backStackRecord.mOps.size(); i++) {
            Fragment fragment = ((FragmentTransaction.Op) backStackRecord.mOps.get(i)).mFragment;
            if (fragment != null && backStackRecord.mAddToBackStack) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    public static boolean isLoggingEnabled(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean isMenuAvailable(Fragment fragment) {
        if (fragment.mHasMenu && fragment.mMenuVisible) {
            return true;
        }
        boolean zIsMenuAvailable = false;
        for (Fragment fragment2 : fragment.mChildFragmentManager.mFragmentStore.getActiveFragments()) {
            if (fragment2 != null) {
                zIsMenuAvailable = isMenuAvailable(fragment2);
            }
            if (zIsMenuAvailable) {
                return true;
            }
        }
        return false;
    }

    public static boolean isPrimaryNavigation(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.getPrimaryNavigationFragment()) && isPrimaryNavigation(fragmentManager.mParent);
    }

    private void setVisibleRemovingFragment(Fragment fragment) {
        ViewGroup fragmentContainer = getFragmentContainer(fragment);
        if (fragmentContainer != null) {
            if (fragment.getPopExitAnim() + fragment.getPopEnterAnim() + fragment.getExitAnim() + fragment.getEnterAnim() > 0) {
                if (fragmentContainer.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    fragmentContainer.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                ((Fragment) fragmentContainer.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
            }
        }
    }

    public final FragmentStateManager addFragment(Fragment fragment) {
        FragmentStore fragmentStore = this.mFragmentStore;
        String str = fragment.mPreviousWho;
        if (str != null) {
            FragmentStrictMode.onFragmentReuse(fragment, str);
        }
        if (isLoggingEnabled(2)) {
            fragment.toString();
        }
        FragmentStateManager fragmentStateManagerCreateOrGetFragmentStateManager = createOrGetFragmentStateManager(fragment);
        fragment.mFragmentManager = this;
        fragmentStore.makeActive(fragmentStateManagerCreateOrGetFragmentStateManager);
        if (!fragment.mDetached) {
            fragmentStore.addFragment(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
        }
        return fragmentStateManagerCreateOrGetFragmentStateManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void attachController(FragmentHostCallback fragmentHostCallback, FragmentContainer fragmentContainer, Fragment fragment) {
        if (this.mHost != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Already attached");
            return;
        }
        this.mHost = fragmentHostCallback;
        this.mContainer = fragmentContainer;
        this.mParent = fragment;
        if (fragment != null) {
            AnonymousClass7 anonymousClass7 = new AnonymousClass7();
            anonymousClass7.val$parent = fragment;
            VarHandle.storeStoreFence();
            this.mOnAttachListeners.add(anonymousClass7);
        } else if (fragmentHostCallback instanceof FragmentOnAttachListener) {
            this.mOnAttachListeners.add((FragmentOnAttachListener) fragmentHostCallback);
        }
        if (this.mParent != null) {
            updateOnBackPressedCallbackEnabled();
        }
        if (fragmentHostCallback instanceof OnBackPressedDispatcherOwner) {
            OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = (OnBackPressedDispatcherOwner) fragmentHostCallback;
            OnBackPressedDispatcher onBackPressedDispatcher = onBackPressedDispatcherOwner.getOnBackPressedDispatcher();
            this.mOnBackPressedDispatcher = onBackPressedDispatcher;
            LifecycleOwner lifecycleOwner = onBackPressedDispatcherOwner;
            if (fragment != null) {
                lifecycleOwner = fragment;
            }
            onBackPressedDispatcher.addCallback(lifecycleOwner, this.mOnBackPressedCallback);
        }
        int i = 0;
        if (fragment != null) {
            FragmentManagerViewModel fragmentManagerViewModel = fragment.mFragmentManager.mNonConfig;
            FragmentManagerViewModel fragmentManagerViewModel2 = (FragmentManagerViewModel) fragmentManagerViewModel.mChildNonConfigs.get(fragment.mWho);
            if (fragmentManagerViewModel2 == null) {
                fragmentManagerViewModel2 = new FragmentManagerViewModel(fragmentManagerViewModel.mStateAutomaticallySaved);
                fragmentManagerViewModel.mChildNonConfigs.put(fragment.mWho, fragmentManagerViewModel2);
            }
            this.mNonConfig = fragmentManagerViewModel2;
        } else if (fragmentHostCallback instanceof ViewModelStoreOwner) {
            ViewModelStore viewModelStore = ((ViewModelStoreOwner) fragmentHostCallback).getViewModelStore();
            FragmentManagerViewModel.AnonymousClass1 anonymousClass1 = FragmentManagerViewModel.FACTORY;
            this.mNonConfig = (FragmentManagerViewModel) new ViewModelProvider(viewModelStore, FragmentManagerViewModel.FACTORY).get(FragmentManagerViewModel.class);
        } else {
            this.mNonConfig = new FragmentManagerViewModel(false);
        }
        this.mNonConfig.setIsStateSaved(isStateSaved());
        this.mFragmentStore.setNonConfig(this.mNonConfig);
        Object obj = this.mHost;
        if ((obj instanceof SavedStateRegistryOwner) && fragment == null) {
            SavedStateRegistry savedStateRegistry = ((SavedStateRegistryOwner) obj).getSavedStateRegistry();
            FragmentManager$$ExternalSyntheticLambda4 fragmentManager$$ExternalSyntheticLambda4 = new FragmentManager$$ExternalSyntheticLambda4();
            fragmentManager$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            savedStateRegistry.registerSavedStateProvider("android:support:fragments", fragmentManager$$ExternalSyntheticLambda4);
            Bundle bundleConsumeRestoredStateForKey = savedStateRegistry.consumeRestoredStateForKey("android:support:fragments");
            if (bundleConsumeRestoredStateForKey != null) {
                restoreSaveStateInternal(bundleConsumeRestoredStateForKey);
            }
        }
        Object obj2 = this.mHost;
        if (obj2 instanceof ActivityResultRegistryOwner) {
            ActivityResultRegistry activityResultRegistry = ((ActivityResultRegistryOwner) obj2).getActivityResultRegistry();
            String strConcat = "FragmentManager:".concat(fragment != null ? DebugInfo$$ExternalSyntheticOutline0.m(new StringBuilder(), fragment.mWho, UserA11yQsShortcutsRepository.SETTING_SEPARATOR) : "");
            String strConcat2 = strConcat.concat("StartActivityForResult");
            ActivityResultContracts$StartActivityForResult activityResultContracts$StartActivityForResult = new ActivityResultContracts$StartActivityForResult();
            AnonymousClass8 anonymousClass8 = new AnonymousClass8(i);
            anonymousClass8.this$0 = this;
            VarHandle.storeStoreFence();
            this.mStartActivityForResult = activityResultRegistry.register(strConcat2, activityResultContracts$StartActivityForResult, anonymousClass8);
            String strConcat3 = strConcat.concat("StartIntentSenderForResult");
            FragmentIntentSenderContract fragmentIntentSenderContract = new FragmentIntentSenderContract();
            AnonymousClass8 anonymousClass82 = new AnonymousClass8(2);
            anonymousClass82.this$0 = this;
            VarHandle.storeStoreFence();
            this.mStartIntentSenderForResult = activityResultRegistry.register(strConcat3, fragmentIntentSenderContract, anonymousClass82);
            String strConcat4 = strConcat.concat("RequestPermissions");
            ActivityResultContracts$RequestMultiplePermissions activityResultContracts$RequestMultiplePermissions = new ActivityResultContracts$RequestMultiplePermissions();
            AnonymousClass8 anonymousClass83 = new AnonymousClass8(1);
            anonymousClass83.this$0 = this;
            VarHandle.storeStoreFence();
            this.mRequestPermissions = activityResultRegistry.register(strConcat4, activityResultContracts$RequestMultiplePermissions, anonymousClass83);
        }
        Object obj3 = this.mHost;
        if (obj3 instanceof OnConfigurationChangedProvider) {
            ((OnConfigurationChangedProvider) obj3).addOnConfigurationChangedListener(this.mOnConfigurationChangedListener);
        }
        Object obj4 = this.mHost;
        if (obj4 instanceof OnTrimMemoryProvider) {
            ((OnTrimMemoryProvider) obj4).addOnTrimMemoryListener(this.mOnTrimMemoryListener);
        }
        Object obj5 = this.mHost;
        if (obj5 instanceof OnMultiWindowModeChangedProvider) {
            ((OnMultiWindowModeChangedProvider) obj5).addOnMultiWindowModeChangedListener(this.mOnMultiWindowModeChangedListener);
        }
        Object obj6 = this.mHost;
        if (obj6 instanceof OnPictureInPictureModeChangedProvider) {
            ((OnPictureInPictureModeChangedProvider) obj6).addOnPictureInPictureModeChangedListener(this.mOnPictureInPictureModeChangedListener);
        }
        Object obj7 = this.mHost;
        if ((obj7 instanceof MenuHost) && fragment == null) {
            ((MenuHost) obj7).addMenuProvider(this.mMenuProvider);
        }
    }

    public final void attachFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.mFragmentStore.addFragment(fragment);
            if (isLoggingEnabled(2)) {
                fragment.toString();
            }
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
        }
    }

    public final void cleanupExec() {
        this.mExecutingActions = false;
        this.mTmpIsPop.clear();
        this.mTmpRecords.clear();
    }

    public final Set collectAllSpecialEffectsController() {
        HashSet hashSet = new HashSet();
        Iterator<FragmentStateManager> it = this.mFragmentStore.getActiveFragmentStateManagers().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().getFragment().mContainer;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.getOrCreateController(viewGroup, getSpecialEffectsControllerFactory()));
            }
        }
        return hashSet;
    }

    public final Set collectChangedControllers(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((BackStackRecord) arrayList.get(i)).mOps;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                Fragment fragment = ((FragmentTransaction.Op) obj).mFragment;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(SpecialEffectsController.getOrCreateController(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    public final FragmentStateManager createOrGetFragmentStateManager(Fragment fragment) {
        FragmentStore fragmentStore = this.mFragmentStore;
        FragmentStateManager fragmentStateManager = (FragmentStateManager) fragmentStore.mActive.get(fragment.mWho);
        if (fragmentStateManager != null) {
            return fragmentStateManager;
        }
        FragmentStateManager fragmentStateManager2 = new FragmentStateManager(this.mLifecycleCallbacksDispatcher, fragmentStore, fragment);
        fragmentStateManager2.restoreState(this.mHost.getContext().getClassLoader());
        fragmentStateManager2.setFragmentManagerState(this.mCurState);
        return fragmentStateManager2;
    }

    public final void detachFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (isLoggingEnabled(2)) {
                fragment.toString();
            }
            FragmentStore fragmentStore = this.mFragmentStore;
            synchronized (fragmentStore.mAdded) {
                fragmentStore.mAdded.remove(fragment);
            }
            fragment.mAdded = false;
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
            setVisibleRemovingFragment(fragment);
        }
    }

    public final void dispatchConfigurationChanged(Configuration configuration, boolean z) {
        if (z && (this.mHost instanceof OnConfigurationChangedProvider)) {
            throwException(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z) {
                    fragment.mChildFragmentManager.dispatchConfigurationChanged(configuration, true);
                }
            }
        }
    }

    public final boolean dispatchContextItemSelected(MenuItem menuItem) {
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean dispatchCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (this.mCurState < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.mCreatedMenus != null) {
            for (int i = 0; i < this.mCreatedMenus.size(); i++) {
                Fragment fragment2 = (Fragment) this.mCreatedMenus.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.mCreatedMenus = arrayList;
        return z;
    }

    public final void dispatchDestroy() {
        boolean zIsChangingConfigurations = true;
        this.mDestroyed = true;
        execPendingActions(true);
        endAnimatingAwayFragments();
        FragmentStore fragmentStore = this.mFragmentStore;
        FragmentHostCallback fragmentHostCallback = this.mHost;
        if (fragmentHostCallback instanceof ViewModelStoreOwner) {
            zIsChangingConfigurations = fragmentStore.getNonConfig().mHasBeenCleared;
        } else if (fragmentHostCallback.getContext() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) this.mHost.getContext()).isChangingConfigurations();
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.mBackStackStates.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((BackStackState) it.next()).mFragments.iterator();
                while (it2.hasNext()) {
                    fragmentStore.getNonConfig().clearNonConfigState((String) it2.next(), false);
                }
            }
        }
        dispatchStateChange(-1);
        Object obj = this.mHost;
        if (obj instanceof OnTrimMemoryProvider) {
            ((OnTrimMemoryProvider) obj).removeOnTrimMemoryListener(this.mOnTrimMemoryListener);
        }
        Object obj2 = this.mHost;
        if (obj2 instanceof OnConfigurationChangedProvider) {
            ((OnConfigurationChangedProvider) obj2).removeOnConfigurationChangedListener(this.mOnConfigurationChangedListener);
        }
        Object obj3 = this.mHost;
        if (obj3 instanceof OnMultiWindowModeChangedProvider) {
            ((OnMultiWindowModeChangedProvider) obj3).removeOnMultiWindowModeChangedListener(this.mOnMultiWindowModeChangedListener);
        }
        Object obj4 = this.mHost;
        if (obj4 instanceof OnPictureInPictureModeChangedProvider) {
            ((OnPictureInPictureModeChangedProvider) obj4).removeOnPictureInPictureModeChangedListener(this.mOnPictureInPictureModeChangedListener);
        }
        Object obj5 = this.mHost;
        if ((obj5 instanceof MenuHost) && this.mParent == null) {
            ((MenuHost) obj5).removeMenuProvider(this.mMenuProvider);
        }
        this.mHost = null;
        this.mContainer = null;
        this.mParent = null;
        if (this.mOnBackPressedDispatcher != null) {
            remove();
            this.mOnBackPressedDispatcher = null;
        }
        ActivityResultLauncher activityResultLauncher = this.mStartActivityForResult;
        if (activityResultLauncher != null) {
            activityResultLauncher.unregister();
            this.mStartIntentSenderForResult.unregister();
            this.mRequestPermissions.unregister();
        }
    }

    public final void dispatchLowMemory(boolean z) {
        if (z && (this.mHost instanceof OnTrimMemoryProvider)) {
            throwException(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z) {
                    fragment.mChildFragmentManager.dispatchLowMemory(true);
                }
            }
        }
    }

    public final void dispatchMultiWindowModeChanged(boolean z, boolean z2) {
        if (z2 && (this.mHost instanceof OnMultiWindowModeChangedProvider)) {
            throwException(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.dispatchMultiWindowModeChanged(z, true);
                }
            }
        }
    }

    public final void dispatchOnHiddenChanged() {
        for (Fragment fragment : this.mFragmentStore.getActiveFragments()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.dispatchOnHiddenChanged();
            }
        }
    }

    public final boolean dispatchOptionsItemSelected(MenuItem menuItem) {
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void dispatchOptionsMenuClosed(Menu menu) {
        if (this.mCurState < 1) {
            return;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void dispatchParentPrimaryNavigationFragmentChanged(Fragment fragment) {
        if (fragment != null) {
            if (fragment.equals(this.mFragmentStore.findActiveFragment(fragment.mWho))) {
                fragment.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final void dispatchPictureInPictureModeChanged(boolean z, boolean z2) {
        if (z2 && (this.mHost instanceof OnPictureInPictureModeChangedProvider)) {
            throwException(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z);
                if (z2) {
                    fragment.mChildFragmentManager.dispatchPictureInPictureModeChanged(z, true);
                }
            }
        }
    }

    public final boolean dispatchPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    public final void dispatchStateChange(int i) {
        try {
            this.mExecutingActions = true;
            for (FragmentStateManager fragmentStateManager : this.mFragmentStore.mActive.values()) {
                if (fragmentStateManager != null) {
                    fragmentStateManager.setFragmentManagerState(i);
                }
            }
            moveToState(i, false);
            Iterator it = ((HashSet) collectAllSpecialEffectsController()).iterator();
            while (it.hasNext()) {
                ((SpecialEffectsController) it.next()).forceCompleteAllOperations();
            }
            this.mExecutingActions = false;
            execPendingActions(true);
        } catch (Throwable th) {
            this.mExecutingActions = false;
            throw th;
        }
    }

    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "    ");
        FragmentStore fragmentStore = this.mFragmentStore;
        fragmentStore.getClass();
        String str2 = str + "    ";
        if (!fragmentStore.mActive.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (FragmentStateManager fragmentStateManager : fragmentStore.mActive.values()) {
                printWriter.print(str);
                if (fragmentStateManager != null) {
                    Fragment fragment = fragmentStateManager.getFragment();
                    printWriter.println(fragment);
                    fragment.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = fragmentStore.mAdded.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                Fragment fragment2 = (Fragment) fragmentStore.mAdded.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(IssueRecordingState.TAG_TITLE_DELIMITER);
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList arrayList = this.mCreatedMenus;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment3 = (Fragment) this.mCreatedMenus.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(IssueRecordingState.TAG_TITLE_DELIMITER);
                printWriter.println(fragment3.toString());
            }
        }
        int size3 = this.mBackStack.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                BackStackRecord backStackRecord = (BackStackRecord) this.mBackStack.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(IssueRecordingState.TAG_TITLE_DELIMITER);
                printWriter.println(backStackRecord.toString());
                backStackRecord.dump(printWriter, strM, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.mBackStackIndex.get());
        synchronized (this.mPendingActions) {
            try {
                int size4 = this.mPendingActions.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (OpGenerator) this.mPendingActions.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(IssueRecordingState.TAG_TITLE_DELIMITER);
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.mHost);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.mContainer);
        if (this.mParent != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.mParent);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.mCurState);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.mStateSaved);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.mDestroyed);
        if (this.mNeedMenuInvalidate) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.mNeedMenuInvalidate);
        }
    }

    public final void endAnimatingAwayFragments() {
        Iterator it = ((HashSet) collectAllSpecialEffectsController()).iterator();
        while (it.hasNext()) {
            ((SpecialEffectsController) it.next()).forceCompleteAllOperations();
        }
    }

    public final void enqueueAction(OpGenerator opGenerator, boolean z) {
        if (!z) {
            if (this.mHost == null) {
                if (this.mDestroyed) {
                    Path$$ExternalSyntheticBUOutline0.m$1("FragmentManager has been destroyed");
                    return;
                } else {
                    Path$$ExternalSyntheticBUOutline0.m$1("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (isStateSaved()) {
                Path$$ExternalSyntheticBUOutline0.m$1("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.mPendingActions) {
            try {
                if (this.mHost == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.mPendingActions.add(opGenerator);
                    scheduleCommit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void ensureExecReady(boolean z) {
        if (this.mExecutingActions) {
            Path$$ExternalSyntheticBUOutline0.m$1("FragmentManager is already executing transactions");
            return;
        }
        if (this.mHost == null) {
            if (this.mDestroyed) {
                Path$$ExternalSyntheticBUOutline0.m$1("FragmentManager has been destroyed");
                return;
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.mHost.getHandler().getLooper()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Must be called from main thread of fragment host");
            return;
        }
        if (!z && isStateSaved()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Can not perform this action after onSaveInstanceState");
        } else if (this.mTmpRecords == null) {
            this.mTmpRecords = new ArrayList();
            this.mTmpIsPop = new ArrayList();
        }
    }

    public final boolean execPendingActions(boolean z) {
        boolean zGenerateOps;
        ArrayList arrayList;
        BackStackRecord backStackRecord;
        ensureExecReady(z);
        if (!this.mHandlingTransitioningOp && (backStackRecord = this.mTransitioningOp) != null) {
            backStackRecord.mCommitted = false;
            backStackRecord.collapseOps();
            if (isLoggingEnabled(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.mTransitioningOp + " as part of execPendingActions for actions " + this.mPendingActions);
            }
            this.mTransitioningOp.commitInternal(false, false);
            this.mPendingActions.add(0, this.mTransitioningOp);
            ArrayList arrayList2 = this.mTransitioningOp.mOps;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                Fragment fragment = ((FragmentTransaction.Op) obj).mFragment;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.mTransitioningOp = null;
        }
        boolean z2 = false;
        while (true) {
            ArrayList arrayList3 = this.mTmpRecords;
            ArrayList arrayList4 = this.mTmpIsPop;
            synchronized (this.mPendingActions) {
                if (this.mPendingActions.isEmpty()) {
                    zGenerateOps = false;
                } else {
                    try {
                        int size2 = this.mPendingActions.size();
                        int i2 = 0;
                        zGenerateOps = false;
                        while (true) {
                            arrayList = this.mPendingActions;
                            if (i2 >= size2) {
                                break;
                            }
                            zGenerateOps |= ((OpGenerator) arrayList.get(i2)).generateOps(arrayList3, arrayList4);
                            i2++;
                        }
                        arrayList.clear();
                        this.mHost.getHandler().removeCallbacks(this.mExecCommit);
                    } finally {
                    }
                }
            }
            if (!zGenerateOps) {
                break;
            }
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
                cleanupExec();
                z2 = true;
            } catch (Throwable th) {
                cleanupExec();
                throw th;
            }
        }
        updateOnBackPressedCallbackEnabled();
        if (this.mHavePendingDeferredStart) {
            this.mHavePendingDeferredStart = false;
            for (FragmentStateManager fragmentStateManager : this.mFragmentStore.getActiveFragmentStateManagers()) {
                Fragment fragment2 = fragmentStateManager.getFragment();
                if (fragment2.mDeferStart) {
                    if (this.mExecutingActions) {
                        this.mHavePendingDeferredStart = true;
                    } else {
                        fragment2.mDeferStart = false;
                        fragmentStateManager.moveToExpectedState();
                    }
                }
            }
        }
        this.mFragmentStore.mActive.values().removeAll(Collections.singleton(null));
        return z2;
    }

    public final void execSingleAction(BackStackRecord backStackRecord, boolean z) {
        FragmentStore fragmentStore = this.mFragmentStore;
        if (z && (this.mHost == null || this.mDestroyed)) {
            return;
        }
        ensureExecReady(z);
        BackStackRecord backStackRecord2 = this.mTransitioningOp;
        if (backStackRecord2 != null) {
            backStackRecord2.mCommitted = false;
            backStackRecord2.collapseOps();
            if (isLoggingEnabled(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.mTransitioningOp + " as part of execSingleAction for action " + backStackRecord);
            }
            this.mTransitioningOp.commitInternal(false, false);
            this.mTransitioningOp.generateOps(this.mTmpRecords, this.mTmpIsPop);
            ArrayList arrayList = this.mTransitioningOp.mOps;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Fragment fragment = ((FragmentTransaction.Op) obj).mFragment;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.mTransitioningOp = null;
        }
        backStackRecord.generateOps(this.mTmpRecords, this.mTmpIsPop);
        this.mExecutingActions = true;
        try {
            removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            cleanupExec();
            updateOnBackPressedCallbackEnabled();
            if (this.mHavePendingDeferredStart) {
                this.mHavePendingDeferredStart = false;
                for (FragmentStateManager fragmentStateManager : fragmentStore.getActiveFragmentStateManagers()) {
                    Fragment fragment2 = fragmentStateManager.getFragment();
                    if (fragment2.mDeferStart) {
                        if (this.mExecutingActions) {
                            this.mHavePendingDeferredStart = true;
                        } else {
                            fragment2.mDeferStart = false;
                            fragmentStateManager.moveToExpectedState();
                        }
                    }
                }
            }
            fragmentStore.mActive.values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            cleanupExec();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x023d A[PHI: r14
  0x023d: PHI (r14v14 int) = (r14v13 int), (r14v15 int) binds: [B:100:0x022d, B:105:0x0239] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void executeOpsTogether(java.util.ArrayList r26, java.util.ArrayList r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 1366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.executeOpsTogether(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }

    public final Fragment findFragmentById(int i) {
        FragmentStore fragmentStore = this.mFragmentStore;
        for (int size = fragmentStore.mAdded.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) fragmentStore.mAdded.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
        for (FragmentStateManager fragmentStateManager : fragmentStore.mActive.values()) {
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.getFragment();
                if (fragment2.mFragmentId == i) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final Fragment findFragmentByTag(String str) {
        FragmentStore fragmentStore = this.mFragmentStore;
        for (int size = fragmentStore.mAdded.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) fragmentStore.mAdded.get(size);
            if (fragment != null && str.equals(fragment.mTag)) {
                return fragment;
            }
        }
        for (FragmentStateManager fragmentStateManager : fragmentStore.mActive.values()) {
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.getFragment();
                if (str.equals(fragment2.mTag)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final void forcePostponedTransactions() {
        Iterator it = ((HashSet) collectAllSpecialEffectsController()).iterator();
        while (it.hasNext()) {
            SpecialEffectsController specialEffectsController = (SpecialEffectsController) it.next();
            if (specialEffectsController.isContainerPostponed) {
                specialEffectsController.isContainerPostponed = false;
                specialEffectsController.executePendingOperations();
            }
        }
    }

    public int getActiveFragmentCount() {
        return this.mFragmentStore.getActiveFragmentCount();
    }

    public List<Fragment> getActiveFragments() {
        return this.mFragmentStore.getActiveFragments();
    }

    public int getBackStackEntryCount() {
        return this.mBackStack.size() + (this.mTransitioningOp != null ? 1 : 0);
    }

    public FragmentContainer getContainer() {
        return this.mContainer;
    }

    public final ViewGroup getFragmentContainer(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId <= 0 || !this.mContainer.onHasView()) {
            return null;
        }
        View viewOnFindViewById = this.mContainer.onFindViewById(fragment.mContainerId);
        if (viewOnFindViewById instanceof ViewGroup) {
            return (ViewGroup) viewOnFindViewById;
        }
        return null;
    }

    public FragmentFactory getFragmentFactory() {
        FragmentFactory fragmentFactory = this.mFragmentFactory;
        if (fragmentFactory != null) {
            return fragmentFactory;
        }
        Fragment fragment = this.mParent;
        return fragment != null ? fragment.mFragmentManager.getFragmentFactory() : this.mHostFragmentFactory;
    }

    public FragmentStore getFragmentStore() {
        return this.mFragmentStore;
    }

    public List<Fragment> getFragments() {
        return this.mFragmentStore.getFragments();
    }

    public FragmentHostCallback getHost() {
        return this.mHost;
    }

    public LayoutInflater.Factory2 getLayoutInflaterFactory() {
        return this.mLayoutInflaterFactory;
    }

    public FragmentLifecycleCallbacksDispatcher getLifecycleCallbacksDispatcher() {
        return this.mLifecycleCallbacksDispatcher;
    }

    public Fragment getParent() {
        return this.mParent;
    }

    public Fragment getPrimaryNavigationFragment() {
        return this.mPrimaryNav;
    }

    public SpecialEffectsControllerFactory getSpecialEffectsControllerFactory() {
        SpecialEffectsControllerFactory specialEffectsControllerFactory = this.mSpecialEffectsControllerFactory;
        if (specialEffectsControllerFactory != null) {
            return specialEffectsControllerFactory;
        }
        Fragment fragment = this.mParent;
        return fragment != null ? fragment.mFragmentManager.getSpecialEffectsControllerFactory() : this.mDefaultSpecialEffectsControllerFactory;
    }

    public FragmentStrictMode.Policy getStrictModePolicy() {
        return this.mStrictModePolicy;
    }

    public final void hideFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        setVisibleRemovingFragment(fragment);
    }

    public final boolean isParentAdded() {
        Fragment fragment = this.mParent;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.mParent.getParentFragmentManager().isParentAdded();
    }

    public final boolean isStateSaved() {
        return this.mStateSaved || this.mStopped;
    }

    public final void moveToState(int i, boolean z) {
        FragmentHostCallback fragmentHostCallback;
        FragmentStore fragmentStore = this.mFragmentStore;
        if (this.mHost == null && i != -1) {
            Path$$ExternalSyntheticBUOutline0.m$1("No activity");
            return;
        }
        if (z || i != this.mCurState) {
            this.mCurState = i;
            ArrayList arrayList = fragmentStore.mAdded;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                FragmentStateManager fragmentStateManager = (FragmentStateManager) fragmentStore.mActive.get(((Fragment) obj).mWho);
                if (fragmentStateManager != null) {
                    fragmentStateManager.moveToExpectedState();
                }
            }
            for (FragmentStateManager fragmentStateManager2 : fragmentStore.mActive.values()) {
                if (fragmentStateManager2 != null) {
                    fragmentStateManager2.moveToExpectedState();
                    Fragment fragment = fragmentStateManager2.getFragment();
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        if (fragment.mBeingSaved && !fragmentStore.mSavedState.containsKey(fragment.mWho)) {
                            fragmentStore.setSavedState(fragmentStateManager2.saveState(), fragment.mWho);
                        }
                        fragmentStore.makeInactive(fragmentStateManager2);
                    }
                }
            }
            for (FragmentStateManager fragmentStateManager3 : fragmentStore.getActiveFragmentStateManagers()) {
                Fragment fragment2 = fragmentStateManager3.getFragment();
                if (fragment2.mDeferStart) {
                    if (this.mExecutingActions) {
                        this.mHavePendingDeferredStart = true;
                    } else {
                        fragment2.mDeferStart = false;
                        fragmentStateManager3.moveToExpectedState();
                    }
                }
            }
            if (this.mNeedMenuInvalidate && (fragmentHostCallback = this.mHost) != null && this.mCurState == 7) {
                fragmentHostCallback.onSupportInvalidateOptionsMenu();
                this.mNeedMenuInvalidate = false;
            }
        }
    }

    public final void noteStateNotSaved() {
        if (this.mHost == null) {
            return;
        }
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.setIsStateSaved(false);
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public final boolean popBackStackImmediate(int i, int i2) {
        FragmentStore fragmentStore = this.mFragmentStore;
        execPendingActions(false);
        ensureExecReady(true);
        Fragment fragment = this.mPrimaryNav;
        if (fragment != null && i < 0 && fragment.getChildFragmentManager().popBackStackImmediate()) {
            return true;
        }
        boolean zPopBackStackState = popBackStackState(this.mTmpRecords, this.mTmpIsPop, i, i2);
        if (zPopBackStackState) {
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                cleanupExec();
            }
        }
        updateOnBackPressedCallbackEnabled();
        if (this.mHavePendingDeferredStart) {
            this.mHavePendingDeferredStart = false;
            for (FragmentStateManager fragmentStateManager : fragmentStore.getActiveFragmentStateManagers()) {
                Fragment fragment2 = fragmentStateManager.getFragment();
                if (fragment2.mDeferStart) {
                    if (this.mExecutingActions) {
                        this.mHavePendingDeferredStart = true;
                    } else {
                        fragment2.mDeferStart = false;
                        fragmentStateManager.moveToExpectedState();
                    }
                }
            }
        }
        fragmentStore.mActive.values().removeAll(Collections.singleton(null));
        return zPopBackStackState;
    }

    public final boolean popBackStackState(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        int size = -1;
        if (!this.mBackStack.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.mBackStack.size() - 1;
            } else {
                int size2 = this.mBackStack.size() - 1;
                while (size2 >= 0) {
                    BackStackRecord backStackRecord = (BackStackRecord) this.mBackStack.get(size2);
                    if (i >= 0 && i == backStackRecord.mIndex) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        BackStackRecord backStackRecord2 = (BackStackRecord) this.mBackStack.get(size - 1);
                        if (i < 0 || i != backStackRecord2.mIndex) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.mBackStack.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.mBackStack.size() - 1; size3 >= size; size3--) {
            arrayList.add((BackStackRecord) this.mBackStack.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void putFragment(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager == this) {
            bundle.putString(str, fragment.mWho);
        } else {
            throwException(new IllegalStateException(Fragment$5$$ExternalSyntheticOutline0.m("Fragment ", fragment, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    public final void removeFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        FragmentStore fragmentStore = this.mFragmentStore;
        synchronized (fragmentStore.mAdded) {
            fragmentStore.mAdded.remove(fragment);
        }
        fragment.mAdded = false;
        if (isMenuAvailable(fragment)) {
            this.mNeedMenuInvalidate = true;
        }
        fragment.mRemoving = true;
        setVisibleRemovingFragment(fragment);
    }

    public final void removeRedundantOperationsAndExecute(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((BackStackRecord) arrayList.get(i)).mReorderingAllowed) {
                if (i2 != i) {
                    executeOpsTogether(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((BackStackRecord) arrayList.get(i2)).mReorderingAllowed) {
                        i2++;
                    }
                }
                executeOpsTogether(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            executeOpsTogether(arrayList, arrayList2, i2, size);
        }
    }

    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v20 */
    public final void restoreSaveStateInternal(Parcelable parcelable) {
        int i;
        int i2;
        FragmentStateManager fragmentStateManager;
        Bundle bundle;
        Bundle bundle2;
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.mLifecycleCallbacksDispatcher;
        FragmentStore fragmentStore = this.mFragmentStore;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.mHost.getContext().getClassLoader());
                this.mResults.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.mHost.getContext().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        fragmentStore.mSavedState.clear();
        fragmentStore.mSavedState.putAll(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        fragmentStore.mActive.clear();
        ArrayList arrayList = fragmentManagerState.mActive;
        int size = arrayList.size();
        ?? r7 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            Bundle savedState = fragmentStore.setSavedState(null, (String) obj);
            if (savedState != null) {
                Fragment fragment = (Fragment) this.mNonConfig.mRetainedFragments.get(((FragmentState) savedState.getParcelable("state")).mWho);
                if (fragment != null) {
                    if (isLoggingEnabled(2)) {
                        fragment.toString();
                    }
                    fragmentStateManager = new FragmentStateManager();
                    fragmentStateManager.mMovingToState = r7;
                    fragmentStateManager.mFragmentManagerState = -1;
                    fragmentStateManager.mDispatcher = fragmentLifecycleCallbacksDispatcher;
                    fragmentStateManager.mFragmentStore = fragmentStore;
                    fragmentStateManager.mFragment = fragment;
                    fragment.mSavedViewState = null;
                    fragment.mSavedViewRegistryState = null;
                    fragment.mBackStackNesting = r7;
                    fragment.mInLayout = r7;
                    fragment.mAdded = r7;
                    Fragment fragment2 = fragment.mTarget;
                    fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
                    fragment.mTarget = null;
                    fragment.mSavedFragmentState = savedState;
                    fragment.mArguments = savedState.getBundle("arguments");
                    VarHandle.storeStoreFence();
                    i2 = 2;
                } else {
                    ClassLoader classLoader = this.mHost.getContext().getClassLoader();
                    i2 = 2;
                    FragmentFactory fragmentFactory = getFragmentFactory();
                    FragmentStateManager fragmentStateManager2 = new FragmentStateManager();
                    fragmentStateManager2.mMovingToState = r7;
                    fragmentStateManager2.mFragmentManagerState = -1;
                    fragmentStateManager2.mDispatcher = fragmentLifecycleCallbacksDispatcher;
                    fragmentStateManager2.mFragmentStore = fragmentStore;
                    FragmentState fragmentState = (FragmentState) savedState.getParcelable("state");
                    Fragment fragmentInstantiate = fragmentFactory.instantiate(fragmentState.mClassName);
                    fragmentInstantiate.mWho = fragmentState.mWho;
                    fragmentInstantiate.mFromLayout = fragmentState.mFromLayout;
                    fragmentInstantiate.mInDynamicContainer = fragmentState.mInDynamicContainer;
                    fragmentInstantiate.mRestored = true;
                    fragmentInstantiate.mFragmentId = fragmentState.mFragmentId;
                    fragmentInstantiate.mContainerId = fragmentState.mContainerId;
                    fragmentInstantiate.mTag = fragmentState.mTag;
                    fragmentInstantiate.mRetainInstance = fragmentState.mRetainInstance;
                    fragmentInstantiate.mRemoving = fragmentState.mRemoving;
                    fragmentInstantiate.mDetached = fragmentState.mDetached;
                    fragmentInstantiate.mHidden = fragmentState.mHidden;
                    fragmentInstantiate.mMaxState = Lifecycle.State.values()[fragmentState.mMaxLifecycleState];
                    fragmentInstantiate.mTargetWho = fragmentState.mTargetWho;
                    fragmentInstantiate.mTargetRequestCode = fragmentState.mTargetRequestCode;
                    fragmentInstantiate.mUserVisibleHint = fragmentState.mUserVisibleHint;
                    fragmentStateManager2.mFragment = fragmentInstantiate;
                    fragmentInstantiate.mSavedFragmentState = savedState;
                    Bundle bundle4 = savedState.getBundle("arguments");
                    if (bundle4 != null) {
                        bundle4.setClassLoader(classLoader);
                    }
                    fragmentInstantiate.setArguments(bundle4);
                    if (isLoggingEnabled(2)) {
                        Objects.toString(fragmentInstantiate);
                    }
                    VarHandle.storeStoreFence();
                    fragmentStateManager = fragmentStateManager2;
                }
                Fragment fragment3 = fragmentStateManager.getFragment();
                fragment3.mSavedFragmentState = savedState;
                fragment3.mFragmentManager = this;
                if (isLoggingEnabled(i2)) {
                    fragment3.toString();
                }
                fragmentStateManager.restoreState(this.mHost.getContext().getClassLoader());
                fragmentStore.makeActive(fragmentStateManager);
                fragmentStateManager.setFragmentManagerState(this.mCurState);
            }
            r7 = 0;
        }
        for (Fragment fragment4 : this.mNonConfig.getRetainedFragments()) {
            if (fragmentStore.mActive.get(fragment4.mWho) == null) {
                if (isLoggingEnabled(2)) {
                    fragment4.toString();
                    Objects.toString(fragmentManagerState.mActive);
                }
                this.mNonConfig.removeRetainedFragment(fragment4);
                fragment4.mFragmentManager = this;
                FragmentStateManager fragmentStateManager3 = new FragmentStateManager(fragmentLifecycleCallbacksDispatcher, fragmentStore, fragment4);
                fragmentStateManager3.setFragmentManagerState(1);
                fragmentStateManager3.moveToExpectedState();
                fragment4.mRemoving = true;
                fragmentStateManager3.moveToExpectedState();
            }
        }
        ArrayList arrayList2 = fragmentManagerState.mAdded;
        fragmentStore.mAdded.clear();
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                String str3 = (String) obj2;
                Fragment fragmentFindActiveFragment = fragmentStore.findActiveFragment(str3);
                if (fragmentFindActiveFragment == null) {
                    Path$$ExternalSyntheticBUOutline0.m$1(Bundler$$ExternalSyntheticOutline0.m("No instantiated fragment for (", str3, ")"));
                    return;
                } else {
                    if (isLoggingEnabled(2)) {
                        fragmentFindActiveFragment.toString();
                    }
                    fragmentStore.addFragment(fragmentFindActiveFragment);
                }
            }
        }
        if (fragmentManagerState.mBackStack != null) {
            this.mBackStack = new ArrayList(fragmentManagerState.mBackStack.length);
            int i5 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.mBackStack;
                if (i5 >= backStackRecordStateArr.length) {
                    break;
                }
                BackStackRecordState backStackRecordState = backStackRecordStateArr[i5];
                backStackRecordState.getClass();
                BackStackRecord backStackRecord = new BackStackRecord(this);
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    int[] iArr = backStackRecordState.mOps;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    FragmentTransaction.Op op = new FragmentTransaction.Op();
                    int i8 = i6 + 1;
                    op.mCmd = iArr[i6];
                    if (isLoggingEnabled(2)) {
                        Objects.toString(backStackRecord);
                        int i9 = backStackRecordState.mOps[i8];
                    }
                    op.mOldMaxState = Lifecycle.State.values()[backStackRecordState.mOldMaxLifecycleStates[i7]];
                    op.mCurrentMaxState = Lifecycle.State.values()[backStackRecordState.mCurrentMaxLifecycleStates[i7]];
                    int[] iArr2 = backStackRecordState.mOps;
                    int i10 = i6 + 2;
                    op.mFromExpandedOp = iArr2[i8] != 0;
                    int i11 = iArr2[i10];
                    op.mEnterAnim = i11;
                    int i12 = iArr2[i6 + 3];
                    op.mExitAnim = i12;
                    int i13 = i6 + 5;
                    int i14 = iArr2[i6 + 4];
                    op.mPopEnterAnim = i14;
                    i6 += 6;
                    int i15 = iArr2[i13];
                    op.mPopExitAnim = i15;
                    backStackRecord.mEnterAnim = i11;
                    backStackRecord.mExitAnim = i12;
                    backStackRecord.mPopEnterAnim = i14;
                    backStackRecord.mPopExitAnim = i15;
                    backStackRecord.addOp(op);
                    i7++;
                }
                backStackRecord.mTransition = backStackRecordState.mTransition;
                backStackRecord.mName = backStackRecordState.mName;
                backStackRecord.mAddToBackStack = true;
                backStackRecord.mBreadCrumbTitleRes = backStackRecordState.mBreadCrumbTitleRes;
                backStackRecord.mBreadCrumbTitleText = backStackRecordState.mBreadCrumbTitleText;
                backStackRecord.mBreadCrumbShortTitleRes = backStackRecordState.mBreadCrumbShortTitleRes;
                backStackRecord.mBreadCrumbShortTitleText = backStackRecordState.mBreadCrumbShortTitleText;
                backStackRecord.mSharedElementSourceNames = backStackRecordState.mSharedElementSourceNames;
                backStackRecord.mSharedElementTargetNames = backStackRecordState.mSharedElementTargetNames;
                backStackRecord.mReorderingAllowed = backStackRecordState.mReorderingAllowed;
                backStackRecord.mIndex = backStackRecordState.mIndex;
                for (int i16 = 0; i16 < backStackRecordState.mFragmentWhos.size(); i16++) {
                    String str4 = (String) backStackRecordState.mFragmentWhos.get(i16);
                    if (str4 != null) {
                        ((FragmentTransaction.Op) backStackRecord.mOps.get(i16)).mFragment = fragmentStore.findActiveFragment(str4);
                    }
                }
                backStackRecord.bumpBackStackNesting(1);
                if (isLoggingEnabled(2)) {
                    backStackRecord.toString();
                    PrintWriter printWriter = new PrintWriter(new LogWriter());
                    backStackRecord.dump(printWriter, "  ", false);
                    printWriter.close();
                }
                this.mBackStack.add(backStackRecord);
                i5++;
            }
            i = 0;
        } else {
            i = 0;
            this.mBackStack = new ArrayList();
        }
        this.mBackStackIndex.set(fragmentManagerState.mBackStackIndex);
        String str5 = fragmentManagerState.mPrimaryNavActiveWho;
        if (str5 != null) {
            Fragment fragmentFindActiveFragment2 = fragmentStore.findActiveFragment(str5);
            this.mPrimaryNav = fragmentFindActiveFragment2;
            dispatchParentPrimaryNavigationFragmentChanged(fragmentFindActiveFragment2);
        }
        ArrayList arrayList3 = fragmentManagerState.mBackStackStateKeys;
        if (arrayList3 != null) {
            while (i < arrayList3.size()) {
                this.mBackStackStates.put((String) arrayList3.get(i), (BackStackState) fragmentManagerState.mBackStackStates.get(i));
                i++;
            }
        }
        this.mLaunchedFragments = new ArrayDeque(fragmentManagerState.mLaunchedFragments);
    }

    public final Bundle saveAllStateInternal() {
        int i;
        ArrayList arrayList;
        String str;
        BackStackRecordState[] backStackRecordStateArr;
        Bundle bundle = new Bundle();
        forcePostponedTransactions();
        endAnimatingAwayFragments();
        execPendingActions(true);
        this.mStateSaved = true;
        this.mNonConfig.setIsStateSaved(true);
        FragmentStore fragmentStore = this.mFragmentStore;
        fragmentStore.getClass();
        ArrayList arrayList2 = new ArrayList(fragmentStore.mActive.size());
        Iterator it = fragmentStore.mActive.values().iterator();
        while (true) {
            i = 2;
            if (!it.hasNext()) {
                break;
            }
            FragmentStateManager fragmentStateManager = (FragmentStateManager) it.next();
            if (fragmentStateManager != null) {
                Fragment fragment = fragmentStateManager.getFragment();
                fragmentStore.setSavedState(fragmentStateManager.saveState(), fragment.mWho);
                arrayList2.add(fragment.mWho);
                if (isLoggingEnabled(2)) {
                    fragment.toString();
                    Objects.toString(fragment.mSavedFragmentState);
                }
            }
        }
        HashMap<String, Bundle> allSavedState = this.mFragmentStore.getAllSavedState();
        if (!allSavedState.isEmpty()) {
            FragmentStore fragmentStore2 = this.mFragmentStore;
            synchronized (fragmentStore2.mAdded) {
                try {
                    if (fragmentStore2.mAdded.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(fragmentStore2.mAdded.size());
                        ArrayList arrayList3 = fragmentStore2.mAdded;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            Fragment fragment2 = (Fragment) obj;
                            arrayList.add(fragment2.mWho);
                            if (isLoggingEnabled(2)) {
                                fragment2.toString();
                            }
                        }
                    }
                } finally {
                }
            }
            int size2 = this.mBackStack.size();
            if (size2 > 0) {
                backStackRecordStateArr = new BackStackRecordState[size2];
                int i3 = 0;
                while (i3 < size2) {
                    BackStackRecord backStackRecord = (BackStackRecord) this.mBackStack.get(i3);
                    BackStackRecordState backStackRecordState = new BackStackRecordState();
                    int size3 = backStackRecord.mOps.size();
                    backStackRecordState.mOps = new int[size3 * 6];
                    if (!backStackRecord.mAddToBackStack) {
                        Path$$ExternalSyntheticBUOutline0.m$1("Not on back stack");
                        return null;
                    }
                    backStackRecordState.mFragmentWhos = new ArrayList(size3);
                    backStackRecordState.mOldMaxLifecycleStates = new int[size3];
                    backStackRecordState.mCurrentMaxLifecycleStates = new int[size3];
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < size3) {
                        int i6 = i;
                        FragmentTransaction.Op op = (FragmentTransaction.Op) backStackRecord.mOps.get(i4);
                        int i7 = i5 + 1;
                        backStackRecordState.mOps[i5] = op.mCmd;
                        ArrayList arrayList4 = backStackRecordState.mFragmentWhos;
                        Fragment fragment3 = op.mFragment;
                        arrayList4.add(fragment3 != null ? fragment3.mWho : null);
                        int[] iArr = backStackRecordState.mOps;
                        iArr[i7] = op.mFromExpandedOp ? 1 : 0;
                        iArr[i5 + 2] = op.mEnterAnim;
                        iArr[i5 + 3] = op.mExitAnim;
                        int i8 = i5 + 5;
                        iArr[i5 + 4] = op.mPopEnterAnim;
                        i5 += 6;
                        iArr[i8] = op.mPopExitAnim;
                        backStackRecordState.mOldMaxLifecycleStates[i4] = op.mOldMaxState.ordinal();
                        backStackRecordState.mCurrentMaxLifecycleStates[i4] = op.mCurrentMaxState.ordinal();
                        i4++;
                        i = i6;
                        size2 = size2;
                    }
                    int i9 = size2;
                    int i10 = i;
                    backStackRecordState.mTransition = backStackRecord.mTransition;
                    backStackRecordState.mName = backStackRecord.mName;
                    backStackRecordState.mIndex = backStackRecord.mIndex;
                    backStackRecordState.mBreadCrumbTitleRes = backStackRecord.mBreadCrumbTitleRes;
                    backStackRecordState.mBreadCrumbTitleText = backStackRecord.mBreadCrumbTitleText;
                    backStackRecordState.mBreadCrumbShortTitleRes = backStackRecord.mBreadCrumbShortTitleRes;
                    backStackRecordState.mBreadCrumbShortTitleText = backStackRecord.mBreadCrumbShortTitleText;
                    backStackRecordState.mSharedElementSourceNames = backStackRecord.mSharedElementSourceNames;
                    backStackRecordState.mSharedElementTargetNames = backStackRecord.mSharedElementTargetNames;
                    backStackRecordState.mReorderingAllowed = backStackRecord.mReorderingAllowed;
                    backStackRecordStateArr[i3] = backStackRecordState;
                    if (isLoggingEnabled(i10)) {
                        Objects.toString(this.mBackStack.get(i3));
                    }
                    i3++;
                    i = i10;
                    size2 = i9;
                }
                str = null;
            } else {
                str = null;
                backStackRecordStateArr = null;
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.mPrimaryNavActiveWho = str;
            ArrayList arrayList5 = new ArrayList();
            fragmentManagerState.mBackStackStateKeys = arrayList5;
            ArrayList arrayList6 = new ArrayList();
            fragmentManagerState.mBackStackStates = arrayList6;
            fragmentManagerState.mActive = arrayList2;
            fragmentManagerState.mAdded = arrayList;
            fragmentManagerState.mBackStack = backStackRecordStateArr;
            fragmentManagerState.mBackStackIndex = this.mBackStackIndex.get();
            Fragment fragment4 = this.mPrimaryNav;
            if (fragment4 != null) {
                fragmentManagerState.mPrimaryNavActiveWho = fragment4.mWho;
            }
            arrayList5.addAll(this.mBackStackStates.keySet());
            arrayList6.addAll(this.mBackStackStates.values());
            fragmentManagerState.mLaunchedFragments = new ArrayList(this.mLaunchedFragments);
            bundle.putParcelable("state", fragmentManagerState);
            for (String str2 : this.mResults.keySet()) {
                bundle.putBundle(FileProvider$$ExternalSyntheticOutline0.m("result_", str2), (Bundle) this.mResults.get(str2));
            }
            for (String str3 : allSavedState.keySet()) {
                bundle.putBundle(FileProvider$$ExternalSyntheticOutline0.m("fragment_", str3), allSavedState.get(str3));
            }
        }
        return bundle;
    }

    public final Fragment.SavedState saveFragmentInstanceState(Fragment fragment) {
        FragmentStore fragmentStore = this.mFragmentStore;
        FragmentStateManager fragmentStateManager = (FragmentStateManager) fragmentStore.mActive.get(fragment.mWho);
        if (fragmentStateManager == null || !fragmentStateManager.getFragment().equals(fragment)) {
            throwException(new IllegalStateException(Fragment$5$$ExternalSyntheticOutline0.m("Fragment ", fragment, " is not currently in the FragmentManager")));
            throw null;
        }
        if (fragmentStateManager.mFragment.mState <= -1) {
            return null;
        }
        Bundle bundleSaveState = fragmentStateManager.saveState();
        Fragment.SavedState savedState = new Fragment.SavedState();
        savedState.mState = bundleSaveState;
        VarHandle.storeStoreFence();
        return savedState;
    }

    public final void scheduleCommit() {
        synchronized (this.mPendingActions) {
            try {
                if (this.mPendingActions.size() == 1) {
                    this.mHost.getHandler().removeCallbacks(this.mExecCommit);
                    this.mHost.getHandler().post(this.mExecCommit);
                    updateOnBackPressedCallbackEnabled();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setExitAnimationOrder(Fragment fragment, boolean z) {
        ViewGroup fragmentContainer = getFragmentContainer(fragment);
        if (fragmentContainer == null || !(fragmentContainer instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) fragmentContainer).setDrawDisappearingViewsLast(!z);
    }

    public void setFragmentFactory(FragmentFactory fragmentFactory) {
        this.mFragmentFactory = fragmentFactory;
    }

    public final void setMaxLifecycle(Fragment fragment, Lifecycle.State state) {
        if (fragment.equals(this.mFragmentStore.findActiveFragment(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = state;
        } else {
            JsonReader$$ExternalSyntheticBUOutline0.m("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
        }
    }

    public void setPrimaryNavigationFragment(Fragment fragment) {
        if (fragment != null) {
            if (!fragment.equals(this.mFragmentStore.findActiveFragment(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
                JsonReader$$ExternalSyntheticBUOutline0.m("Fragment ", fragment, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        Fragment fragment2 = this.mPrimaryNav;
        this.mPrimaryNav = fragment;
        dispatchParentPrimaryNavigationFragmentChanged(fragment2);
        dispatchParentPrimaryNavigationFragmentChanged(this.mPrimaryNav);
    }

    public void setSpecialEffectsControllerFactory(SpecialEffectsControllerFactory specialEffectsControllerFactory) {
        this.mSpecialEffectsControllerFactory = specialEffectsControllerFactory;
    }

    public void setStrictModePolicy(FragmentStrictMode.Policy policy) {
        this.mStrictModePolicy = policy;
    }

    public final void throwException(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new LogWriter());
        FragmentHostCallback fragmentHostCallback = this.mHost;
        if (fragmentHostCallback != null) {
            try {
                fragmentHostCallback.onDump("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw runtimeException;
            }
        }
        try {
            dump("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw runtimeException;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.mParent;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.mParent)));
            sb.append("}");
        } else {
            FragmentHostCallback fragmentHostCallback = this.mHost;
            if (fragmentHostCallback != null) {
                sb.append(fragmentHostCallback.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.mHost)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void updateOnBackPressedCallbackEnabled() {
        synchronized (this.mPendingActions) {
            try {
                if (!this.mPendingActions.isEmpty()) {
                    setEnabled(true);
                    if (isLoggingEnabled(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z = getBackStackEntryCount() > 0 && isPrimaryNavigation(this.mParent);
                if (isLoggingEnabled(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
                }
                setEnabled(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean popBackStackImmediate() {
        return popBackStackImmediate(-1, 0);
    }
}
