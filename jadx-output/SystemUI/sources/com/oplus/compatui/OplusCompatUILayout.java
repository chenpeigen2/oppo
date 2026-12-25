package com.oplus.compatui;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Bundle;
import android.os.UserHandle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.coui.appcompat.clickablespan.COUIClickableSpan;
import com.oplus.compactwindow.OplusCompactWindowInfo;
import com.oplus.compatui.OplusCompatUIWindowManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusCompatUILayout extends RelativeLayout implements View.OnClickListener, ViewTreeObserver.OnComputeInternalInsetsListener {
    private static final float RATIO_16_9 = 1.78f;
    private static final float RATIO_4_3 = 1.33f;
    private static final String TAG = "OplusCompatUILayout";
    private int mBottomBtnMarginBottom;
    private int mBottomBtnMarginBottom4_3;
    private ImageButton mInfoBtn;
    private int mInfoBtnHorizontalMarginBottom;
    private int mInfoBtnHorizontalMarginRight;
    private int mInfoBtnVerticalMarginBottom;
    private int mInfoBtnVerticalMarginRight;
    private int mInfoHintHorizontalMarginBottom;
    private int mInfoHintHorizontalMarginRight;
    private View mInfoHintLayout;
    private ViewGroup.MarginLayoutParams mInfoHintParams;
    private int mInfoHintVerticalMarginBottom;
    private int mInfoHintVerticalMarginRight;
    private LinearLayout mInfoLayout;
    private ImageButton mMoveBottomBtn;
    private ImageButton mMoveLeftBtn;
    private ImageButton mMoveRightBtn;
    private ImageButton mMoveTopBtn;
    private OnBtnClickListener mOnBtnClickListener;
    private int mOrientation;
    private final int[] mTmpLocation;
    private final Rect mTmpRect;
    private ImageButton mToFullscreenBottomBtn;
    private ImageButton mToFullscreenLeftBtn;
    private ImageButton mToFullscreenRightBtn;
    private ImageButton mToFullscreenTopBtn;
    private int mTopBtnMarginTop;
    private int mTopBtnMarginTop4_3;
    private int mUserId;
    private OplusCompatUIWindowManager mWindowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnBtnClickListener {
        void onFullscreenClick(String str);

        void onMoveBottomClick();

        void onMoveLeftClick();

        void onMoveRightClick();

        void onMoveTopClick();
    }

    public OplusCompatUILayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mTmpRect = new Rect();
        this.mTmpLocation = new int[2];
        this.mInfoHintHorizontalMarginRight = (int) ((RelativeLayout) this).mContext.getResources().getDimension(R.dimen.compact_info_detail_h_gap_right);
        this.mInfoHintHorizontalMarginBottom = (int) ((RelativeLayout) this).mContext.getResources().getDimension(R.dimen.compact_info_detail_h_gap_bottom);
        this.mInfoBtnHorizontalMarginRight = (int) ((RelativeLayout) this).mContext.getResources().getDimension(R.dimen.compact_window_info_btn_h_right);
        this.mInfoBtnHorizontalMarginBottom = (int) ((RelativeLayout) this).mContext.getResources().getDimension(R.dimen.compact_window_info_btn_h_bottom);
        this.mInfoHintVerticalMarginRight = (int) ((RelativeLayout) this).mContext.getResources().getDimension(R.dimen.compact_info_detail_v_gap_right);
        this.mInfoHintVerticalMarginBottom = (int) ((RelativeLayout) this).mContext.getResources().getDimension(R.dimen.compact_info_detail_v_gap_bottom);
        this.mInfoBtnVerticalMarginRight = (int) ((RelativeLayout) this).mContext.getResources().getDimension(R.dimen.compact_window_info_btn_v_right);
        this.mInfoBtnVerticalMarginBottom = (int) ((RelativeLayout) this).mContext.getResources().getDimension(R.dimen.compact_window_info_btn_v_bottom);
        this.mTopBtnMarginTop = (int) ((RelativeLayout) this).mContext.getResources().getDimension(R.dimen.compact_button_margin_vertical_16_9);
        this.mBottomBtnMarginBottom = (int) ((RelativeLayout) this).mContext.getResources().getDimension(R.dimen.compact_button_margin_vertical_16_9);
        this.mTopBtnMarginTop4_3 = (int) ((RelativeLayout) this).mContext.getResources().getDimension(R.dimen.compact_operate_button_margin_vertical4_3);
        this.mBottomBtnMarginBottom4_3 = (int) ((RelativeLayout) this).mContext.getResources().getDimension(R.dimen.compact_operate_button_margin_vertical4_3);
        this.mUserId = ActivityManager.getCurrentUser();
    }

    private void getViewTouchableRegion(View view, ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        if (view.getVisibility() != 0) {
            return;
        }
        view.getLocationInWindow(this.mTmpLocation);
        Rect rect = this.mTmpRect;
        int[] iArr = this.mTmpLocation;
        int i = iArr[0];
        rect.set(i, iArr[1], view.getWidth() + i, view.getHeight() + this.mTmpLocation[1]);
        internalInsetsInfo.touchableRegion.op(this.mTmpRect, Region.Op.UNION);
        logV("getViewTouchableRegion view " + view + " rect=" + this.mTmpRect + " inoutInfo " + internalInsetsInfo.touchableRegion);
    }

    private void getViewTouchableRegionRotation(View view, ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        if (view.getVisibility() != 0) {
            return;
        }
        view.getLocationInWindow(this.mTmpLocation);
        Rect rect = this.mTmpRect;
        int width = this.mTmpLocation[0] - view.getWidth();
        int[] iArr = this.mTmpLocation;
        int i = iArr[1];
        rect.set(width, i, iArr[0], view.getHeight() + i);
        internalInsetsInfo.touchableRegion.op(this.mTmpRect, Region.Op.UNION);
        logV("getViewTouchableRegion rotation view " + view + " rect=" + this.mTmpRect + " inoutInfo " + internalInsetsInfo.touchableRegion);
    }

    private SpannableString initStateText() {
        int i = R.string.switch_scale_popup_info_content;
        String string = ((RelativeLayout) this).mContext.getString(R.string.switch_scale_info_detail_jump_setting);
        String string2 = ((RelativeLayout) this).mContext.getString(i, string);
        int iIndexOf = string2.indexOf(string);
        int length = string.length();
        COUIClickableSpan cOUIClickableSpan = new COUIClickableSpan(((RelativeLayout) this).mContext);
        SpannableString spannableString = new SpannableString(string2);
        spannableString.setSpan(cOUIClickableSpan, iIndexOf, length + iIndexOf, 33);
        OplusCompatUILayout$$ExternalSyntheticLambda0 oplusCompatUILayout$$ExternalSyntheticLambda0 = new OplusCompatUILayout$$ExternalSyntheticLambda0();
        oplusCompatUILayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        cOUIClickableSpan.setStatusBarClickListener(oplusCompatUILayout$$ExternalSyntheticLambda0);
        return spannableString;
    }

    private void logD(String str) {
        if (LogUtil.getTagWithClassName()) {
            LogUtil.logD(TAG, str);
        } else {
            LogUtil.logD(str);
        }
    }

    private void logV(String str) {
        if (LogUtil.getTagWithClassName()) {
            LogUtil.logV(TAG, str);
        } else {
            LogUtil.logV(str);
        }
    }

    private void onInfoClick() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(1000L);
        View view = this.mInfoHintLayout;
        if (view == null || view.getVisibility() == 0) {
            return;
        }
        this.mInfoHintLayout.startAnimation(alphaAnimation);
        this.mInfoHintLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startCompatibleActivityInSettings() {
        if (this.mWindowManager.getCompatInfo() == null) {
            return;
        }
        logV("startCompatibleActivityInSettings: " + this.mWindowManager.getCompatInfo().compactPkg);
        try {
            Intent intent = new Intent();
            intent.addFlags(268468224);
            intent.setPackage(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS);
            intent.setAction(FantasyWindowDBConstants.ACTION_NAME_SETTINGS);
            Bundle bundle = new Bundle();
            bundle.putString(FantasyWindowDBConstants.EXTRA_BUNDLE_NAME, this.mWindowManager.getCompatInfo().compactPkg);
            intent.putExtras(bundle);
            ((RelativeLayout) this).mContext.startActivityAsUser(intent, UserHandle.CURRENT);
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("Start compact settings activity error:", TAG, e);
        }
    }

    private void updateInfoView(int i, int i2) {
        View view = this.mInfoHintLayout;
        if (view != null) {
            this.mInfoLayout.removeView(view);
        }
        TextView textView = null;
        if (i == 1) {
            View viewInflate = LayoutInflater.from(((RelativeLayout) this).mContext).inflate(R.layout.compact_alert_detail_h_layout, (ViewGroup) null);
            this.mInfoHintLayout = viewInflate;
            textView = (TextView) viewInflate.findViewById(R.id.compact_alert_detail_description_h);
            this.mInfoLayout.setOrientation(1);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mInfoLayout.getLayoutParams();
            marginLayoutParams.bottomMargin = i2;
            this.mInfoLayout.setLayoutParams(marginLayoutParams);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = this.mInfoHintParams;
            marginLayoutParams2.rightMargin = this.mInfoHintVerticalMarginRight;
            marginLayoutParams2.bottomMargin = this.mInfoHintVerticalMarginBottom;
            this.mInfoHintLayout.setLayoutParams(marginLayoutParams2);
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.mInfoBtn.getLayoutParams();
            marginLayoutParams3.rightMargin = this.mInfoBtnVerticalMarginRight;
            marginLayoutParams3.bottomMargin = this.mInfoBtnVerticalMarginBottom;
            this.mInfoBtn.setLayoutParams(marginLayoutParams3);
        } else if (i != 2) {
            logD(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "updateVI unexpected orientation "));
        } else {
            View viewInflate2 = LayoutInflater.from(((RelativeLayout) this).mContext).inflate(R.layout.compact_alert_detail_v_layout, (ViewGroup) null);
            this.mInfoHintLayout = viewInflate2;
            textView = (TextView) viewInflate2.findViewById(R.id.compact_alert_detail_description_v);
            this.mInfoLayout.setOrientation(0);
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.mInfoLayout.getLayoutParams();
            marginLayoutParams4.bottomMargin = i2;
            this.mInfoLayout.setLayoutParams(marginLayoutParams4);
            ViewGroup.MarginLayoutParams marginLayoutParams5 = this.mInfoHintParams;
            marginLayoutParams5.rightMargin = this.mInfoHintHorizontalMarginRight;
            marginLayoutParams5.bottomMargin = this.mInfoHintHorizontalMarginBottom;
            this.mInfoHintLayout.setLayoutParams(marginLayoutParams5);
            ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) this.mInfoBtn.getLayoutParams();
            marginLayoutParams6.rightMargin = this.mInfoBtnHorizontalMarginRight;
            marginLayoutParams6.bottomMargin = this.mInfoBtnHorizontalMarginBottom;
            this.mInfoBtn.setLayoutParams(marginLayoutParams6);
        }
        View view2 = this.mInfoHintLayout;
        if (view2 != null) {
            this.mInfoLayout.addView(view2, 0, this.mInfoHintParams);
        }
        if (textView != null) {
            textView.setText(initStateText());
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public String getCurrentPackage() {
        return this.mWindowManager.getCompatInfo().compactPkg;
    }

    public void inject(OplusCompatUIWindowManager oplusCompatUIWindowManager) {
        this.mWindowManager = oplusCompatUIWindowManager;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        OplusCompactWindowInfo compatInfo = this.mWindowManager.getCompatInfo();
        if (compatInfo == null) {
            Log.e(TAG, "onClick...the compatInfo is null");
            return;
        }
        if (this.mOnBtnClickListener == null || FastClickUtil.isFastClick()) {
            return;
        }
        if (view == this.mMoveLeftBtn) {
            this.mOnBtnClickListener.onMoveLeftClick();
            logV("onClick move left");
            return;
        }
        if (view == this.mMoveRightBtn) {
            this.mOnBtnClickListener.onMoveRightClick();
            logV("onClick move right");
            return;
        }
        if (view == this.mMoveTopBtn) {
            this.mOnBtnClickListener.onMoveTopClick();
            logV("onClick move top");
            return;
        }
        if (view == this.mMoveBottomBtn) {
            this.mOnBtnClickListener.onMoveBottomClick();
            logV("onClick move bottom");
            return;
        }
        if (view == this.mToFullscreenLeftBtn) {
            this.mOnBtnClickListener.onFullscreenClick(compatInfo.compactPkg);
            logV("onClick fullscreen left");
            return;
        }
        if (view == this.mToFullscreenRightBtn) {
            this.mOnBtnClickListener.onFullscreenClick(compatInfo.compactPkg);
            logV("onClick fullscreen right");
            return;
        }
        if (view == this.mToFullscreenTopBtn) {
            this.mOnBtnClickListener.onFullscreenClick(compatInfo.compactPkg);
            logV("onClick fullscreen top");
        } else if (view == this.mToFullscreenBottomBtn) {
            this.mOnBtnClickListener.onFullscreenClick(compatInfo.compactPkg);
            logV("onClick fullscreen bottom");
        } else if (view == this.mInfoBtn) {
            onInfoClick();
            logV("onInfoClick");
        }
    }

    public void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        if (internalInsetsInfo.touchableRegion.isEmpty()) {
            internalInsetsInfo.setTouchableInsets(3);
        }
        View rootView = getRootView();
        rootView.getLocationInWindow(this.mTmpLocation);
        Rect rect = this.mTmpRect;
        int[] iArr = this.mTmpLocation;
        rect.set(iArr[0], iArr[1], rootView.getWidth(), rootView.getHeight());
        int visibility = this.mInfoHintLayout.getVisibility();
        Region region = internalInsetsInfo.touchableRegion;
        if (visibility != 0) {
            region.op(this.mTmpRect, Region.Op.DIFFERENCE);
            logV("onComputeInternalInsets root " + this.mTmpRect + " inoutInfo " + internalInsetsInfo.touchableRegion);
            getViewTouchableRegion(this.mMoveLeftBtn, internalInsetsInfo);
            getViewTouchableRegion(this.mMoveRightBtn, internalInsetsInfo);
            getViewTouchableRegion(this.mMoveTopBtn, internalInsetsInfo);
            getViewTouchableRegion(this.mMoveBottomBtn, internalInsetsInfo);
            getViewTouchableRegion(this.mToFullscreenLeftBtn, internalInsetsInfo);
            getViewTouchableRegion(this.mToFullscreenRightBtn, internalInsetsInfo);
            getViewTouchableRegion(this.mToFullscreenTopBtn, internalInsetsInfo);
            getViewTouchableRegion(this.mToFullscreenBottomBtn, internalInsetsInfo);
            getViewTouchableRegion(this.mInfoBtn, internalInsetsInfo);
        } else {
            region.op(this.mTmpRect, Region.Op.UNION);
        }
        logD("onComputeInternalInsets inoutInfo " + internalInsetsInfo.touchableRegion);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        logV("onConfigurationChanged " + configuration);
        this.mInfoHintLayout.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mMoveLeftBtn = (ImageButton) findViewById(R.id.size_compat_move_position_button_left);
        this.mMoveRightBtn = (ImageButton) findViewById(R.id.size_compat_move_position_button_right);
        this.mMoveTopBtn = (ImageButton) findViewById(R.id.size_compat_move_position_button_top);
        this.mMoveBottomBtn = (ImageButton) findViewById(R.id.size_compat_move_position_button_bottom);
        this.mToFullscreenLeftBtn = (ImageButton) findViewById(R.id.size_compat_to_full_button_left);
        this.mToFullscreenRightBtn = (ImageButton) findViewById(R.id.size_compat_to_full_button_right);
        this.mToFullscreenTopBtn = (ImageButton) findViewById(R.id.size_compat_to_full_button_top);
        this.mToFullscreenBottomBtn = (ImageButton) findViewById(R.id.size_compat_to_full_button_bottom);
        this.mInfoLayout = (LinearLayout) findViewById(R.id.size_compat_info);
        View viewFindViewById = findViewById(R.id.size_compat_info_hint);
        this.mInfoHintLayout = viewFindViewById;
        this.mInfoHintParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
        this.mInfoBtn = (ImageButton) findViewById(R.id.size_compat_info_button);
        this.mMoveLeftBtn.setOnClickListener(this);
        this.mMoveRightBtn.setOnClickListener(this);
        this.mMoveTopBtn.setOnClickListener(this);
        this.mMoveBottomBtn.setOnClickListener(this);
        this.mToFullscreenLeftBtn.setOnClickListener(this);
        this.mToFullscreenRightBtn.setOnClickListener(this);
        this.mToFullscreenTopBtn.setOnClickListener(this);
        this.mToFullscreenBottomBtn.setOnClickListener(this);
        this.mInfoBtn.setOnClickListener(this);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View view = this.mInfoHintLayout;
        if (view == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (view.getVisibility() == 0 && motionEvent.getAction() == 0) {
            this.mInfoHintLayout.getLocationOnScreen(this.mTmpLocation);
            Rect rect = this.mTmpRect;
            int[] iArr = this.mTmpLocation;
            int i = iArr[0];
            rect.set(i, iArr[1], this.mInfoHintLayout.getWidth() + i, this.mInfoHintLayout.getHeight() + this.mTmpLocation[1]);
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            boolean zContains = this.mTmpRect.contains(rawX, rawY);
            StringBuilder sb = new StringBuilder("onInterceptTouchEvent: infohint Rect ");
            sb.append(this.mTmpRect);
            sb.append(" xy ");
            sb.append(rawX);
            sb.append(",");
            sb.append(rawY);
            sb.append(" touchoutside ");
            sb.append(!zContains);
            logD(sb.toString());
            if (!zContains) {
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mWindowManager.relayout();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View view = this.mInfoHintLayout;
        if (view == null) {
            return super.onTouchEvent(motionEvent);
        }
        if (view.getVisibility() == 0 && motionEvent.getAction() == 0) {
            this.mInfoHintLayout.getLocationOnScreen(this.mTmpLocation);
            Rect rect = this.mTmpRect;
            int[] iArr = this.mTmpLocation;
            int i = iArr[0];
            rect.set(i, iArr[1], this.mInfoHintLayout.getWidth() + i, this.mInfoHintLayout.getHeight() + this.mTmpLocation[1]);
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.oplus.compatui.OplusCompatUILayout.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    OplusCompatUILayout.this.mInfoHintLayout.setVisibility(8);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
            boolean zContains = this.mTmpRect.contains(rawX, rawY);
            StringBuilder sb = new StringBuilder("onTouchEvent: infohint Rect ");
            sb.append(this.mTmpRect);
            sb.append(" xy");
            sb.append(rawX);
            sb.append(",");
            sb.append(rawY);
            sb.append(" touchoutside ");
            sb.append(!zContains);
            logD(sb.toString());
            if (!zContains) {
                Animation animation = this.mInfoHintLayout.getAnimation();
                View view2 = this.mInfoHintLayout;
                if (animation == null) {
                    view2.startAnimation(alphaAnimation);
                } else {
                    view2.getAnimation().cancel();
                    this.mInfoHintLayout.setVisibility(8);
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setInfoButtonVisibility(boolean z) {
        View view;
        View view2;
        this.mInfoBtn.setVisibility(z ? 0 : 8);
        if (!z && (view2 = this.mInfoHintLayout) != null) {
            view2.setVisibility(8);
        }
        if (!z || OplusSharedPrefHelper.getBoolean(((RelativeLayout) this).mContext, FantasyWindowDBConstants.SP_KEY_SWITCH_INFO_DETAIL, this.mUserId, false) || (view = this.mInfoHintLayout) == null) {
            return;
        }
        view.setVisibility(0);
        OplusSharedPrefHelper.putBoolean(((RelativeLayout) this).mContext, FantasyWindowDBConstants.SP_KEY_SWITCH_INFO_DETAIL, this.mUserId, true);
    }

    public void setMovePosBtnVisibility(boolean z, boolean z2, boolean z3, boolean z4) {
        logV(KeyguardLogger$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("setMovePosBtnVisibility left=", " top=", " right=", z, z2), z3, " bottom=", z4));
        this.mMoveLeftBtn.setVisibility(z ? 0 : 8);
        this.mMoveTopBtn.setVisibility(z2 ? 0 : 8);
        this.mMoveRightBtn.setVisibility(z3 ? 0 : 8);
        this.mMoveBottomBtn.setVisibility(z4 ? 0 : 8);
    }

    public void setOnBtnClickListener(OnBtnClickListener onBtnClickListener) {
        this.mOnBtnClickListener = onBtnClickListener;
    }

    public void setToFullButtonVisibility(boolean z, boolean z2, boolean z3, boolean z4) {
        this.mToFullscreenLeftBtn.setVisibility(z ? 0 : 8);
        this.mToFullscreenRightBtn.setVisibility(z2 ? 0 : 8);
        this.mToFullscreenTopBtn.setVisibility(z3 ? 0 : 8);
        this.mToFullscreenBottomBtn.setVisibility(z4 ? 0 : 8);
    }

    public void updateInfoLayout(int i, int i2) {
        if (i != this.mOrientation) {
            this.mOrientation = i;
            updateInfoView(i, i2);
        }
    }

    public void updateMovePosBtnLayout(OplusCompatUIWindowManager.LayoutInfoParams layoutInfoParams) {
        if (Math.abs(layoutInfoParams.compatRatio - RATIO_16_9) >= 0.1d) {
            if (Math.abs(layoutInfoParams.compatRatio - RATIO_4_3) < 0.1d) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mMoveTopBtn.getLayoutParams();
                marginLayoutParams.topMargin = this.mTopBtnMarginTop4_3;
                this.mMoveTopBtn.setLayoutParams(marginLayoutParams);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mMoveBottomBtn.getLayoutParams();
                marginLayoutParams2.bottomMargin = this.mBottomBtnMarginBottom4_3;
                this.mMoveBottomBtn.setLayoutParams(marginLayoutParams2);
                return;
            }
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.mMoveTopBtn.getLayoutParams();
        if (layoutInfoParams.orientation == 2 && layoutInfoParams.topInFullScreen) {
            marginLayoutParams3.topMargin = this.mTopBtnMarginTop4_3;
        } else {
            marginLayoutParams3.topMargin = this.mTopBtnMarginTop;
        }
        this.mMoveTopBtn.setLayoutParams(marginLayoutParams3);
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.mMoveBottomBtn.getLayoutParams();
        if (layoutInfoParams.orientation == 2 && layoutInfoParams.topInFullScreen) {
            marginLayoutParams4.bottomMargin = this.mBottomBtnMarginBottom4_3;
        } else {
            marginLayoutParams4.bottomMargin = this.mBottomBtnMarginBottom;
        }
        this.mMoveBottomBtn.setLayoutParams(marginLayoutParams4);
    }

    public void updateToFullBtnLayout(int i, OplusCompatUIWindowManager.LayoutInfoParams layoutInfoParams) {
        if (Math.abs(layoutInfoParams.compatRatio - RATIO_16_9) >= 0.1d) {
            if (Math.abs(layoutInfoParams.compatRatio - RATIO_4_3) < 0.1d) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mToFullscreenTopBtn.getLayoutParams();
                int i2 = this.mTopBtnMarginTop4_3;
                marginLayoutParams.topMargin = i2;
                if (layoutInfoParams.orientation == 2 && (i == 0 || i == 1)) {
                    marginLayoutParams.leftMargin = this.mTopBtnMarginTop;
                } else {
                    marginLayoutParams.leftMargin = i2;
                }
                this.mToFullscreenTopBtn.setLayoutParams(marginLayoutParams);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mToFullscreenBottomBtn.getLayoutParams();
                marginLayoutParams2.bottomMargin = this.mBottomBtnMarginBottom4_3;
                this.mToFullscreenBottomBtn.setLayoutParams(marginLayoutParams2);
                return;
            }
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.mToFullscreenTopBtn.getLayoutParams();
        if (layoutInfoParams.orientation == 2) {
            boolean z = layoutInfoParams.topInFullScreen;
            if (z) {
                marginLayoutParams3.topMargin = this.mTopBtnMarginTop4_3;
            } else {
                marginLayoutParams3.topMargin = this.mTopBtnMarginTop;
            }
            if ((i == 0 || i == 1) && z) {
                marginLayoutParams3.leftMargin = this.mTopBtnMarginTop;
            } else {
                marginLayoutParams3.leftMargin = this.mTopBtnMarginTop4_3;
            }
        } else {
            marginLayoutParams3.topMargin = this.mTopBtnMarginTop;
        }
        this.mToFullscreenTopBtn.setLayoutParams(marginLayoutParams3);
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.mToFullscreenBottomBtn.getLayoutParams();
        if (layoutInfoParams.orientation == 2 && layoutInfoParams.topInFullScreen) {
            marginLayoutParams4.bottomMargin = this.mBottomBtnMarginBottom4_3;
        } else {
            marginLayoutParams4.bottomMargin = this.mBottomBtnMarginBottom;
        }
        this.mToFullscreenBottomBtn.setLayoutParams(marginLayoutParams4);
    }

    public OplusCompatUILayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OplusCompatUILayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public OplusCompatUILayout(Context context) {
        this(context, null);
    }
}
