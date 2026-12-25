package com.oplus.splitscreen;

import android.content.Context;
import android.content.DialogInterface;
import android.os.OplusKeyEventManager;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.view.ContextThemeWrapper;
import com.android.systemui.R;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIPanelContentLayout;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.StackDividerSharedPreferenceHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitScreenFingerGuideDialog implements View.OnTouchListener, View.OnClickListener, DialogInterface.OnKeyListener {
    public COUIBottomSheetDialog mBottomSheetDialog;
    public Context mContext;
    public boolean mNightMode;
    public SplitScreenGuideManager mSplitScreenGuideManager;

    public final void createGuideDialogAndShow() {
        ImageView dragView;
        LogUtil.d("com.oplus.splitscreen.SplitScreenGuideManager_finger", "createGuideDialogAndShow() ");
        boolean z = (this.mContext.getResources().getConfiguration().uiMode & 48) == 32;
        this.mNightMode = z;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.mContext, z ? R.style.Theme_COUI_Main_Dark : R.style.Theme_COUI_Main);
        COUIThemeOverlay.getInstance().applyThemeOverlays(contextThemeWrapper);
        View viewInflate = LayoutInflater.from(contextThemeWrapper).inflate(com.android.wm.shell.R.layout.split_screen_finger_guide_dialog, (ViewGroup) null);
        COUIBottomSheetDialog cOUIBottomSheetDialog = new COUIBottomSheetDialog(contextThemeWrapper, R.style.DefaultBottomSheetDialog);
        this.mBottomSheetDialog = cOUIBottomSheetDialog;
        Window window = cOUIBottomSheetDialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.setTitle("SplitScreenFingerGuideDialog");
        attributes.privateFlags |= 16;
        window.setType(2008);
        window.setAttributes(attributes);
        this.mBottomSheetDialog.setContentView(viewInflate);
        this.mBottomSheetDialog.setCanceledOnTouchOutside(true);
        ((Button) viewInflate.findViewById(com.android.wm.shell.R.id.guide_dialog_button)).setOnClickListener(this);
        this.mBottomSheetDialog.setOutSideViewTouchListener(this);
        this.mBottomSheetDialog.setOnKeyListener(this);
        COUIPanelContentLayout dragableLinearLayout = this.mBottomSheetDialog.getDragableLinearLayout();
        if (dragableLinearLayout != null && (dragView = dragableLinearLayout.getDragView()) != null) {
            dragView.setVisibility(8);
        }
        String str = this.mNightMode ? "split_screen_dark/split_screen_setting_guide_finger.json" : "split_screen_normal/split_screen_setting_guide_finger.json";
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) viewInflate.findViewById(com.android.wm.shell.R.id.guide_dialog_animate);
        effectiveAnimationView.setAnimation(str);
        effectiveAnimationView.setRepeatMode(1);
        effectiveAnimationView.setRepeatCount(-1);
        effectiveAnimationView.playAnimation();
        SplitScreenGuideManager splitScreenGuideManager = this.mSplitScreenGuideManager;
        try {
            LogUtil.d("com.oplus.splitscreen.SplitScreenGuideManager", "registerKeyEventObserver result=" + OplusKeyEventManager.getInstance().registerKeyEventObserver(splitScreenGuideManager.mUiContext, splitScreenGuideManager.mKeyEventCallback, 4112));
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.mBottomSheetDialog.show();
        StackDividerSharedPreferenceHelper.getInstance(this.mContext).mSharedPreference.edit().putBoolean("split_screen_finger_guide_dialog_disabled", true).apply();
    }

    public final void dismissDialog(String str) {
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("dismissDialog   reason=", str, ",dialog=");
        sbM.append(this.mBottomSheetDialog);
        LogUtil.d("com.oplus.splitscreen.SplitScreenGuideManager_finger", sbM.toString());
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog == null) {
            return;
        }
        cOUIBottomSheetDialog.dismiss();
        this.mBottomSheetDialog.setOutSideViewTouchListener(null);
        this.mBottomSheetDialog.setOnKeyListener(null);
        SplitScreenGuideManager splitScreenGuideManager = this.mSplitScreenGuideManager;
        try {
            LogUtil.d("com.oplus.splitscreen.SplitScreenGuideManager", "unRegisterKeyEventObserver result=" + OplusKeyEventManager.getInstance().unregisterKeyEventObserver(splitScreenGuideManager.mUiContext, splitScreenGuideManager.mKeyEventCallback));
            throw null;
        } catch (Exception e) {
            e.printStackTrace();
            throw null;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        dismissDialog("onClick");
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return true;
        }
        dismissDialog("KEYCODE_BACK");
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        dismissDialog("onOutSideTouch");
        return true;
    }
}
