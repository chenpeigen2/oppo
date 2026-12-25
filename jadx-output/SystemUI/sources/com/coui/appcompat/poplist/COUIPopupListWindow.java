package com.coui.appcompat.poplist;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.coui.appcompat.poplist.COUITouchRecyclerView;
import com.coui.appcompat.poplist.RegionBasedLongPressDetector;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.DrawableStateProxy;
import com.coui.appcompat.uiutil.AnimLevel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIPopupListWindow extends COUIPopupWindow {
    public static final boolean COUI_DEBUG;
    public View mAnchorView;
    public final COUIPopupMenuRootView mContentView;
    public final Context mContext;
    public int mCustomMenuMaxWidth;
    public int mCustomMenuWidth;
    public int mDefaultAnimationStyle;
    public boolean mDismissWhenLayoutChange;
    public boolean mDismissWhenWindowSizeChange;
    public boolean mDismissWithWindowAnimation;
    public boolean mIfNeedResetFocusableToTrue;
    public boolean mIfNeedResetTouchableToTrue;
    public boolean mIsAdaptiveFontSize;
    public boolean mIsDismissing;
    public boolean mIsFixedFontSize;
    public int mLastClickedMainMenuItemPosition;
    public View mListUnderDetectionForLongPress;
    public final ListView mListViewUsedToMeasure;
    public final PopupMenuLocateHelper mLocateHelper;
    public PopupMenuNoPredictiveGridLayoutManager mMainGridLayoutManager;
    public final ListView mMainListView;
    public DefaultAdapter mMainMenuAdapter;
    public int mMainMenuHeight;
    public final AnonymousClass2 mMainMenuItemClickListener;
    public List mMainMenuItemList;
    public final AnonymousClass4 mMainMenuItemLongClickListener;
    public int mMainMenuWidth;
    public RoundFrameLayout mMainMenuWrapper;
    public MixedPopupListAdapter mMainRecyclerAdapter;
    public final COUITouchRecyclerView mMainRecyclerView;
    public final AnonymousClass1 mMenuDismissWhenRootChange;
    public boolean mNeedOffsetWhenSetWindowType;
    public PopupWindow.OnDismissListener mOnDismissListener;
    public AdapterView.OnItemClickListener mOnMainMenuItemClickListener;
    public AdapterView.OnItemLongClickListener mOnMainMenuItemLongClickListener;
    public AdapterView.OnItemClickListener mOnSubMenuItemClickListener;
    public AdapterView.OnItemLongClickListener mOnSubMenuItemLongClickListener;
    public final boolean mRegionBasedLongPressEnabled;
    public boolean mReuseMenuWhenOffsetChanged;
    public View mRootView;
    public int mScrollXAtLongPressDetectionStart;
    public int mScrollYAtLongPressDetectionStart;
    public int mShowOffsetX;
    public int mShowOffsetY;
    public PopupMenuNoPredictiveGridLayoutManager mSubGridLayoutManager;
    public final ListView mSubListView;
    public DefaultAdapter mSubMenuAdapter;
    public View mSubMenuAnchorView;
    public int mSubMenuHeight;
    public final AnonymousClass2 mSubMenuItemClickListener;
    public final AnonymousClass4 mSubMenuItemLongClickListener;
    public int mSubMenuWidth;
    public RoundFrameLayout mSubMenuWrapper;
    public MixedPopupListAdapter mSubRecyclerAdapter;
    public final COUITouchRecyclerView mSubRecyclerView;
    public float mTransferredPressProgress;
    public boolean mUsePopupExitAnimation;
    public boolean mUseRecyclerView;
    public final WindowAnimationDismissRunnable mWindowAnimationDismissRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.COUIPopupListWindow$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public /* synthetic */ COUIPopupListWindow this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            boolean z = true;
            boolean z2 = (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) ? false : true;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("PopupWindow anchor layout changed! left:", i, i2, ",top:", ",right:");
            RectList$$ExternalSyntheticOutline0.m(i3, i4, ",bottom:", ",oldLeft:", sbM);
            RectList$$ExternalSyntheticOutline0.m(i5, i6, ",oldTop:", ",oldRight:", sbM);
            RectList$$ExternalSyntheticOutline0.m(i7, i8, ",oldBottom:", ",layoutChange:", sbM);
            sbM.append(z2);
            COUILog.d("COUIPopupListWindow", sbM.toString());
            if (z2) {
                COUIPopupListWindow cOUIPopupListWindow = this.this$0;
                if (!cOUIPopupListWindow.mDismissWhenLayoutChange) {
                    if (!cOUIPopupListWindow.mDismissWhenWindowSizeChange) {
                        return;
                    }
                    PopupMenuLocateHelper popupMenuLocateHelper = cOUIPopupListWindow.mLocateHelper;
                    View view2 = cOUIPopupListWindow.mAnchorView;
                    View rootView = cOUIPopupListWindow.mRootView;
                    popupMenuLocateHelper.getClass();
                    if (view2 == null) {
                        COUILog.e("PopupMenuLocateHelper", "Anchor is null!");
                    } else {
                        if (rootView == null) {
                            rootView = view2.getRootView();
                        }
                        rootView.getWindowVisibleDisplayFrame(popupMenuLocateHelper.mTempContentVisibleBounds);
                        if (popupMenuLocateHelper.mTempContentVisibleBounds.width() == popupMenuLocateHelper.mContentVisibleBounds.width() && popupMenuLocateHelper.mTempContentVisibleBounds.height() == popupMenuLocateHelper.mContentVisibleBounds.height()) {
                            z = false;
                        } else {
                            COUILog.w("PopupMenuLocateHelper", "Visible bounds changed!");
                        }
                        COUILog.d("PopupMenuLocateHelper", " old content visible bounds = " + popupMenuLocateHelper.mContentVisibleBounds + " new content visible bounds = " + popupMenuLocateHelper.mTempContentVisibleBounds);
                        popupMenuLocateHelper.mContentVisibleBounds.set(popupMenuLocateHelper.mTempContentVisibleBounds);
                    }
                    if (!z) {
                        return;
                    }
                }
                this.this$0.dismiss();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.COUIPopupListWindow$2, reason: invalid class name */
    public final class AnonymousClass2 implements AdapterView.OnItemClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIPopupListWindow this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView adapterView, View view, int i, long j) throws Resources.NotFoundException {
            int i2 = 2;
            switch (this.$r8$classId) {
                case 0:
                    if (DefaultAdapter.isDataIndex(i)) {
                        int i3 = i / 2;
                        AdapterView.OnItemClickListener onItemClickListener = this.this$0.mOnMainMenuItemClickListener;
                        if (onItemClickListener != null) {
                            onItemClickListener.onItemClick(adapterView, view, i3, j);
                        }
                        if (this.this$0.mSubMenuWrapper.getParent() != null) {
                            COUIPopupListWindow cOUIPopupListWindow = this.this$0;
                            if (cOUIPopupListWindow.mLastClickedMainMenuItemPosition != i3) {
                                cOUIPopupListWindow.mContentView.hideSubMenu(false);
                                COUIPopupMenuRootView cOUIPopupMenuRootView = this.this$0.mContentView;
                                COUIPopupListWindow$$ExternalSyntheticLambda5 cOUIPopupListWindow$$ExternalSyntheticLambda5 = new COUIPopupListWindow$$ExternalSyntheticLambda5(i2);
                                cOUIPopupListWindow$$ExternalSyntheticLambda5.f$0 = this;
                                cOUIPopupListWindow$$ExternalSyntheticLambda5.f$1 = view;
                                cOUIPopupListWindow$$ExternalSyntheticLambda5.f$2 = i3;
                                VarHandle.storeStoreFence();
                                cOUIPopupMenuRootView.mShowSubMenuAfterAnimationSkipped = cOUIPopupListWindow$$ExternalSyntheticLambda5;
                                break;
                            }
                        }
                        this.this$0.triggerShowSubMenu(i3, view);
                        break;
                    }
                    break;
                default:
                    int[] iArr = DefaultAdapter.STATE_SELECTED;
                    int i4 = i / 2;
                    if (this.this$0.mLocateHelper.isCurrentContainerSmallScreen()) {
                        i4--;
                    }
                    int i5 = i4;
                    COUIPopupListWindow cOUIPopupListWindow2 = this.this$0;
                    if (i5 >= 0) {
                        AdapterView.OnItemClickListener onItemClickListener2 = cOUIPopupListWindow2.mOnSubMenuItemClickListener;
                        if (onItemClickListener2 != null) {
                            onItemClickListener2.onItemClick(adapterView, view, i5, j);
                            break;
                        }
                    } else {
                        COUIPopupMenuRootView cOUIPopupMenuRootView2 = cOUIPopupListWindow2.mContentView;
                        View.OnClickListener onClickListener = cOUIPopupMenuRootView2.mSubMenuHeaderClickListener;
                        if (onClickListener != null) {
                            if (view == null) {
                                view = cOUIPopupMenuRootView2.mSubMenuRootView;
                            }
                            if (view != null) {
                                onClickListener.onClick(view);
                                break;
                            }
                        }
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.COUIPopupListWindow$4, reason: invalid class name */
    public final class AnonymousClass4 implements AdapterView.OnItemLongClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ COUIPopupListWindow this$0;

        public /* synthetic */ AnonymousClass4(int i) {
            this.$r8$classId = i;
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public final boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
            switch (this.$r8$classId) {
                case 0:
                    if (!DefaultAdapter.isDataIndex(i)) {
                        return false;
                    }
                    COUIPopupListWindow cOUIPopupListWindow = this.this$0;
                    boolean z = COUIPopupListWindow.COUI_DEBUG;
                    return cOUIPopupListWindow.dispatchMainMenuMixedItemLongClick(adapterView, view, i / 2, j);
                default:
                    int[] iArr = DefaultAdapter.STATE_SELECTED;
                    int i2 = i / 2;
                    if (this.this$0.mLocateHelper.isCurrentContainerSmallScreen()) {
                        i2--;
                    }
                    return this.this$0.dispatchSubMenuMixedItemLongClick(adapterView, view, i2, j);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.COUIPopupListWindow$6, reason: invalid class name */
    public final class AnonymousClass6 implements COUIPopupMenuRootView.OnMenuStateChangedListener, RegionBasedLongPressDetector.OnDetectionStateListener {
        public /* synthetic */ COUIPopupListWindow this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnMainMenuAnimationListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnTouchOutsideDismissListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PopupMenuNoPredictiveGridLayoutManager extends GridLayoutManager {
        @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final boolean supportsPredictiveItemAnimations() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WindowAnimationDismissRunnable implements Runnable {
        public /* synthetic */ COUIPopupListWindow this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.forceDismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void $r8$lambda$85TXUDld7zqSdxe3I2cd0h5wa2w(COUIPopupListWindow cOUIPopupListWindow, AdapterView adapterView, View view, int i, long j) {
        if (cOUIPopupListWindow.mLocateHelper.isCurrentContainerSmallScreen()) {
            i--;
        }
        int i2 = i;
        if (i2 >= 0) {
            AdapterView.OnItemClickListener onItemClickListener = cOUIPopupListWindow.mOnSubMenuItemClickListener;
            if (onItemClickListener != 0) {
                if (adapterView == null) {
                    adapterView = cOUIPopupListWindow.mListViewUsedToMeasure;
                }
                onItemClickListener.onItemClick(adapterView, view, i2, j);
                return;
            }
            return;
        }
        COUIPopupMenuRootView cOUIPopupMenuRootView = cOUIPopupListWindow.mContentView;
        View.OnClickListener onClickListener = cOUIPopupMenuRootView.mSubMenuHeaderClickListener;
        if (onClickListener == null) {
            return;
        }
        if (view == null) {
            view = cOUIPopupMenuRootView.mSubMenuRootView;
        }
        if (view == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void $r8$lambda$VLQ6WxfvVpn0567YI8ZGVOpACjU(COUIPopupListWindow cOUIPopupListWindow, AdapterView adapterView, View view, int i, long j) throws Resources.NotFoundException {
        View view2;
        int i2;
        List list;
        PopupListItem popupListItem;
        ArrayList<PopupListItem> subMenuItemList;
        COUIPopupMenuRootView cOUIPopupMenuRootView;
        if (cOUIPopupListWindow.mSubMenuWrapper.getParent() != null && (cOUIPopupMenuRootView = cOUIPopupListWindow.mContentView) != null) {
            cOUIPopupMenuRootView.hideSubMenu(true);
        }
        AdapterView.OnItemClickListener onItemClickListener = cOUIPopupListWindow.mOnMainMenuItemClickListener;
        if (onItemClickListener != 0) {
            if (adapterView == null) {
                adapterView = cOUIPopupListWindow.mListViewUsedToMeasure;
            }
            view2 = view;
            i2 = i;
            onItemClickListener.onItemClick(adapterView, view2, i2, j);
        } else {
            view2 = view;
            i2 = i;
        }
        if (i2 < 0 || (list = cOUIPopupListWindow.mMainMenuItemList) == null || i2 >= list.size() || (popupListItem = (PopupListItem) cOUIPopupListWindow.mMainMenuItemList.get(i2)) == null || !popupListItem.mIsEnable || (subMenuItemList = popupListItem.getSubMenuItemList()) == null || subMenuItemList.isEmpty() || !checkListElementsNotNull(popupListItem.getSubMenuItemList())) {
            return;
        }
        if (cOUIPopupListWindow.mSubMenuWrapper.getParent() == null || cOUIPopupListWindow.mLastClickedMainMenuItemPosition == i2) {
            cOUIPopupListWindow.triggerShowSubMenu(i2, view2);
            return;
        }
        cOUIPopupListWindow.mContentView.hideSubMenu(false);
        COUIPopupMenuRootView cOUIPopupMenuRootView2 = cOUIPopupListWindow.mContentView;
        COUIPopupListWindow$$ExternalSyntheticLambda5 cOUIPopupListWindow$$ExternalSyntheticLambda5 = new COUIPopupListWindow$$ExternalSyntheticLambda5(0);
        cOUIPopupListWindow$$ExternalSyntheticLambda5.f$0 = cOUIPopupListWindow;
        cOUIPopupListWindow$$ExternalSyntheticLambda5.f$1 = view2;
        cOUIPopupListWindow$$ExternalSyntheticLambda5.f$2 = i2;
        VarHandle.storeStoreFence();
        cOUIPopupMenuRootView2.mShowSubMenuAfterAnimationSkipped = cOUIPopupListWindow$$ExternalSyntheticLambda5;
    }

    static {
        COUI_DEBUG = COUILog.LOG_DEBUG || Log.isLoggable("COUIPopupListWindow", 3);
    }

    public COUIPopupListWindow(Context context) throws Resources.NotFoundException {
        super(context);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMenuDismissWhenRootChange = anonymousClass1;
        int i = 0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMainMenuItemClickListener = anonymousClass2;
        int i2 = 1;
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(i2);
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSubMenuItemClickListener = anonymousClass22;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(i);
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMainMenuItemLongClickListener = anonymousClass4;
        AnonymousClass4 anonymousClass42 = new AnonymousClass4(i2);
        anonymousClass42.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSubMenuItemLongClickListener = anonymousClass42;
        WindowAnimationDismissRunnable windowAnimationDismissRunnable = new WindowAnimationDismissRunnable();
        windowAnimationDismissRunnable.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWindowAnimationDismissRunnable = windowAnimationDismissRunnable;
        this.mRootView = null;
        this.mSubMenuAnchorView = null;
        this.mUseRecyclerView = false;
        this.mCustomMenuWidth = -1;
        this.mCustomMenuMaxWidth = -1;
        this.mShowOffsetX = Integer.MIN_VALUE;
        this.mShowOffsetY = Integer.MIN_VALUE;
        this.mLastClickedMainMenuItemPosition = -1;
        this.mDefaultAnimationStyle = -1;
        this.mTransferredPressProgress = 0.0f;
        this.mDismissWhenLayoutChange = false;
        this.mDismissWhenWindowSizeChange = true;
        this.mIsAdaptiveFontSize = false;
        this.mIsFixedFontSize = false;
        this.mNeedOffsetWhenSetWindowType = false;
        this.mIsDismissing = false;
        this.mReuseMenuWhenOffsetChanged = true;
        this.mIfNeedResetTouchableToTrue = false;
        this.mIfNeedResetFocusableToTrue = false;
        this.mDismissWithWindowAnimation = false;
        this.mUsePopupExitAnimation = false;
        this.mRegionBasedLongPressEnabled = true;
        this.mContext = context;
        setClippingEnabled(false);
        setTouchModal(false);
        setFocusable(true);
        setOutsideTouchable(true);
        setElevationInPopupwindow(true);
        setExitTransition(null);
        setEnterTransition(null);
        setAnimationStyle(R.style.Animation_COUI_PopupListWindow);
        ListView listView = new ListView(context);
        this.mListViewUsedToMeasure = listView;
        listView.setDivider(null);
        listView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.mMainMenuItemList = new ArrayList();
        COUIPopupMenuRootView cOUIPopupMenuRootView = new COUIPopupMenuRootView(context, null, 0, 0);
        cOUIPopupMenuRootView.mNeedReDispatchDownForNextEvent = false;
        cOUIPopupMenuRootView.mShowSubMenuAfterAnimationSkipped = null;
        cOUIPopupMenuRootView.mPendingDismissRunnable = null;
        cOUIPopupMenuRootView.mHasSentDownToSubMenu = false;
        cOUIPopupMenuRootView.mSubMenuEntered = false;
        cOUIPopupMenuRootView.mPendingMainMenuTouchEventRestore = false;
        cOUIPopupMenuRootView.mDelayedMainAreaDismissEnabled = true;
        cOUIPopupMenuRootView.mMainAreaDismissDelayMs = 500L;
        cOUIPopupMenuRootView.mMainAreaSlideTouchSlop = 0;
        cOUIPopupMenuRootView.mMainAreaSlideTracking = false;
        cOUIPopupMenuRootView.mMainAreaDownX = 0.0f;
        cOUIPopupMenuRootView.mMainAreaDownY = 0.0f;
        cOUIPopupMenuRootView.mMainAreaDismissRunnablePosted = false;
        COUIPopupMenuRootView$$ExternalSyntheticLambda0 cOUIPopupMenuRootView$$ExternalSyntheticLambda0 = new COUIPopupMenuRootView$$ExternalSyntheticLambda0();
        cOUIPopupMenuRootView$$ExternalSyntheticLambda0.f$0 = cOUIPopupMenuRootView;
        VarHandle.storeStoreFence();
        cOUIPopupMenuRootView.mMainAreaDismissRunnable = cOUIPopupMenuRootView$$ExternalSyntheticLambda0;
        cOUIPopupMenuRootView.mSubMenuHeaderClickListener = null;
        cOUIPopupMenuRootView.mRegionBasedLongPressDetector = null;
        COUIPopupMenuRootView.AnonymousClass1 anonymousClass12 = new COUIPopupMenuRootView.AnonymousClass1();
        anonymousClass12.this$0 = cOUIPopupMenuRootView;
        COUIPopupMenuRootView$1$$ExternalSyntheticLambda0 cOUIPopupMenuRootView$1$$ExternalSyntheticLambda0 = new COUIPopupMenuRootView$1$$ExternalSyntheticLambda0(i);
        cOUIPopupMenuRootView$1$$ExternalSyntheticLambda0.f$0 = anonymousClass12;
        VarHandle.storeStoreFence();
        anonymousClass12.mCancelSubMenuEnterAndStartExit = cOUIPopupMenuRootView$1$$ExternalSyntheticLambda0;
        COUIPopupMenuRootView$1$$ExternalSyntheticLambda0 cOUIPopupMenuRootView$1$$ExternalSyntheticLambda02 = new COUIPopupMenuRootView$1$$ExternalSyntheticLambda0(i2);
        cOUIPopupMenuRootView$1$$ExternalSyntheticLambda02.f$0 = anonymousClass12;
        VarHandle.storeStoreFence();
        anonymousClass12.mCancelSubMenuExitAndStartEnter = cOUIPopupMenuRootView$1$$ExternalSyntheticLambda02;
        VarHandle.storeStoreFence();
        cOUIPopupMenuRootView.mOnSubMenuStateChangedListener = anonymousClass12;
        cOUIPopupMenuRootView.mMainMenuRootView = null;
        cOUIPopupMenuRootView.mSubMenuRootView = null;
        cOUIPopupMenuRootView.mMainMenuWidth = 0;
        cOUIPopupMenuRootView.mMainMenuHeight = 0;
        cOUIPopupMenuRootView.mSubMenuWidth = 0;
        cOUIPopupMenuRootView.mSubMenuHeight = 0;
        cOUIPopupMenuRootView.mDebugPaint = new Paint(1);
        cOUIPopupMenuRootView.mDrawingRect = new Rect();
        cOUIPopupMenuRootView.mSubMenuTransformCoords = new float[2];
        cOUIPopupMenuRootView.mMainAreaSlideTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        if (COUIPopupMenuRootView.DEBUG_DRAW) {
            cOUIPopupMenuRootView.setWillNotDraw(false);
        }
        cOUIPopupMenuRootView.setFocusable(false);
        cOUIPopupMenuRootView.setLayerType(2, null);
        VarHandle.storeStoreFence();
        COUIPopupListWindow$$ExternalSyntheticLambda6 cOUIPopupListWindow$$ExternalSyntheticLambda6 = new COUIPopupListWindow$$ExternalSyntheticLambda6();
        cOUIPopupListWindow$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        cOUIPopupMenuRootView.setOnClickListener(cOUIPopupListWindow$$ExternalSyntheticLambda6);
        this.mMainMenuWrapper = (RoundFrameLayout) LayoutInflater.from(context).inflate(R.layout.coui_popup_list_window_layout, (ViewGroup) cOUIPopupMenuRootView, false);
        this.mSubMenuWrapper = (RoundFrameLayout) LayoutInflater.from(context).inflate(R.layout.coui_popup_list_window_layout, (ViewGroup) cOUIPopupMenuRootView, false);
        View viewFindViewById = this.mMainMenuWrapper.findViewById(R.id.coui_popup_list_view);
        View viewFindViewById2 = this.mSubMenuWrapper.findViewById(R.id.coui_popup_list_view);
        if (viewFindViewById instanceof COUITouchRecyclerView) {
            this.mMainRecyclerView = (COUITouchRecyclerView) viewFindViewById;
            this.mUseRecyclerView = true;
        } else if (viewFindViewById instanceof ListView) {
            this.mMainListView = (ListView) viewFindViewById;
        }
        if (viewFindViewById2 instanceof COUITouchRecyclerView) {
            this.mSubRecyclerView = (COUITouchRecyclerView) viewFindViewById2;
        } else if (viewFindViewById2 instanceof ListView) {
            this.mSubListView = (ListView) viewFindViewById2;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.couiPopupWindowBackground});
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        if (drawable == null) {
            Resources resources = context.getResources();
            Resources.Theme theme = context.getTheme();
            ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
            drawable = resources.getDrawable(R.drawable.coui_popup_window_background, theme);
        }
        if (drawable != null) {
            this.mMainMenuWrapper.setBackground(drawable.getConstantState().newDrawable());
            this.mSubMenuWrapper.setBackground(drawable.getConstantState().newDrawable());
        }
        typedArrayObtainStyledAttributes.recycle();
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIPopupMenuRootView.setOnSubMenuStateChangedListener(anonymousClass6);
        this.mContentView = cOUIPopupMenuRootView;
        setContentView(cOUIPopupMenuRootView);
        this.mLocateHelper = new PopupMenuLocateHelper(context);
    }

    public static boolean checkListElementsNotNull(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                return false;
            }
        }
        return true;
    }

    private List<PopupListItem> getCurrentSubMenuItemList() {
        PopupListItem mainMenuItem = getMainMenuItem(this.mLastClickedMainMenuItemPosition);
        return (mainMenuItem == null || mainMenuItem.getSubMenuItemList() == null) ? Collections.EMPTY_LIST : mainMenuItem.getSubMenuItemList();
    }

    public static void setAnchorHoveredState(View view, boolean z) {
        if (view != null && (view instanceof ListSelectedItemLayout)) {
            if (view.getBackground() instanceof DrawableStateProxy) {
                ((DrawableStateProxy) view.getBackground()).setStateLocked(android.R.attr.state_hovered, z, z, true);
            }
            if (view.getBackground() instanceof COUIStateEffectDrawable) {
                COUIStateEffectDrawable cOUIStateEffectDrawable = (COUIStateEffectDrawable) view.getBackground();
                for (int i = 0; i < cOUIStateEffectDrawable.getNumberOfLayers(); i++) {
                    Object drawable = cOUIStateEffectDrawable.getDrawable(i);
                    if (drawable instanceof DrawableStateProxy) {
                        ((DrawableStateProxy) drawable).setStateLocked(android.R.attr.state_hovered, z, z, true);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSubMenuGroupItemActivation(boolean z) {
        COUITouchRecyclerView cOUITouchRecyclerView;
        COUIMaskEffectDrawable sharedMaskDrawable;
        if (!this.mUseRecyclerView) {
            if (this.mSubMenuAdapter == null) {
                return;
            }
            if (this.mLocateHelper.isCurrentContainerSmallScreen()) {
                int i = z ? 2 : 0;
                Object item = this.mSubMenuAdapter.getItem(0);
                if (item instanceof PopupListItem) {
                    ((PopupListItem) item).setGroupState(i);
                    this.mSubMenuAdapter.notifyDataSetChanged();
                    return;
                }
                return;
            }
            int i2 = this.mLastClickedMainMenuItemPosition;
            if (i2 != -1) {
                DefaultAdapter defaultAdapter = this.mMainMenuAdapter;
                int[] iArr = DefaultAdapter.STATE_SELECTED;
                Object item2 = defaultAdapter.getItem(i2 * 2);
                if (item2 instanceof PopupListItem) {
                    ((PopupListItem) item2).setGroupState(z ? 1 : 0);
                    this.mMainMenuAdapter.notifyDataSetChanged();
                }
            }
            View view = this.mSubMenuAnchorView;
            if (view == null || !(view.getBackground() instanceof ListItemMaskEffectDrawable)) {
                return;
            }
            ((ListItemMaskEffectDrawable) this.mSubMenuAnchorView.getBackground()).setStateLocked(android.R.attr.state_hovered, z, z, true);
            return;
        }
        PopupListItem popupListItem = null;
        if (this.mLocateHelper.isCurrentContainerSmallScreen()) {
            int i3 = z ? 2 : 0;
            int i4 = this.mLastClickedMainMenuItemPosition;
            if (i4 >= 0 && i4 < this.mMainMenuItemList.size()) {
                popupListItem = (PopupListItem) this.mMainMenuItemList.get(this.mLastClickedMainMenuItemPosition);
            }
            if (popupListItem != null) {
                popupListItem.setGroupState(i3);
                MixedPopupListAdapter mixedPopupListAdapter = this.mSubRecyclerAdapter;
                if (mixedPopupListAdapter != null) {
                    mixedPopupListAdapter.notifyDataSetChanged();
                    return;
                }
                return;
            }
            return;
        }
        int i5 = this.mLastClickedMainMenuItemPosition;
        if (i5 != -1) {
            if (i5 >= 0 && i5 < this.mMainMenuItemList.size()) {
                popupListItem = (PopupListItem) this.mMainMenuItemList.get(this.mLastClickedMainMenuItemPosition);
            }
            if (popupListItem != null) {
                popupListItem.setGroupState(z ? 1 : 0);
                MixedPopupListAdapter mixedPopupListAdapter2 = this.mMainRecyclerAdapter;
                if (mixedPopupListAdapter2 != null) {
                    mixedPopupListAdapter2.notifyDataSetChanged();
                }
            }
        }
        if (this.mSubMenuAnchorView == null || (cOUITouchRecyclerView = this.mMainRecyclerView) == null || (sharedMaskDrawable = cOUITouchRecyclerView.getSharedMaskDrawable()) == null) {
            return;
        }
        sharedMaskDrawable.setStateLocked(android.R.attr.state_hovered, z, z, true);
    }

    public final void attachRegionBasedLongPressDetector() {
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.mContentView;
        if (cOUIPopupMenuRootView == null) {
            return;
        }
        if (!this.mUseRecyclerView) {
            cOUIPopupMenuRootView.setRegionBasedLongPressDetector(null);
            return;
        }
        if (!this.mRegionBasedLongPressEnabled) {
            cOUIPopupMenuRootView.setRegionBasedLongPressDetector(null);
            return;
        }
        COUIPopupListWindow$$ExternalSyntheticLambda0 cOUIPopupListWindow$$ExternalSyntheticLambda0 = new COUIPopupListWindow$$ExternalSyntheticLambda0();
        cOUIPopupListWindow$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        RegionBasedLongPressDetector regionBasedLongPressDetector = new RegionBasedLongPressDetector();
        regionBasedLongPressDetector.mTargetRect = new Rect();
        regionBasedLongPressDetector.mRootLocation = new int[2];
        regionBasedLongPressDetector.mTargetLocation = new int[2];
        regionBasedLongPressDetector.mLongPressTimeout = ViewConfiguration.getLongPressTimeout();
        regionBasedLongPressDetector.mEnabled = true;
        regionBasedLongPressDetector.mState = 0;
        regionBasedLongPressDetector.mSubMenuJustEnteredNoMoveYet = false;
        regionBasedLongPressDetector.mLastTriggeredPositionDataIndex = -1;
        regionBasedLongPressDetector.mRootView = cOUIPopupMenuRootView;
        regionBasedLongPressDetector.mResolver = cOUIPopupListWindow$$ExternalSyntheticLambda0;
        regionBasedLongPressDetector.mTouchSlop = ViewConfiguration.get(cOUIPopupMenuRootView.getContext()).getScaledTouchSlop();
        VarHandle.storeStoreFence();
        regionBasedLongPressDetector.setLongPressTimeout(650L);
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        regionBasedLongPressDetector.setOnDetectionStateListener(anonymousClass6);
        COUIPopupListWindow$$ExternalSyntheticLambda0 cOUIPopupListWindow$$ExternalSyntheticLambda02 = new COUIPopupListWindow$$ExternalSyntheticLambda0();
        cOUIPopupListWindow$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        regionBasedLongPressDetector.setCancelPredicate(cOUIPopupListWindow$$ExternalSyntheticLambda02);
        COUIPopupListWindow$$ExternalSyntheticLambda0 cOUIPopupListWindow$$ExternalSyntheticLambda03 = new COUIPopupListWindow$$ExternalSyntheticLambda0();
        cOUIPopupListWindow$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        regionBasedLongPressDetector.setOnLongPressListener(cOUIPopupListWindow$$ExternalSyntheticLambda03);
        this.mContentView.setRegionBasedLongPressDetector(regionBasedLongPressDetector);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        boolean z;
        BasePopupMenuAnimationController basePopupMenuAnimationController;
        BasePopupMenuAnimationController basePopupMenuAnimationController2;
        WindowAnimationDismissRunnable windowAnimationDismissRunnable;
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.mContentView;
        if (cOUIPopupMenuRootView != null && !cOUIPopupMenuRootView.isAttachedToWindow()) {
            forceDismiss();
        }
        if (isTouchable()) {
            setTouchable(false);
            this.mIfNeedResetTouchableToTrue = true;
            z = true;
        } else {
            z = false;
        }
        if (isFocusable()) {
            setFocusable(false);
            this.mIfNeedResetFocusableToTrue = true;
            z = true;
        }
        if (z) {
            update();
        }
        if (!isShowing() || this.mIsDismissing) {
            return;
        }
        COUIPopupMenuRootView cOUIPopupMenuRootView2 = this.mContentView;
        PopupListItem popupListItem = null;
        if (cOUIPopupMenuRootView2 != null && (windowAnimationDismissRunnable = cOUIPopupMenuRootView2.mPendingDismissRunnable) != null) {
            cOUIPopupMenuRootView2.removeCallbacks(windowAnimationDismissRunnable);
            cOUIPopupMenuRootView2.mPendingDismissRunnable = null;
        }
        if (this.mUsePopupExitAnimation) {
            forceDismiss();
            return;
        }
        if (this.mDismissWithWindowAnimation) {
            this.mIsDismissing = true;
            COUIPopupMenuRootView cOUIPopupMenuRootView3 = this.mContentView;
            if (cOUIPopupMenuRootView3 != null) {
                WindowAnimationDismissRunnable windowAnimationDismissRunnable2 = this.mWindowAnimationDismissRunnable;
                WindowAnimationDismissRunnable windowAnimationDismissRunnable3 = cOUIPopupMenuRootView3.mPendingDismissRunnable;
                if (windowAnimationDismissRunnable3 != null) {
                    cOUIPopupMenuRootView3.removeCallbacks(windowAnimationDismissRunnable3);
                    cOUIPopupMenuRootView3.mPendingDismissRunnable = null;
                }
                cOUIPopupMenuRootView3.mPendingDismissRunnable = windowAnimationDismissRunnable2;
                if (windowAnimationDismissRunnable2 != null) {
                    cOUIPopupMenuRootView3.postDelayed(windowAnimationDismissRunnable2, 350L);
                }
            }
        } else {
            View view = this.mAnchorView;
            if (view != null && view.getRootView() != null) {
                this.mAnchorView.getRootView().removeOnLayoutChangeListener(this.mMenuDismissWhenRootChange);
            }
            boolean z2 = this.mUseRecyclerView;
            int i = this.mLastClickedMainMenuItemPosition;
            if (z2) {
                if (i != -1) {
                    COUILog.d("COUIPopupListWindow", "LastClickedMainMenuItemPosition = " + this.mLastClickedMainMenuItemPosition);
                    int i2 = this.mLastClickedMainMenuItemPosition;
                    if (i2 >= 0 && i2 < this.mMainMenuItemList.size()) {
                        popupListItem = (PopupListItem) this.mMainMenuItemList.get(this.mLastClickedMainMenuItemPosition);
                    }
                    if (popupListItem != null) {
                        popupListItem.setGroupState(0);
                        MixedPopupListAdapter mixedPopupListAdapter = this.mMainRecyclerAdapter;
                        if (mixedPopupListAdapter != null) {
                            mixedPopupListAdapter.notifyDataSetChanged();
                        }
                    }
                }
                resetRecyclerViewSharedMaskLockedStates();
                COUIPopupMenuRootView cOUIPopupMenuRootView4 = this.mContentView;
                if (cOUIPopupMenuRootView4 != null && (basePopupMenuAnimationController = cOUIPopupMenuRootView4.mController) != null) {
                    basePopupMenuAnimationController.startMainMenuExit$1();
                }
            } else {
                if (i != -1 && this.mMainMenuAdapter != null) {
                    COUILog.d("COUIPopupListWindow", "LastClickedMainMenuItemPosition = " + this.mLastClickedMainMenuItemPosition);
                    DefaultAdapter defaultAdapter = this.mMainMenuAdapter;
                    int i3 = this.mLastClickedMainMenuItemPosition;
                    int[] iArr = DefaultAdapter.STATE_SELECTED;
                    Object item = defaultAdapter.getItem(i3 * 2);
                    if (item instanceof PopupListItem) {
                        ((PopupListItem) item).setGroupState(0);
                    }
                }
                COUIPopupMenuRootView cOUIPopupMenuRootView5 = this.mContentView;
                if (cOUIPopupMenuRootView5 != null && (basePopupMenuAnimationController2 = cOUIPopupMenuRootView5.mController) != null) {
                    basePopupMenuAnimationController2.startMainMenuExit$1();
                }
            }
            setAnchorHoveredState(this.mAnchorView, false);
        }
        PopupWindow.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean dispatchMainMenuMixedItemLongClick(AdapterView adapterView, View view, int i, long j) throws Resources.NotFoundException {
        View view2;
        int i2;
        boolean zOnItemLongClick;
        PopupListItem mainMenuItem = getMainMenuItem(i);
        if (mainMenuItem == null || !mainMenuItem.mIsEnable) {
            return false;
        }
        ArrayList<PopupListItem> subMenuItemList = mainMenuItem.getSubMenuItemList();
        int i3 = 1;
        boolean z = (subMenuItemList == null || subMenuItemList.isEmpty() || !checkListElementsNotNull(mainMenuItem.getSubMenuItemList())) ? false : true;
        AdapterView.OnItemLongClickListener onItemLongClickListener = this.mOnMainMenuItemLongClickListener;
        if (onItemLongClickListener != 0) {
            if (adapterView == null) {
                adapterView = this.mListViewUsedToMeasure;
            }
            view2 = view;
            i2 = i;
            zOnItemLongClick = onItemLongClickListener.onItemLongClick(adapterView, view2, i2, j);
        } else {
            view2 = view;
            i2 = i;
            zOnItemLongClick = false;
        }
        if (!z) {
            return zOnItemLongClick;
        }
        if (this.mSubMenuWrapper.getParent() == null) {
            triggerShowSubMenu(i2, view2);
            return true;
        }
        int i4 = this.mLastClickedMainMenuItemPosition;
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.mContentView;
        if (i4 == i2) {
            cOUIPopupMenuRootView.hideSubMenu(true);
            return true;
        }
        cOUIPopupMenuRootView.hideSubMenu(false);
        COUIPopupMenuRootView cOUIPopupMenuRootView2 = this.mContentView;
        COUIPopupListWindow$$ExternalSyntheticLambda5 cOUIPopupListWindow$$ExternalSyntheticLambda5 = new COUIPopupListWindow$$ExternalSyntheticLambda5(i3);
        cOUIPopupListWindow$$ExternalSyntheticLambda5.f$0 = this;
        cOUIPopupListWindow$$ExternalSyntheticLambda5.f$1 = view2;
        cOUIPopupListWindow$$ExternalSyntheticLambda5.f$2 = i2;
        VarHandle.storeStoreFence();
        cOUIPopupMenuRootView2.mShowSubMenuAfterAnimationSkipped = cOUIPopupListWindow$$ExternalSyntheticLambda5;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean dispatchSubMenuMixedItemLongClick(AdapterView adapterView, View view, int i, long j) {
        AdapterView.OnItemLongClickListener onItemLongClickListener;
        if (i < 0) {
            this.mContentView.hideSubMenuFromLongPress();
            return true;
        }
        PopupListItem currentSubMenuItem = getCurrentSubMenuItem(i);
        if (currentSubMenuItem == null || !currentSubMenuItem.mIsEnable || (onItemLongClickListener = this.mOnSubMenuItemLongClickListener) == 0) {
            return false;
        }
        if (adapterView == null) {
            adapterView = this.mListViewUsedToMeasure;
        }
        return onItemLongClickListener.onItemLongClick(adapterView, view, i, j);
    }

    public final void forceDismiss() {
        WindowAnimationDismissRunnable windowAnimationDismissRunnable;
        COUIPopupMenuRootView cOUIPopupMenuRootView;
        BasePopupMenuAnimationController basePopupMenuAnimationController;
        if (super.isShowing()) {
            if (!this.mUsePopupExitAnimation && (cOUIPopupMenuRootView = this.mContentView) != null && cOUIPopupMenuRootView.isAttachedToWindow() && (basePopupMenuAnimationController = this.mContentView.mController) != null) {
                basePopupMenuAnimationController.stopAllAnimation();
            }
            this.mLocateHelper.getClass();
            COUIPopupMenuRootView cOUIPopupMenuRootView2 = this.mContentView;
            if (cOUIPopupMenuRootView2 != null && (windowAnimationDismissRunnable = cOUIPopupMenuRootView2.mPendingDismissRunnable) != null) {
                cOUIPopupMenuRootView2.removeCallbacks(windowAnimationDismissRunnable);
                cOUIPopupMenuRootView2.mPendingDismissRunnable = null;
            }
            View view = this.mAnchorView;
            if (view != null && view.getRootView() != null) {
                this.mAnchorView.getRootView().removeOnLayoutChangeListener(this.mMenuDismissWhenRootChange);
            }
            boolean z = this.mUseRecyclerView;
            int i = this.mLastClickedMainMenuItemPosition;
            if (z) {
                if (i != -1) {
                    COUILog.d("COUIPopupListWindow", "LastClickedMainMenuItemPosition = " + this.mLastClickedMainMenuItemPosition);
                    int i2 = this.mLastClickedMainMenuItemPosition;
                    PopupListItem popupListItem = (i2 < 0 || i2 >= this.mMainMenuItemList.size()) ? null : (PopupListItem) this.mMainMenuItemList.get(this.mLastClickedMainMenuItemPosition);
                    if (popupListItem != null) {
                        popupListItem.setGroupState(0);
                        MixedPopupListAdapter mixedPopupListAdapter = this.mMainRecyclerAdapter;
                        if (mixedPopupListAdapter != null) {
                            mixedPopupListAdapter.notifyDataSetChanged();
                        }
                    }
                }
                resetRecyclerViewSharedMaskLockedStates();
            } else if (i != -1 && this.mMainMenuAdapter != null) {
                COUILog.d("COUIPopupListWindow", "LastClickedMainMenuItemPosition = " + this.mLastClickedMainMenuItemPosition);
                DefaultAdapter defaultAdapter = this.mMainMenuAdapter;
                int i3 = this.mLastClickedMainMenuItemPosition;
                int[] iArr = DefaultAdapter.STATE_SELECTED;
                Object item = defaultAdapter.getItem(i3 * 2);
                if (item instanceof PopupListItem) {
                    ((PopupListItem) item).setGroupState(0);
                }
            }
            this.mSubMenuAnchorView = null;
            setAnchorHoveredState(this.mAnchorView, false);
            this.mIsDismissing = false;
            this.mMainMenuWidth = 0;
            this.mMainMenuHeight = 0;
            super.dismiss();
            PopupWindow.OnDismissListener onDismissListener = this.mOnDismissListener;
            if (onDismissListener != null && (!this.mDismissWithWindowAnimation || this.mUsePopupExitAnimation)) {
                onDismissListener.onDismiss();
            }
            this.mDismissWithWindowAnimation = false;
        }
    }

    @Deprecated
    public ListAdapter getAdapter() {
        ListView listView;
        if (this.mUseRecyclerView || (listView = this.mMainListView) == null) {
            return null;
        }
        return listView.getAdapter();
    }

    public View getAnchorView() {
        return this.mAnchorView;
    }

    public final PopupListItem getCurrentSubMenuItem(int i) {
        List<PopupListItem> currentSubMenuItemList = getCurrentSubMenuItemList();
        if (i < 0 || i >= currentSubMenuItemList.size()) {
            return null;
        }
        return currentSubMenuItemList.get(i);
    }

    public List<PopupListItem> getItemList() {
        return this.mMainMenuItemList;
    }

    @Deprecated
    public ListView getListView() {
        return null;
    }

    public PopupMenuLocateHelper getLocateHelper() {
        return this.mLocateHelper;
    }

    public final PopupListItem getMainMenuItem(int i) {
        List list = this.mMainMenuItemList;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return (PopupListItem) this.mMainMenuItemList.get(i);
    }

    @Deprecated
    public ListView getMainMenuListView() {
        return this.mMainListView;
    }

    public int getMainMenuMaxWidth() {
        if (this.mCustomMenuWidth >= 0) {
            if (COUI_DEBUG) {
                Log.i("COUIPopupListWindow", "Use custom menu width = " + this.mCustomMenuWidth);
            }
            return this.mCustomMenuWidth;
        }
        if (this.mCustomMenuMaxWidth >= getMainMenuMinWidth()) {
            return this.mCustomMenuMaxWidth;
        }
        Log.w("COUIPopupListWindow", "Illegal max width! Custom menu max width smaller than min width!");
        boolean z = this.mUseRecyclerView;
        if (!z ? this.mMainMenuAdapter != null : this.mMainRecyclerAdapter != null) {
            Log.w("COUIPopupListWindow", "Get main menu max width fail! Adapter is NULL!");
            return 0;
        }
        if (z) {
            List list = this.mMainMenuItemList;
            if (list != null && !list.isEmpty()) {
                for (PopupListItem popupListItem : this.mMainMenuItemList) {
                    if (popupListItem != null) {
                        if (popupListItem.hasSubMenu()) {
                            z = true;
                        }
                        if (popupListItem.getIconId() == 0) {
                            popupListItem.getIcon();
                        }
                    }
                }
            }
        } else {
            DefaultAdapter defaultAdapter = this.mMainMenuAdapter;
            if (defaultAdapter != null) {
                z = (defaultAdapter.mPrivateFlags & 16) != 0;
                defaultAdapter.getClass();
            }
        }
        Context context = this.mContext;
        return z ? context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_max_width) : context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_max_width);
    }

    public int getMainMenuMinWidth() {
        int i = this.mCustomMenuWidth;
        if (i >= 0) {
            return i;
        }
        boolean z = this.mUseRecyclerView;
        if (!z ? this.mMainMenuAdapter != null : this.mMainRecyclerAdapter != null) {
            Log.w("COUIPopupListWindow", "Get main menu min width fail! Adapter is NULL!");
            return 0;
        }
        if (z) {
            List list = this.mMainMenuItemList;
            if (list != null && !list.isEmpty()) {
                for (PopupListItem popupListItem : this.mMainMenuItemList) {
                    if (popupListItem != null) {
                        if (popupListItem.hasSubMenu()) {
                            z = true;
                        }
                        if (popupListItem.getIconId() == 0) {
                            popupListItem.getIcon();
                        }
                    }
                }
            }
        } else {
            DefaultAdapter defaultAdapter = this.mMainMenuAdapter;
            if (defaultAdapter != null) {
                z = (defaultAdapter.mPrivateFlags & 16) != 0;
                defaultAdapter.getClass();
            }
        }
        Context context = this.mContext;
        return z ? context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_width_with_icon) : context.getResources().getDimensionPixelOffset(R.dimen.coui_popup_list_window_min_width);
    }

    public RecyclerView getMainMenuRecyclerView() {
        return this.mMainRecyclerView;
    }

    public RecyclerView.Adapter getRecyclerAdapter() {
        if (!this.mUseRecyclerView) {
            return null;
        }
        COUITouchRecyclerView cOUITouchRecyclerView = this.mMainRecyclerView;
        return cOUITouchRecyclerView != null ? cOUITouchRecyclerView.getAdapter() : this.mMainRecyclerAdapter;
    }

    @Deprecated
    public ListView getSubMenuListView() {
        return this.mSubListView;
    }

    public RecyclerView getSubMenuRecyclerView() {
        return this.mSubRecyclerView;
    }

    @Override // com.coui.appcompat.poplist.COUIPopupWindow
    public final void initElevationInPopupwindow() {
        setBackgroundDrawable(null);
    }

    @Override // com.coui.appcompat.poplist.COUIPopupWindow
    public final void initOutlineRoundRectBackground() {
    }

    @Override // android.widget.PopupWindow
    public final boolean isShowing() {
        return super.isShowing() && !this.mIsDismissing;
    }

    public final void measurePopupWindow(DefaultAdapter defaultAdapter) {
        boolean z;
        View view;
        int i;
        boolean z2 = true;
        boolean z3 = defaultAdapter == this.mMainMenuAdapter;
        PopupMenuLocateHelper popupMenuLocateHelper = this.mLocateHelper;
        int maxMainMenuHeight = z3 ? popupMenuLocateHelper.getMaxMainMenuHeight() : popupMenuLocateHelper.getMaxSubMenuHeight();
        ArrayList arrayList = new ArrayList();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMainMenuMaxWidth(), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = defaultAdapter.getCount();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        View view2 = null;
        while (i2 < count) {
            if (DefaultAdapter.isDataIndex(i2)) {
                int itemViewType = defaultAdapter.getItemViewType(i2);
                ListView listView = this.mListViewUsedToMeasure;
                z = z3;
                if (itemViewType == 3) {
                    view = defaultAdapter.getView(i2, null, listView);
                } else {
                    view2 = defaultAdapter.getView(i2, view2, listView);
                    view = view2;
                }
                if (view != null) {
                    if ((view.getLayoutParams() instanceof AbsListView.LayoutParams) && (i = ((AbsListView.LayoutParams) view.getLayoutParams()).height) != -2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (measuredWidth > i4) {
                        i4 = measuredWidth;
                    }
                    if (z2 && i3 + measuredHeight > maxMainMenuHeight) {
                        i3 -= i6;
                        z2 = false;
                    }
                    if (z2) {
                        i3 += measuredHeight;
                    }
                    i5 += measuredHeight;
                    if (i2 == 0 || arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(measuredHeight));
                    } else {
                        arrayList.add(Integer.valueOf(((Integer) arrayList.get(i2 - 1)).intValue() + measuredHeight));
                    }
                }
            } else {
                z = z3;
                Set set = defaultAdapter.mGroupSets;
                i6 = (set == null || !set.contains(Integer.valueOf((i2 + 1) / 2)) || defaultAdapter.isHeaderPosition(i2)) ? defaultAdapter.mDefaultDividerHeight : defaultAdapter.mGroupDividerHeight;
                if (z2) {
                    i3 += i6;
                }
                i5 += i6;
                if (i2 == 0 || arrayList.isEmpty()) {
                    arrayList.add(Integer.valueOf(i6));
                } else {
                    arrayList.add(Integer.valueOf(((Integer) arrayList.get(i2 - 1)).intValue() + i6));
                }
            }
            i2++;
            z3 = z;
        }
        boolean z4 = z3;
        if (i3 != 0) {
            maxMainMenuHeight = i3;
        }
        if (z4) {
            this.mMainMenuWidth = Math.max(i4, getMainMenuMinWidth());
            this.mMainMenuHeight = maxMainMenuHeight;
            ListView listView2 = this.mMainListView;
            if (listView2 instanceof COUITouchListView) {
                COUITouchListView cOUITouchListView = (COUITouchListView) listView2;
                cOUITouchListView.mItemHeightMap = arrayList;
                cOUITouchListView.mTotalHeight = i5;
                return;
            }
            return;
        }
        this.mSubMenuWidth = this.mMainMenuWidth;
        this.mSubMenuHeight = maxMainMenuHeight;
        ListView listView3 = this.mSubListView;
        if (listView3 instanceof COUITouchListView) {
            COUITouchListView cOUITouchListView2 = (COUITouchListView) listView3;
            cOUITouchListView2.mItemHeightMap = arrayList;
            cOUITouchListView2.mTotalHeight = i5;
        }
    }

    public final void measurePopupWindowForRecyclerView(MixedPopupListAdapter mixedPopupListAdapter, List list, boolean z) throws Resources.NotFoundException {
        int i;
        int i2;
        ListView listView;
        int iMax;
        if (mixedPopupListAdapter == null || mixedPopupListAdapter.getItemCount() == 0) {
            Log.w("COUIPopupListWindow", "measurePopupWindowForRecyclerView: adapter is null or empty");
            return;
        }
        if (list == null || list.isEmpty()) {
            Log.w("COUIPopupListWindow", "measurePopupWindowForRecyclerView: itemList is null or empty");
            return;
        }
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_popup_list_padding_vertical) * 2;
        PopupMenuLocateHelper popupMenuLocateHelper = this.mLocateHelper;
        int maxMainMenuHeight = z ? popupMenuLocateHelper.getMaxMainMenuHeight() : popupMenuLocateHelper.getMaxSubMenuHeight();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMainMenuMaxWidth(), Integer.MIN_VALUE);
        int i3 = 0;
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        ListView listView2 = this.mListViewUsedToMeasure;
        COUITouchRecyclerView cOUITouchRecyclerView = z ? this.mMainRecyclerView : this.mSubRecyclerView;
        int dimensionPixelSize2 = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_popup_list_window_item_min_height);
        if (cOUITouchRecyclerView != null && (iMax = Math.max(1, ((Math.max(0, maxMainMenuHeight - dimensionPixelSize) + dimensionPixelSize2) - 1) / dimensionPixelSize2)) > 5) {
            cOUITouchRecyclerView.getRecycledViewPool().setMaxRecycledViews(1, iMax);
        }
        int itemCount = mixedPopupListAdapter.getItemCount();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = dimensionPixelSize <= maxMainMenuHeight;
        int i7 = dimensionPixelSize;
        while (i6 < itemCount) {
            int i8 = dimensionPixelSize;
            int itemViewType = mixedPopupListAdapter.getItemViewType(i6);
            COUITouchRecyclerView cOUITouchRecyclerView2 = cOUITouchRecyclerView;
            if (itemViewType == 4 || itemViewType == 3) {
                i2 = iMakeMeasureSpec;
                listView = listView2;
                if (!z2 || z3) {
                    dimensionPixelSize = i8;
                } else {
                    if (z4 && i8 + i4 > maxMainMenuHeight) {
                        z4 = false;
                    }
                    dimensionPixelSize = i8 + i4;
                    i7 += i4;
                    z3 = true;
                }
                int i9 = mixedPopupListAdapter.mGroupDividerTotalHeight;
                if (z4 && dimensionPixelSize + i9 > maxMainMenuHeight) {
                    z4 = false;
                }
                if (z4) {
                    dimensionPixelSize += i9;
                }
                i7 += i9;
            } else {
                if (mixedPopupListAdapter.getItem(i6) == null) {
                    listView = listView2;
                } else {
                    RecyclerView.ViewHolder viewHolderCreateViewHolder = mixedPopupListAdapter.createViewHolder(listView2, itemViewType);
                    mixedPopupListAdapter.onBindViewHolder(viewHolderCreateViewHolder, i6);
                    listView = listView2;
                    View view = viewHolderCreateViewHolder.itemView;
                    if (view != null) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        i2 = iMakeMeasureSpec;
                        if (itemViewType != 4 && itemViewType != 3 && cOUITouchRecyclerView2 != null && viewHolderCreateViewHolder.itemView != null) {
                            cOUITouchRecyclerView2.getRecycledViewPool().putRecycledView(viewHolderCreateViewHolder);
                        }
                        int measuredWidth = view.getMeasuredWidth();
                        int measuredHeight = view.getMeasuredHeight();
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            measuredWidth += marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                            measuredHeight += marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                        }
                        if (itemViewType == 0) {
                            i3 += measuredWidth;
                            if (measuredHeight > i4) {
                                i4 = measuredHeight;
                            }
                            dimensionPixelSize = i8;
                            z2 = true;
                        } else {
                            if (measuredWidth > i5) {
                                i5 = measuredWidth;
                            }
                            if (!z2 || z3) {
                                dimensionPixelSize = i8;
                            } else {
                                if (z4 && i8 + i4 > maxMainMenuHeight) {
                                    z4 = false;
                                }
                                dimensionPixelSize = i8 + i4;
                                i7 += i4;
                                z3 = true;
                            }
                            if (z4 && dimensionPixelSize + measuredHeight > maxMainMenuHeight) {
                                z4 = false;
                            }
                            if (z4) {
                                dimensionPixelSize += measuredHeight;
                            }
                            i7 += measuredHeight;
                        }
                    }
                }
                i2 = iMakeMeasureSpec;
                dimensionPixelSize = i8;
            }
            i6++;
            cOUITouchRecyclerView = cOUITouchRecyclerView2;
            listView2 = listView;
            iMakeMeasureSpec = i2;
        }
        int i10 = dimensionPixelSize;
        if (!z2 || z3) {
            i = i10;
        } else {
            i = i10 + i4;
            i7 += i4;
        }
        if (i != 0) {
            maxMainMenuHeight = i;
        }
        int iMax2 = Math.max(i3, i5);
        int mainMenuMinWidth = getMainMenuMinWidth();
        int mainMenuMaxWidth = getMainMenuMaxWidth();
        int iMax3 = Math.max(iMax2, mainMenuMinWidth);
        if (mainMenuMaxWidth > 0 && mainMenuMaxWidth >= mainMenuMinWidth) {
            iMax3 = Math.min(iMax3, mainMenuMaxWidth);
        }
        if (z) {
            this.mMainMenuWidth = iMax3;
            this.mMainMenuHeight = maxMainMenuHeight;
            return;
        }
        this.mSubMenuWidth = this.mMainMenuWidth;
        this.mSubMenuHeight = maxMainMenuHeight;
        COUITouchRecyclerView cOUITouchRecyclerView3 = this.mSubRecyclerView;
        if (cOUITouchRecyclerView3 != null) {
            if (i7 <= maxMainMenuHeight) {
                cOUITouchRecyclerView3.setOverScrollMode(2);
            } else {
                cOUITouchRecyclerView3.setOverScrollMode(0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0375  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r23v0, types: [android.view.View, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void prepareShowMainMenu(int r21, int r22, android.view.View r23, boolean r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.poplist.COUIPopupListWindow.prepareShowMainMenu(int, int, android.view.View, boolean):void");
    }

    public final void refresh() throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = this.mContext.getTheme().obtainStyledAttributes(new int[]{R.attr.couiPopupWindowBackground});
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        if (drawable == null) {
            Resources resources = this.mContext.getResources();
            Resources.Theme theme = this.mContext.getTheme();
            ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
            drawable = resources.getDrawable(R.drawable.coui_popup_window_background, theme);
        }
        if (drawable != null) {
            this.mMainMenuWrapper.setBackground(drawable.getConstantState().newDrawable());
            this.mSubMenuWrapper.setBackground(drawable.getConstantState().newDrawable());
        }
    }

    public final void resetRecyclerViewSharedMaskLockedStates() {
        COUITouchRecyclerView cOUITouchRecyclerView;
        COUIMaskEffectDrawable cOUIMaskEffectDrawable;
        if (!this.mUseRecyclerView || (cOUITouchRecyclerView = this.mMainRecyclerView) == null || (cOUIMaskEffectDrawable = cOUITouchRecyclerView.mSharedMaskDrawable) == null) {
            return;
        }
        cOUIMaskEffectDrawable.setStateLocked(android.R.attr.state_hovered, false, false, false);
        cOUITouchRecyclerView.mSharedMaskDrawable.setStateLocked(1, false, false, false);
    }

    @Deprecated
    public void setAdapter(BaseAdapter baseAdapter) {
    }

    @Deprecated
    public void setAdapterFontSize(boolean z) {
        setIsAdaptiveFontSize(z);
    }

    @Deprecated
    public void setAlwaysBelowAnchor(boolean z) {
    }

    public void setAnchorView(View view) {
        this.mAnchorView = view;
    }

    @Deprecated
    public void setContentHeight(int i) {
    }

    @Deprecated
    public void setContentWidth(int i) {
    }

    public void setDismissWhenLayoutChange(boolean z) {
        this.mDismissWhenLayoutChange = z;
    }

    public void setDismissWhenWindowSizeChange(boolean z) {
        this.mDismissWhenWindowSizeChange = z;
    }

    public void setDismissWithPopupWindowAnimation(boolean z) {
        if (this.mUsePopupExitAnimation == z) {
            return;
        }
        if (z) {
            this.mDefaultAnimationStyle = getAnimationStyle();
            setAnimationStyle(R.style.Animation_COUI_PopupListWindow_Dismiss);
        } else {
            int i = this.mDefaultAnimationStyle;
            if (i != -1) {
                setAnimationStyle(i);
                this.mDefaultAnimationStyle = -1;
            }
        }
        this.mUsePopupExitAnimation = z;
    }

    public void setDismissWithWindowAnimation(boolean z) {
        this.mDismissWithWindowAnimation = z;
    }

    @Deprecated
    public void setEnableAddExtraWidth(boolean z) {
    }

    public void setIsAdaptiveFontSize(boolean z) {
        this.mIsAdaptiveFontSize = z;
        DefaultAdapter defaultAdapter = this.mMainMenuAdapter;
        if (defaultAdapter != null) {
            defaultAdapter.setAdapterFontSize(z);
        }
        DefaultAdapter defaultAdapter2 = this.mSubMenuAdapter;
        if (defaultAdapter2 != null) {
            defaultAdapter2.setAdapterFontSize(this.mIsAdaptiveFontSize);
        }
        MixedPopupListAdapter mixedPopupListAdapter = this.mMainRecyclerAdapter;
        if (mixedPopupListAdapter != null) {
            mixedPopupListAdapter.setAdapterFontSize(this.mIsAdaptiveFontSize);
        }
        MixedPopupListAdapter mixedPopupListAdapter2 = this.mSubRecyclerAdapter;
        if (mixedPopupListAdapter2 != null) {
            mixedPopupListAdapter2.setAdapterFontSize(this.mIsAdaptiveFontSize);
        }
    }

    public void setIsFixedFontSize(boolean z) {
        this.mIsFixedFontSize = z;
        DefaultAdapter defaultAdapter = this.mMainMenuAdapter;
        if (defaultAdapter != null) {
            defaultAdapter.setIsFixedFontSize(z);
        }
        DefaultAdapter defaultAdapter2 = this.mSubMenuAdapter;
        if (defaultAdapter2 != null) {
            defaultAdapter2.setIsFixedFontSize(this.mIsFixedFontSize);
        }
        MixedPopupListAdapter mixedPopupListAdapter = this.mMainRecyclerAdapter;
        if (mixedPopupListAdapter != null) {
            mixedPopupListAdapter.setIsFixedFontSize(this.mIsFixedFontSize);
        }
        MixedPopupListAdapter mixedPopupListAdapter2 = this.mSubRecyclerAdapter;
        if (mixedPopupListAdapter2 != null) {
            mixedPopupListAdapter2.setIsFixedFontSize(this.mIsFixedFontSize);
        }
    }

    public void setItemList(List<PopupListItem> list) {
        if (list == null || list.isEmpty() || !checkListElementsNotNull(list)) {
            Log.e("COUIPopupListWindow", "Error! Item list must not be empty or null!");
            return;
        }
        this.mMainMenuItemList = list;
        if (this.mUseRecyclerView) {
            if (this.mMainRecyclerAdapter == null) {
                this.mMainRecyclerAdapter = new MixedPopupListAdapter(this.mContext);
            }
            setItemListInternal(this.mMainMenuItemList, this.mMainRecyclerAdapter);
        } else {
            if (this.mMainMenuAdapter == null) {
                this.mMainMenuAdapter = new DefaultAdapter(this.mContext, null);
            }
            setItemListInternal(this.mMainMenuItemList, this.mMainMenuAdapter);
        }
    }

    public final void setItemListInternal(List list, final MixedPopupListAdapter mixedPopupListAdapter) {
        Set<Integer> hashSet;
        PopupListItem popupListItem;
        int i = 0;
        int i2 = 1;
        final int iMax = 3;
        if (list.size() >= 3) {
            hashSet = new HashSet<>();
            int groupId = ((PopupListItem) list.get(0)).getGroupId();
            for (int i3 = 1; i3 < list.size(); i3++) {
                int groupId2 = ((PopupListItem) list.get(i3)).getGroupId();
                if (groupId2 != groupId) {
                    hashSet.add(Integer.valueOf(i3));
                    groupId = groupId2;
                }
            }
        } else {
            hashSet = null;
        }
        if (hashSet != null) {
            mixedPopupListAdapter.setGroupSets(hashSet);
        }
        mixedPopupListAdapter.setAdapterFontSize(this.mIsAdaptiveFontSize);
        mixedPopupListAdapter.setIsFixedFontSize(this.mIsFixedFontSize);
        mixedPopupListAdapter.setItemList(list);
        if (mixedPopupListAdapter == this.mMainRecyclerAdapter) {
            COUIPopupListWindow$$ExternalSyntheticLambda3 cOUIPopupListWindow$$ExternalSyntheticLambda3 = new COUIPopupListWindow$$ExternalSyntheticLambda3(i2);
            cOUIPopupListWindow$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            mixedPopupListAdapter.setOnItemClickListener(cOUIPopupListWindow$$ExternalSyntheticLambda3);
        } else {
            COUIPopupListWindow$$ExternalSyntheticLambda3 cOUIPopupListWindow$$ExternalSyntheticLambda32 = new COUIPopupListWindow$$ExternalSyntheticLambda3(i);
            cOUIPopupListWindow$$ExternalSyntheticLambda32.f$0 = this;
            VarHandle.storeStoreFence();
            mixedPopupListAdapter.setOnItemClickListener(cOUIPopupListWindow$$ExternalSyntheticLambda32);
        }
        boolean z = mixedPopupListAdapter == this.mMainRecyclerAdapter;
        final int itemCount = mixedPopupListAdapter.getItemCount();
        List<PopupListItem> menuItemList = mixedPopupListAdapter.getMenuItemList();
        int i4 = 0;
        boolean z2 = false;
        while (i < itemCount) {
            if (mixedPopupListAdapter.getItemViewType(i) == 0) {
                i4++;
                int iConvertAdapterPositionToDataIndex = mixedPopupListAdapter.convertAdapterPositionToDataIndex(i);
                if (menuItemList != null && iConvertAdapterPositionToDataIndex >= 0 && iConvertAdapterPositionToDataIndex < menuItemList.size() && (popupListItem = menuItemList.get(iConvertAdapterPositionToDataIndex)) != null && !TextUtils.isEmpty(popupListItem.getTitle())) {
                    z2 = true;
                }
            }
            i++;
        }
        if (i4 <= 0) {
            iMax = 1;
        } else if (!z2) {
            iMax = Math.max(3, Math.min(5, i4));
        }
        if (COUI_DEBUG) {
            Fragment$5$$ExternalSyntheticOutline0.m(iMax, "COUIPopupListWindow", KeyguardLogger$$ExternalSyntheticOutline0.m("createAutoConfiguredPopupMenuGridLayoutManager: horizontalItemCount=", i4, ", hasText=", ", spanCount=", z2));
        }
        PopupMenuNoPredictiveGridLayoutManager popupMenuNoPredictiveGridLayoutManager = new PopupMenuNoPredictiveGridLayoutManager(this.mContext, iMax);
        GridLayoutManager.SpanSizeLookup spanSizeLookup = new GridLayoutManager.SpanSizeLookup() { // from class: com.coui.appcompat.poplist.COUIPopupListWindow.7
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i5) {
                int i6 = iMax;
                if (i5 < 0 || i5 >= itemCount || mixedPopupListAdapter.getItemViewType(i5) != 0) {
                    return i6;
                }
                return 1;
            }
        };
        spanSizeLookup.setSpanIndexCacheEnabled(true);
        popupMenuNoPredictiveGridLayoutManager.setSpanSizeLookup(spanSizeLookup);
        if (z) {
            this.mMainGridLayoutManager = popupMenuNoPredictiveGridLayoutManager;
            this.mUseRecyclerView = true;
            COUITouchRecyclerView cOUITouchRecyclerView = this.mMainRecyclerView;
            if (cOUITouchRecyclerView != null) {
                cOUITouchRecyclerView.setLayoutManager(popupMenuNoPredictiveGridLayoutManager);
                return;
            } else {
                Log.w("COUIPopupListWindow", "configureGridLayoutManager: mMainRecyclerView is null");
                return;
            }
        }
        this.mSubGridLayoutManager = popupMenuNoPredictiveGridLayoutManager;
        this.mUseRecyclerView = true;
        COUITouchRecyclerView cOUITouchRecyclerView2 = this.mSubRecyclerView;
        if (cOUITouchRecyclerView2 != null) {
            cOUITouchRecyclerView2.setLayoutManager(popupMenuNoPredictiveGridLayoutManager);
        } else {
            Log.w("COUIPopupListWindow", "configureGridLayoutManager: mSubRecyclerView is null");
        }
    }

    @Deprecated
    public void setItemTextColor(ColorStateList colorStateList) {
    }

    @Deprecated
    public void setMaxShowItemCount(int i) {
    }

    @Deprecated
    public void setMaxShowItemCountSubWindow(int i) {
    }

    public void setMenuMaxWidth(int i) {
        this.mCustomMenuMaxWidth = i;
    }

    public void setMenuWidth(int i) {
        this.mCustomMenuWidth = i;
    }

    public void setNeedOffsetWhenSetWindowType(boolean z) {
        this.mNeedOffsetWhenSetWindowType = z;
    }

    @Override // android.widget.PopupWindow
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        MixedPopupListAdapter mixedPopupListAdapter;
        if (onItemClickListener == null) {
            COUILog.w("COUIPopupListWindow", "set main menu item click listener = null. caller = " + Log.getStackTraceString(new Throwable()));
        }
        this.mOnMainMenuItemClickListener = onItemClickListener;
        if (!this.mUseRecyclerView || (mixedPopupListAdapter = this.mMainRecyclerAdapter) == null) {
            return;
        }
        COUIPopupListWindow$$ExternalSyntheticLambda3 cOUIPopupListWindow$$ExternalSyntheticLambda3 = new COUIPopupListWindow$$ExternalSyntheticLambda3(1);
        cOUIPopupListWindow$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        mixedPopupListAdapter.setOnItemClickListener(cOUIPopupListWindow$$ExternalSyntheticLambda3);
        attachRegionBasedLongPressDetector();
    }

    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        MixedPopupListAdapter mixedPopupListAdapter;
        if (onItemLongClickListener == null) {
            COUILog.w("COUIPopupListWindow", "set main menu item long click listener = null. caller = " + Log.getStackTraceString(new Throwable()));
        }
        this.mOnMainMenuItemLongClickListener = onItemLongClickListener;
        if (!this.mUseRecyclerView || (mixedPopupListAdapter = this.mMainRecyclerAdapter) == null) {
            return;
        }
        mixedPopupListAdapter.setOnItemLongClickListener(onItemLongClickListener);
        attachRegionBasedLongPressDetector();
        COUITouchRecyclerView cOUITouchRecyclerView = this.mMainRecyclerView;
        if (cOUITouchRecyclerView != null) {
            RecyclerView.Adapter adapter = cOUITouchRecyclerView.getAdapter();
            MixedPopupListAdapter mixedPopupListAdapter2 = this.mMainRecyclerAdapter;
            if (adapter == mixedPopupListAdapter2) {
                mixedPopupListAdapter2.notifyDataSetChanged();
            }
        }
    }

    public void setOnMainMenuAnimationListener(OnMainMenuAnimationListener onMainMenuAnimationListener) {
    }

    public void setOnSubMenuItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        if (onItemLongClickListener == null) {
            COUILog.w("COUIPopupListWindow", "set sub menu item long click listener = null. caller = " + Log.getStackTraceString(new Throwable()));
        }
        this.mOnSubMenuItemLongClickListener = onItemLongClickListener;
        if (!this.mUseRecyclerView || this.mSubRecyclerAdapter == null) {
            return;
        }
        attachRegionBasedLongPressDetector();
    }

    public void setOnTouchOutsideDismissListener(OnTouchOutsideDismissListener onTouchOutsideDismissListener) {
    }

    public void setPathAnchorAutoModeEnabled(boolean z) {
        this.mLocateHelper.getDomain().setPathAnchorAutoModeEnabled(z);
    }

    public void setPathAnchorAutoPadding(float f) {
        this.mLocateHelper.getDomain().setPathAnchorAutoPadding(f);
    }

    public void setPopupWindowLimitedRootView(View view) {
        this.mRootView = view;
    }

    @Deprecated
    public void setSelectItemColor(int i) {
    }

    @Deprecated
    public void setShowInBottomSheetDialog(boolean z) {
    }

    public void setSubMenuClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        MixedPopupListAdapter mixedPopupListAdapter;
        if (onItemClickListener == null) {
            COUILog.w("COUIPopupListWindow", "set sub menu item click listener = null. caller = " + Log.getStackTraceString(new Throwable()));
        }
        this.mOnSubMenuItemClickListener = onItemClickListener;
        if (!this.mUseRecyclerView || (mixedPopupListAdapter = this.mSubRecyclerAdapter) == null) {
            return;
        }
        COUIPopupListWindow$$ExternalSyntheticLambda3 cOUIPopupListWindow$$ExternalSyntheticLambda3 = new COUIPopupListWindow$$ExternalSyntheticLambda3(0);
        cOUIPopupListWindow$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        mixedPopupListAdapter.setOnItemClickListener(cOUIPopupListWindow$$ExternalSyntheticLambda3);
    }

    public final void setUseBackgroundBlur(boolean z, AnimLevel animLevel) {
        this.mSubMenuWrapper.mBackgroundBlurBuilder.setUseBackgroundBlur(z, animLevel);
        this.mMainMenuWrapper.mBackgroundBlurBuilder.setUseBackgroundBlur(z, animLevel);
    }

    public final void show(int i, int i2, View view, boolean z) throws Resources.NotFoundException {
        int i3;
        WindowInsets rootWindowInsets;
        Context context = this.mContext;
        if (context == null) {
            Log.e("COUIPopupListWindow", " The context of COUIPopupListWindow is null ");
            return;
        }
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            Log.e("COUIPopupListWindow", " The context of COUIPopupListWindow is Finish ");
            return;
        }
        if (view == null || view.getContext() == null || view.getWindowToken() == null) {
            Log.e("COUIPopupListWindow", " COUIPopupListWindow's anchor state is wrong ");
            return;
        }
        boolean z2 = this.mUseRecyclerView;
        if (z2) {
            if (this.mMainRecyclerAdapter == null) {
                Log.e("COUIPopupListWindow", "The MainMenuRecyclerAdapter is null");
                return;
            }
        } else if (this.mMainMenuAdapter == null) {
            Log.e("COUIPopupListWindow", "The MainMenuAdapter is null");
            return;
        }
        if (z2) {
            resetRecyclerViewSharedMaskLockedStates();
        }
        boolean z3 = this.mIsDismissing && this.mAnchorView == view;
        this.mAnchorView = view;
        if (this.mNeedOffsetWhenSetWindowType && (rootWindowInsets = view.getRootWindowInsets()) != null) {
            rootWindowInsets.getSystemWindowInsetLeft();
            getContentView().setTranslationX(-rootWindowInsets.getInsets(WindowInsets.Type.navigationBars()).left);
            COUILog.w("COUIPopupListWindow", "mNeedOffsetWhenSetWindowType is true , offset the root view.");
        }
        int i4 = this.mMainMenuWidth;
        if (i4 != 0 && (i3 = this.mMainMenuHeight) != 0) {
            if (this.mUseRecyclerView) {
                MixedPopupListAdapter mixedPopupListAdapter = this.mMainRecyclerAdapter;
                if (mixedPopupListAdapter != null) {
                    measurePopupWindowForRecyclerView(mixedPopupListAdapter, this.mMainMenuItemList, true);
                } else {
                    Log.w("COUIPopupListWindow", "measurePopupWindow: main RecyclerView adapter is null");
                }
            } else {
                measurePopupWindow(this.mMainMenuAdapter);
            }
            z3 &= i4 == this.mMainMenuWidth && i3 == this.mMainMenuHeight;
        }
        if ((z3 & (this.mReuseMenuWhenOffsetChanged || (this.mShowOffsetX == i && this.mShowOffsetY == i2))) && (!this.mDismissWithWindowAnimation)) {
            if (this.mUseRecyclerView) {
                MixedPopupListAdapter mixedPopupListAdapter2 = this.mMainRecyclerAdapter;
                if (mixedPopupListAdapter2 != null) {
                    mixedPopupListAdapter2.notifyDataSetChanged();
                }
                MixedPopupListAdapter mixedPopupListAdapter3 = this.mSubRecyclerAdapter;
                if (mixedPopupListAdapter3 != null) {
                    mixedPopupListAdapter3.notifyDataSetChanged();
                }
            } else {
                DefaultAdapter defaultAdapter = this.mMainMenuAdapter;
                if (defaultAdapter != null) {
                    defaultAdapter.notifyDataSetChanged();
                }
                DefaultAdapter defaultAdapter2 = this.mSubMenuAdapter;
                if (defaultAdapter2 != null) {
                    defaultAdapter2.notifyDataSetChanged();
                }
            }
            COUIPopupMenuRootView cOUIPopupMenuRootView = this.mContentView;
            int i5 = this.mMainMenuWidth;
            int i6 = this.mMainMenuHeight;
            cOUIPopupMenuRootView.mMainMenuWidth = i5;
            cOUIPopupMenuRootView.mMainMenuHeight = i6;
            this.mLocateHelper.prepareShowMainMenu(i5, i6, z);
            if (!this.mUseRecyclerView) {
                syncMainMenuSize();
            }
            setWidth(this.mLocateHelper.mApplicationWindow.width());
            setHeight(this.mLocateHelper.mApplicationWindow.height());
            COUIPopupMenuRootView cOUIPopupMenuRootView2 = this.mContentView;
            BasePopupMenuAnimationController basePopupMenuAnimationController = cOUIPopupMenuRootView2.mController;
            if (basePopupMenuAnimationController != null) {
                basePopupMenuAnimationController.startMainMenuEnter$1();
                if (cOUIPopupMenuRootView2.mSubMenuRootView != null) {
                    cOUIPopupMenuRootView2.hideSubMenu(true);
                }
            }
        } else {
            if (super.isShowing()) {
                forceDismiss();
            }
            this.mShowOffsetX = i;
            this.mShowOffsetY = i2;
            prepareShowMainMenu(i, i2, view, z);
            setWidth(this.mLocateHelper.mApplicationWindow.width());
            setHeight(this.mLocateHelper.mApplicationWindow.height());
            super.showAtLocation(view.getRootView(), 0, 0, 0);
        }
        view.getRootView().addOnLayoutChangeListener(this.mMenuDismissWhenRootChange);
        setAnchorHoveredState(view, true);
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2, int i3) {
    }

    public final void superDismiss() {
        super.dismiss();
    }

    public final void syncMainMenuSize() {
        int mainMenuWidth = this.mLocateHelper.getMainMenuWidth();
        int mainMenuHeight = this.mLocateHelper.getMainMenuHeight();
        if (mainMenuWidth == this.mMainMenuWidth && mainMenuHeight == this.mMainMenuHeight) {
            return;
        }
        this.mMainMenuWidth = mainMenuWidth;
        this.mMainMenuHeight = mainMenuHeight;
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.mContentView;
        cOUIPopupMenuRootView.mMainMenuWidth = mainMenuWidth;
        cOUIPopupMenuRootView.mMainMenuHeight = mainMenuHeight;
    }

    public final void triggerShowSubMenu(int i, View view) throws Resources.NotFoundException {
        PopupListItem popupListItem;
        ArrayList<PopupListItem> subMenuItemList;
        PopupListItem popupListItem2;
        COUITouchRecyclerView cOUITouchRecyclerView;
        if (this.mUseRecyclerView && (cOUITouchRecyclerView = this.mMainRecyclerView) != null) {
            this.mTransferredPressProgress = cOUITouchRecyclerView.getSharedMaskPressProgress();
            this.mMainRecyclerView.clearSharedMask(true);
        } else if (view == null || !(view.getBackground() instanceof ListItemMaskEffectDrawable)) {
            this.mTransferredPressProgress = 0.0f;
        } else {
            ListItemMaskEffectDrawable listItemMaskEffectDrawable = (ListItemMaskEffectDrawable) view.getBackground();
            this.mTransferredPressProgress = listItemMaskEffectDrawable.getPressProgressFraction();
            listItemMaskEffectDrawable.setTouchExited();
        }
        this.mLastClickedMainMenuItemPosition = i;
        if (this.mMainMenuItemList.isEmpty() || this.mMainMenuItemList.size() <= i || (popupListItem = (PopupListItem) this.mMainMenuItemList.get(i)) == null || !popupListItem.mIsEnable || (subMenuItemList = popupListItem.getSubMenuItemList()) == null || subMenuItemList.isEmpty() || !checkListElementsNotNull(popupListItem.getSubMenuItemList())) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.mLocateHelper.isCurrentContainerSmallScreen()) {
            arrayList.add(popupListItem);
        }
        this.mLocateHelper.setSubMenuAnchorIsFirstItem(i == 0);
        arrayList.addAll(popupListItem.getSubMenuItemList());
        if (view == null) {
            Log.w("COUIPopupListWindow", "triggerShowSubMenu: view is null (ListView path)");
            return;
        }
        List arrayList2 = null;
        if (this.mUseRecyclerView) {
            if (this.mSubRecyclerAdapter == null) {
                this.mSubRecyclerAdapter = new MixedPopupListAdapter(this.mContext);
            }
            setItemListInternal(arrayList, this.mSubRecyclerAdapter);
        } else {
            if (this.mSubMenuAdapter == null) {
                this.mSubMenuAdapter = new DefaultAdapter(this.mContext, null);
            }
            setItemListInternal(arrayList, this.mSubMenuAdapter);
            if (view.getBackground() instanceof ListItemMaskEffectDrawable) {
                this.mSubMenuAdapter.setSharedBackground((ListItemMaskEffectDrawable) view.getBackground());
            }
        }
        this.mSubMenuAnchorView = view;
        if (this.mSubMenuWrapper.getParent() != null && i == this.mLastClickedMainMenuItemPosition) {
            this.mContentView.mController.startSubMenuEnter$1();
            return;
        }
        if (this.mUseRecyclerView) {
            COUITouchRecyclerView cOUITouchRecyclerView2 = this.mSubRecyclerView;
            if (cOUITouchRecyclerView2 != null && this.mSubRecyclerAdapter != null) {
                int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_popup_list_padding_vertical);
                cOUITouchRecyclerView2.setPadding(cOUITouchRecyclerView2.getPaddingLeft(), dimensionPixelSize, cOUITouchRecyclerView2.getPaddingRight(), dimensionPixelSize);
                cOUITouchRecyclerView2.setClipToPadding(false);
                this.mSubRecyclerView.setAdapter(this.mSubRecyclerAdapter);
                PopupMenuNoPredictiveGridLayoutManager popupMenuNoPredictiveGridLayoutManager = this.mSubGridLayoutManager;
                if (popupMenuNoPredictiveGridLayoutManager != null) {
                    this.mSubRecyclerView.setLayoutManager(popupMenuNoPredictiveGridLayoutManager);
                }
                COUITouchRecyclerView cOUITouchRecyclerView3 = this.mSubRecyclerView;
                if (cOUITouchRecyclerView3 != null) {
                    float f = this.mTransferredPressProgress;
                    if (f > 0.0f) {
                        COUIPopupListWindow$$ExternalSyntheticLambda8 cOUIPopupListWindow$$ExternalSyntheticLambda8 = new COUIPopupListWindow$$ExternalSyntheticLambda8();
                        cOUIPopupListWindow$$ExternalSyntheticLambda8.f$0 = cOUITouchRecyclerView3;
                        cOUIPopupListWindow$$ExternalSyntheticLambda8.f$1 = f;
                        VarHandle.storeStoreFence();
                        if (cOUITouchRecyclerView3.mSharedMaskDrawable != null) {
                            cOUITouchRecyclerView3.mPendingPrepareAdapterPosition = 0;
                            cOUITouchRecyclerView3.mSharedMaskBoundsReadyAction = cOUIPopupListWindow$$ExternalSyntheticLambda8;
                            if (cOUITouchRecyclerView3.mSharedMaskBoundsPreDrawListener == null) {
                                COUITouchRecyclerView.AnonymousClass2 anonymousClass2 = new COUITouchRecyclerView.AnonymousClass2();
                                anonymousClass2.this$0 = cOUITouchRecyclerView3;
                                VarHandle.storeStoreFence();
                                cOUITouchRecyclerView3.mSharedMaskBoundsPreDrawListener = anonymousClass2;
                                cOUITouchRecyclerView3.getViewTreeObserver().addOnPreDrawListener(cOUITouchRecyclerView3.mSharedMaskBoundsPreDrawListener);
                            }
                        } else {
                            cOUIPopupListWindow$$ExternalSyntheticLambda8.run();
                        }
                        if (COUI_DEBUG) {
                            Log.d("COUIPopupListWindow", "configSubRecyclerView: bounds via pre-draw, then handoff animate " + f + " -> 0f");
                        }
                    }
                }
                this.mTransferredPressProgress = 0.0f;
            }
            if (this.mSubRecyclerAdapter != null) {
                int i2 = this.mLastClickedMainMenuItemPosition;
                if (i2 >= 0 && i2 < this.mMainMenuItemList.size() && (popupListItem2 = (PopupListItem) this.mMainMenuItemList.get(this.mLastClickedMainMenuItemPosition)) != null && popupListItem2.getSubMenuItemList() != null) {
                    arrayList2 = new ArrayList();
                    if (this.mLocateHelper.isCurrentContainerSmallScreen()) {
                        arrayList2.add(popupListItem2);
                    }
                    arrayList2.addAll(popupListItem2.getSubMenuItemList());
                }
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    Log.w("COUIPopupListWindow", "showSub: Sub menu item list is null or empty, using default measurement");
                    this.mSubMenuWidth = this.mMainMenuWidth;
                    this.mSubMenuHeight = this.mLocateHelper.getMaxSubMenuHeight();
                } else {
                    measurePopupWindowForRecyclerView(this.mSubRecyclerAdapter, arrayList2, false);
                }
            } else {
                Log.w("COUIPopupListWindow", "showSub: Sub menu RecyclerView adapter is null, using default measurement");
                this.mSubMenuWidth = this.mMainMenuWidth;
                this.mSubMenuHeight = this.mLocateHelper.getMaxSubMenuHeight();
            }
        } else {
            this.mSubListView.setAdapter((ListAdapter) this.mSubMenuAdapter);
            this.mSubListView.setOnItemClickListener(this.mSubMenuItemClickListener);
            this.mSubListView.setOnItemLongClickListener(this.mSubMenuItemLongClickListener);
            measurePopupWindow(this.mSubMenuAdapter);
        }
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.mContentView;
        int i3 = this.mSubMenuWidth;
        int i4 = this.mSubMenuHeight;
        cOUIPopupMenuRootView.mSubMenuWidth = i3;
        cOUIPopupMenuRootView.mSubMenuHeight = i4;
        PopupMenuLocateHelper popupMenuLocateHelper = this.mLocateHelper;
        RoundFrameLayout roundFrameLayout = this.mMainMenuWrapper;
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        popupMenuLocateHelper.prepareShowSubMenu(roundFrameLayout, view, i3, i4, view.getLayoutDirection() == 1);
        if (!this.mUseRecyclerView) {
            int subMenuWidth = this.mLocateHelper.getSubMenuWidth();
            int subMenuHeight = this.mLocateHelper.getSubMenuHeight();
            if (subMenuWidth != this.mSubMenuWidth || subMenuHeight != this.mSubMenuHeight) {
                this.mSubMenuWidth = subMenuWidth;
                this.mSubMenuHeight = subMenuHeight;
                COUIPopupMenuRootView cOUIPopupMenuRootView2 = this.mContentView;
                cOUIPopupMenuRootView2.mSubMenuWidth = subMenuWidth;
                cOUIPopupMenuRootView2.mSubMenuHeight = subMenuHeight;
            }
        }
        COUIPopupMenuRootView cOUIPopupMenuRootView3 = this.mContentView;
        RoundFrameLayout roundFrameLayout2 = this.mSubMenuWrapper;
        RoundFrameLayout roundFrameLayout3 = cOUIPopupMenuRootView3.mSubMenuRootView;
        if (roundFrameLayout3 != null) {
            cOUIPopupMenuRootView3.removeView(roundFrameLayout3);
        }
        cOUIPopupMenuRootView3.mSubMenuRootView = roundFrameLayout2;
        roundFrameLayout2.setTranslationZ(1.0f);
        cOUIPopupMenuRootView3.addView(cOUIPopupMenuRootView3.mSubMenuRootView, new ViewGroup.LayoutParams(-2, -2));
        COUIPopupMenuRootView.allowListViewScroll(cOUIPopupMenuRootView3.mSubMenuRootView, true);
        cOUIPopupMenuRootView3.mController.setSubMenuView(roundFrameLayout2);
        cOUIPopupMenuRootView3.mController.startSubMenuEnter$1();
        cOUIPopupMenuRootView3.mController.setSubMenuSize(cOUIPopupMenuRootView3.mSubMenuWidth, cOUIPopupMenuRootView3.mSubMenuHeight);
    }

    public void setUseBackgroundBlur(boolean z) throws Resources.NotFoundException {
        setUseBackgroundBlur(z, AnimLevel.MID_END);
        if (z) {
            return;
        }
        refresh();
    }

    @Deprecated
    public void setSubMenuClickListener(COUISubMenuClickListener cOUISubMenuClickListener) {
        this.mOnSubMenuItemClickListener = cOUISubMenuClickListener;
    }

    public final void setItemListInternal(List list, DefaultAdapter defaultAdapter) {
        HashSet hashSet;
        if (list.size() >= 3) {
            hashSet = new HashSet();
            int groupId = ((PopupListItem) list.get(0)).getGroupId();
            for (int i = 1; i < list.size(); i++) {
                int groupId2 = ((PopupListItem) list.get(i)).getGroupId();
                if (groupId2 != groupId) {
                    hashSet.add(Integer.valueOf(i));
                    groupId = groupId2;
                }
            }
        } else {
            hashSet = null;
        }
        if (hashSet != null) {
            defaultAdapter.setGroupSets(hashSet);
        }
        defaultAdapter.setAdapterFontSize(this.mIsAdaptiveFontSize);
        defaultAdapter.setIsFixedFontSize(this.mIsFixedFontSize);
        defaultAdapter.setItemList(list);
    }

    public final void show(View view, boolean z) throws Resources.NotFoundException {
        show(Integer.MIN_VALUE, Integer.MIN_VALUE, view, z);
    }
}
