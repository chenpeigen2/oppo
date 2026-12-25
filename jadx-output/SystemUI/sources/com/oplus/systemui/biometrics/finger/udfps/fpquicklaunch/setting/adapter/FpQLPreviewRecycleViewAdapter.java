package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OplusBezierInterpolator;
import android.widget.Toast;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSelectAppActivity$mPreviewItemRemoveListener$1;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLFragmentRecycleViewAdapter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FpQLItemTextView;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLPreviewRecycleViewAdapter extends RecyclerView.Adapter implements FpQLFragmentRecycleViewAdapter.FpQLFragmentItemAddListener, ProtectAppHelper.ProtectListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FpQLPreviewRecycleViewAdapter";
    private final FpQLItemTouchHelperCallback mCallback;
    private Context mContext;
    private List<ItemInfo> mItemInfoList;
    public final int mItemLefTopMargin;
    private final int[] mItemsCheckOrder = {2, 3, 1, 4, 0};
    private LayoutInflater mLayoutInflater;
    private FpQLPreviewItemRemoveListener mPreviewItemRemoveListener;
    private final FpQLItemTouchHelper mTouchHelper;
    private Toast toastTips;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface FpQLItemTouchHelper {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FpQLItemTouchHelperCallback extends ItemTouchHelper.Callback {
        public final int boundingMargin;
        public boolean mDragging;
        private final FpQLItemTouchHelper mTouchHelper;
        public long timeStamp;
        public boolean mDragEnable = true;
        private final Paint mPaint = new Paint();
        public int curDragIndex = -1;
        private Matrix matrix = new Matrix();

        public FpQLItemTouchHelperCallback(Context context, FpQLItemTouchHelper fpQLItemTouchHelper) {
            this.mTouchHelper = fpQLItemTouchHelper;
            this.boundingMargin = context.getResources().getDimensionPixelSize(R.dimen.ql_setting_preview_recyclerview_bounding_box_margin);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public RecyclerView.ViewHolder chooseDropTarget(RecyclerView.ViewHolder viewHolder, List<RecyclerView.ViewHolder> list, int i, int i2) {
            int i3;
            RecyclerView.ViewHolder viewHolder2;
            int i4;
            int i5;
            int i6 = i2;
            int width = viewHolder.itemView.getWidth() + i;
            int height = viewHolder.itemView.getHeight() + i6;
            int size = list.size();
            int height2 = viewHolder.itemView.getHeight() * viewHolder.itemView.getWidth();
            RecyclerView.ViewHolder viewHolder3 = null;
            int i7 = 0;
            int i8 = -1;
            while (i7 < size) {
                RecyclerView.ViewHolder viewHolder4 = list.get(i7);
                int left = viewHolder4.itemView.getLeft();
                int top = viewHolder4.itemView.getTop();
                int right = viewHolder4.itemView.getRight();
                int bottom = viewHolder4.itemView.getBottom();
                if (width < left || i6 > bottom || width > right || i6 < top) {
                    i3 = size;
                    viewHolder2 = viewHolder3;
                } else {
                    i3 = size;
                    int i9 = (bottom - i6) * (width - left);
                    viewHolder2 = viewHolder3;
                    if (i9 >= height2 * 0.5f && i9 > i8) {
                        i8 = i9;
                        viewHolder3 = viewHolder4;
                    }
                    if (i <= right && i6 <= bottom && i >= left && i6 >= top) {
                        i5 = (right - i) * (bottom - i6);
                        if (i5 >= height2 * 0.5f && i5 > i8) {
                            i8 = i5;
                            viewHolder3 = viewHolder4;
                        }
                    }
                    if (width >= left && height >= top && width <= right && height <= bottom) {
                        i4 = (width - left) * (height - top);
                        if (i4 >= height2 * 0.5f && i4 > i8) {
                            i8 = i4;
                            viewHolder3 = viewHolder4;
                        }
                    }
                    if (i > right && height >= top && i >= left && height <= bottom) {
                        int i10 = (height - top) * (right - i);
                        if (i10 >= height2 * 0.5f && i10 > i8) {
                            i8 = i10;
                            viewHolder3 = viewHolder4;
                        }
                    }
                    i7++;
                    i6 = i2;
                    size = i3;
                }
                viewHolder3 = viewHolder2;
                if (i <= right) {
                    i5 = (right - i) * (bottom - i6);
                    if (i5 >= height2 * 0.5f) {
                        i8 = i5;
                        viewHolder3 = viewHolder4;
                    }
                }
                if (width >= left) {
                    i4 = (width - left) * (height - top);
                    if (i4 >= height2 * 0.5f) {
                        i8 = i4;
                        viewHolder3 = viewHolder4;
                    }
                }
                if (i > right) {
                }
                i7++;
                i6 = i2;
                size = i3;
            }
            RecyclerView.ViewHolder viewHolder5 = viewHolder3;
            if (viewHolder5 == null) {
                this.curDragIndex = -1;
                this.timeStamp = 0L;
            }
            return viewHolder5;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            super.clearView(recyclerView, viewHolder);
            this.mDragging = false;
            View view = ((ViewHolder) viewHolder).itemView;
            view.setClickable(true);
            view.animate().cancel();
            view.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(new OplusBezierInterpolator(0.33d, 0.0d, 0.67d, 1.0d, true)).setDuration(180L).start();
            this.curDragIndex = -1;
            this.timeStamp = 0L;
            FpQLPreviewRecycleViewAdapter fpQLPreviewRecycleViewAdapter = (FpQLPreviewRecycleViewAdapter) recyclerView.getAdapter();
            int itemCount = fpQLPreviewRecycleViewAdapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                if (fpQLPreviewRecycleViewAdapter.getItemViewType(i) == 0 && childAt.getVisibility() != 0) {
                    childAt.setVisibility(0);
                }
            }
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public int getBoundingBoxMargin() {
            return -this.boundingMargin;
        }

        public final boolean getDragEnable() {
            return this.mDragEnable;
        }

        public final boolean getMDragEnable() {
            return this.mDragEnable;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            if (viewHolder.getItemViewType() == 0 || !this.mDragEnable) {
                return 0;
            }
            this.mDragging = true;
            return 983040;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
            if (this.mDragging) {
                View view = viewHolder.itemView;
                int left = view.getLeft();
                int top = view.getTop();
                FpQLPreviewRecycleViewAdapter fpQLPreviewRecycleViewAdapter = FpQLPreviewRecycleViewAdapter.this;
                int i2 = top - fpQLPreviewRecycleViewAdapter.mItemLefTopMargin;
                int right = view.getRight() + fpQLPreviewRecycleViewAdapter.mItemLefTopMargin;
                int bottom = view.getBottom();
                float width = f < ((float) (-left)) ? -left : f;
                if (width > recyclerView.getWidth() - right) {
                    width = recyclerView.getWidth() - right;
                }
                float height = f2 < ((float) (-i2)) ? -i2 : f2;
                if (height > recyclerView.getHeight() - bottom) {
                    height = recyclerView.getHeight() - bottom;
                }
                float f3 = height;
                Bitmap emptyBitmap = ((FpQLItemTextView) ((ViewHolder) viewHolder).itemView).getEmptyBitmap();
                if (emptyBitmap != null) {
                    FpQLPreviewRecycleViewAdapter fpQLPreviewRecycleViewAdapter2 = (FpQLPreviewRecycleViewAdapter) recyclerView.getAdapter();
                    int itemCount = fpQLPreviewRecycleViewAdapter2.getItemCount();
                    for (int i3 = 0; i3 < itemCount; i3++) {
                        View childAt = recyclerView.getChildAt(i3);
                        if (fpQLPreviewRecycleViewAdapter2.getItemViewType(i3) == 0 || Intrinsics.areEqual(childAt, viewHolder.itemView)) {
                            int left2 = childAt.getLeft();
                            int top2 = childAt.getTop();
                            this.matrix.reset();
                            this.matrix.postTranslate(ChangeSize$$ExternalSyntheticOutline0.m(childAt.getWidth(), emptyBitmap.getWidth(), 2.0f, left2), ChangeSize$$ExternalSyntheticOutline0.m(childAt.getHeight(), emptyBitmap.getHeight(), 2.0f, top2));
                            canvas.drawBitmap(emptyBitmap, this.matrix, this.mPaint);
                        }
                        if (fpQLPreviewRecycleViewAdapter2.getItemViewType(i3) == 0 && childAt.getVisibility() != 8) {
                            childAt.setVisibility(8);
                        }
                    }
                }
                super.onChildDraw(canvas, recyclerView, viewHolder, width, f3, i, z);
            }
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
            if (viewHolder.getItemViewType() == 0) {
                return false;
            }
            if (this.curDragIndex != viewHolder2.getAdapterPosition()) {
                this.curDragIndex = viewHolder2.getAdapterPosition();
                this.timeStamp = SystemClock.elapsedRealtime();
                return true;
            }
            if (SystemClock.elapsedRealtime() - this.timeStamp >= 300) {
                FpQLItemTouchHelper fpQLItemTouchHelper = this.mTouchHelper;
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = viewHolder2.getAdapterPosition();
                FpQLPreviewRecycleViewAdapter fpQLPreviewRecycleViewAdapter = ((FpQLPreviewRecycleViewAdapter$mTouchHelper$1) fpQLItemTouchHelper).this$0;
                Collections.swap(fpQLPreviewRecycleViewAdapter.getMItemInfoList(), adapterPosition, adapterPosition2);
                fpQLPreviewRecycleViewAdapter.notifyItemMoved(adapterPosition, adapterPosition2);
                if (Math.abs(adapterPosition2 - adapterPosition) > 1) {
                    if (adapterPosition2 > adapterPosition) {
                        fpQLPreviewRecycleViewAdapter.notifyItemMoved(adapterPosition2 - 1, adapterPosition);
                    } else {
                        fpQLPreviewRecycleViewAdapter.notifyItemMoved(adapterPosition2 + 1, adapterPosition);
                    }
                }
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVibratorHelper().vibrateShort(49);
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
            if (viewHolder == null || i != 2) {
                return;
            }
            View view = ((ViewHolder) viewHolder).itemView;
            view.setClickable(false);
            view.animate().cancel();
            view.animate().scaleX(1.13f).scaleY(1.13f).setInterpolator(new OplusBezierInterpolator(0.33d, 0.0d, 0.67d, 1.0d, true)).setDuration(250L).start();
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
        }

        public final void setDragEnable(boolean z) {
            this.mDragEnable = z;
        }

        public final void setMDragEnable(boolean z) {
            this.mDragEnable = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface FpQLPreviewItemRemoveListener {
        void onItemRemove(int i, ItemInfo itemInfo);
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
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLPreviewRecycleViewAdapter$onBindViewHolder$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ Ref$ObjectRef $itemInfo;
        public /* synthetic */ FpQLPreviewRecycleViewAdapter this$0;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            T t;
            if (this.this$0.mPreviewItemRemoveListener == null || !this.this$0.mCallback.getDragEnable() || (t = this.$itemInfo.element) == 0 || ((ItemInfo) t).getViewType() == 0) {
                return;
            }
            List<ItemInfo> mItemInfoList = this.this$0.getMItemInfoList();
            int iIndexOf = mItemInfoList != null ? mItemInfoList.indexOf(this.$itemInfo.element) : -1;
            if (iIndexOf == -1) {
                return;
            }
            List<ItemInfo> mItemInfoList2 = this.this$0.getMItemInfoList();
            if (mItemInfoList2 != null) {
                mItemInfoList2.remove(iIndexOf);
            }
            ItemInfo itemInfo = new ItemInfo(0, iIndexOf);
            List<ItemInfo> mItemInfoList3 = this.this$0.getMItemInfoList();
            if (mItemInfoList3 != null) {
                mItemInfoList3.add(iIndexOf, itemInfo);
            }
            this.this$0.notifyItemChanged(iIndexOf);
            FpQLPreviewItemRemoveListener fpQLPreviewItemRemoveListener = this.this$0.mPreviewItemRemoveListener;
            fpQLPreviewItemRemoveListener.getClass();
            ((FpQLSelectAppActivity$mPreviewItemRemoveListener$1) fpQLPreviewItemRemoveListener).onItemRemove(iIndexOf, (ItemInfo) this.$itemInfo.element);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLPreviewRecycleViewAdapter$onProtectListUpdate$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ ArrayList $copyAdapterList;
        public /* synthetic */ FpQLPreviewRecycleViewAdapter this$0;

        @Override // java.lang.Runnable
        public final void run() {
            List<ItemInfo> mItemInfoList = this.this$0.getMItemInfoList();
            if (mItemInfoList != null) {
                ArrayList arrayList = this.$copyAdapterList;
                mItemInfoList.clear();
                mItemInfoList.addAll(arrayList);
            } else {
                this.this$0.setMItemInfoList(this.$copyAdapterList);
            }
            this.this$0.notifyDataSetChanged();
        }
    }

    public FpQLPreviewRecycleViewAdapter(Context context, List<ItemInfo> list) {
        this.mItemInfoList = list;
        this.mContext = context;
        this.mLayoutInflater = LayoutInflater.from(context);
        this.mItemLefTopMargin = this.mContext.getResources().getDimensionPixelSize(R.dimen.Keyguard_fp_ql_moving_margin);
        FpQLPreviewRecycleViewAdapter$mTouchHelper$1 fpQLPreviewRecycleViewAdapter$mTouchHelper$1 = new FpQLPreviewRecycleViewAdapter$mTouchHelper$1();
        fpQLPreviewRecycleViewAdapter$mTouchHelper$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTouchHelper = fpQLPreviewRecycleViewAdapter$mTouchHelper$1;
        this.mCallback = new FpQLItemTouchHelperCallback(context.getApplicationContext(), fpQLPreviewRecycleViewAdapter$mTouchHelper$1);
    }

    private static /* synthetic */ void getMItemsCheckOrder$annotations() {
    }

    public final FpQLItemTouchHelperCallback getCallback() {
        return this.mCallback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ItemInfo> list = this.mItemInfoList;
        if (list == null) {
            return 0;
        }
        Integer numValueOf = list != null ? Integer.valueOf(list.size()) : null;
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        List<ItemInfo> list = this.mItemInfoList;
        if (list == null) {
            return 0;
        }
        list.getClass();
        return list.get(i).getViewType();
    }

    public final List<ItemInfo> getMItemInfoList() {
        return this.mItemInfoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        List<ItemInfo> list = this.mItemInfoList;
        ref$ObjectRef.element = list != null ? list.get(i) : 0;
        FpQLItemTextView fpQLItemTextView = (FpQLItemTextView) viewHolder.itemView;
        fpQLItemTextView.setCompoundDrawables(null, null, null, null);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$itemInfo = ref$ObjectRef;
        VarHandle.storeStoreFence();
        fpQLItemTextView.setOnClickListener(anonymousClass1);
        ItemInfo itemInfo = (ItemInfo) ref$ObjectRef.element;
        if (itemInfo != null) {
            fpQLItemTextView.applyFpQLItem(itemInfo);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder((FpQLItemTextView) this.mLayoutInflater.inflate(R.layout.fp_ql_setting_recycle_view_item, viewGroup, false));
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.adapter.FpQLFragmentRecycleViewAdapter.FpQLFragmentItemAddListener
    public void onItemAdd(int i, ItemInfo itemInfo, FpQLFragmentRecycleViewAdapter.ItemAddSuccessCallback itemAddSuccessCallback) throws Resources.NotFoundException {
        List<ItemInfo> list = this.mItemInfoList;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i2 : this.mItemsCheckOrder) {
            List<ItemInfo> list2 = this.mItemInfoList;
            list2.getClass();
            if (Intrinsics.areEqual(list2.get(i2), itemInfo)) {
                Log.i(TAG, "onItemAdd has exist");
                return;
            }
        }
        for (int i3 : this.mItemsCheckOrder) {
            List<ItemInfo> list3 = this.mItemInfoList;
            list3.getClass();
            if (list3.get(i3).getViewType() == 0) {
                ItemInfo itemInfoCopy = itemInfo.copy();
                itemInfoCopy.setViewAction(2);
                List<ItemInfo> list4 = this.mItemInfoList;
                list4.getClass();
                list4.remove(i3);
                List<ItemInfo> list5 = this.mItemInfoList;
                list5.getClass();
                list5.add(i3, itemInfoCopy);
                FpQLFragmentRecycleViewAdapter.AnonymousClass1 anonymousClass1 = (FpQLFragmentRecycleViewAdapter.AnonymousClass1) itemAddSuccessCallback;
                anonymousClass1.$itemInfo.setViewAction(1);
                anonymousClass1.this$0.notifyItemChanged(i);
                notifyItemChanged(i3);
                return;
            }
        }
        Toast toast = this.toastTips;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(this.mContext.getApplicationContext(), R.string.fingerprint_ql_setting_exceed_tips, 1);
        this.toastTips = toastMakeText;
        toastMakeText.getClass();
        toastMakeText.show();
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper.ProtectListener
    public final void onProtectListUpdate() {
        List<ItemInfo> list = this.mItemInfoList;
        if (list != null) {
            list.getClass();
            if (list.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            List<ItemInfo> list2 = this.mItemInfoList;
            list2.getClass();
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                List<ItemInfo> list3 = this.mItemInfoList;
                list3.getClass();
                ItemInfo itemInfo = list3.get(i);
                if (itemInfo.getViewType() != 0) {
                    String packageName = itemInfo.getPackageName();
                    Boolean boolIsClone = itemInfo.isClone();
                    int userId = itemInfo.getUserId();
                    ProtectAppHelper companion = ProtectAppHelper.Companion.getInstance(this.mContext);
                    packageName.getClass();
                    boolIsClone.getClass();
                    if (companion.isHidden(packageName, boolIsClone.booleanValue(), userId) || FpQLHelper.Companion.getInstance(this.mContext).isAppDisableForBlacklist(itemInfo)) {
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("onProtectListUpdate packageName ", packageName, " is protect", "FpQLPreviewRecycleViewAdapter-->", "SystemUi--Keyguard");
                        }
                        arrayList.add(new ItemInfo(0, i));
                    } else {
                        arrayList.add(itemInfo);
                    }
                } else {
                    arrayList.add(itemInfo);
                }
            }
            KeyguardThreadUtil.Companion companion2 = KeyguardThreadUtil.Companion;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            anonymousClass2.$copyAdapterList = arrayList;
            VarHandle.storeStoreFence();
            companion2.postOnMainThread(anonymousClass2);
        }
    }

    public final void setItemRemoveListener(FpQLPreviewItemRemoveListener fpQLPreviewItemRemoveListener) {
        this.mPreviewItemRemoveListener = fpQLPreviewItemRemoveListener;
    }

    public final void setMItemInfoList(List<ItemInfo> list) {
        this.mItemInfoList = list;
    }
}
