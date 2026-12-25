package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.COUIAppBarLayout;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class COUIPreferenceWithAppbarFragment extends COUIPreferenceFragment {
    public int mDividerHeight;
    public RecyclerView mRecyclerView = null;
    public COUIToolbar mToolbar = null;
    public boolean mContainerFitsSystemWindows = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ COUIPreferenceWithAppbarFragment this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment$2, reason: invalid class name */
    public final class AnonymousClass2 implements ViewTreeObserver.OnGlobalLayoutListener {
        public /* synthetic */ COUIPreferenceWithAppbarFragment this$0;
        public /* synthetic */ COUIAppBarLayout val$appBarLayout;

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            RecyclerView.LayoutManager layoutManager = this.this$0.mRecyclerView.getLayoutManager();
            View viewFindViewByPosition = layoutManager == null ? null : layoutManager.findViewByPosition(0);
            if (viewFindViewByPosition != null) {
                int measuredHeight = this.val$appBarLayout.getMeasuredHeight() - this.this$0.mDividerHeight;
                if (measuredHeight > 0) {
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewFindViewByPosition.getLayoutParams();
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = measuredHeight;
                    viewFindViewByPosition.setLayoutParams(layoutParams);
                }
                this.this$0.mRecyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    private View getStatusBarView() {
        ImageView imageView = new ImageView(getActivity());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        Context context = imageView.getContext();
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0));
        return imageView;
    }

    public abstract String getTitle();

    public COUIToolbar getToolbar() {
        return this.mToolbar;
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    public RecyclerView onCreateRecyclerView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) layoutInflater.inflate(R.layout.coui_preference_percent_recyclerview, viewGroup, false);
        cOUIRecyclerView.setEnablePointerDownAction(false);
        cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        cOUIRecyclerView.setForceDarkAllowed(false);
        return cOUIRecyclerView;
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (viewGroup != null) {
            this.mContainerFitsSystemWindows = viewGroup.getFitsSystemWindows();
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        super.onViewCreated(view, bundle);
        COUIToolbar cOUIToolbar = (COUIToolbar) view.findViewById(R.id.toolbar);
        this.mToolbar = cOUIToolbar;
        if (cOUIToolbar == null) {
            return;
        }
        cOUIToolbar.setNavigationIcon(R.drawable.coui_back_arrow);
        COUIToolbar cOUIToolbar2 = this.mToolbar;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIToolbar2.setNavigationOnClickListener(anonymousClass1);
        this.mToolbar.setTitle(getTitle());
        this.mDividerHeight = getResources().getDimensionPixelSize(R.dimen.toolbar_divider_height);
        COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) view.findViewById(R.id.appbar_layout);
        if (cOUIAppBarLayout != null) {
            if (!this.mContainerFitsSystemWindows) {
                View statusBarView = getStatusBarView();
                cOUIAppBarLayout.addView(statusBarView, 0, statusBarView.getLayoutParams());
            }
            cOUIAppBarLayout.setTouchscreenBlocksFocus(false);
        }
        RecyclerView listView = getListView();
        this.mRecyclerView = listView;
        if (listView != null) {
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            listView.setNestedScrollingEnabled(true);
            ViewTreeObserver viewTreeObserver = this.mRecyclerView.getViewTreeObserver();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            anonymousClass2.val$appBarLayout = cOUIAppBarLayout;
            VarHandle.storeStoreFence();
            viewTreeObserver.addOnGlobalLayoutListener(anonymousClass2);
        }
        if (getActivity() != null) {
            getActivity().getWindow().setBackgroundDrawableResource(R.drawable.coui_window_background_with_card_selector);
        }
    }
}
