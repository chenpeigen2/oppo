package com.oplus.splitscreen;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.android.wm.shell.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class GestureSplitScreenNotSupportActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final AnonymousClass1 mOnClickListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.splitscreen.GestureSplitScreenNotSupportActivity$1, reason: invalid class name */
    public final class AnonymousClass1 implements DialogInterface.OnClickListener {
        public /* synthetic */ GestureSplitScreenNotSupportActivity this$0;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            Handler mainThreadHandler = this.this$0.getMainThreadHandler();
            GestureSplitScreenNotSupportActivity$1$$ExternalSyntheticLambda0 gestureSplitScreenNotSupportActivity$1$$ExternalSyntheticLambda0 = new GestureSplitScreenNotSupportActivity$1$$ExternalSyntheticLambda0();
            gestureSplitScreenNotSupportActivity$1$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            mainThreadHandler.postDelayed(gestureSplitScreenNotSupportActivity$1$$ExternalSyntheticLambda0, 240L);
        }
    }

    public GestureSplitScreenNotSupportActivity() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnClickListener = anonymousClass1;
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_transparent);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_dialog_finger_change, (ViewGroup) null);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this);
        cOUIAlertDialogBuilder.setView(viewInflate).setPositiveButton(getString(R.string.split_screen_finger_guide_dialog_button_confirm_text), this.mOnClickListener);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_content);
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) viewInflate.findViewById(R.id.effect_view);
        int i = Settings.Secure.getInt(getContentResolver(), NavBarSettingsValueProxy.KEY_NAV_STATE, 0);
        if (i != 2 && i != 3) {
            textView.setText(R.string.split_screen_gesture_change_recent);
            effectiveAnimationView.setAnimation(R.raw.split_screen_setting_guide_pull_click);
        }
        cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
        AlertDialog alertDialogShow = cOUIAlertDialogBuilder.show();
        View viewFindViewById = alertDialogShow.findViewById(com.android.systemui.R.id.customPanel);
        if (viewFindViewById != null) {
            viewFindViewById.setLayoutParams(new LinearLayoutCompat.LayoutParams(-1, -2, 1.0f));
        }
        alertDialogShow.setCancelable(false);
        Drawable drawable = getDrawable(com.android.systemui.R.drawable.coui_alert_dialog_background);
        if ((drawable instanceof NinePatchDrawable) || (drawable instanceof BitmapDrawable)) {
            Log.d("GestureSplitScreenNotSupport", "Use theme background,no need to clipCorner!");
        } else {
            View viewFindViewById2 = alertDialogShow.findViewById(com.android.systemui.R.id.rootView);
            Handler mainThreadHandler = getMainThreadHandler();
            GestureSplitScreenNotSupportActivity$$ExternalSyntheticLambda0 gestureSplitScreenNotSupportActivity$$ExternalSyntheticLambda0 = new GestureSplitScreenNotSupportActivity$$ExternalSyntheticLambda0();
            gestureSplitScreenNotSupportActivity$$ExternalSyntheticLambda0.f$0 = this;
            gestureSplitScreenNotSupportActivity$$ExternalSyntheticLambda0.f$1 = viewFindViewById2;
            VarHandle.storeStoreFence();
            mainThreadHandler.postDelayed(gestureSplitScreenNotSupportActivity$$ExternalSyntheticLambda0, 50L);
        }
        Window window = alertDialogShow.getWindow();
        if (window != null) {
            window.addFlags(2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.5f;
            window.setAttributes(attributes);
        }
        alertDialogShow.setCanceledOnTouchOutside(false);
    }
}
