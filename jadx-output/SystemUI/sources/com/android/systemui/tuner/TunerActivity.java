package com.android.systemui.tuner;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentTransaction;
import android.graphics.Insets;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Toolbar;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragment;
import androidx.preference.PreferenceScreen;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.util.settings.GlobalSettings;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class TunerActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final DemoModeController mDemoModeController;
    public final GlobalSettings mGlobalSettings;
    public final TunerService mTunerService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class SubSettingsFragment extends PreferenceFragment {
        public PreferenceScreen mParentScreen;

        @Override // androidx.preference.PreferenceFragment
        public final void onCreatePreferences(Bundle bundle, String str) {
            this.mParentScreen = (PreferenceScreen) ((PreferenceFragment) getTargetFragment()).getPreferenceScreen().findPreference(str);
            PreferenceScreen preferenceScreenCreatePreferenceScreen = getPreferenceManager().createPreferenceScreen(getPreferenceManager().getContext());
            setPreferenceScreen(preferenceScreenCreatePreferenceScreen);
            while (this.mParentScreen.getPreferenceCount() > 0) {
                Preference preference = this.mParentScreen.getPreference(0);
                this.mParentScreen.removePreference(preference);
                preferenceScreenCreatePreferenceScreen.addPreference(preference);
            }
        }

        @Override // android.app.Fragment
        public final void onDestroy() {
            super.onDestroy();
            PreferenceScreen preferenceScreen = getPreferenceScreen();
            while (preferenceScreen.getPreferenceCount() > 0) {
                Preference preference = preferenceScreen.getPreference(0);
                preferenceScreen.removePreference(preference);
                this.mParentScreen.addPreference(preference);
            }
        }
    }

    public TunerActivity(DemoModeController demoModeController, TunerService tunerService, GlobalSettings globalSettings) {
        this.mDemoModeController = demoModeController;
        this.mTunerService = tunerService;
        this.mGlobalSettings = globalSettings;
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (getFragmentManager().popBackStackImmediate()) {
            return;
        }
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        TunerFragment tunerFragment;
        super.onCreate(bundle);
        getWindow().addFlags(Integer.MIN_VALUE);
        final int i = 1;
        requestWindowFeature(1);
        setContentView(R.layout.tuner_activity);
        Toolbar toolbar = (Toolbar) findViewById(R.id.action_bar);
        if (toolbar != null) {
            setActionBar(toolbar);
            final int i2 = 0;
            toolbar.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.android.systemui.tuner.TunerActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    switch (i2) {
                        case 0:
                            int i3 = TunerActivity.$r8$clinit;
                            Insets insets = windowInsets.getInsets(WindowInsets.Type.displayCutout() | WindowInsets.Type.systemBars());
                            view.setPadding(insets.left, insets.top, insets.right, 0);
                            break;
                        default:
                            int i4 = TunerActivity.$r8$clinit;
                            Insets insets2 = windowInsets.getInsets(WindowInsets.Type.displayCutout() | WindowInsets.Type.systemBars());
                            view.setPadding(insets2.left, 0, insets2.right, insets2.bottom);
                            break;
                    }
                    return WindowInsets.CONSUMED;
                }
            });
        }
        View viewFindViewById = findViewById(R.id.content_frame);
        if (viewFindViewById != null) {
            viewFindViewById.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.android.systemui.tuner.TunerActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    switch (i) {
                        case 0:
                            int i3 = TunerActivity.$r8$clinit;
                            Insets insets = windowInsets.getInsets(WindowInsets.Type.displayCutout() | WindowInsets.Type.systemBars());
                            view.setPadding(insets.left, insets.top, insets.right, 0);
                            break;
                        default:
                            int i4 = TunerActivity.$r8$clinit;
                            Insets insets2 = windowInsets.getInsets(WindowInsets.Type.displayCutout() | WindowInsets.Type.systemBars());
                            view.setPadding(insets2.left, 0, insets2.right, insets2.bottom);
                            break;
                    }
                    return WindowInsets.CONSUMED;
                }
            });
        }
        if (getFragmentManager().findFragmentByTag("tuner") == null) {
            String action = getIntent().getAction();
            if (action == null || !action.equals("com.android.settings.action.DEMO_MODE")) {
                TunerFragment tunerFragment2 = new TunerFragment();
                tunerFragment2.mTunerService = this.mTunerService;
                VarHandle.storeStoreFence();
                tunerFragment = tunerFragment2;
            } else {
                DemoModeFragment demoModeFragment = new DemoModeFragment();
                demoModeFragment.mDemoModeController = this.mDemoModeController;
                demoModeFragment.mGlobalSettings = this.mGlobalSettings;
                tunerFragment = demoModeFragment;
            }
            getFragmentManager().beginTransaction().replace(R.id.content_frame, tunerFragment, "tuner").commit();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Dependency.destroy(new TunerActivity$$ExternalSyntheticLambda2());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onMenuItemSelected(i, menuItem);
        }
        onBackPressed();
        return true;
    }

    public final boolean onPreferenceStartFragment(Preference preference) {
        try {
            Fragment fragment = (Fragment) Class.forName(preference.getFragment()).newInstance();
            Bundle bundle = new Bundle(1);
            bundle.putString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT", preference.getKey());
            fragment.setArguments(bundle);
            FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
            setTitle(preference.getTitle());
            fragmentTransactionBeginTransaction.replace(R.id.content_frame, fragment);
            fragmentTransactionBeginTransaction.addToBackStack("PreferenceFragment");
            fragmentTransactionBeginTransaction.commit();
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            Log.d("TunerActivity", "Problem launching fragment", e);
            return false;
        }
    }

    public final void onPreferenceStartScreen(PreferenceFragment preferenceFragment, PreferenceScreen preferenceScreen) {
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        SubSettingsFragment subSettingsFragment = new SubSettingsFragment();
        Bundle bundle = new Bundle(1);
        bundle.putString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT", preferenceScreen.getKey());
        subSettingsFragment.setArguments(bundle);
        subSettingsFragment.setTargetFragment(preferenceFragment, 0);
        fragmentTransactionBeginTransaction.replace(R.id.content_frame, subSettingsFragment);
        fragmentTransactionBeginTransaction.addToBackStack("PreferenceFragment");
        fragmentTransactionBeginTransaction.commit();
    }
}
