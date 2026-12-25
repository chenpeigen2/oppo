package com.oplus.flashback.settings;

import android.os.Bundle;
import android.provider.Settings;
import android.view.MotionEvent;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentManager;
import com.android.systemui.R;
import com.oplus.flashback.settings.base.BaseSettingActivity;
import com.oplus.flashback.utils.DumpHelper;
import com.oplus.flashback.utils.LogUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class MainSettingsActivity extends BaseSettingActivity {
    public MainSettingsFragment mMainSettingsFragment;

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        MainSettingsFragment mainSettingsFragment = this.mMainSettingsFragment;
        mainSettingsFragment.getClass();
        int action = motionEvent.getAction();
        if (action == 0) {
            mainSettingsFragment.startX = (int) motionEvent.getX();
            mainSettingsFragment.startY = (int) motionEvent.getY();
            mainSettingsFragment.mList.requestDisallowInterceptTouchEvent(true);
        } else if (action == 2) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int iAbs = Math.abs(x - mainSettingsFragment.startX);
            int iAbs2 = Math.abs(y - mainSettingsFragment.startY);
            int i = mainSettingsFragment.mTouchSlop;
            if (iAbs > i * 2) {
                mainSettingsFragment.mList.requestDisallowInterceptTouchEvent(true);
            } else if (iAbs2 > i && iAbs2 > iAbs * 0.5f) {
                mainSettingsFragment.mList.requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) throws NumberFormatException, Settings.SettingNotFoundException {
        DumpHelper.INSTANCE.dump(fileDescriptor, printWriter, strArr);
    }

    @Override // com.oplus.flashback.settings.base.BaseSettingActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.fb_activity_original_settings);
        if (this.mMainSettingsFragment == null) {
            this.mMainSettingsFragment = new MainSettingsFragment();
        }
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            BackStackRecord backStackRecord = new BackStackRecord(supportFragmentManager);
            backStackRecord.replace(R.id.fragment_container, this.mMainSettingsFragment, "MainSettingsActivity");
            backStackRecord.commit();
        } catch (Exception e) {
            LogUtils.e("MainSettingsActivity", "replace: " + e);
        }
    }
}
