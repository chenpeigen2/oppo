package com.oplus.systemui.qs.slider;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.view.LaunchableFrameLayout;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.qs.slider.OplusQSBrightnessVolumeDialogController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusQsDetailRootView extends LaunchableFrameLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQsDetailRootView";
    private ViewController.OnConfigurationChangedListener configListener;
    public View hookToggleView;
    public boolean interceptTouch;
    public boolean isLandscape;
    private OrientationChangedListener listener;
    private final OplusQsDetailLayoutHelper locationHelper;
    private View portraitSpaceB;
    private View portraitSpaceD;
    private View portraitSpaceF;
    public View rootContainer;
    public OplusQsDetailToggleSliderLayout slider;
    public RelativeLayout temporarilyTipsContainer;
    public int temporarilyTipsMaxLine;
    public OplusQsDetailTilesContainer tilesContainer;
    public TextView titleTextView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface OrientationChangedListener {
    }

    public OplusQsDetailRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.locationHelper = new OplusQsDetailLayoutHelper(context);
        this.temporarilyTipsMaxLine = 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.interceptTouch || super.dispatchTouchEvent(motionEvent);
    }

    public final View getHookToggleView() {
        View view = this.hookToggleView;
        if (view != null) {
            return view;
        }
        return null;
    }

    public final boolean getInterceptTouch() {
        return this.interceptTouch;
    }

    public final OrientationChangedListener getListener() {
        return this.listener;
    }

    @Override // com.android.systemui.animation.view.LaunchableFrameLayout, com.android.systemui.animation.LaunchableView
    public /* bridge */ /* synthetic */ Rect getPaddingForLaunchAnimation() {
        return super.getPaddingForLaunchAnimation();
    }

    public final OplusQsDetailToggleSliderLayout getSlider() {
        OplusQsDetailToggleSliderLayout oplusQsDetailToggleSliderLayout = this.slider;
        if (oplusQsDetailToggleSliderLayout != null) {
            return oplusQsDetailToggleSliderLayout;
        }
        return null;
    }

    public final RelativeLayout getTemporarilyTipsContainer() {
        RelativeLayout relativeLayout = this.temporarilyTipsContainer;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        return null;
    }

    public final int getTemporarilyTipsMaxLine() {
        return this.temporarilyTipsMaxLine;
    }

    public final OplusQsDetailTilesContainer getTilesContainer() {
        OplusQsDetailTilesContainer oplusQsDetailTilesContainer = this.tilesContainer;
        if (oplusQsDetailTilesContainer != null) {
            return oplusQsDetailTilesContainer;
        }
        return null;
    }

    public final TextView getTitleTextView() {
        TextView textView = this.titleTextView;
        if (textView != null) {
            return textView;
        }
        return null;
    }

    public final boolean handleConfigurationChanged(Configuration configuration) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusQsDetailRootView-->".concat("handleConfigurationChanged() " + (configuration != null ? Integer.valueOf(configuration.orientation) : null)));
        }
        if (configuration == null) {
            return false;
        }
        boolean z = configuration.orientation == 2;
        boolean z2 = this.isLandscape != z;
        if (z2) {
            this.isLandscape = z;
        }
        return z2;
    }

    public final void loadViewByOrientation(int i, View view) throws Resources.NotFoundException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("loadViewByOrientation() isLandscape = ", "OplusQsDetailRootView-->", "SystemUi--QuickSettings", this.isLandscape);
        }
        this.locationHelper.prepareLayoutInfo();
        removeAllViews();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.oplus_qs_detail_view, (ViewGroup) null);
        this.rootContainer = viewInflate;
        if (viewInflate == null) {
            viewInflate = null;
        }
        setTemporarilyTipsContainer((RelativeLayout) viewInflate.findViewById(R.id.qs_detail_view_temporarily_tips_container));
        View view2 = this.rootContainer;
        if (view2 == null) {
            view2 = null;
        }
        setTitleTextView((TextView) view2.findViewById(R.id.qs_detail_view_title));
        getTitleTextView().setMinWidth((int) getResources().getDimension(R.dimen.qs_detail_view_title_min_width));
        getTitleTextView().setTextColor(OplusQsDetailColorUtil.INSTANCE.getCurrentColor(getContext()));
        getTitleTextView().setOnClickListener(OplusQsDetailRootView$inflateLayout$1.INSTANCE);
        getTitleTextView().setImportantForAccessibility(2);
        View view3 = this.rootContainer;
        if (view3 == null) {
            view3 = null;
        }
        setSlider((OplusQsDetailToggleSliderLayout) view3.findViewById(R.id.qs_detail_view_slider));
        getSlider().generateToggleViewWithLayoutId(i, view);
        View toggleView = getSlider().getToggleView();
        if (toggleView != null) {
            toggleView.setVisibility(4);
        }
        setHookToggleView(view);
        getHookToggleView().setImportantForAccessibility(2);
        view.setOnClickListener(OplusQsDetailRootView$inflateLayout$2.INSTANCE);
        View view4 = this.rootContainer;
        if (view4 == null) {
            view4 = null;
        }
        setTilesContainer((OplusQsDetailTilesContainer) view4.findViewById(R.id.qs_detail_view_tiles_container));
        getTilesContainer().setLocationHelper(this.locationHelper);
        boolean z = this.locationHelper.isLandscapeLayout;
        View view5 = this.rootContainer;
        if (z) {
            if (view5 == null) {
                view5 = null;
            }
            ((LinearLayoutCompat) view5.findViewById(R.id.qs_detail_view_land_left_container)).addView(view, 1);
        } else {
            if (view5 == null) {
                view5 = null;
            }
            this.portraitSpaceB = view5.findViewById(R.id.qs_detail_view_spaceB);
            View view6 = this.rootContainer;
            if (view6 == null) {
                view6 = null;
            }
            this.portraitSpaceD = view6.findViewById(R.id.qs_detail_view_spaceD);
            View view7 = this.rootContainer;
            if (view7 == null) {
                view7 = null;
            }
            this.portraitSpaceF = view7.findViewById(R.id.qs_detail_view_spaceF);
            View view8 = this.rootContainer;
            if (view8 == null) {
                view8 = null;
            }
            ((LinearLayoutCompat) view8).addView(view, 1);
        }
        View view9 = this.rootContainer;
        if (view9 == null) {
            view9 = null;
        }
        addView(view9);
        OplusQsDetailLayoutHelper oplusQsDetailLayoutHelper = this.locationHelper;
        if (oplusQsDetailLayoutHelper.isLandscapeLayout) {
            this.temporarilyTipsMaxLine = 2;
            getSlider().setSliderHeight(this.locationHelper.getLandscapeSliderHeight());
        } else {
            PortraitHeightInfo portraitHeightInfoPortraitCalculateLayout = oplusQsDetailLayoutHelper.portraitCalculateLayout();
            ViewGroup.LayoutParams layoutParams = getTemporarilyTipsContainer().getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.height = portraitHeightInfoPortraitCalculateLayout.getTemporarilyContainerHeight();
            }
            View view10 = this.portraitSpaceB;
            ViewGroup.LayoutParams layoutParams2 = view10 != null ? view10.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.height = portraitHeightInfoPortraitCalculateLayout.getSpaceBHeight();
            }
            View view11 = this.portraitSpaceD;
            ViewGroup.LayoutParams layoutParams3 = view11 != null ? view11.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.height = portraitHeightInfoPortraitCalculateLayout.getSpaceDHeight();
            }
            ViewGroup.LayoutParams layoutParams4 = getSlider().getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.height = portraitHeightInfoPortraitCalculateLayout.getSliderHeight();
            }
            this.temporarilyTipsMaxLine = this.locationHelper.getPortraitTemporarilyTipsMaxLine(portraitHeightInfoPortraitCalculateLayout.getTemporarilyContainerHeight());
            getSlider().setSliderHeight(portraitHeightInfoPortraitCalculateLayout.getSliderHeight());
        }
        OrientationChangedListener orientationChangedListener = this.listener;
        if (orientationChangedListener != null) {
            ((OplusQSBrightnessVolumeDialogController.AnonymousClass1) orientationChangedListener).this$0.setExpandSliderTouchDelegate(true);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ViewController.OnConfigurationChangedListener onConfigurationChangedListener = this.configListener;
        if (onConfigurationChangedListener != null) {
            onConfigurationChangedListener.onConfigurationChange(configuration);
        }
    }

    public final void setHookToggleView(View view) {
        this.hookToggleView = view;
    }

    public final void setInterceptTouch(boolean z) {
        this.interceptTouch = z;
    }

    public final void setListener(OrientationChangedListener orientationChangedListener) {
        this.listener = orientationChangedListener;
    }

    public final void setOnConfigurationChangeListener(ViewController.OnConfigurationChangedListener onConfigurationChangedListener) {
        this.configListener = onConfigurationChangedListener;
    }

    public final void setSlider(OplusQsDetailToggleSliderLayout oplusQsDetailToggleSliderLayout) {
        this.slider = oplusQsDetailToggleSliderLayout;
    }

    public final void setTemporarilyTipsContainer(RelativeLayout relativeLayout) {
        this.temporarilyTipsContainer = relativeLayout;
    }

    public final void setTilesContainer(OplusQsDetailTilesContainer oplusQsDetailTilesContainer) {
        this.tilesContainer = oplusQsDetailTilesContainer;
    }

    public final void setTitleTextView(TextView textView) {
        this.titleTextView = textView;
    }

    public final void showTitle(String str) {
        getTitleTextView().setText(str);
    }
}
