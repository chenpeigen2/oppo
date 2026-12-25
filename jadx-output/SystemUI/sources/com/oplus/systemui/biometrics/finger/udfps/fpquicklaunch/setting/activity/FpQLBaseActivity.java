package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import android.app.UiModeManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.android.systemui.R;
import com.android.systemui.common.settings.others.ThemeBundleUtils;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.systemui.statusbar.util.OplusStatusBarUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class FpQLBaseActivity extends AppCompatActivity {
    public final View getStatusBarView() {
        int statusBarHeight = OplusStatusBarUtils.getStatusBarHeight(getBaseContext());
        ImageView imageView = new ImageView(getBaseContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, statusBarHeight));
        return imageView;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
        setTheme(R.style.DarkForceStyle);
        ThemeBundleUtils.Companion companion = ThemeBundleUtils.Companion;
        companion.init(this);
        Object systemService = getSystemService("uimode");
        UiModeManager uiModeManager = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
        if (uiModeManager != null) {
            companion.setDarkMode(uiModeManager.getNightMode() == 2);
        }
        companion.getClass();
        if (ThemeBundleUtils.sDarkMode) {
            OplusStatusBarUtils.setDarkStatusIcon(this);
        } else {
            OplusStatusBarUtils.setStatusBarVisibility(this, ThemeBundleUtils.sStatusBarWhite);
        }
    }
}
