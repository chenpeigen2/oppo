package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.QuickLaunchStatistic;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FpQLItemTextView;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLFragmentRecycleViewAdapter extends RecyclerView.Adapter {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FpQLFragmentRecycleViewAdapter";
    private List<FpQLAdapterItem> mAdapterItemInfoList;
    private Context mContext;
    private FpQLHelper mFpQLHelper;
    private FpQLFragmentItemAddListener mItemAddListener;
    private LayoutInflater mLayoutInflater;
    private ItemInfo mTmpInstallItemInfo;
    public int mTmpInstallPosition = -1;
    private SparseArray<View> mViewCache = new SparseArray<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface FpQLFragmentItemAddListener {
        void onItemAdd(int i, ItemInfo itemInfo, ItemAddSuccessCallback itemAddSuccessCallback);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ItemAddSuccessCallback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            view.getClass();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLFragmentRecycleViewAdapter$addItem$1, reason: invalid class name */
    public final class AnonymousClass1 implements ItemAddSuccessCallback {
        public /* synthetic */ ItemInfo $itemInfo;
        public /* synthetic */ FpQLFragmentRecycleViewAdapter this$0;
    }

    public FpQLFragmentRecycleViewAdapter(Context context, FpQLFragmentItemAddListener fpQLFragmentItemAddListener) {
        this.mContext = context;
        this.mLayoutInflater = LayoutInflater.from(context);
        this.mItemAddListener = fpQLFragmentItemAddListener;
        this.mFpQLHelper = FpQLHelper.Companion.getInstance(this.mContext);
    }

    public static final void access$gotoInstallApp(FpQLFragmentRecycleViewAdapter fpQLFragmentRecycleViewAdapter, ItemInfo itemInfo, int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "FpQLFragmentRecycleViewAdapter-->".concat("onBindViewHolder gotoInstallApp, position = " + i + " ,itemInfo = " + itemInfo));
        }
        if (fpQLFragmentRecycleViewAdapter.mFpQLHelper.gotoMarketInstallApp(itemInfo.getPackageName())) {
            String packageName = itemInfo.getPackageName();
            if (packageName != null) {
                QuickLaunchStatistic.collectDataOfInstallApp(fpQLFragmentRecycleViewAdapter.mContext, packageName);
            }
            fpQLFragmentRecycleViewAdapter.mTmpInstallItemInfo = itemInfo;
            fpQLFragmentRecycleViewAdapter.mTmpInstallPosition = i;
        }
    }

    public final void addItem(int i, ItemInfo itemInfo) {
        FpQLFragmentItemAddListener fpQLFragmentItemAddListener = this.mItemAddListener;
        if (fpQLFragmentItemAddListener != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$itemInfo = itemInfo;
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            fpQLFragmentItemAddListener.onItemAdd(i, itemInfo, anonymousClass1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<FpQLAdapterItem> list = this.mAdapterItemInfoList;
        if (list == null) {
            return 0;
        }
        Integer numValueOf = list != null ? Integer.valueOf(list.size()) : null;
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        List<FpQLAdapterItem> list = this.mAdapterItemInfoList;
        if (list == null) {
            return 0;
        }
        list.getClass();
        return list.get(i).getAdapterViewType();
    }

    public final FpQLFragmentItemAddListener getMItemAddListener() {
        return this.mItemAddListener;
    }

    public final SparseArray<View> getMViewCache() {
        return this.mViewCache;
    }

    public final boolean isGotoInstallApp() {
        return this.mTmpInstallItemInfo != null;
    }

    public final void onAppInstalledCallback() throws PackageManager.NameNotFoundException {
        ItemInfo itemInfo = this.mTmpInstallItemInfo;
        if (itemInfo != null && this.mFpQLHelper.isAppInstalled(itemInfo.getPackageName(), false, 0)) {
            Drawable appIcon = this.mFpQLHelper.getAppIcon(itemInfo.getPackageName());
            if (appIcon != null) {
                itemInfo.setAppIcon(appIcon);
            }
            addItem(this.mTmpInstallPosition, itemInfo);
        }
        this.mTmpInstallItemInfo = null;
        this.mTmpInstallPosition = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        List<FpQLAdapterItem> list = this.mAdapterItemInfoList;
        FpQLAdapterItem fpQLAdapterItem = list != null ? list.get(i) : null;
        if (fpQLAdapterItem != null) {
            int adapterViewType = fpQLAdapterItem.getAdapterViewType();
            if (adapterViewType == 0) {
                TextView textView = (TextView) viewHolder.itemView.findViewById(R.id.fp_ql_fragment_recycle_title_text_view);
                if (textView != null) {
                    textView.setText(this.mContext.getResources().getString(R.string.fingerprint_ql_setting_recommend));
                    return;
                }
                return;
            }
            if (adapterViewType != 1) {
                if (adapterViewType != 2) {
                    return;
                }
                TextView textView2 = (TextView) viewHolder.itemView.findViewById(R.id.fp_ql_fragment_recycle_title_text_view);
                if (fpQLAdapterItem.isShortcutCategory) {
                    if (textView2 != null) {
                        textView2.setText(fpQLAdapterItem.getShortcutAppCategoryTitle());
                        return;
                    }
                    return;
                } else {
                    if (textView2 != null) {
                        textView2.setText(String.valueOf(fpQLAdapterItem.getAppCategoryTitle()));
                        return;
                    }
                    return;
                }
            }
            FpQLItemTextView fpQLItemTextView = (FpQLItemTextView) viewHolder.itemView;
            ItemInfo itemInfo = fpQLAdapterItem.getItemInfo();
            if (itemInfo != null) {
                fpQLItemTextView.applyFpQLItem(itemInfo);
                this.mViewCache.put(i, fpQLItemTextView);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "FpQLFragmentRecycleViewAdapter-->".concat("onBindViewHolder position = " + i + " ,itemInfo = " + itemInfo));
                }
                FpQLFragmentRecycleViewAdapter$onBindViewHolder$1$1$2 fpQLFragmentRecycleViewAdapter$onBindViewHolder$1$1$2 = new FpQLFragmentRecycleViewAdapter$onBindViewHolder$1$1$2();
                fpQLFragmentRecycleViewAdapter$onBindViewHolder$1$1$2.$it1 = itemInfo;
                fpQLFragmentRecycleViewAdapter$onBindViewHolder$1$1$2.this$0 = this;
                fpQLFragmentRecycleViewAdapter$onBindViewHolder$1$1$2.$position = i;
                VarHandle.storeStoreFence();
                fpQLItemTextView.setOnClickListener(fpQLFragmentRecycleViewAdapter$onBindViewHolder$1$1$2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ViewHolder viewHolder;
        ViewHolder viewHolder2;
        if (i == 0) {
            viewHolder = new ViewHolder(this.mLayoutInflater.inflate(R.layout.fp_ql_setting_recycle_title_view_item, viewGroup, false));
        } else if (i == 1) {
            viewHolder = new ViewHolder(this.mLayoutInflater.inflate(R.layout.fp_ql_setting_fragment_recycle_view_item, viewGroup, false));
        } else {
            if (i != 2) {
                viewHolder2 = null;
                viewHolder2.getClass();
                return viewHolder2;
            }
            viewHolder = new ViewHolder(this.mLayoutInflater.inflate(R.layout.fp_ql_setting_recycle_title_view_item, viewGroup, false));
        }
        viewHolder2 = viewHolder;
        viewHolder2.getClass();
        return viewHolder2;
    }

    public final void setAdapterList(List<FpQLAdapterItem> list) {
        this.mAdapterItemInfoList = list;
    }

    public final void setMItemAddListener(FpQLFragmentItemAddListener fpQLFragmentItemAddListener) {
        this.mItemAddListener = fpQLFragmentItemAddListener;
    }

    public final void setMViewCache(SparseArray<View> sparseArray) {
        this.mViewCache = sparseArray;
    }

    public final void updateCachedView(int i, ItemInfo itemInfo) {
        if (itemInfo == null) {
            return;
        }
        View view = this.mViewCache.get(i);
        FpQLItemTextView fpQLItemTextView = view instanceof FpQLItemTextView ? (FpQLItemTextView) view : null;
        if (fpQLItemTextView == null) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "FpQLFragmentRecycleViewAdapter-->".concat(" updateCachedView  position " + i + " ,itemInfo: " + itemInfo));
        }
        fpQLItemTextView.applyFpQLItem(itemInfo);
        this.mViewCache.put(i, fpQLItemTextView);
    }
}
