package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment;

import android.content.Context;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSelectAppActivity;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLAdapterItem;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLFragmentRecycleViewAdapter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLFragmentSpanSizeLookup;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FadingEdgeFrameLayout;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class FpQLItemFragment extends Fragment implements ProtectAppHelper.ProtectListener {
    public static final Companion Companion = new Companion();
    private FadingEdgeFrameLayout fragmentCardView;
    private FpQLSelectAppActivity mActivity;
    public Context mContext;
    public int mDevideLineMarginTop;
    private View mDevideLineView;
    public boolean mDisableAdapterItemRefreshed;
    private CopyOnWriteArrayList<ItemInfo> mDisableItemList;
    private FrameLayout.LayoutParams mDividerParams;
    private FpQLFragmentRecycleViewAdapter mFpQLFragmentRecycleViewAdapter;
    private LauncherApps mLauncherApps;
    private PackageManager mPm;
    private COUIRecyclerView mRecyclerView;
    public int mTopPadding;
    private View mView;
    private final String TAG_LOG = "FpQLItemFragment";
    public int mDensity = 420;
    private CopyOnWriteArrayList<FpQLAdapterItem> mAdapterList = new CopyOnWriteArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLItemFragment$onViewCreated$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FpQLItemFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FpQLItemFragment fpQLItemFragment = FpQLItemFragment.this;
                this.label = 1;
                if (fpQLItemFragment.loadApps(this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLItemFragment$onViewStateRestored$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC20311 implements Runnable {
        public /* synthetic */ FpQLItemFragment this$0;

        @Override // java.lang.Runnable
        public final void run() {
            COUIRecyclerView mRecyclerView = this.this$0.getMRecyclerView();
            FrameLayout.LayoutParams layoutParams = null;
            if ((mRecyclerView != null ? mRecyclerView.getChildAt(0) : null) != null) {
                COUIRecyclerView mRecyclerView2 = this.this$0.getMRecyclerView();
                mRecyclerView2.getClass();
                int top = mRecyclerView2.getChildAt(0).getTop();
                FpQLItemFragment fpQLItemFragment = this.this$0;
                if (top < fpQLItemFragment.mTopPadding) {
                    FrameLayout.LayoutParams layoutParams2 = fpQLItemFragment.mDividerParams;
                    if (layoutParams2 != null) {
                        layoutParams2.leftMargin = 0;
                        layoutParams2.rightMargin = 0;
                        layoutParams = layoutParams2;
                    }
                    View mDevideLineView = this.this$0.getMDevideLineView();
                    if (mDevideLineView != null) {
                        mDevideLineView.setAlpha(1.0f);
                        mDevideLineView.setLayoutParams(layoutParams);
                    }
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLItemFragment$refreshDisableAdapterItem$1, reason: invalid class name and case insensitive filesystem */
    final class C20321 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.fragment.FpQLItemFragment$refreshDisableAdapterItem$1$1, reason: invalid class name and collision with other inner class name */
        final class C06801 extends SuspendLambda implements Function2 {
            final /* synthetic */ List<Integer> $indexList;
            int label;
            final /* synthetic */ FpQLItemFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C06801(List list, FpQLItemFragment fpQLItemFragment, Continuation continuation) {
                super(2, continuation);
                this.$indexList = list;
                this.this$0 = fpQLItemFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C06801(this.$indexList, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C06801) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                Iterator<Integer> it = this.$indexList.iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    if (iIntValue > -1 && this.this$0.getMAdapterList().size() > iIntValue) {
                        FpQLAdapterItem fpQLAdapterItem = this.this$0.getMAdapterList().get(iIntValue);
                        String str = this.this$0.TAG_LOG;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
                            sbM16m.append("refreshDisableAdapterItem index:" + iIntValue + ", adapterItemInfo:" + fpQLAdapterItem);
                            Log.d("SystemUi--Keyguard", sbM16m.toString());
                        }
                        ItemInfo itemInfo = fpQLAdapterItem.getItemInfo();
                        if (itemInfo != null) {
                            FpQLItemFragment fpQLItemFragment = this.this$0;
                            if (itemInfo.getViewAction() == 0) {
                                itemInfo.setViewAction(1);
                                FpQLFragmentRecycleViewAdapter mFpQLFragmentRecycleViewAdapter = fpQLItemFragment.getMFpQLFragmentRecycleViewAdapter();
                                if (mFpQLFragmentRecycleViewAdapter != null) {
                                    mFpQLFragmentRecycleViewAdapter.updateCachedView(iIntValue, itemInfo);
                                }
                                FpQLFragmentRecycleViewAdapter mFpQLFragmentRecycleViewAdapter2 = fpQLItemFragment.getMFpQLFragmentRecycleViewAdapter();
                                if (mFpQLFragmentRecycleViewAdapter2 != null) {
                                    mFpQLFragmentRecycleViewAdapter2.notifyItemChanged(iIntValue);
                                }
                            }
                        }
                    }
                }
                this.this$0.mDisableAdapterItemRefreshed = true;
                return Unit.INSTANCE;
            }
        }

        public C20321(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FpQLItemFragment.this.new C20321(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C20321) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<Integer> listFindItemIndexFromList = FpQLHelper.Companion.getInstance(FpQLItemFragment.this.getMContext()).findItemIndexFromList(FpQLItemFragment.this.getMDisableItemList(), FpQLItemFragment.this.getMAdapterList());
                List<Integer> list = listFindItemIndexFromList;
                if (list == null || list.isEmpty()) {
                    return Unit.INSTANCE;
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C06801 c06801 = new C06801(listFindItemIndexFromList, FpQLItemFragment.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(listFindItemIndexFromList);
                this.label = 1;
                if (BuildersKt.withContext(main, c06801, this) == coroutine_suspended) {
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

    public final void disableAdapterItemView(ItemInfo itemInfo, boolean z) {
        FpQLFragmentRecycleViewAdapter fpQLFragmentRecycleViewAdapter;
        ItemInfo itemInfo2;
        if (itemInfo == null || (fpQLFragmentRecycleViewAdapter = this.mFpQLFragmentRecycleViewAdapter) == null) {
            return;
        }
        int iFindItemIndexFromList = FpQLHelper.Companion.getInstance(getMContext()).findItemIndexFromList(itemInfo, this.mAdapterList);
        String str = this.TAG_LOG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            sbM16m.append(" disableAdapterItemView  index " + iFindItemIndexFromList + " key " + itemInfo.getItemKey());
            Log.d("SystemUi--Keyguard", sbM16m.toString());
        }
        if (iFindItemIndexFromList <= -1) {
            String str2 = this.TAG_LOG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str2, "-->disableAdapterItemView index is null ", "SystemUi--Keyguard");
                return;
            }
            return;
        }
        if (this.mAdapterList.size() > iFindItemIndexFromList) {
            FpQLAdapterItem fpQLAdapterItem = this.mAdapterList.get(iFindItemIndexFromList);
            String str3 = this.TAG_LOG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                StringBuilder sbM16m2 = Bundler$$ExternalSyntheticOutline0.m16m(str3, LogUtil.SEPARATOR);
                sbM16m2.append(" disableAdapterItemView adapterItemInfo " + fpQLAdapterItem + " index " + iFindItemIndexFromList);
                Log.d("SystemUi--Keyguard", sbM16m2.toString());
            }
            if (fpQLAdapterItem.getItemInfo() == null || (itemInfo2 = fpQLAdapterItem.getItemInfo()) == null || itemInfo2.getViewAction() != 1) {
                return;
            }
            ItemInfo itemInfo3 = fpQLAdapterItem.getItemInfo();
            if (itemInfo3 != null) {
                itemInfo3.setViewAction(0);
            }
            if (z) {
                fpQLFragmentRecycleViewAdapter.updateCachedView(iFindItemIndexFromList, fpQLAdapterItem.getItemInfo());
            }
            fpQLFragmentRecycleViewAdapter.notifyItemChanged(iFindItemIndexFromList);
        }
    }

    public final FpQLSelectAppActivity getMActivity() {
        return this.mActivity;
    }

    public final CopyOnWriteArrayList<FpQLAdapterItem> getMAdapterList() {
        return this.mAdapterList;
    }

    public final Context getMContext() {
        Context context = this.mContext;
        if (context != null) {
            return context;
        }
        return null;
    }

    public final int getMDensity() {
        return this.mDensity;
    }

    public final View getMDevideLineView() {
        return this.mDevideLineView;
    }

    public final CopyOnWriteArrayList<ItemInfo> getMDisableItemList() {
        return this.mDisableItemList;
    }

    public final FpQLFragmentRecycleViewAdapter getMFpQLFragmentRecycleViewAdapter() {
        return this.mFpQLFragmentRecycleViewAdapter;
    }

    public final LauncherApps getMLauncherApps() {
        return this.mLauncherApps;
    }

    public final PackageManager getMPm() {
        return this.mPm;
    }

    public final COUIRecyclerView getMRecyclerView() {
        return this.mRecyclerView;
    }

    public final View getMView() {
        return this.mView;
    }

    public final void hideLoadingLayout() {
        LinearLayout linearLayout;
        View view = this.mView;
        if (view != null && (linearLayout = (LinearLayout) view.findViewById(R.id.loading_layout)) != null) {
            linearLayout.setVisibility(8);
        }
        FadingEdgeFrameLayout fadingEdgeFrameLayout = this.fragmentCardView;
        if (fadingEdgeFrameLayout != null) {
            fadingEdgeFrameLayout.setVisibility(0);
        }
    }

    public Object loadApps(Continuation continuation) {
        String str = this.TAG_LOG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            sbM16m.append("loadApps start," + Reflection.getOrCreateKotlinClass(getClass()).getSimpleName());
            Log.d("SystemUi--Keyguard", sbM16m.toString());
        }
        this.mDisableAdapterItemRefreshed = false;
        this.mAdapterList.clear();
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        this.mActivity = activity instanceof FpQLSelectAppActivity ? (FpQLSelectAppActivity) activity : null;
        this.mLauncherApps = (LauncherApps) context.getSystemService(LauncherApps.class);
        this.mPm = context.getPackageManager();
        setMContext(context);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        Context mContext = getMContext();
        FpQLSelectAppActivity fpQLSelectAppActivity = this.mActivity;
        fpQLSelectAppActivity.getClass();
        this.mFpQLFragmentRecycleViewAdapter = new FpQLFragmentRecycleViewAdapter(mContext, fpQLSelectAppActivity.getMFpQLPreviewItemAdapter());
        View viewInflate = layoutInflater.inflate(R.layout.fp_ql_select_fragment, viewGroup, false);
        this.mView = viewInflate;
        this.fragmentCardView = viewInflate != null ? (FadingEdgeFrameLayout) viewInflate.findViewById(R.id.fp_ql_fragment_card_view) : null;
        View view = this.mView;
        this.mRecyclerView = view != null ? (COUIRecyclerView) view.findViewById(R.id.fp_ql_fragment_recycle_view) : null;
        View view2 = this.mView;
        View viewFindViewById = view2 != null ? view2.findViewById(R.id.fp_ql_fragment_divider_line) : null;
        this.mDevideLineView = viewFindViewById;
        this.mDividerParams = (FrameLayout.LayoutParams) (viewFindViewById != null ? viewFindViewById.getLayoutParams() : null);
        int i = this.mDevideLineMarginTop;
        this.mTopPadding = getResources().getDimensionPixelSize(R.dimen.category_top_padding) + i;
        FrameLayout.LayoutParams layoutParams = this.mDividerParams;
        if (layoutParams != null) {
            layoutParams.topMargin = i;
        }
        this.mDevideLineMarginTop = i;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.fp_ql_item_mask_size);
        FadingEdgeFrameLayout fadingEdgeFrameLayout = this.fragmentCardView;
        if (fadingEdgeFrameLayout != null) {
            fadingEdgeFrameLayout.setTopFadeLength(dimensionPixelSize);
        }
        FadingEdgeFrameLayout fadingEdgeFrameLayout2 = this.fragmentCardView;
        if (fadingEdgeFrameLayout2 != null) {
            fadingEdgeFrameLayout2.setBottomFadeLength(dimensionPixelSize);
        }
        setCardViewMargin();
        COUIRecyclerView cOUIRecyclerView = this.mRecyclerView;
        if (cOUIRecyclerView != null) {
            int dimensionPixelSize2 = cOUIRecyclerView.getResources().getDimensionPixelSize(R.dimen.recycler_view_start_or_end_padding);
            cOUIRecyclerView.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, cOUIRecyclerView.getPaddingBottom());
            cOUIRecyclerView.setAdapter(this.mFpQLFragmentRecycleViewAdapter);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(getMContext(), 4);
            FpQLFragmentRecycleViewAdapter fpQLFragmentRecycleViewAdapter = this.mFpQLFragmentRecycleViewAdapter;
            fpQLFragmentRecycleViewAdapter.getClass();
            gridLayoutManager.setSpanSizeLookup(new FpQLFragmentSpanSizeLookup(fpQLFragmentRecycleViewAdapter, 4));
            cOUIRecyclerView.setLayoutManager(gridLayoutManager);
            cOUIRecyclerView.setClipToPadding(false);
            cOUIRecyclerView.setItemViewCacheSize(20);
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            cOUIRecyclerView.setNestedScrollingEnabled(true);
        }
        return this.mView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mAdapterList.clear();
        this.mDisableItemList = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.mActivity = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        COUIRecyclerView cOUIRecyclerView = this.mRecyclerView;
        if (cOUIRecyclerView != null) {
            RunnableC20311 runnableC20311 = new RunnableC20311();
            runnableC20311.this$0 = this;
            VarHandle.storeStoreFence();
            cOUIRecyclerView.post(runnableC20311);
        }
    }

    public final void refreshDisableAdapterItem() {
        CopyOnWriteArrayList<ItemInfo> copyOnWriteArrayList = this.mDisableItemList;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            KgdLogUtil.i(this.TAG_LOG, "refreshDisableAdapterItem return, mDisableItemList.isNullOrEmpty");
            return;
        }
        if (this.mAdapterList.isEmpty()) {
            KgdLogUtil.i(this.TAG_LOG, "refreshDisableAdapterItem return, mAdapterList.isEmpty");
            return;
        }
        if (this.mFpQLFragmentRecycleViewAdapter == null) {
            KgdLogUtil.i(this.TAG_LOG, "refreshDisableAdapterItem return, mFpQLFragmentRecycleViewAdapter is null");
        } else if (this.mDisableAdapterItemRefreshed) {
            KgdLogUtil.i(this.TAG_LOG, "refreshDisableAdapterItem return, mDisableAdapterItemRefreshed");
        } else {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getDefault(), null, new C20321(null), 2);
        }
    }

    public final void setCardViewMargin() {
        FadingEdgeFrameLayout fadingEdgeFrameLayout = this.fragmentCardView;
        ViewGroup.LayoutParams layoutParams = fadingEdgeFrameLayout != null ? fadingEdgeFrameLayout.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.card_extra_margin_top) + this.mTopPadding;
        if (layoutParams2 != null) {
            layoutParams2.setMargins(0, dimensionPixelSize, 0, 0);
        }
    }

    public final void setDevideLineMarginTop(int i) throws Resources.NotFoundException {
        LinearLayout linearLayout;
        this.mDevideLineMarginTop = i;
        this.mTopPadding = getResources().getDimensionPixelSize(R.dimen.category_top_padding) + i;
        FrameLayout.LayoutParams layoutParams = this.mDividerParams;
        if (layoutParams != null) {
            layoutParams.topMargin = i;
        }
        this.mDevideLineMarginTop = i;
        setCardViewMargin();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.recycler_view_start_or_end_padding);
        COUIRecyclerView cOUIRecyclerView = this.mRecyclerView;
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, cOUIRecyclerView.getPaddingBottom());
            cOUIRecyclerView.scrollToPosition(0);
        }
        View view = this.mView;
        if (view == null || (linearLayout = (LinearLayout) view.findViewById(R.id.loading_layout)) == null) {
            return;
        }
        linearLayout.setPadding(0, this.mTopPadding, 0, linearLayout.getPaddingBottom());
    }

    public final void setDisableItemList(CopyOnWriteArrayList<ItemInfo> copyOnWriteArrayList) {
        this.mDisableItemList = copyOnWriteArrayList;
    }

    public void setList(List<FpQLAdapterItem> list) {
        String str = this.TAG_LOG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            sbM16m.append("setList," + Reflection.getOrCreateKotlinClass(getClass()).getSimpleName());
            Log.d("SystemUi--Keyguard", sbM16m.toString());
        }
        this.mAdapterList.clear();
        this.mAdapterList.addAll(list);
    }

    public final void setMActivity(FpQLSelectAppActivity fpQLSelectAppActivity) {
        this.mActivity = fpQLSelectAppActivity;
    }

    public final void setMAdapterList(CopyOnWriteArrayList<FpQLAdapterItem> copyOnWriteArrayList) {
        this.mAdapterList = copyOnWriteArrayList;
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public final void setMDensity(int i) {
        this.mDensity = i;
    }

    public final void setMDevideLineView(View view) {
        this.mDevideLineView = view;
    }

    public final void setMDisableItemList(CopyOnWriteArrayList<ItemInfo> copyOnWriteArrayList) {
        this.mDisableItemList = copyOnWriteArrayList;
    }

    public final void setMFpQLFragmentRecycleViewAdapter(FpQLFragmentRecycleViewAdapter fpQLFragmentRecycleViewAdapter) {
        this.mFpQLFragmentRecycleViewAdapter = fpQLFragmentRecycleViewAdapter;
    }

    public final void setMLauncherApps(LauncherApps launcherApps) {
        this.mLauncherApps = launcherApps;
    }

    public final void setMPm(PackageManager packageManager) {
        this.mPm = packageManager;
    }

    public final void setMRecyclerView(COUIRecyclerView cOUIRecyclerView) {
        this.mRecyclerView = cOUIRecyclerView;
    }

    public final void setMView(View view) {
        this.mView = view;
    }

    public final void updateRecycleAdapterData(List<FpQLAdapterItem> list) {
        FpQLFragmentRecycleViewAdapter fpQLFragmentRecycleViewAdapter = this.mFpQLFragmentRecycleViewAdapter;
        if (fpQLFragmentRecycleViewAdapter != null) {
            fpQLFragmentRecycleViewAdapter.setAdapterList(list);
            refreshDisableAdapterItem();
            fpQLFragmentRecycleViewAdapter.notifyDataSetChanged();
        }
    }
}
