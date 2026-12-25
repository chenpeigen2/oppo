package com.coui.appcompat.viewpager.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.collection.ArraySet;
import androidx.collection.LongSparseArray;
import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSelectAppActivity;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSelectAppActivity$initAppBarLayout$1;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLAppInfoListFragment;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLShortcutListFragment;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.WeakHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class COUIFragmentStateAdapter extends RecyclerView.Adapter {
    public final FragmentManager mFragmentManager;
    public FragmentMaxLifecycleEnforcer mFragmentMaxLifecycleEnforcer;
    public final LongSparseArray mFragments;
    public boolean mHasStaleFragments;
    public boolean mIsInGracePeriod;
    public final LongSparseArray mItemIdToViewHolder;
    public final Lifecycle mLifecycle;
    public final LongSparseArray mSavedStates;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public /* synthetic */ COUIFragmentStateAdapter this$0;
        public /* synthetic */ FrameLayout val$container;
        public /* synthetic */ FragmentViewHolder val$holder;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (this.val$container.getParent() != null) {
                this.val$container.removeOnLayoutChangeListener(this);
                this.this$0.placeFragmentInViewHolder(this.val$holder);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter$2, reason: invalid class name */
    public final class AnonymousClass2 implements LifecycleEventObserver {
        public /* synthetic */ COUIFragmentStateAdapter this$0;
        public /* synthetic */ FragmentViewHolder val$holder;

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            FragmentViewHolder fragmentViewHolder = this.val$holder;
            COUIFragmentStateAdapter cOUIFragmentStateAdapter = this.this$0;
            if (cOUIFragmentStateAdapter.mFragmentManager.isStateSaved()) {
                return;
            }
            lifecycleOwner.getLifecycle().removeObserver(this);
            FrameLayout container = fragmentViewHolder.getContainer();
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            if (container.isAttachedToWindow()) {
                cOUIFragmentStateAdapter.placeFragmentInViewHolder(fragmentViewHolder);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter$3, reason: invalid class name */
    public final class AnonymousClass3 extends FragmentManager.FragmentLifecycleCallbacks {
        public /* synthetic */ COUIFragmentStateAdapter this$0;
        public /* synthetic */ FrameLayout val$container;
        public /* synthetic */ Fragment val$fragment;

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view) {
            if (fragment == this.val$fragment) {
                fragmentManager.mLifecycleCallbacksDispatcher.unregisterFragmentLifecycleCallbacks(this);
                COUIFragmentStateAdapter.addViewToContainer(view, this.val$container);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter$4, reason: invalid class name */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ COUIFragmentStateAdapter this$0;

        @Override // java.lang.Runnable
        public final void run() {
            COUIFragmentStateAdapter cOUIFragmentStateAdapter = this.this$0;
            cOUIFragmentStateAdapter.mIsInGracePeriod = false;
            cOUIFragmentStateAdapter.gcFragments();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter$5, reason: invalid class name */
    public final class AnonymousClass5 implements LifecycleEventObserver {
        public final /* synthetic */ COUIFragmentStateAdapter this$0;
        public /* synthetic */ Handler val$handler;
        public /* synthetic */ AnonymousClass4 val$runnable;

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_DESTROY) {
                this.val$handler.removeCallbacks(this.val$runnable);
                lifecycleOwner.getLifecycle().removeObserver(this);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FragmentViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int $r8$clinit = 0;

        public FrameLayout getContainer() {
            return (FrameLayout) this.itemView;
        }
    }

    public COUIFragmentStateAdapter(FpQLSelectAppActivity fpQLSelectAppActivity) {
        FragmentManager supportFragmentManager = fpQLSelectAppActivity.getSupportFragmentManager();
        Lifecycle lifecycle = fpQLSelectAppActivity.getLifecycle();
        this.mFragments = new LongSparseArray((Object) null);
        this.mSavedStates = new LongSparseArray((Object) null);
        this.mItemIdToViewHolder = new LongSparseArray((Object) null);
        this.mIsInGracePeriod = false;
        this.mHasStaleFragments = false;
        this.mFragmentManager = supportFragmentManager;
        this.mLifecycle = lifecycle;
        super.setHasStableIds(true);
    }

    public static void addViewToContainer(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("Design assumption violated.");
            return;
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public final boolean containsItem(long j) {
        return j >= 0 && j < ((long) getItemCount());
    }

    public final void gcFragments() {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2;
        Fragment fragment;
        View view;
        if (!this.mHasStaleFragments || this.mFragmentManager.isStateSaved()) {
            return;
        }
        ArraySet arraySet = new ArraySet(0);
        int i = 0;
        while (true) {
            longSparseArray = this.mFragments;
            int size = longSparseArray.size();
            longSparseArray2 = this.mItemIdToViewHolder;
            if (i >= size) {
                break;
            }
            long jKeyAt = longSparseArray.keyAt(i);
            if (!containsItem(jKeyAt)) {
                arraySet.add(Long.valueOf(jKeyAt));
                longSparseArray2.remove(jKeyAt);
            }
            i++;
        }
        if (!this.mIsInGracePeriod) {
            this.mHasStaleFragments = false;
            for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                long jKeyAt2 = longSparseArray.keyAt(i2);
                if (!longSparseArray2.containsKey(jKeyAt2) && ((fragment = (Fragment) longSparseArray.get(jKeyAt2)) == null || (view = fragment.getView()) == null || view.getParent() == null)) {
                    arraySet.add(Long.valueOf(jKeyAt2));
                }
            }
        }
        Iterator it = arraySet.iterator();
        while (it.hasNext()) {
            removeFragment(((Long) it.next()).longValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    public final Long itemForViewHolder(int i) {
        int i2 = 0;
        Long lValueOf = null;
        while (true) {
            LongSparseArray longSparseArray = this.mItemIdToViewHolder;
            if (i2 >= longSparseArray.size()) {
                return lValueOf;
            }
            if (((Integer) longSparseArray.valueAt(i2)).intValue() == i) {
                if (lValueOf != null) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                    return null;
                }
                lValueOf = Long.valueOf(longSparseArray.keyAt(i2));
            }
            i2++;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (this.mFragmentMaxLifecycleEnforcer != null) {
            Path$$ExternalSyntheticBUOutline0.m$1();
            return;
        }
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
        fragmentMaxLifecycleEnforcer.this$0 = this;
        fragmentMaxLifecycleEnforcer.mPrimaryItemId = -1L;
        VarHandle.storeStoreFence();
        this.mFragmentMaxLifecycleEnforcer = fragmentMaxLifecycleEnforcer;
        COUIViewPager2 cOUIViewPager2InferViewPager = FragmentMaxLifecycleEnforcer.inferViewPager(recyclerView);
        fragmentMaxLifecycleEnforcer.mViewPager = cOUIViewPager2InferViewPager;
        FragmentMaxLifecycleEnforcer.AnonymousClass1 anonymousClass1 = new FragmentMaxLifecycleEnforcer.AnonymousClass1();
        anonymousClass1.this$1 = fragmentMaxLifecycleEnforcer;
        VarHandle.storeStoreFence();
        fragmentMaxLifecycleEnforcer.mPageChangeCallback = anonymousClass1;
        cOUIViewPager2InferViewPager.mExternalPageChangeCallbacks.mCallbacks.add(anonymousClass1);
        FragmentMaxLifecycleEnforcer.AnonymousClass2 anonymousClass2 = new FragmentMaxLifecycleEnforcer.AnonymousClass2();
        anonymousClass2.this$1 = fragmentMaxLifecycleEnforcer;
        VarHandle.storeStoreFence();
        fragmentMaxLifecycleEnforcer.mDataObserver = anonymousClass2;
        registerAdapterDataObserver(anonymousClass2);
        FragmentMaxLifecycleEnforcer.AnonymousClass3 anonymousClass3 = new FragmentMaxLifecycleEnforcer.AnonymousClass3();
        anonymousClass3.this$1 = fragmentMaxLifecycleEnforcer;
        VarHandle.storeStoreFence();
        fragmentMaxLifecycleEnforcer.mLifecycleObserver = anonymousClass3;
        this.mLifecycle.addObserver(anonymousClass3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Fragment fragment;
        FragmentViewHolder fragmentViewHolder = (FragmentViewHolder) viewHolder;
        long itemId = fragmentViewHolder.getItemId();
        int id = fragmentViewHolder.getContainer().getId();
        Long lItemForViewHolder = itemForViewHolder(id);
        LongSparseArray longSparseArray = this.mItemIdToViewHolder;
        if (lItemForViewHolder != null && lItemForViewHolder.longValue() != itemId) {
            removeFragment(lItemForViewHolder.longValue());
            longSparseArray.remove(lItemForViewHolder.longValue());
        }
        longSparseArray.put(itemId, Integer.valueOf(id));
        long j = i;
        LongSparseArray longSparseArray2 = this.mFragments;
        if (!longSparseArray2.containsKey(j)) {
            FpQLSelectAppActivity fpQLSelectAppActivity = ((FpQLSelectAppActivity$initAppBarLayout$1) this).this$0;
            if (i == 0) {
                if (fpQLSelectAppActivity.mFpQLShortcutListFragment == null) {
                    fpQLSelectAppActivity.mFpQLShortcutListFragment = new FpQLShortcutListFragment();
                    FpQLShortcutListFragment fpQLShortcutListFragment = fpQLSelectAppActivity.mFpQLShortcutListFragment;
                    fpQLShortcutListFragment.getClass();
                    fpQLShortcutListFragment.setDisableItemList(fpQLSelectAppActivity.mMenuPreviewAppList);
                    ProtectAppHelper.Companion.getInstance(fpQLSelectAppActivity).addListener(fpQLShortcutListFragment);
                }
                fragment = fpQLSelectAppActivity.mFpQLShortcutListFragment;
                fragment.getClass();
            } else {
                if (fpQLSelectAppActivity.mFpQLAppInfoListFragment == null) {
                    fpQLSelectAppActivity.mFpQLAppInfoListFragment = new FpQLAppInfoListFragment();
                    FpQLAppInfoListFragment fpQLAppInfoListFragment = fpQLSelectAppActivity.mFpQLAppInfoListFragment;
                    fpQLAppInfoListFragment.getClass();
                    fpQLAppInfoListFragment.setDisableItemList(fpQLSelectAppActivity.mMenuPreviewAppList);
                    ProtectAppHelper.Companion.getInstance(fpQLSelectAppActivity).addListener(fpQLAppInfoListFragment);
                }
                fragment = fpQLSelectAppActivity.mFpQLAppInfoListFragment;
                fragment.getClass();
            }
            fragment.setInitialSavedState((Fragment.SavedState) this.mSavedStates.get(j));
            longSparseArray2.put(j, fragment);
        }
        FrameLayout container = fragmentViewHolder.getContainer();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        if (container.isAttachedToWindow()) {
            if (container.getParent() != null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Design assumption violated.");
                return;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.val$container = container;
            anonymousClass1.val$holder = fragmentViewHolder;
            VarHandle.storeStoreFence();
            container.addOnLayoutChangeListener(anonymousClass1);
        }
        gcFragments();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = FragmentViewHolder.$r8$clinit;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new FragmentViewHolder(frameLayout);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = this.mFragmentMaxLifecycleEnforcer;
        fragmentMaxLifecycleEnforcer.getClass();
        COUIViewPager2 cOUIViewPager2InferViewPager = FragmentMaxLifecycleEnforcer.inferViewPager(recyclerView);
        cOUIViewPager2InferViewPager.mExternalPageChangeCallbacks.mCallbacks.remove(fragmentMaxLifecycleEnforcer.mPageChangeCallback);
        COUIFragmentStateAdapter cOUIFragmentStateAdapter = fragmentMaxLifecycleEnforcer.this$0;
        cOUIFragmentStateAdapter.unregisterAdapterDataObserver(fragmentMaxLifecycleEnforcer.mDataObserver);
        cOUIFragmentStateAdapter.mLifecycle.removeObserver(fragmentMaxLifecycleEnforcer.mLifecycleObserver);
        fragmentMaxLifecycleEnforcer.mViewPager = null;
        this.mFragmentMaxLifecycleEnforcer = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        placeFragmentInViewHolder((FragmentViewHolder) viewHolder);
        gcFragments();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        Long lItemForViewHolder = itemForViewHolder(((FragmentViewHolder) viewHolder).getContainer().getId());
        if (lItemForViewHolder != null) {
            removeFragment(lItemForViewHolder.longValue());
            this.mItemIdToViewHolder.remove(lItemForViewHolder.longValue());
        }
    }

    public final void placeFragmentInViewHolder(FragmentViewHolder fragmentViewHolder) {
        Fragment fragment = (Fragment) this.mFragments.get(fragmentViewHolder.getItemId());
        if (fragment == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Design assumption violated.");
            return;
        }
        FrameLayout container = fragmentViewHolder.getContainer();
        View view = fragment.getView();
        if (!fragment.isAdded() && view != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Design assumption violated.");
            return;
        }
        boolean zIsAdded = fragment.isAdded();
        FragmentManager fragmentManager = this.mFragmentManager;
        if (zIsAdded && view == null) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            anonymousClass3.val$fragment = fragment;
            anonymousClass3.val$container = container;
            VarHandle.storeStoreFence();
            fragmentManager.mLifecycleCallbacksDispatcher.registerFragmentLifecycleCallbacks(anonymousClass3, false);
            return;
        }
        if (fragment.isAdded() && view.getParent() != null) {
            if (view.getParent() != container) {
                addViewToContainer(view, container);
                return;
            }
            return;
        }
        if (fragment.isAdded()) {
            addViewToContainer(view, container);
            return;
        }
        if (fragmentManager.isStateSaved()) {
            if (fragmentManager.mDestroyed) {
                return;
            }
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            anonymousClass2.val$holder = fragmentViewHolder;
            VarHandle.storeStoreFence();
            this.mLifecycle.addObserver(anonymousClass2);
            return;
        }
        AnonymousClass3 anonymousClass32 = new AnonymousClass3();
        anonymousClass32.this$0 = this;
        anonymousClass32.val$fragment = fragment;
        anonymousClass32.val$container = container;
        VarHandle.storeStoreFence();
        fragmentManager.mLifecycleCallbacksDispatcher.registerFragmentLifecycleCallbacks(anonymousClass32, false);
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        backStackRecord.doAddOp(0, fragment, "f" + fragmentViewHolder.getItemId(), 1);
        backStackRecord.setMaxLifecycle(fragment, Lifecycle.State.STARTED);
        backStackRecord.commitNow();
        this.mFragmentMaxLifecycleEnforcer.updateFragmentMaxLifecycle(false);
    }

    public final void removeFragment(long j) {
        ViewParent parent;
        LongSparseArray longSparseArray = this.mFragments;
        Fragment fragment = (Fragment) longSparseArray.get(j);
        if (fragment == null) {
            return;
        }
        if (fragment.getView() != null && (parent = fragment.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        boolean zContainsItem = containsItem(j);
        LongSparseArray longSparseArray2 = this.mSavedStates;
        if (!zContainsItem) {
            longSparseArray2.remove(j);
        }
        if (!fragment.isAdded()) {
            longSparseArray.remove(j);
            return;
        }
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager.isStateSaved()) {
            this.mHasStaleFragments = true;
            return;
        }
        if (fragment.isAdded() && containsItem(j)) {
            longSparseArray2.put(j, fragmentManager.saveFragmentInstanceState(fragment));
        }
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        backStackRecord.remove(fragment);
        backStackRecord.commitNow();
        longSparseArray.remove(j);
    }

    public final void restoreState(Parcelable parcelable) {
        LongSparseArray longSparseArray = this.mSavedStates;
        if (longSparseArray.isEmpty()) {
            LongSparseArray longSparseArray2 = this.mFragments;
            if (longSparseArray2.isEmpty()) {
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(getClass().getClassLoader());
                }
                for (String str : bundle.keySet()) {
                    if (str.startsWith("f#") && str.length() > 2) {
                        long j = Long.parseLong(str.substring(2));
                        FragmentManager fragmentManager = this.mFragmentManager;
                        fragmentManager.getClass();
                        String string = bundle.getString(str);
                        Fragment fragment = null;
                        if (string != null) {
                            Fragment fragmentFindActiveFragment = fragmentManager.mFragmentStore.findActiveFragment(string);
                            if (fragmentFindActiveFragment == null) {
                                fragmentManager.throwException(new IllegalStateException(CursorUtil$$ExternalSyntheticOutline0.m("Fragment no longer exists for key ", str, ": unique id ", string)));
                                throw null;
                            }
                            fragment = fragmentFindActiveFragment;
                        }
                        longSparseArray2.put(j, fragment);
                    } else {
                        if (!str.startsWith("s#") || str.length() <= 2) {
                            Path$$ExternalSyntheticBUOutline0.m("Unexpected key in savedState: ".concat(str));
                            return;
                        }
                        long j2 = Long.parseLong(str.substring(2));
                        Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                        if (containsItem(j2)) {
                            longSparseArray.put(j2, savedState);
                        }
                    }
                }
                if (longSparseArray2.isEmpty()) {
                    return;
                }
                this.mHasStaleFragments = true;
                this.mIsInGracePeriod = true;
                gcFragments();
                Handler handler = new Handler(Looper.getMainLooper());
                AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                anonymousClass4.this$0 = this;
                VarHandle.storeStoreFence();
                AnonymousClass5 anonymousClass5 = new AnonymousClass5();
                anonymousClass5.val$handler = handler;
                anonymousClass5.val$runnable = anonymousClass4;
                VarHandle.storeStoreFence();
                this.mLifecycle.addObserver(anonymousClass5);
                handler.postDelayed(anonymousClass4, 10000L);
                return;
            }
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected the adapter to be 'fresh' while restoring state.");
    }

    public final Parcelable saveState() {
        LongSparseArray longSparseArray = this.mFragments;
        int size = longSparseArray.size();
        LongSparseArray longSparseArray2 = this.mSavedStates;
        Bundle bundle = new Bundle(longSparseArray2.size() + size);
        for (int i = 0; i < longSparseArray.size(); i++) {
            long jKeyAt = longSparseArray.keyAt(i);
            Fragment fragment = (Fragment) longSparseArray.get(jKeyAt);
            if (fragment != null && fragment.isAdded()) {
                this.mFragmentManager.putFragment(bundle, MultiSelectionLayout$$ExternalSyntheticOutline0.m(jKeyAt, "f#"), fragment);
            }
        }
        for (int i2 = 0; i2 < longSparseArray2.size(); i2++) {
            long jKeyAt2 = longSparseArray2.keyAt(i2);
            if (containsItem(jKeyAt2)) {
                bundle.putParcelable(MultiSelectionLayout$$ExternalSyntheticOutline0.m(jKeyAt2, "s#"), (Parcelable) longSparseArray2.get(jKeyAt2));
            }
        }
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FragmentMaxLifecycleEnforcer {
        public AnonymousClass2 mDataObserver;
        public AnonymousClass3 mLifecycleObserver;
        public AnonymousClass1 mPageChangeCallback;
        public long mPrimaryItemId;
        public COUIViewPager2 mViewPager;
        public /* synthetic */ COUIFragmentStateAdapter this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter$FragmentMaxLifecycleEnforcer$1, reason: invalid class name */
        public final class AnonymousClass1 extends ViewPager2.OnPageChangeCallback {
            public /* synthetic */ FragmentMaxLifecycleEnforcer this$1;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                this.this$1.updateFragmentMaxLifecycle(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                this.this$1.updateFragmentMaxLifecycle(false);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter$FragmentMaxLifecycleEnforcer$3, reason: invalid class name */
        public final class AnonymousClass3 implements LifecycleEventObserver {
            public /* synthetic */ FragmentMaxLifecycleEnforcer this$1;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                this.this$1.updateFragmentMaxLifecycle(false);
            }
        }

        public static COUIViewPager2 inferViewPager(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof COUIViewPager2) {
                return (COUIViewPager2) parent;
            }
            Gson$$ExternalSyntheticBUOutline0.m$1(parent, "Expected COUIViewPager instance. Got: ");
            return null;
        }

        public final void updateFragmentMaxLifecycle(boolean z) {
            int currentItem;
            Fragment fragment;
            COUIFragmentStateAdapter cOUIFragmentStateAdapter = this.this$0;
            LongSparseArray longSparseArray = cOUIFragmentStateAdapter.mFragments;
            FragmentManager fragmentManager = cOUIFragmentStateAdapter.mFragmentManager;
            if (fragmentManager.isStateSaved() || this.mViewPager.getScrollState() != 0 || longSparseArray.isEmpty() || cOUIFragmentStateAdapter.getItemCount() == 0 || (currentItem = this.mViewPager.getCurrentItem()) >= cOUIFragmentStateAdapter.getItemCount()) {
                return;
            }
            long j = currentItem;
            if ((j != this.mPrimaryItemId || z) && (fragment = (Fragment) longSparseArray.get(j)) != null && fragment.isAdded()) {
                this.mPrimaryItemId = j;
                fragmentManager.getClass();
                BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
                Fragment fragment2 = null;
                for (int i = 0; i < longSparseArray.size(); i++) {
                    long jKeyAt = longSparseArray.keyAt(i);
                    Fragment fragment3 = (Fragment) longSparseArray.valueAt(i);
                    if (fragment3.isAdded()) {
                        if (jKeyAt != this.mPrimaryItemId) {
                            backStackRecord.setMaxLifecycle(fragment3, Lifecycle.State.STARTED);
                        } else {
                            fragment2 = fragment3;
                        }
                        fragment3.setMenuVisibility(jKeyAt == this.mPrimaryItemId);
                    }
                }
                if (fragment2 != null) {
                    backStackRecord.setMaxLifecycle(fragment2, Lifecycle.State.RESUMED);
                }
                if (backStackRecord.mOps.isEmpty()) {
                    return;
                }
                backStackRecord.commitNow();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter$FragmentMaxLifecycleEnforcer$2, reason: invalid class name */
        public final class AnonymousClass2 extends RecyclerView.AdapterDataObserver {
            public /* synthetic */ FragmentMaxLifecycleEnforcer this$1;

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.this$1.updateFragmentMaxLifecycle(true);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                onChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                onChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2) {
                onChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                onChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                onChanged();
            }
        }
    }
}
