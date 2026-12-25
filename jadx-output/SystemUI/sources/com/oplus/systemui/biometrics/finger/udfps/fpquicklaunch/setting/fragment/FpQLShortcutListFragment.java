package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLAdapterItem;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLFragmentRecycleViewAdapter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.util.ItemSort;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.keyguard.fpquicklaunch.setting.quickfunction.QuickFunctionManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLShortcutListFragment extends FpQLItemFragment {
    public static final Companion Companion = new Companion();
    private final String TAG = "FpQLShortcutListFragment";
    private final Runnable removeLoadingIconRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class GroupAppShort implements ItemSort {
        private String appPackageName;
        private String appTitle;
        private ArrayList<ItemInfo> shortCutList = new ArrayList<>();

        public GroupAppShort(String str) {
            this.appTitle = str;
        }

        public final void addShortcutInfo(ItemInfo itemInfo) {
            ArrayList<ItemInfo> arrayList = this.shortCutList;
            if (arrayList != null) {
                arrayList.add(itemInfo);
            }
        }

        public final String getAppPackageName() {
            return this.appPackageName;
        }

        public final String getAppTitle() {
            return this.appTitle;
        }

        @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.util.ItemSort
        public String getLabel() {
            return this.appTitle;
        }

        @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.util.ItemSort
        public String getPackageName() {
            return this.appPackageName;
        }

        public final ArrayList<ItemInfo> getShortCutList() {
            return this.shortCutList;
        }

        public final void setAppPackageName(String str) {
            this.appPackageName = str;
        }

        public final void setAppTitle(String str) {
            this.appTitle = str;
        }

        public final void setShortCutList(ArrayList<ItemInfo> arrayList) {
            this.shortCutList = arrayList;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RecycleViewCacheExtension extends RecyclerView.ViewCacheExtension {
        public /* synthetic */ FpQLShortcutListFragment this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.ViewCacheExtension
        public View getViewForPositionAndType(RecyclerView.Recycler recycler, int i, int i2) {
            FpQLFragmentRecycleViewAdapter mFpQLFragmentRecycleViewAdapter;
            if (i2 != 1 || (mFpQLFragmentRecycleViewAdapter = this.this$0.getMFpQLFragmentRecycleViewAdapter()) == null || mFpQLFragmentRecycleViewAdapter.getMViewCache().size() <= 0) {
                return null;
            }
            return mFpQLFragmentRecycleViewAdapter.getMViewCache().get(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLShortcutListFragment$loadApps$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FpQLShortcutListFragment.this.loadApps(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLShortcutListFragment$loadApps$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ArrayList<FpQLAdapterItem> $shortcutAdapterItems;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ArrayList arrayList, Continuation continuation) {
            super(2, continuation);
            this.$shortcutAdapterItems = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FpQLShortcutListFragment.this.new AnonymousClass2(this.$shortcutAdapterItems, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            FpQLShortcutListFragment.this.setList(this.$shortcutAdapterItems);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLShortcutListFragment$loadApps$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ ArrayList<FpQLAdapterItem> $shortcutAdapterItems;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(ArrayList arrayList, Continuation continuation) {
            super(2, continuation);
            this.$shortcutAdapterItems = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FpQLShortcutListFragment.this.new AnonymousClass4(this.$shortcutAdapterItems, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            FpQLShortcutListFragment.this.setList(this.$shortcutAdapterItems);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLShortcutListFragment$onProtectListUpdate$1, reason: invalid class name and case insensitive filesystem */
    final class C20331 extends SuspendLambda implements Function2 {
        int label;

        public C20331(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FpQLShortcutListFragment.this.new C20331(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20331) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FpQLShortcutListFragment fpQLShortcutListFragment = FpQLShortcutListFragment.this;
                this.label = 1;
                if (fpQLShortcutListFragment.loadApps(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public FpQLShortcutListFragment() {
        FpQLShortcutListFragment$removeLoadingIconRunnable$1 fpQLShortcutListFragment$removeLoadingIconRunnable$1 = new FpQLShortcutListFragment$removeLoadingIconRunnable$1();
        fpQLShortcutListFragment$removeLoadingIconRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.removeLoadingIconRunnable = fpQLShortcutListFragment$removeLoadingIconRunnable$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getShortcutInfo(java.util.List r13, java.util.Map r14) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLShortcutListFragment.getShortcutInfo(java.util.List, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLItemFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadApps(kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLShortcutListFragment.loadApps(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLItemFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        SystemUIThreadUtil.removeCallbacksInUiThread(this.removeLoadingIconRunnable);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            QuickFunctionManager.INSTANCE.releaseMinTrafficQuickFunction(activity);
        }
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper.ProtectListener
    public final void onProtectListUpdate() {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new C20331(null), 2);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLItemFragment
    public void setList(List<FpQLAdapterItem> list) {
        RecyclerView.RecycledViewPool recycledViewPool;
        super.setList(list);
        COUIRecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null && (recycledViewPool = mRecyclerView.getRecycledViewPool()) != null) {
            recycledViewPool.setMaxRecycledViews(1, 0);
        }
        COUIRecyclerView mRecyclerView2 = getMRecyclerView();
        if (mRecyclerView2 != null) {
            RecycleViewCacheExtension recycleViewCacheExtension = new RecycleViewCacheExtension();
            recycleViewCacheExtension.this$0 = this;
            VarHandle.storeStoreFence();
            mRecyclerView2.setViewCacheExtension(recycleViewCacheExtension);
        }
        updateRecycleAdapterData(getMAdapterList());
        SystemUIThreadUtil.runOnUiThreadDelay(this.removeLoadingIconRunnable, 200L);
    }
}
