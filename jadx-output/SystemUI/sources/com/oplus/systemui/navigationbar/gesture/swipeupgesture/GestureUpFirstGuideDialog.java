package com.oplus.systemui.navigationbar.gesture.swipeupgesture;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GestureUpFirstGuideDialog extends Dialog {
    public final Button mBtnEnsure;
    public final Context mContext;
    public final AnonymousClass1 mEnsureListener;
    public final TextView mTvGuideMessage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.gesture.swipeupgesture.GestureUpFirstGuideDialog$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ GestureUpFirstGuideDialog this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NavBarSettingsValueProxy.setUpGestureEnterLandScapeTipsNumber(this.this$0.mContext, 0);
            this.this$0.dismiss();
        }
    }

    public GestureUpFirstGuideDialog(Context context) {
        super(context, R.style.dialog_fullscreen);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mEnsureListener = anonymousClass1;
        setDefaultDisplay(context);
        setContentView(R.layout.landscape_gesture_specification);
        this.mContext = context;
        this.mBtnEnsure = (Button) findViewById(R.id.ensure);
        TextView textView = (TextView) findViewById(R.id.specification);
        this.mTvGuideMessage = textView;
        textView.setText(R.string.navigation_first_landscape_tips);
        this.mBtnEnsure.setText(R.string.screen_pinning_positive);
        this.mBtnEnsure.setOnClickListener(anonymousClass1);
        Window window = getWindow();
        window.setBackgroundDrawable(new ColorDrawable(this.mContext.getColor(R.color.landscape_gesture_hint_background)));
        window.setFlags(1024, 1024);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.privateFlags |= 16;
        attributes.setTitle("GestureUpFirstGuide");
        window.setAttributes(attributes);
        window.setType(2314);
        WindowInsetsController windowInsetsController = this.mBtnEnsure.getWindowInsetsController();
        if (windowInsetsController != null) {
            windowInsetsController.hide(WindowInsets.Type.systemBars());
        }
    }

    private static int getDefaultDisplayDensity() {
        return KeyguardUtils.getInitialDisplayDensity();
    }

    private static void setDefaultDisplay(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        configuration.densityDpi = getDefaultDisplayDensity();
        context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
    }

    @Override // android.app.Dialog
    public final void show() {
        this.mTvGuideMessage.setText(R.string.navigation_first_landscape_tips);
        this.mBtnEnsure.setText(R.string.screen_pinning_positive);
        super.show();
    }
}
